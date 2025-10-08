package pd1;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.wxmm.v2encoder;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.util.zip.GZIPInputStream;
import java.util.zip.GZIPOutputStream;

/* loaded from: classes8.dex */
public abstract class b {

    /* renamed from: a, reason: collision with root package name */
    public static final byte[] f326631a = {65, 66, 67, 68, 69, 70, 71, 72, 73, 74, 75, 76, 77, 78, 79, 80, 81, 82, 83, 84, 85, 86, 87, 88, 89, 90, 97, 98, 99, 100, 101, 102, 103, 104, 105, 106, 107, 108, 109, 110, 111, 112, 113, 114, 115, 116, 117, 118, 119, 120, 121, 122, 48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 43, 47};

    /* renamed from: b, reason: collision with root package name */
    public static final byte[] f326632b = {-9, -9, -9, -9, -9, -9, -9, -9, -9, -5, -5, -9, -9, -5, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -5, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, 62, -9, -9, -9, 63, 52, 53, 54, 55, 56, 57, 58, 59, 60, 61, -9, -9, -9, -1, -9, -9, -9, 0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, v2encoder.enumCODEC_vcodec2, 17, 18, 19, 20, 21, 22, 23, 24, 25, -9, -9, -9, -9, -9, -9, 26, 27, 28, 29, 30, 31, 32, 33, 34, 35, 36, 37, 38, 39, 40, 41, 42, 43, 44, 45, 46, 47, 48, 49, 50, 51, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9};

    /* renamed from: c, reason: collision with root package name */
    public static final byte[] f326633c = {65, 66, 67, 68, 69, 70, 71, 72, 73, 74, 75, 76, 77, 78, 79, 80, 81, 82, 83, 84, 85, 86, 87, 88, 89, 90, 97, 98, 99, 100, 101, 102, 103, 104, 105, 106, 107, 108, 109, 110, 111, 112, 113, 114, 115, 116, 117, 118, 119, 120, 121, 122, 48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 45, 95};

    /* renamed from: d, reason: collision with root package name */
    public static final byte[] f326634d = {-9, -9, -9, -9, -9, -9, -9, -9, -9, -5, -5, -9, -9, -5, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -5, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, 62, -9, -9, 52, 53, 54, 55, 56, 57, 58, 59, 60, 61, -9, -9, -9, -1, -9, -9, -9, 0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, v2encoder.enumCODEC_vcodec2, 17, 18, 19, 20, 21, 22, 23, 24, 25, -9, -9, -9, -9, 63, -9, 26, 27, 28, 29, 30, 31, 32, 33, 34, 35, 36, 37, 38, 39, 40, 41, 42, 43, 44, 45, 46, 47, 48, 49, 50, 51, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9};

    /* renamed from: e, reason: collision with root package name */
    public static final byte[] f326635e = {45, 48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 65, 66, 67, 68, 69, 70, 71, 72, 73, 74, 75, 76, 77, 78, 79, 80, 81, 82, 83, 84, 85, 86, 87, 88, 89, 90, 95, 97, 98, 99, 100, 101, 102, 103, 104, 105, 106, 107, 108, 109, 110, 111, 112, 113, 114, 115, 116, 117, 118, 119, 120, 121, 122};

