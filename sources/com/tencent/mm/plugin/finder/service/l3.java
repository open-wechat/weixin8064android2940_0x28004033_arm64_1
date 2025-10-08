package com.tencent.mm.plugin.finder.service;

import android.app.Activity;
import android.app.ActivityManager;
import android.app.Application;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.autogen.mmdata.rpt.FinderMultiTaskGuideShowStruct;
import com.tencent.mm.plugin.finder.feed.ui.OccupyFinderUI2;
import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.plugin.finder.ui.FinderHomeAffinityUI;
import com.tencent.mm.plugin.finder.ui.FinderShareFeedAffinityUI;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.ui.MMFragmentActivity;
import com.tencent.mm.ui.nk;
import com.tencent.mm.ui.oj;
import com.tencent.tinker.loader.hotplug.EnvConsts;
import fk2.p5;
import java.lang.ref.WeakReference;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import nt0.kc;
import org.libpag.PAGFile;
import org.libpag.PAGView;
import pp2.b8;

@cv4.b
/* loaded from: classes9.dex */
public final class l3 extends bv4.w implements b8 {

    /* renamed from: d */
    public boolean f118674d;

    /* renamed from: e */
    public boolean f118675e;

    /* renamed from: f */
    public boolean f118676f;

    /* renamed from: g */
    public boolean f118677g;

    /* renamed from: i */
    public boolean f118679i;

    /* renamed from: m */
    public boolean f118680m;

    /* renamed from: n */
    public Boolean f118681n;

    /* renamed from: o */
    public Boolean f118682o;

    /* renamed from: p */
    public long f118683p;

    /* renamed from: u */
    public WeakReference f118688u;

    /* renamed from: x */
    public long f118691x;

    /* renamed from: y */
    public boolean f118692y;

    /* renamed from: h */
    public final oh5.g f118678h = oh5.h.a(k3.f118662d);

    /* renamed from: q */
    public final oh5.g f118684q = oh5.h.a(i3.f118636d);

    /* renamed from: r */
    public final Set f118685r = Collections.synchronizedSet(new LinkedHashSet());

    /* renamed from: s */
    public final Set f118686s = Collections.synchronizedSet(new LinkedHashSet());

    /* renamed from: t */
    public final Set f118687t = Collections.synchronizedSet(new LinkedHashSet());

    /* renamed from: v */
    public final Set f118689v = Collections.synchronizedSet(new LinkedHashSet());

    /* renamed from: w */
    public final Set f118690w = Collections.synchronizedSet(new LinkedHashSet());

    public l3() {
        Context context = com.tencent.mm.sdk.platformtools.a3.f181960a;
        Application application = context instanceof Application ? (Application) context : null;
        if (application != null) {
            application.registerActivityLifecycleCallbacks(new b3(this));
        }
    }

    public final boolean Ba() {
        if (this.f118685r.size() != 0) {
            return false;
        }
        Set enterFinderActivity = this.f118686s;
        if (enterFinderActivity.size() <= 0) {
            return false;
        }
        kotlin.jvm.internal.o.f(enterFinderActivity, "enterFinderActivity");
        Iterator it = enterFinderActivity.iterator();
        while (it.hasNext()) {
            if (kotlin.jvm.internal.o.b(((AppCompatActivity) it.next()).getClass(), FinderHomeAffinityUI.class)) {
                return true;
            }
        }
        return false;
    }

