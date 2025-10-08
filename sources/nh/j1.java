package nh;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import c70.c3;
import c70.f3;
import com.tencent.mm.plugin.brandservice.ui.flutter.BizFlutterTLFlutterViewActivity;
import com.tencent.mm.plugin.brandservice.ui.timeline.preload.ui.TmplWebViewMMUI;
import com.tencent.mm.plugin.sns.ui.improve.ImproveSnsTimelineUI;
import com.tencent.mm.plugin.webview.ui.tools.MMWebViewUI;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes10.dex */
public class j1 implements Application.ActivityLifecycleCallbacks {
    public j1(h1 h1Var) {
    }

    public final String a(Activity activity) {
        ((zj.n) ((f3) bv4.n0.c(f3.class))).getClass();
        kotlin.jvm.internal.o.g(activity, "activity");
        for (Map.Entry entry : ((HashMap) ((v00.u) ((y00.o0) bv4.n0.c(y00.o0.class))).aa()).entrySet()) {
            String str = (String) entry.getKey();
            if (((List) entry.getValue()).contains(activity.getClass())) {
                return str;
            }
        }
        Class<?> cls = activity.getClass();
        return kotlin.jvm.internal.o.b(cls, ImproveSnsTimelineUI.class) ? "Moment" : kotlin.jvm.internal.o.b(cls, TmplWebViewMMUI.class) ? "Biz" : kotlin.jvm.internal.o.b(cls, BizFlutterTLFlutterViewActivity.class) ? "BizFeed" : kotlin.jvm.internal.o.b(cls, MMWebViewUI.class) ? "Web" : null;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity activity, Bundle bundle) {
        f3 f3Var = (f3) bv4.n0.c(f3.class);
        String name = activity.getClass().getName();
        zj.n nVar = (zj.n) f3Var;
        nVar.getClass();
        zj.l lVar = zj.n.f445165d;
        synchronized (zj.l.a(lVar)) {
            zj.l.a(lVar).add(name);
        }
        nVar.da(name, true);
        String strA = a(activity);
        if (strA != null) {
            ((com.tencent.mm.feature.performance.q) ((c3) bv4.n0.c(c3.class))).da(strA);
            ((zj.n) ((f3) bv4.n0.c(f3.class))).aa(strA, true);
            if (nl.o.f() && strA.equals("Finder")) {
                ((rd5.t0) rd5.t0.f344539d).g(new i1(this));
            }
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(Activity activity) {
        f3 f3Var = (f3) bv4.n0.c(f3.class);
        String name = activity.getClass().getName();
        zj.n nVar = (zj.n) f3Var;
        nVar.getClass();
        zj.l lVar = zj.n.f445165d;
        synchronized (zj.l.a(lVar)) {
            zj.l.a(lVar).remove(name);
        }
        nVar.da(name, false);
        String strA = a(activity);
        if (strA != null) {
            ((com.tencent.mm.feature.performance.q) ((c3) bv4.n0.c(c3.class))).fa(strA);
            ((zj.n) ((f3) bv4.n0.c(f3.class))).aa(strA, false);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityResumed(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStarted(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity activity) {
    }
}
