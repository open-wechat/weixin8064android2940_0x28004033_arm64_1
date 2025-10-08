package com.tencent.mapsdk.internal;

import android.text.TextUtils;
import android.util.Log;
import com.tencent.mapsdk.core.utils.cache.DiskCache;
import com.tencent.mapsdk.core.utils.log.LogUtil;
import com.tencent.wxmm.v2encoder;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.util.Arrays;

/* loaded from: classes11.dex */
public final class rc implements DiskCache.a {

    /* renamed from: a, reason: collision with root package name */
    private final int f32575a = 128;

    /* renamed from: b, reason: collision with root package name */
    private String f32576b;

    public rc(String str) {
        this.f32576b = str;
    }

    private static byte[] a(int i16) {
        return new byte[]{(byte) (i16 & 255), (byte) ((65280 & i16) >> 8), (byte) ((16711680 & i16) >> 16), (byte) ((i16 & (-16777216)) >> 24)};
    }

    private static int b(byte[] bArr) {
        return ((bArr[3] << 24) & (-16777216)) | (bArr[0] & 255) | ((bArr[1] << 8) & 65280) | ((bArr[2] << v2encoder.enumCODEC_vcodec2) & 16711680);
    }

    @Override // com.tencent.mapsdk.core.utils.cache.DiskCache.a
    public final File a(String str, String str2, byte[] bArr) {
        if (TextUtils.isEmpty(this.f32576b)) {
            return null;
        }
        int iLastIndexOf = str.lastIndexOf(File.separatorChar);
        if (iLastIndexOf >= 0) {
            String strSubstring = str.substring(0, iLastIndexOf);
            if (!TextUtils.isEmpty(strSubstring)) {
                str2 = str2 + File.separator + strSubstring;
            }
            str = str.substring(iLastIndexOf + 1);
        }
        int[] iArrA = a(str);
        if (iArrA == null) {
            return new File(str2, str);
        }
        String str3 = str2 + a(iArrA[0], iArrA[1], iArrA[2]);
        if (!a(str3, iArrA[0], iArrA[1], bArr)) {
            return new File(str2, str);
        }
        return new File(str3 + ".dat");
    }

    @Override // com.tencent.mapsdk.core.utils.cache.DiskCache.a
    public final byte[] a(String str, File file) {
        String str2 = this.f32576b;
        int iLastIndexOf = str.lastIndexOf(File.separatorChar);
        if (iLastIndexOf >= 0) {
            String strSubstring = str.substring(0, iLastIndexOf);
            if (!TextUtils.isEmpty(strSubstring)) {
                str2 = str2 + File.separator + strSubstring;
            }
            str = str.substring(iLastIndexOf + 1);
        }
        int[] iArrA = a(str);
        if (iArrA == null) {
            return null;
        }
        return a(str2 + a(iArrA[0], iArrA[1], iArrA[2]), iArrA[0], iArrA[1]);
    }

    @Override // com.tencent.mapsdk.core.utils.cache.DiskCache.a
    public final boolean a(File file) {
        return ks.b(new File(this.f32576b));
    }

    private static int[] a(String str) {
        String[] strArrSplit = str.split("-");
        if (strArrSplit.length < 3) {
            return null;
        }
        int[] iArr = new int[3];
        for (int i16 = 0; i16 < 3; i16++) {
            try {
                iArr[i16] = Integer.parseInt(strArrSplit[i16]);
            } catch (NumberFormatException e16) {
                LogUtil.b(Log.getStackTraceString(e16));
                return null;
            }
        }
        return iArr;
    }

