package hr4;

import android.app.ActivityManager;
import android.content.Context;
import android.os.Process;
import android.text.TextUtils;
import com.tencent.tinker.loader.hotplug.EnvConsts;
import java.io.FileInputStream;
import java.util.List;

/* loaded from: classes11.dex */
public abstract class n0 {
    public static String a(Context context) throws Throwable {
        int iMyPid = Process.myPid();
        try {
            List<ActivityManager.RunningAppProcessInfo> runningAppProcesses = ((ActivityManager) context.getSystemService(EnvConsts.ACTIVITY_MANAGER_SRVNAME)).getRunningAppProcesses();
            String packageName = context.getPackageName();
            for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : runningAppProcesses) {
                if (runningAppProcessInfo.pid == iMyPid && packageName.equals(runningAppProcessInfo.processName)) {
                    return runningAppProcessInfo.processName;
                }
            }
        } catch (Exception unused) {
            o0.a(5, "MicroMsg.recovery.utils", "get proc name by am fail, try pid cmdline");
        }
        byte[] bArr = new byte[128];
        FileInputStream fileInputStream = null;
        try {
            try {
                FileInputStream fileInputStream2 = new FileInputStream("/proc/" + iMyPid + "/cmdline");
                try {
                    int i16 = fileInputStream2.read(bArr);
                    if (i16 <= 0) {
                        m0.c(fileInputStream2);
                        return "";
                    }
                    int i17 = 0;
                    while (true) {
                        if (i17 >= i16) {
                            break;
                        }
                        if (bArr[i17] <= 0) {
                            i16 = i17;
                            break;
                        }
                        i17++;
                    }
                    String str = new String(bArr, 0, i16);
                    m0.c(fileInputStream2);
                    return str;
                } catch (Exception unused2) {
                    fileInputStream = fileInputStream2;
                    o0.a(5, "MicroMsg.recovery.utils", "get proc name by pid cmdline fail");
                    m0.c(fileInputStream);
                    return "";
                } catch (Throwable th6) {
                    th = th6;
                    fileInputStream = fileInputStream2;
                    m0.c(fileInputStream);
                    throw th;
                }
            } catch (Exception unused3) {
            }
        } catch (Throwable th7) {
            th = th7;
        }
    }

    public static boolean b(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return str.startsWith("-") ? TextUtils.isDigitsOnly(str.substring(1)) : TextUtils.isDigitsOnly(str);
    }

    public static boolean c(Context context, String str) throws Throwable {
        if (a(context) != null) {
            if (a(context).equals(context.getPackageName() + str)) {
                return true;
            }
        }
        return false;
    }

    public static int d(long j16, int i16) {
        if (j16 >= -2147483648L && j16 <= 2147483647L) {
            return (int) j16;
        }
        o0.a(5, "MicroMsg.recovery.utils", j16 + " cannot be cast to int without changing its value.");
        return i16;
    }
}