    /* renamed from: f, reason: collision with root package name */
    public static final byte[] f326636f = {-9, -9, -9, -9, -9, -9, -9, -9, -9, -5, -5, -9, -9, -5, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -5, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, 0, -9, -9, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, -9, -9, -9, -1, -9, -9, -9, 11, 12, 13, 14, 15, v2encoder.enumCODEC_vcodec2, 17, 18, 19, 20, 21, 22, 23, 24, 25, 26, 27, 28, 29, 30, 31, 32, 33, 34, 35, 36, -9, -9, -9, -9, 37, -9, 38, 39, 40, 41, 42, 43, 44, 45, 46, 47, 48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 58, 59, 60, 61, 62, 63, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9};

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v13, types: [java.io.ByteArrayInputStream] */
    /* JADX WARN: Type inference failed for: r5v14 */
    /* JADX WARN: Type inference failed for: r5v17 */
    /* JADX WARN: Type inference failed for: r5v18 */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v6 */
    public static byte[] a(String str, int i16) throws Throwable {
        byte[] bytes;
        byte[] bArr;
        ByteArrayOutputStream byteArrayOutputStream;
        ByteArrayOutputStream byteArrayOutputStream2;
        ByteArrayInputStream byteArrayInputStream;
        ByteArrayInputStream byteArrayInputStream2;
        GZIPInputStream gZIPInputStream;
        ByteArrayInputStream byteArrayInputStream3;
        ByteArrayInputStream byteArrayInputStream4;
        if (str == null) {
            m2.j("MicroMsg.AppBrandNetWork.Base64", "Input string was null.", null);
            return new byte[0];
        }
        try {
            bytes = str.getBytes("US-ASCII");
        } catch (UnsupportedEncodingException unused) {
            bytes = str.getBytes();
        }
        int length = bytes.length;
        int i17 = 0 + length;
        if (i17 > bytes.length) {
            m2.j("MicroMsg.AppBrandNetWork.Base64", "Source array with length %d cannot have offset of %d and process %d bytes.", Integer.valueOf(bytes.length), 0, Integer.valueOf(length));
            bArr = new byte[0];
        } else if (length == 0) {
            bArr = new byte[0];
        } else if (length < 4) {
            m2.j("MicroMsg.AppBrandNetWork.Base64", "Base64-encoded string must have at least four characters, but length specified was " + length, null);
            bArr = new byte[0];
        } else {
            byte[] bArrE = e(i16);
            byte[] bArr2 = new byte[(length * 3) / 4];
            byte[] bArr3 = new byte[4];
            int i18 = 0;
            int iB = 0;
            for (int i19 = 0; i19 < i17; i19++) {
                byte b16 = bytes[i19];
                byte b17 = bArrE[b16 & 255];
                if (b17 < -5) {
                    throw new IOException(String.format("Bad Base64 input character decimal %d in array position %d", Integer.valueOf(bytes[i19] & 255), Integer.valueOf(i19)));
                }
                if (b17 >= -1) {
                    int i26 = i18 + 1;
                    bArr3[i18] = b16;
                    if (i26 > 3) {
                        iB += b(bArr3, 0, bArr2, iB, i16);
                        if (bytes[i19] == 61) {
                            break;
                        }
                        i18 = 0;
                    } else {
                        i18 = i26;
                    }
                }
            }
            bArr = new byte[iB];
            System.arraycopy(bArr2, 0, bArr, 0, iB);
        }
        byte[] byteArray = bArr;
        boolean z16 = (i16 & 4) != 0;
        if (byteArray.length >= 4 && !z16) {
            ?? r56 = 65280;
            if (35615 == ((byteArray[0] & 255) | ((byteArray[1] << 8) & 65280))) {
                byte[] bArr4 = new byte[2048];
                try {
                    try {
                        byteArrayOutputStream2 = new ByteArrayOutputStream();
                        try {
                            byteArrayInputStream2 = new ByteArrayInputStream(byteArray);
                        } catch (IOException e16) {
                            e = e16;
                            byteArrayInputStream2 = null;
                            gZIPInputStream = null;
                            byteArrayInputStream4 = byteArrayInputStream2;
                            try {
                                m2.n("MicroMsg.AppBrandNetWork.Base64", e, "", new Object[0]);
                                try {
                                    byteArrayOutputStream2.close();
                                } catch (Exception unused2) {
                                }
                                gZIPInputStream.close();
                                r56 = byteArrayInputStream4;
                                r56.close();
                                return byteArray;
                            } catch (Throwable th6) {
                                th = th6;
                                byteArrayOutputStream = byteArrayOutputStream2;
                                byteArrayInputStream3 = byteArrayInputStream4;
                                try {
                                    byteArrayOutputStream.close();
                                } catch (Exception unused3) {
                                }
                                try {
                                    gZIPInputStream.close();
                                } catch (Exception unused4) {
                                }
                                try {
                                    byteArrayInputStream3.close();
                                    throw th;
                                } catch (Exception unused5) {
                                    throw th;
                                }
                            }
                        } catch (Throwable th7) {
                            th = th7;
                            byteArrayOutputStream = byteArrayOutputStream2;
                            byteArrayInputStream = null;
                            gZIPInputStream = null;
                            byteArrayInputStream3 = byteArrayInputStream;
                            byteArrayOutputStream.close();
                            gZIPInputStream.close();
                            byteArrayInputStream3.close();
                            throw th;
                        }
                    } catch (IOException e17) {
                        e = e17;
                        byteArrayOutputStream2 = null;
                    } catch (Throwable th8) {
                        th = th8;
                        byteArrayOutputStream = null;
                    }
                    try {
                        GZIPInputStream gZIPInputStream2 = new GZIPInputStream(byteArrayInputStream2);
                        while (true) {
                            try {
                                int i27 = gZIPInputStream2.read(bArr4);
                                if (i27 < 0) {
                                    break;
                                }
                                byteArrayOutputStream2.write(bArr4, 0, i27);
                            } catch (IOException e18) {
                                e = e18;
                                gZIPInputStream = gZIPInputStream2;
                                byteArrayInputStream4 = byteArrayInputStream2;
                                m2.n("MicroMsg.AppBrandNetWork.Base64", e, "", new Object[0]);
                                byteArrayOutputStream2.close();
                                gZIPInputStream.close();
                                r56 = byteArrayInputStream4;
                                r56.close();
                                return byteArray;
                            } catch (Throwable th9) {
                                th = th9;
                                byteArrayOutputStream = byteArrayOutputStream2;
                                gZIPInputStream = gZIPInputStream2;
                                byteArrayInputStream3 = byteArrayInputStream2;
                                byteArrayOutputStream.close();
                                gZIPInputStream.close();
                                byteArrayInputStream3.close();
                                throw th;
                            }
                        }
                        byteArray = byteArrayOutputStream2.toByteArray();
                        try {
                            byteArrayOutputStream2.close();
                        } catch (Exception unused6) {
                        }
                        gZIPInputStream2.close();
                        r56 = byteArrayInputStream2;
                    } catch (IOException e19) {
                        e = e19;
                        gZIPInputStream = null;
                        byteArrayInputStream4 = byteArrayInputStream2;
                        m2.n("MicroMsg.AppBrandNetWork.Base64", e, "", new Object[0]);
                        byteArrayOutputStream2.close();
                        gZIPInputStream.close();
                        r56 = byteArrayInputStream4;
                        r56.close();
                        return byteArray;
                    } catch (Throwable th10) {
                        th = th10;
                        byteArrayOutputStream = byteArrayOutputStream2;
                        byteArrayInputStream = byteArrayInputStream2;
                        gZIPInputStream = null;
                        byteArrayInputStream3 = byteArrayInputStream;
                        byteArrayOutputStream.close();
                        gZIPInputStream.close();
                        byteArrayInputStream3.close();
                        throw th;
                    }
                } catch (Exception unused7) {
                }
                try {
                    r56.close();
                } catch (Exception unused8) {
                }
            }
        }
        return byteArray;
    }

