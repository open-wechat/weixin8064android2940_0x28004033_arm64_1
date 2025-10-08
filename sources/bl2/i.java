package bl2;

import android.app.Activity;
import android.app.ActivityManager;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import bv4.n0;
import com.tencent.mm.plugin.finder.service.l3;
import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.plugin.finder.ui.FinderHomeAffinityUI;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.tinker.loader.hotplug.EnvConsts;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Result;
import kotlin.ResultKt;
import lq1.v;
import oh5.f0;
import pp2.b8;

/* loaded from: classes8.dex */
public final class i extends mq3.a implements mq3.g {
    public static void n(i iVar, Context context, String str, int i16, Object obj) {
        if ((i16 & 2) != 0) {
            str = null;
        }
        iVar.getClass();
        Intent intent = new Intent();
        intent.putExtra("key_enter_from_desktop_shortcuts", true);
        intent.setPackage(context.getPackageName());
        if (str == null) {
            intent.setClassName(context.getPackageName(), FinderHomeAffinityUI.class.getName());
        } else {
            intent.setClassName(context.getPackageName(), str);
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.d(context, arrayList.toArray(), "com/tencent/mm/plugin/finder/shortcuts/FinderShortcutEntry", "startIntent", "(Landroid/content/Context;Ljava/lang/String;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        context.startActivity((Intent) arrayList.get(0));
        ie0.a.f(context, "com/tencent/mm/plugin/finder/shortcuts/FinderShortcutEntry", "startIntent", "(Landroid/content/Context;Ljava/lang/String;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
    }

    @Override // mq3.a, mq3.f
    public void b(Context context, Intent intent) {
    }

    @Override // mq3.f
    public void f(Context context, Intent intent) {
        Object objM311constructorimpl;
        boolean z16;
        Object objM311constructorimpl2;
        f0 f0Var;
        Intent intent2;
        if (context == null) {
            return;
        }
        bv4.m mVarC = n0.c(ap.i.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        a20 a20Var = a20.f118939a;
        if (((Boolean) ((o32.g) ((oh5.n) a20.f119282wd).getValue()).p()).booleanValue()) {
            n(this, context, null, 2, null);
            return;
        }
        Object systemService = context.getSystemService(EnvConsts.ACTIVITY_MANAGER_SRVNAME);
        ActivityManager activityManager = systemService instanceof ActivityManager ? (ActivityManager) systemService : null;
        try {
            Result.Companion companion = Result.INSTANCE;
            objM311constructorimpl = Result.m311constructorimpl(activityManager != null ? activityManager.getRunningTasks(10) : null);
        } catch (Throwable th6) {
            Result.Companion companion2 = Result.INSTANCE;
            objM311constructorimpl = Result.m311constructorimpl(ResultKt.createFailure(th6));
        }
        if (Result.m317isFailureimpl(objM311constructorimpl)) {
            objM311constructorimpl = null;
        }
        List list = (List) objM311constructorimpl;
        if (list == null) {
            n(this, context, null, 2, null);
            return;
        }
        Iterator it = list.iterator();
        while (true) {
            z16 = false;
            if (!it.hasNext()) {
                break;
            }
            ActivityManager.RunningTaskInfo runningTaskInfo = (ActivityManager.RunningTaskInfo) it.next();
            bv4.m mVarC2 = n0.c(b8.class);
            kotlin.jvm.internal.o.f(mVarC2, "getService(...)");
            kotlin.jvm.internal.o.d(runningTaskInfo);
            l3 l3Var = (l3) ((b8) mVarC2);
            int i16 = Build.VERSION.SDK_INT;
            if (l3Var.aa(i16 >= 29 ? runningTaskInfo.taskId : runningTaskInfo.id)) {
                int i17 = i16 >= 29 ? runningTaskInfo.taskId : runningTaskInfo.id;
                try {
                    Result.Companion companion3 = Result.INSTANCE;
                    bv4.m mVarC3 = n0.c(b8.class);
                    kotlin.jvm.internal.o.f(mVarC3, "getService(...)");
                    Set activitiesInFinderTask = ((l3) ((b8) mVarC3)).f118687t;
                    kotlin.jvm.internal.o.f(activitiesInFinderTask, "activitiesInFinderTask");
                    Activity activity = (Activity) ph5.n0.h0(activitiesInFinderTask);
                    if (activity != null) {
                        ComponentName componentName = activity.getComponentName();
                        if (!(componentName != null && componentName.equals(runningTaskInfo.topActivity))) {
                            activity = null;
                        }
                        if (activity != null && (intent2 = activity.getIntent()) != null) {
                            intent2.putExtra("key_enter_from_desktop_shortcuts", true);
                        }
                    }
                    if (activityManager != null) {
                        activityManager.moveTaskToFront(i17, 1);
                        f0Var = f0.f319900a;
                    } else {
                        f0Var = null;
                    }
                    objM311constructorimpl2 = Result.m311constructorimpl(f0Var);
                } catch (Throwable th7) {
                    Result.Companion companion4 = Result.INSTANCE;
                    objM311constructorimpl2 = Result.m311constructorimpl(ResultKt.createFailure(th7));
                }
                if (Result.m318isSuccessimpl(objM311constructorimpl2)) {
                    z16 = true;
                }
                Throwable thM314exceptionOrNullimpl = Result.m314exceptionOrNullimpl(objM311constructorimpl2);
                if (thM314exceptionOrNullimpl != null) {
                    m2.e("FinderShortcutEntry", thM314exceptionOrNullimpl.toString(), null);
                }
            }
        }
        if (z16) {
            return;
        }
        n(this, context, null, 2, null);
    }

    @Override // mq3.a, mq3.f
    public void l(Context context, Intent intent) {
        ((kq1.a) ((v) n0.c(v.class))).ma(3);
    }
}
