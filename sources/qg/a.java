package qg;

import android.app.ActivityManager;
import android.content.Context;
import com.tencent.tinker.loader.hotplug.EnvConsts;
import java.io.BufferedInputStream;
import java.io.FileInputStream;
import java.util.List;

/* loaded from: classes6.dex */
public abstract class a {

    /* renamed from: a, reason: collision with root package name */
    public static String f336597a;

    public static String a(Context context, int i16) throws Throwable {
        BufferedInputStream bufferedInputStream;
        int i17;
        String str;
        if (context != null && i16 > 0) {
            try {
                List<ActivityManager.RunningAppProcessInfo> runningAppProcesses = ((ActivityManager) context.getSystemService(EnvConsts.ACTIVITY_MANAGER_SRVNAME)).getRunningAppProcesses();
                if (runningAppProcesses != null) {
                    for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : runningAppProcesses) {
                        if (runningAppProcessInfo.pid == i16 && (str = runningAppProcessInfo.processName) != null && !str.equals("")) {
                            return runningAppProcessInfo.processName;
                        }
                    }
                }
            } catch (Exception unused) {
            }
            byte[] bArr = new byte[128];
            BufferedInputStream bufferedInputStream2 = null;
            try {
                try {
                    bufferedInputStream = new BufferedInputStream(new FileInputStream("/proc/" + i16 + "/cmdline"));
                    try {
                        i17 = bufferedInputStream.read(bArr);
                    } catch (Exception unused2) {
                        bufferedInputStream2 = bufferedInputStream;
                        if (bufferedInputStream2 != null) {
                            bufferedInputStream2.close();
                        }
                        return "";
                    } catch (Throwable th6) {
                        th = th6;
                        bufferedInputStream2 = bufferedInputStream;
                        if (bufferedInputStream2 != null) {
                            try {
                                bufferedInputStream2.close();
                            } catch (Exception unused3) {
                            }
                        }
                        throw th;
                    }
                } catch (Exception unused4) {
                } catch (Throwable th7) {
                    th = th7;
                }
                if (i17 > 0) {
                    for (int i18 = 0; i18 < i17; i18++) {
                        byte b16 = bArr[i18];
                        if (b16 <= 128 && b16 > 0) {
                        }
                        i17 = i18;
                        break;
                    }
                    String str2 = new String(bArr, 0, i17);
                    try {
                        bufferedInputStream.close();
                    } catch (Exception unused5) {
                    }
                    return str2;
                }
                bufferedInputStream.close();
            } catch (Exception unused6) {
            }
        }
        return "";
    }
}
