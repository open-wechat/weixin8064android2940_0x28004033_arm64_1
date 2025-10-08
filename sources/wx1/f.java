package wx1;

import android.app.ActivityManager;
import android.content.ComponentName;
import android.content.Context;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.tinker.loader.hotplug.EnvConsts;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.o;

/* loaded from: classes14.dex */
public final class f {
    public f(kotlin.jvm.internal.i iVar) {
    }

    public final boolean a(String str, String str2) {
        if (com.tencent.mm.plugin.expt.hellhound.ext.session.config.c.f94238a.j()) {
            if (e.b(str2)) {
                if ((o.b("ChattingUI", str) || o.b("ChattingUIFragment", str)) || d(str) || o.b("ConvBoxServiceConversationUI", str)) {
                    return true;
                }
            }
            return false;
        }
        if (b(str2)) {
            if ((o.b("ChattingUI", str) || o.b("ChattingUIFragment", str)) || d(str) || o.b("ConvBoxServiceConversationUI", str)) {
                return true;
            }
        }
        return false;
    }

    public final boolean b(String str) {
        return o.b("com.tencent.mm.plugin.finder.ui.FinderShareFeedAffinityUI", str) || o.b("FinderShareFeedAffinityUI", str);
    }

    public final boolean c(String str) {
        List<ActivityManager.AppTask> appTasks;
        String className;
        String className2;
        Context applicationContext;
        try {
            Context context = a3.f181960a;
            Object systemService = (context == null || (applicationContext = context.getApplicationContext()) == null) ? null : applicationContext.getSystemService(EnvConsts.ACTIVITY_MANAGER_SRVNAME);
            ActivityManager activityManager = systemService instanceof ActivityManager ? (ActivityManager) systemService : null;
            if (activityManager == null || (appTasks = activityManager.getAppTasks()) == null) {
                return false;
            }
            Iterator<T> it = appTasks.iterator();
            while (it.hasNext()) {
                ActivityManager.RecentTaskInfo taskInfo = ((ActivityManager.AppTask) it.next()).getTaskInfo();
                if (taskInfo != null) {
                    ComponentName componentName = taskInfo.topActivity;
                    String str2 = "";
                    if (componentName == null || (className = componentName.getClassName()) == null) {
                        className = "";
                    }
                    ComponentName componentName2 = taskInfo.baseActivity;
                    if (componentName2 != null && (className2 = componentName2.getClassName()) != null) {
                        str2 = className2;
                    }
                    if (o.b(className, str) || o.b(fx1.b.h(className), str)) {
                        m2.j("HABBYGE-MALI.FinderShareStatistics", "baseActivity = " + str2 + ", topActivity = " + className + ", activityName = " + str, null);
                        if (!o.b("com.tencent.mm.plugin.finder.ui.FinderShareFeedAffinityUI", str2)) {
                            if (!o.b("FinderShareFeedAffinityUI", str2)) {
                                return false;
                            }
                        }
                        return true;
                    }
                }
            }
            return false;
        } catch (Throwable unused) {
            return false;
        }
    }

    public final boolean d(String str) {
        return o.b("SnsTimeLineUI", str) || o.b("ImproveSnsTimelineUI", str);
    }
}
