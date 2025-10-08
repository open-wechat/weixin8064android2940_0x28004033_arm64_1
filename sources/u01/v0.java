package u01;

import android.app.ActivityManager;
import android.content.ComponentName;
import com.tencent.mm.plugin.topstory.ui.home.TopStoryHomeAffinityUI;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.tinker.loader.hotplug.EnvConsts;
import dz0.w6;
import java.util.List;
import java.util.concurrent.CopyOnWriteArraySet;
import pp2.f5;
import wq4.rp2;

/* loaded from: classes9.dex */
public abstract class v0 {

    /* renamed from: a, reason: collision with root package name */
    public static final CopyOnWriteArraySet f368756a = new CopyOnWriteArraySet();

    public static final byte[] a(int i16) {
        for (z20.f fVar : f368756a) {
            if (fVar.f(i16)) {
                byte[] bArrC = fVar.c(i16);
                return bArrC == null ? new byte[0] : bArrC;
            }
        }
        return new byte[0];
    }

    public static final byte[] b(int i16) {
        boolean z16;
        ComponentName componentName;
        if (i16 != 4) {
            rp2 rp2Var = new rp2();
            rp2Var.set(10, ((w6) ((f5) bv4.n0.c(f5.class))).ke().r0(i16));
            byte[] byteArray = rp2Var.toByteArray();
            kotlin.jvm.internal.o.d(byteArray);
            return byteArray;
        }
        rp2 rp2Var2 = new rp2();
        rp2Var2.set(10, ((w6) ((f5) bv4.n0.c(f5.class))).ke().r0(i16));
        wa0.f0 f0Var = (wa0.f0) ((h94.z) bv4.n0.c(h94.z.class));
        f0Var.getClass();
        if (o94.u.q()) {
            z16 = false;
            try {
                Object systemService = a3.f181960a.getSystemService(EnvConsts.ACTIVITY_MANAGER_SRVNAME);
                ActivityManager activityManager = systemService instanceof ActivityManager ? (ActivityManager) systemService : null;
                List<ActivityManager.RunningTaskInfo> runningTasks = activityManager != null ? activityManager.getRunningTasks(1) : null;
                if (!(runningTasks == null || runningTasks.isEmpty()) && (componentName = runningTasks.get(0).baseActivity) != null) {
                    if (kotlin.jvm.internal.o.b(TopStoryHomeAffinityUI.class.getName(), componentName.getClassName())) {
                        z16 = true;
                    }
                }
            } catch (Throwable th6) {
                m2.e("MicroMsg.TopStoryMultiTaskService", "isTopStoryForeground: ams is dead", th6);
            }
        } else {
            z16 = f0Var.f390052e;
        }
        rp2Var2.set(11, Boolean.valueOf(z16));
        byte[] byteArray2 = rp2Var2.toByteArray();
        kotlin.jvm.internal.o.d(byteArray2);
        return byteArray2;
    }

    public static final byte[] c(int i16) {
        for (z20.f fVar : f368756a) {
            if (fVar.f(i16)) {
                byte[] bArrE = fVar.e(i16);
                return bArrE == null ? new byte[0] : bArrE;
            }
        }
        return new byte[0];
    }

    public static final byte[] d(int i16) {
        for (z20.f fVar : f368756a) {
            if (fVar.f(i16)) {
                byte[] bArrI = fVar.i(i16);
                return bArrI == null ? new byte[0] : bArrI;
            }
        }
        return new byte[0];
    }
}