    private static boolean a(String str, int i16, int i17, byte[] bArr) throws IOException {
        int length;
        RandomAccessFile randomAccessFile;
        long length2;
        long length3;
        if (bArr == null || (length = bArr.length) <= 0) {
            return false;
        }
        String[] strArr = {str + ".idx", str + ".dat"};
        File file = new File(strArr[1]);
        if (!file.exists() && !ks.a(file)) {
            return false;
        }
        RandomAccessFile randomAccessFile2 = null;
        try {
            randomAccessFile = new RandomAccessFile(file, "rws");
        } catch (Exception unused) {
            randomAccessFile = null;
        }
        if (randomAccessFile == null) {
            return false;
        }
        byte[] bArrA = a(length);
        a(bArrA);
        try {
            try {
                length2 = randomAccessFile.length();
                try {
                    randomAccessFile.seek(length2);
                    randomAccessFile.write(bArrA);
                    randomAccessFile.write(bArr);
                } catch (Exception unused2) {
                }
            } finally {
                kt.a(randomAccessFile);
            }
        } catch (Exception unused3) {
            length2 = 0;
        }
        kt.a(randomAccessFile);
        File file2 = new File(strArr[0]);
        if (!file2.exists() && !ks.a(file2)) {
            return false;
        }
        try {
            randomAccessFile2 = new RandomAccessFile(file2, "rws");
        } catch (Exception unused4) {
        }
        if (randomAccessFile == null) {
            return false;
        }
        try {
            length3 = randomAccessFile.length();
        } catch (Exception unused5) {
            length3 = 0;
        }
        if (length3 == 0) {
            byte[] bArr2 = new byte[65536];
            Arrays.fill(bArr2, (byte) -1);
            try {
                randomAccessFile.write(bArr2);
            } catch (Exception unused6) {
            }
        }
        long jA = a(i16, i17);
        if (jA < 0) {
            return false;
        }
        try {
            randomAccessFile.seek(jA * 4);
        } catch (Exception unused7) {
        }
        byte[] bArrA2 = a((int) length2);
        a(bArrA2);
        try {
            randomAccessFile.write(bArrA2);
        } catch (Exception unused8) {
        } catch (Throwable th6) {
            throw th6;
        }
        return true;
    }

    private static byte[] a(String str, int i16, int i17) throws Throwable {
        RandomAccessFile randomAccessFile;
        RandomAccessFile randomAccessFile2;
        String[] strArr = {str + ".idx", str + ".dat"};
        File file = new File(strArr[0]);
        RandomAccessFile randomAccessFile3 = null;
        if (file.exists() && file.length() != 0) {
            long jA = a(i16, i17);
            if (jA < 0) {
                return null;
            }
            byte[] bArr = new byte[4];
            try {
                randomAccessFile = new RandomAccessFile(file, "r");
            } catch (Exception unused) {
                randomAccessFile = null;
            } catch (Throwable th6) {
                th = th6;
            }
            try {
                randomAccessFile.seek(jA * 4);
                randomAccessFile.read(bArr, 0, 4);
                kt.a(randomAccessFile);
                a(bArr);
                int iB = b(bArr);
                if (iB < 0) {
                    return null;
                }
                File file2 = new File(strArr[1]);
                if (!file2.exists()) {
                    return null;
                }
                try {
                    randomAccessFile2 = new RandomAccessFile(file2, "r");
                } catch (Exception unused2) {
                    randomAccessFile2 = null;
                }
                try {
                    randomAccessFile2.seek(iB);
                    randomAccessFile2.read(bArr, 0, 4);
                    a(bArr);
                    int iB2 = b(bArr);
                    if (iB2 <= 0) {
                        return null;
                    }
                    try {
                        byte[] bArr2 = new byte[iB2];
                        randomAccessFile2.read(bArr2, 0, iB2);
                        return bArr2;
                    } catch (Throwable th7) {
                        try {
                            LogUtil.c("\u8bfb\u53d6\u74e6\u7247\u7f13\u5b58\u7684\u5927\u5c0f\u5f02\u5e38", th7);
                            return null;
                        } finally {
                            kt.a(randomAccessFile2);
                        }
                    }
                } catch (Exception unused3) {
                    return null;
                }
            } catch (Exception unused4) {
                kt.a(randomAccessFile);
                return null;
            } catch (Throwable th8) {
                th = th8;
                randomAccessFile3 = randomAccessFile;
                kt.a(randomAccessFile3);
                throw th;
            }
        }
        return null;
    }

    private static String a(int i16, int i17, int i18) {
        StringBuilder sb6 = new StringBuilder();
        int i19 = i16 / 128;
        int i26 = i17 / 128;
        sb6.append(File.separatorChar);
        sb6.append("glGrid");
        sb6.append(File.separatorChar);
        sb6.append(i18);
        sb6.append(File.separatorChar);
        sb6.append(i19 / 10);
        sb6.append(File.separatorChar);
        sb6.append(i26 / 10);
        sb6.append(File.separatorChar);
        sb6.append(i18);
        sb6.append("_");
        sb6.append(i19);
        sb6.append("_");
        sb6.append(i26);
        return sb6.toString();
    }

    private static void a(byte[] bArr) {
        if (bArr == null || bArr.length != 4) {
            return;
        }
        byte b16 = bArr[0];
        bArr[0] = bArr[3];
        bArr[3] = b16;
        byte b17 = bArr[1];
        bArr[1] = bArr[2];
        bArr[2] = b17;
    }

    private static long a(int i16, int i17) {
        return ((i16 % 128) * 128) + (i17 % 128);
    }
}
