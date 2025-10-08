package cy4;

import android.app.ActivityManager;
import android.content.ComponentName;
import android.os.Build;
import android.view.MenuItem;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.ui.chatting.half.NotificationHalfScreenChattingUIC;
import com.tencent.mm.ui.ub;
import java.util.Iterator;
import java.util.List;
import wk5.n0;

/* loaded from: classes7.dex */
public final class c0 extends ub {

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ NotificationHalfScreenChattingUIC f206856e;

    public c0(NotificationHalfScreenChattingUIC notificationHalfScreenChattingUIC) {
        this.f206856e = notificationHalfScreenChattingUIC;
    }

    @Override // com.tencent.mm.ui.ub
    public void c(MenuItem menuItem) {
        boolean zIsVisible;
        wy4.m mVar = wy4.m.f418188h;
        NotificationHalfScreenChattingUIC notificationHalfScreenChattingUIC = this.f206856e;
        notificationHalfScreenChattingUIC.o4(mVar);
        Object systemService = a3.f181960a.getSystemService((Class<Object>) ActivityManager.class);
        kotlin.jvm.internal.o.f(systemService, "getSystemService(...)");
        List<ActivityManager.AppTask> appTasks = ((ActivityManager) systemService).getAppTasks();
        kotlin.jvm.internal.o.d(appTasks);
        Iterator<T> it = appTasks.iterator();
        int i16 = 0;
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            int i17 = i16 + 1;
            if (i16 < 0) {
                ph5.c0.p();
                throw null;
            }
            ActivityManager.AppTask appTask = (ActivityManager.AppTask) next;
            ActivityManager.RecentTaskInfo taskInfo = appTask.getTaskInfo();
            ComponentName componentName = taskInfo.baseActivity;
            String className = componentName != null ? componentName.getClassName() : null;
            m2.j("MicroMsg.HalfScreenHelper", "checkMainTaskCondition, taskInfo: " + taskInfo + ",  baseActivity: " + className, null);
            if (className != null && n0.y(className, "com.tencent.mm.ui.LauncherUI", false)) {
                ActivityManager.RecentTaskInfo taskInfo2 = appTask.getTaskInfo();
                if (Build.VERSION.SDK_INT >= 32) {
                    if (taskInfo2 != null) {
                        zIsVisible = taskInfo2.isVisible();
                    }
                } else if (i16 == 0) {
                    zIsVisible = true;
                }
            } else {
                i16 = i17;
            }
        }
        zIsVisible = false;
        if (zIsVisible) {
            notificationHalfScreenChattingUIC.g4();
            return;
        }
        if (notificationHalfScreenChattingUIC.getIntent().hasExtra("Chat_BackBtnStyle")) {
            notificationHalfScreenChattingUIC.getIntent().putExtra("Chat_BackBtnStyle", 0);
        }
        notificationHalfScreenChattingUIC.getIntent().putExtra("KIsEnterFromHalfScreen", true);
        q3 q3Var = new q3();
        b0 b0Var = new b0(notificationHalfScreenChattingUIC);
        int i18 = NotificationHalfScreenChattingUIC.K;
        q3Var.postDelayed(b0Var, 50L);
        notificationHalfScreenChattingUIC.getActivity().finish();
    }
}