    public boolean Ca(Context context) {
        boolean z16;
        List<ActivityManager.RunningTaskInfo> runningTasks;
        ActivityManager.RunningTaskInfo runningTaskInfo;
        String className;
        ActivityManager.RunningTaskInfo runningTaskInfo2;
        ComponentName componentName;
        String className2;
        String className3;
        kotlin.jvm.internal.o.g(context, "context");
        if (!rg0.j1.a()) {
            com.tencent.mm.sdk.platformtools.m2.e("FinderMultiTaskService", "isFinderTaskForeground: acc not ready", null);
            return false;
        }
        if (this.f118685r.size() == 0) {
            return false;
        }
        Set enterFinderActivity = this.f118686s;
        kotlin.jvm.internal.o.f(enterFinderActivity, "enterFinderActivity");
        boolean z17 = true;
        if (enterFinderActivity.isEmpty()) {
            z16 = true;
        } else {
            Iterator it = enterFinderActivity.iterator();
            while (it.hasNext()) {
                if (kotlin.jvm.internal.o.b(((AppCompatActivity) it.next()).getClass(), FinderHomeAffinityUI.class)) {
                    z16 = false;
                    break;
                }
            }
            z16 = true;
        }
        if (z16) {
            return false;
        }
        try {
            Object systemService = context.getSystemService(EnvConsts.ACTIVITY_MANAGER_SRVNAME);
            ActivityManager activityManager = systemService instanceof ActivityManager ? (ActivityManager) systemService : null;
            if (activityManager == null || (runningTasks = activityManager.getRunningTasks(1)) == null || (runningTaskInfo = (ActivityManager.RunningTaskInfo) ph5.n0.X(runningTasks)) == null) {
                return false;
            }
            ComponentName componentName2 = runningTaskInfo.baseActivity;
            if (componentName2 == null || (className3 = componentName2.getClassName()) == null || !className3.equals(kotlin.jvm.internal.i0.a(OccupyFinderUI2.class).d())) {
                z17 = false;
            }
            if (!z17) {
                ComponentName componentName3 = runningTaskInfo.baseActivity;
                if (componentName3 == null || (className = componentName3.getClassName()) == null) {
                    return false;
                }
                return className.equals(kotlin.jvm.internal.i0.a(FinderHomeAffinityUI.class).d());
            }
            List<ActivityManager.RunningTaskInfo> runningTasks2 = activityManager.getRunningTasks(2);
            if (runningTasks2 == null || (runningTaskInfo2 = (ActivityManager.RunningTaskInfo) ph5.n0.i0(runningTasks2)) == null || (componentName = runningTaskInfo2.baseActivity) == null || (className2 = componentName.getClassName()) == null) {
                return false;
            }
            return className2.equals(kotlin.jvm.internal.i0.a(FinderHomeAffinityUI.class).d());
        } catch (Throwable th6) {
            com.tencent.mm.sdk.platformtools.m2.e("FinderMultiTaskService", "isFinderTaskForeground: ams is dead", th6);
            return false;
        }
    }

