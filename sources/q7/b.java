package q7;

import android.app.ActivityManager;
import android.content.Context;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.w6;
import com.tencent.tinker.loader.hotplug.EnvConsts;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileFilter;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;

/* loaded from: classes8.dex */
public abstract class b {

    /* renamed from: a, reason: collision with root package name */
    public static final FileFilter f333527a = new a();

    public static int a(byte[] bArr, int i16) {
        byte b16;
        while (i16 < bArr.length && (b16 = bArr[i16]) != 10) {
            if (Character.isDigit(b16)) {
                int i17 = i16 + 1;
                while (i17 < bArr.length && Character.isDigit(bArr[i17])) {
                    i17++;
                }
                return x8.D1(new String(bArr, 0, i16, i17 - i16), 0);
            }
            i16++;
        }
        return -1;
    }

    public static int b() throws IOException {
        int iA;
        int i16 = 0;
        int iIntValue = -1;
        for (int i17 = 0; i17 < d(); i17++) {
            try {
                File file = new File("/sys/devices/system/cpu/cpu" + i17 + "/cpufreq/cpuinfo_max_freq");
                if (file.exists() && file.canRead()) {
                    byte[] bArr = new byte[128];
                    try {
                        w6.F(file.getPath()).read(bArr);
                        int i18 = 0;
                        while (Character.isDigit(bArr[i18]) && i18 < 128) {
                            i18++;
                        }
                        Integer numValueOf = Integer.valueOf(x8.D1(new String(bArr, 0, i18), 0));
                        if (numValueOf.intValue() > iIntValue) {
                            iIntValue = numValueOf.intValue();
                        }
                    } catch (NumberFormatException unused) {
                    } catch (Throwable th6) {
                        throw th6;
                    }
                }
            } catch (IOException unused2) {
                return -1;
            }
        }
        if (iIntValue == -1) {
            InputStream inputStreamF = w6.F("/proc/cpuinfo");
            try {
                byte[] bArr2 = new byte[1024];
                try {
                    int i19 = inputStreamF.read(bArr2);
                    loop2: while (i16 < i19) {
                        byte b16 = bArr2[i16];
                        if (b16 == 10 || i16 == 0) {
                            if (b16 == 10) {
                                i16++;
                            }
                            for (int i26 = i16; i26 < i19; i26++) {
                                int i27 = i26 - i16;
                                if (bArr2[i26] != "cpu MHz".charAt(i27)) {
                                    break;
                                }
                                if (i27 == 6) {
                                    iA = a(bArr2, i26);
                                    break loop2;
                                }
                            }
                        }
                        i16++;
                    }
                } catch (IOException | NumberFormatException unused3) {
                }
                iA = -1;
                int i28 = iA * 1000;
                if (i28 > iIntValue) {
                    iIntValue = i28;
                }
                inputStreamF.close();
            } finally {
                inputStreamF.close();
            }
        }
        return iIntValue;
    }

    public static int c(String str) throws IOException {
        int iO = -1;
        InputStream inputStreamF = null;
        try {
            inputStreamF = w6.F(str);
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStreamF));
            String line = bufferedReader.readLine();
            bufferedReader.close();
            if (line != null && line.matches("0-[\\d]+$")) {
                iO = x8.O(line.substring(2), 0) + 1;
            }
            if (inputStreamF != null) {
                try {
                    inputStreamF.close();
                } catch (IOException unused) {
                }
            }
            return iO;
        } catch (IOException unused2) {
            if (inputStreamF != null) {
                try {
                    inputStreamF.close();
                } catch (IOException unused3) {
                }
            }
            return -1;
        } catch (Throwable th6) {
            if (inputStreamF != null) {
                try {
                    inputStreamF.close();
                } catch (IOException unused4) {
                }
            }
            throw th6;
        }
    }

    public static int d() {
        try {
            int iC = c("/sys/devices/system/cpu/possible");
            if (iC == -1) {
                iC = c("/sys/devices/system/cpu/present");
            }
            return iC == -1 ? new File("/sys/devices/system/cpu/").listFiles(f333527a).length : iC;
        } catch (NullPointerException | SecurityException unused) {
            return -1;
        }
    }

    public static long e(Context context) {
        ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
        ((ActivityManager) context.getSystemService(EnvConsts.ACTIVITY_MANAGER_SRVNAME)).getMemoryInfo(memoryInfo);
        return memoryInfo.totalMem;
    }
}
