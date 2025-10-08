package cd3;

import android.app.ActivityManager;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.tinker.loader.hotplug.EnvConsts;
import java.lang.reflect.Field;
import java.util.List;

/* loaded from: classes6.dex */
public abstract class i0 {

    /* renamed from: a, reason: collision with root package name */
    public static final boolean f23079a;

    static {
        long jNanoTime = System.nanoTime();
        try {
            try {
                f23079a = false;
                Field declaredField = ActivityManager.RecentTaskInfo.class.getDeclaredField("instanceId");
                declaredField.setAccessible(true);
                List<ActivityManager.RecentTaskInfo> recentTasks = ((ActivityManager) a3.f181960a.getApplicationContext().getSystemService(EnvConsts.ACTIVITY_MANAGER_SRVNAME)).getRecentTasks(1, 2);
                if (recentTasks == null || recentTasks.size() == 0) {
                    f23079a = false;
                } else if (declaredField.getInt(recentTasks.get(0)) > 0) {
                    f23079a = true;
                }
            } catch (Throwable unused) {
                f23079a = false;
                m2.j("MicroMsg.NormalMsgSource.QSDTH", "QSDT, result: %b, time: %d ns", false, Long.valueOf(System.nanoTime() - jNanoTime));
            }
        } finally {
            m2.j("MicroMsg.NormalMsgSource.QSDTH", "QSDT, result: %b, time: %d ns", Boolean.valueOf(f23079a), Long.valueOf(System.nanoTime() - jNanoTime));
        }
    }
}