    public static int b(byte[] bArr, int i16, byte[] bArr2, int i17, int i18) {
        int i19;
        int i26;
        if (bArr == null) {
            m2.j("MicroMsg.AppBrandNetWork.Base64", "Source array was null.", null);
            return 0;
        }
        if (bArr2 == null) {
            m2.j("MicroMsg.AppBrandNetWork.Base64", "Destination array was null.", null);
            return 0;
        }
        if (i16 < 0 || (i19 = i16 + 3) >= bArr.length) {
            m2.j("MicroMsg.AppBrandNetWork.Base64", "srcOffset < 0 || srcOffset + 3 >= source.length", null);
            return 0;
        }
        if (i17 < 0 || (i26 = i17 + 2) >= bArr2.length) {
            m2.j("MicroMsg.AppBrandNetWork.Base64", "Destination array with length cannot have offset of and still store three bytes.", null);
            return 0;
        }
        byte[] bArrE = e(i18);
        byte b16 = bArr[i16 + 2];
        if (b16 == 61) {
            bArr2[i17] = (byte) ((((bArrE[bArr[i16 + 1]] & 255) << 12) | ((bArrE[bArr[i16]] & 255) << 18)) >>> 16);
            return 1;
        }
        byte b17 = bArr[i19];
        if (b17 == 61) {
            int i27 = ((bArrE[bArr[i16 + 1]] & 255) << 12) | ((bArrE[bArr[i16]] & 255) << 18) | ((bArrE[b16] & 255) << 6);
            bArr2[i17] = (byte) (i27 >>> 16);
            bArr2[i17 + 1] = (byte) (i27 >>> 8);
            return 2;
        }
        int i28 = ((bArrE[bArr[i16 + 1]] & 255) << 12) | ((bArrE[bArr[i16]] & 255) << 18) | ((bArrE[b16] & 255) << 6) | (bArrE[b17] & 255);
        bArr2[i17] = (byte) (i28 >> 16);
        bArr2[i17 + 1] = (byte) (i28 >> 8);
        bArr2[i26] = (byte) i28;
        return 3;
    }