    public void Fa() {
        if (!rg0.j1.a()) {
            com.tencent.mm.sdk.platformtools.m2.e("FinderMultiTaskService", "onLauncherUIPause: acc not ready", null);
        } else {
            this.f118675e = false;
            this.f118674d = false;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x0034  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void Ia() {
        /*
            r5 = this;
            boolean r0 = rg0.j1.a()
            java.lang.String r1 = "FinderMultiTaskService"
            r2 = 0
            if (r0 != 0) goto L10
            java.lang.String r0 = "onLauncherUIStart: acc not ready"
            com.tencent.mm.sdk.platformtools.m2.e(r1, r0, r2)
            return
        L10:
            java.util.Set r0 = r5.f118685r
            kotlin.jvm.internal.o.d(r0)
            java.lang.Object r0 = ph5.n0.h0(r0)
            androidx.appcompat.app.AppCompatActivity r0 = (androidx.appcompat.app.AppCompatActivity) r0
            if (r0 == 0) goto L34
            boolean r3 = r0.isFinishing()
            r4 = 1
            r3 = r3 ^ r4
            if (r3 == 0) goto L26
            goto L27
        L26:
            r0 = r2
        L27:
            if (r0 == 0) goto L34
            java.lang.String r0 = "onLauncherUIStart: finder activity is still foreground"
            com.tencent.mm.sdk.platformtools.m2.j(r1, r0, r2)
            r5.f118675e = r4
            oh5.f0 r0 = oh5.f0.f319900a
            goto L35
        L34:
            r0 = r2
        L35:
            if (r0 != 0) goto L4f
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r3 = "onLauncherUIStart: isHomeFromFinder = "
            r0.<init>(r3)
            boolean r3 = r5.f118674d
            r0.append(r3)
            java.lang.String r0 = r0.toString()
            com.tencent.mm.sdk.platformtools.m2.j(r1, r0, r2)
            boolean r0 = r5.f118674d
            r5.f118675e = r0
        L4f:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.service.l3.Ia():void");
    }

    public final void Ka(boolean z16, int i16, int i17) {
        if (z16) {
            this.f118691x = kc.c();
        }
        FinderMultiTaskGuideShowStruct finderMultiTaskGuideShowStruct = new FinderMultiTaskGuideShowStruct();
        finderMultiTaskGuideShowStruct.f54607d = i16;
        if (!z16) {
            if (this.f118691x == 0) {
                return;
            }
            finderMultiTaskGuideShowStruct.f54609f = kc.c() - this.f118691x;
            finderMultiTaskGuideShowStruct.f54608e = i17;
            this.f118691x = 0L;
        }
        finderMultiTaskGuideShowStruct.k();
        ((fk2.f3) bv4.n0.c(fk2.f3.class)).Dg(finderMultiTaskGuideShowStruct);
    }

    public void Ma() {
        Set set = this.f118685r;
        kotlin.jvm.internal.o.d(set);
        AppCompatActivity appCompatActivity = (AppCompatActivity) ph5.n0.h0(set);
        if (appCompatActivity != null) {
            l52.o0 o0Var = l52.p1.L;
            if (!((Set) ((oh5.n) l52.p1.M).getValue()).contains(appCompatActivity.getClass())) {
                appCompatActivity = null;
            }
            if (appCompatActivity != null) {
                p5 p5Var = p5.f230556a;
                jz jzVar = appCompatActivity instanceof MMFragmentActivity ? (jz) d05.z.f207384a.a(appCompatActivity).a(jz.class) : null;
                p5.e(p5Var, jzVar != null ? jzVar.J3() : null, "wechat_push_card", 0, null, false, 24, null);
            }
        }
    }

    public final boolean aa(int i16) {
        Object next;
        Object obj = null;
        if (!rg0.j1.a()) {
            com.tencent.mm.sdk.platformtools.m2.e("FinderMultiTaskService", "isFinderTaskForeground: acc not ready", null);
            return false;
        }
        Set enterFinderActivity = this.f118686s;
        kotlin.jvm.internal.o.f(enterFinderActivity, "enterFinderActivity");
        Iterator it = enterFinderActivity.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (kotlin.jvm.internal.o.b(((AppCompatActivity) next).getClass(), FinderHomeAffinityUI.class)) {
                break;
            }
        }
        AppCompatActivity appCompatActivity = (AppCompatActivity) next;
        kotlin.jvm.internal.o.f(enterFinderActivity, "enterFinderActivity");
        Iterator it5 = enterFinderActivity.iterator();
        while (true) {
            if (!it5.hasNext()) {
                break;
            }
            Object next2 = it5.next();
            if (kotlin.jvm.internal.o.b(((AppCompatActivity) next2).getClass(), FinderShareFeedAffinityUI.class)) {
                obj = next2;
                break;
            }
        }
        AppCompatActivity appCompatActivity2 = (AppCompatActivity) obj;
        return (appCompatActivity != null && appCompatActivity.getTaskId() == i16) || (appCompatActivity2 != null && appCompatActivity2.getTaskId() == i16);
    }

    public boolean da(Activity activity) {
        kotlin.jvm.internal.o.g(activity, "activity");
        if (!rg0.j1.a()) {
            com.tencent.mm.sdk.platformtools.m2.e("FinderMultiTaskService", "checkReenterFinderFromLauncherUI: acc not ready", null);
            return false;
        }
        if (!a20.f118939a.b0()) {
            com.tencent.mm.sdk.platformtools.m2.j("FinderMultiTaskService", "checkReenterFinderFromLauncherUI: finder multi task is close", null);
            return false;
        }
        if (!this.f118675e) {
            com.tencent.mm.sdk.platformtools.m2.j("FinderMultiTaskService", "checkReenterFinderFromLauncherUI: failed needReenterFinder = " + this.f118675e, null);
            return false;
        }
        this.f118674d = false;
        this.f118675e = false;
        if (!Ba()) {
            com.tencent.mm.sdk.platformtools.m2.j("FinderMultiTaskService", "checkReenterFinderFromLauncherUI: failed is finder task forground", null);
            return false;
        }
        this.f118679i = true;
        activity.getIntent().putExtra("KEY_REENTER_FINDER", true);
        com.tencent.mm.plugin.finder.assist.j0 j0Var = (com.tencent.mm.plugin.finder.assist.j0) bv4.n0.c(com.tencent.mm.plugin.finder.assist.j0.class);
        Intent intent = new Intent();
        intent.putExtra("KEY_NEED_ANIM", true);
        j0Var.Kd(activity, intent);
        activity.overridePendingTransition(R.anim.ec, R.anim.e8);
        fk2.v1.f230666a.a(fk2.s1.f230610q);
        return true;
    }

    public void fa(Context context, int i16) {
        Intent intent;
        kotlin.jvm.internal.o.g(context, "context");
        if (!rg0.j1.a()) {
            com.tencent.mm.sdk.platformtools.m2.e("FinderMultiTaskService", "checkShowMultiTaskDialog: acc not ready", null);
            return;
        }
        if (this.f118680m && a20.f118939a.b0()) {
            Activity activity = context instanceof Activity ? (Activity) context : null;
            if (activity != null && (intent = activity.getIntent()) != null && intent.getBooleanExtra("KEY_REENTER_FINDER", false)) {
                intent.removeExtra("KEY_REENTER_FINDER");
                return;
            }
            this.f118680m = false;
            if (this.f118681n == null) {
                this.f118681n = Boolean.valueOf(rg0.j1.u().d().o(com.tencent.mm.storage.y2.USERINFO_FINDER_MULTI_TASK_GUIDE_WITH_NAVI_BOOLEAN_SYNC, false));
            }
            if (this.f118682o == null) {
                this.f118682o = Boolean.valueOf(rg0.j1.u().d().o(com.tencent.mm.storage.y2.USERINFO_FINDER_MULTI_TASK_GUIDE_WITHOUT_NAVI_BOOLEAN_SYNC, false));
            }
            Boolean bool = this.f118681n;
            Boolean bool2 = Boolean.TRUE;
            if (kotlin.jvm.internal.o.b(bool, bool2) && kotlin.jvm.internal.o.b(this.f118682o, bool2)) {
                return;
            }
            com.tencent.mm.sdk.platformtools.m2.j("FinderMultiTaskService", "checkShowMultiTaskDialog: withNaviAnimShown = " + this.f118681n + ", withNaviAnimShown = " + this.f118681n, null);
            int iG = nk.g(context);
            boolean z16 = iG > 0 && oj.j(context) <= iG;
            if ((z16 && kotlin.jvm.internal.o.b(this.f118681n, bool2)) || (!z16 && kotlin.jvm.internal.o.b(this.f118682o, bool2))) {
                return;
            }
            com.tencent.mm.ui.widget.dialog.o3 o3Var = new com.tencent.mm.ui.widget.dialog.o3(context, 2, 0, true);
            o3Var.v(1);
            o3Var.w(context.getString(R.string.vi));
            o3Var.F = new g3(o3Var, this);
            o3Var.i(R.layout.b43);
            PAGView pAGView = (PAGView) o3Var.f198538g.findViewById(R.id.gw0);
            if (pAGView != null) {
                pAGView.setComposition(PAGFile.Load(context.getAssets(), z16 ? "finder_multi_task_guide_with_navigation_bar.pag" : "finder_multi_task_guide_without_navigation_bar.pag"));
                pAGView.setRepeatCount(0);
                pAGView.play();
            }
            o3Var.l(new h3(o3Var, this, i16));
            o3Var.A();
            Ka(true, i16, 0);
            this.f118691x = kc.c();
            this.f118692y = false;
            if (z16) {
                rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_FINDER_MULTI_TASK_GUIDE_WITH_NAVI_BOOLEAN_SYNC, bool2);
                this.f118681n = bool2;
            } else {
                rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_FINDER_MULTI_TASK_GUIDE_WITHOUT_NAVI_BOOLEAN_SYNC, bool2);
                this.f118682o = bool2;
            }
        }
    }

    public boolean ga(Activity activity) {
        kotlin.jvm.internal.o.g(activity, "activity");
        return aa(activity.getTaskId());
    }

    public void ma(boolean z16) {
        Object next;
        oh5.f0 f0Var;
        List<ActivityManager.AppTask> appTasks;
        String className;
        String className2;
        try {
            Set enterFinderActivity = this.f118686s;
            kotlin.jvm.internal.o.f(enterFinderActivity, "enterFinderActivity");
            Iterator it = enterFinderActivity.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                AppCompatActivity appCompatActivity = (AppCompatActivity) next;
                if (kotlin.jvm.internal.o.b(appCompatActivity.getClass(), FinderHomeAffinityUI.class) || kotlin.jvm.internal.o.b(appCompatActivity.getClass(), FinderShareFeedAffinityUI.class)) {
                    break;
                }
            }
            AppCompatActivity appCompatActivity2 = (AppCompatActivity) next;
            boolean z17 = appCompatActivity2 != null;
            if (appCompatActivity2 != null) {
                appCompatActivity2.finishAndRemoveTask();
                f0Var = oh5.f0.f319900a;
            } else {
                f0Var = null;
            }
            if (f0Var == null && z16) {
                Object systemService = com.tencent.mm.sdk.platformtools.a3.f181960a.getSystemService(EnvConsts.ACTIVITY_MANAGER_SRVNAME);
                ActivityManager activityManager = systemService instanceof ActivityManager ? (ActivityManager) systemService : null;
                if (activityManager != null && (appTasks = activityManager.getAppTasks()) != null) {
                    for (ActivityManager.AppTask appTask : appTasks) {
                        ComponentName component = appTask.getTaskInfo().baseIntent.getComponent();
                        if (!((component == null || (className2 = component.getClassName()) == null || !className2.equals(kotlin.jvm.internal.i0.a(FinderHomeAffinityUI.class).d())) ? false : true)) {
                            ComponentName component2 = appTask.getTaskInfo().baseIntent.getComponent();
                            if ((component2 == null || (className = component2.getClassName()) == null || !className.equals(kotlin.jvm.internal.i0.a(FinderShareFeedAffinityUI.class).d())) ? false : true) {
                            }
                        }
                        appTask.finishAndRemoveTask();
                        z17 = true;
                    }
                }
            }
            com.tencent.mm.sdk.platformtools.m2.j("FinderMultiTaskService", "clearAllFinderTaskActivity: forceClose = " + z16 + ", clearSuccess = " + z17, null);
        } catch (Throwable th6) {
            com.tencent.mm.sdk.platformtools.m2.e("FinderMultiTaskService", "clearAllFinderTaskActivity: error, ", th6);
        }
    }

    public final int sa() {
        return ((Number) ((oh5.n) this.f118684q).getValue()).intValue();
    }

    public Activity ya() {
        Set set = this.f118685r;
        kotlin.jvm.internal.o.d(set);
        return (Activity) ph5.n0.h0(set);
    }
}
