package eg5;

import android.app.ActivityManager;
import android.content.SharedPreferences;
import android.os.Process;
import com.tencent.tinker.loader.hotplug.EnvConsts;
import gg5.w3;
import gg5.x3;
import java.util.Iterator;
import org.xwalk.core.XWalkEnvironment;

/* loaded from: classes6.dex */
public abstract class i0 {

    /* renamed from: a, reason: collision with root package name */
    public static boolean f221254a;

    /* renamed from: b, reason: collision with root package name */
    public static long f221255b;

    public static synchronized void a() {
        if (!f221254a) {
            w3.a("XWebUpdateLocker", "updating progress not started");
            return;
        }
        f221254a = false;
        f221255b = System.currentTimeMillis();
        SharedPreferences.Editor editorEdit = x3.a("XWEB_UPDATING_TAG", false).edit();
        editorEdit.remove("UpdatingProcessId");
        editorEdit.commit();
        w3.a("XWebUpdateLocker", "finish updating progress");
    }

    public static synchronized boolean b() {
        if (f221254a) {
            w3.a("XWebUpdateLocker", "already in updating progress");
            return true;
        }
        SharedPreferences sharedPreferencesA = x3.a("XWEB_UPDATING_TAG", false);
        int i16 = sharedPreferencesA.getInt("UpdatingProcessId", -1);
        if (i16 == Process.myPid()) {
            w3.a("XWebUpdateLocker", "current process(" + i16 + ") is in updating progress");
            return true;
        }
        if (i16 < 0) {
            return false;
        }
        ActivityManager activityManager = (ActivityManager) XWalkEnvironment.f321769c.getSystemService(EnvConsts.ACTIVITY_MANAGER_SRVNAME);
        if (activityManager != null && activityManager.getRunningAppProcesses() != null) {
            int iMyUid = Process.myUid();
            Iterator<ActivityManager.RunningAppProcessInfo> it = activityManager.getRunningAppProcesses().iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                ActivityManager.RunningAppProcessInfo next = it.next();
                if (next.pid == i16) {
                    if (next.uid == iMyUid) {
                        w3.a("XWebUpdateLocker", "other process(" + i16 + ") is in updating progress");
                        return true;
                    }
                }
            }
            SharedPreferences.Editor editorEdit = sharedPreferencesA.edit();
            editorEdit.remove("UpdatingProcessId");
            editorEdit.commit();
            return false;
        }
        return false;
    }

    public static synchronized boolean c() {
        if (b()) {
            w3.a("XWebUpdateLocker", "already in updating progress");
            return false;
        }
        f221254a = true;
        int iMyPid = Process.myPid();
        SharedPreferences.Editor editorEdit = x3.a("XWEB_UPDATING_TAG", false).edit();
        editorEdit.putInt("UpdatingProcessId", iMyPid);
        editorEdit.putLong("Start_Time", System.currentTimeMillis());
        editorEdit.commit();
        w3.a("XWebUpdateLocker", "start updating progress");
        return true;
    }
}