    public static byte[] c(byte[] bArr, int i16, int i17, byte[] bArr2, int i18, int i19) {
        byte[] bArr3 = (i19 & 16) == 16 ? f326633c : (i19 & 32) == 32 ? f326635e : f326631a;
        int i26 = (i17 > 1 ? (bArr[i16 + 1] << 24) >>> 16 : 0) | (i17 > 0 ? (bArr[i16] << 24) >>> 8 : 0) | (i17 > 2 ? (bArr[i16 + 2] << 24) >>> 24 : 0);
        if (i17 == 1) {
            bArr2[i18] = bArr3[i26 >>> 18];
            bArr2[i18 + 1] = bArr3[(i26 >>> 12) & 63];
            bArr2[i18 + 2] = 61;
            bArr2[i18 + 3] = 61;
            return bArr2;
        }
        if (i17 == 2) {
            bArr2[i18] = bArr3[i26 >>> 18];
            bArr2[i18 + 1] = bArr3[(i26 >>> 12) & 63];
            bArr2[i18 + 2] = bArr3[(i26 >>> 6) & 63];
            bArr2[i18 + 3] = 61;
            return bArr2;
        }
        if (i17 != 3) {
            return bArr2;
        }
        bArr2[i18] = bArr3[i26 >>> 18];
        bArr2[i18 + 1] = bArr3[(i26 >>> 12) & 63];
        bArr2[i18 + 2] = bArr3[(i26 >>> 6) & 63];
        bArr2[i18 + 3] = bArr3[i26 & 63];
        return bArr2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v4, types: [java.io.ByteArrayOutputStream] */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r1v7 */
    /* JADX WARN: Type inference failed for: r1v8, types: [java.io.ByteArrayOutputStream, java.io.OutputStream] */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* JADX WARN: Type inference failed for: r4v7 */
    /* JADX WARN: Type inference failed for: r4v8 */
    /* JADX WARN: Type inference failed for: r4v9, types: [java.io.OutputStream, java.util.zip.GZIPOutputStream] */
    public static String d(byte[] bArr, int i16, int i17, int i18) throws Throwable {
        ?? byteArrayOutputStream;
        a aVar;
        a aVar2;
        ?? gZIPOutputStream;
        Object obj;
        byte[] byteArray;
        a aVar3 = null;
        if (bArr == null) {
            m2.j("MicroMsg.AppBrandNetWork.Base64", "Cannot serialize a null array.", null);
            byteArray = new byte[0];
        } else if (i16 < 0) {
            m2.j("MicroMsg.AppBrandNetWork.Base64", "Cannot have negative offset: " + i16, null);
            byteArray = new byte[0];
        } else if (i17 < 0) {
            m2.j("MicroMsg.AppBrandNetWork.Base64", "Cannot have length offset: " + i17, null);
            byteArray = new byte[0];
        } else if (i16 + i17 > bArr.length) {
            m2.j("MicroMsg.AppBrandNetWork.Base64", "off + len > source.length  ", null);
            byteArray = new byte[0];
        } else if ((i18 & 2) != 0) {
            try {
                byteArrayOutputStream = new ByteArrayOutputStream();
                try {
                    aVar = new a(byteArrayOutputStream, i18 | 1);
                } catch (IOException e16) {
                    e = e16;
                    obj = null;
                } catch (Throwable th6) {
                    th = th6;
                    aVar = null;
                }
            } catch (IOException e17) {
                e = e17;
                aVar2 = null;
                gZIPOutputStream = 0;
            } catch (Throwable th7) {
                th = th7;
                byteArrayOutputStream = 0;
                aVar = null;
            }
            try {
                gZIPOutputStream = new GZIPOutputStream(aVar);
                try {
                    gZIPOutputStream.write(bArr, i16, i17);
                    gZIPOutputStream.close();
                    try {
                        gZIPOutputStream.close();
                    } catch (Exception unused) {
                    }
                    try {
                        aVar.close();
                    } catch (Exception unused2) {
                    }
                    try {
                        byteArrayOutputStream.close();
                    } catch (Exception unused3) {
                    }
                    byteArray = byteArrayOutputStream.toByteArray();
                } catch (IOException e18) {
                    e = e18;
                    aVar3 = aVar;
                    obj = gZIPOutputStream;
                    a aVar4 = aVar3;
                    aVar3 = byteArrayOutputStream;
                    aVar2 = aVar4;
                    gZIPOutputStream = obj;
                    try {
                        throw e;
                    } catch (Throwable th8) {
                        th = th8;
                        aVar = aVar2;
                        byteArrayOutputStream = aVar3;
                        aVar3 = gZIPOutputStream;
                        try {
                            aVar3.close();
                        } catch (Exception unused4) {
                        }
                        try {
                            aVar.close();
                        } catch (Exception unused5) {
                        }
                        try {
                            byteArrayOutputStream.close();
                            throw th;
                        } catch (Exception unused6) {
                            throw th;
                        }
                    }
                } catch (Throwable th9) {
                    th = th9;
                    aVar3 = gZIPOutputStream;
                    aVar3.close();
                    aVar.close();
                    byteArrayOutputStream.close();
                    throw th;
                }
            } catch (IOException e19) {
                e = e19;
                gZIPOutputStream = 0;
            } catch (Throwable th10) {
                th = th10;
                aVar3.close();
                aVar.close();
                byteArrayOutputStream.close();
                throw th;
            }
        } else {
            boolean z16 = (i18 & 8) != 0;
            int i19 = ((i17 / 3) * 4) + (i17 % 3 > 0 ? 4 : 0);
            if (z16) {
                i19 += i19 / 76;
            }
            int i26 = i19;
            byte[] bArr2 = new byte[i26];
            int i27 = i17 - 2;
            int i28 = 0;
            int i29 = 0;
            int i36 = 0;
            while (i28 < i27) {
                int i37 = i28;
                c(bArr, i28 + i16, 3, bArr2, i29, i18);
                int i38 = i36 + 4;
                if (!z16 || i38 < 76) {
                    i36 = i38;
                } else {
                    bArr2[i29 + 4] = 10;
                    i29++;
                    i36 = 0;
                }
                i28 = i37 + 3;
                i29 += 4;
            }
            int i39 = i28;
            if (i39 < i17) {
                c(bArr, i39 + i16, i17 - i39, bArr2, i29, i18);
                i29 += 4;
            }
            int i46 = i29;
            if (i46 <= i26 - 1) {
                byte[] bArr3 = new byte[i46];
                System.arraycopy(bArr2, 0, bArr3, 0, i46);
                byteArray = bArr3;
            } else {
                byteArray = bArr2;
            }
        }
        try {
            return new String(byteArray, "US-ASCII");
        } catch (UnsupportedEncodingException unused7) {
            return new String(byteArray);
        }
    }

    public static final byte[] e(int i16) {
        return (i16 & 16) == 16 ? f326634d : (i16 & 32) == 32 ? f326636f : f326632b;
    }
}
