package kx1;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import bv4.n0;
import com.tencent.mm.sdk.platformtools.m2;
import lq1.v;
import mx1.l;

/* loaded from: classes14.dex */
public class g implements p45.a {

    /* renamed from: d */
    public final /* synthetic */ h f294462d;

    public g(h hVar) {
        this.f294462d = hVar;
    }

    @Override // p45.a
    public void N2(Object obj, Intent intent) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPostPaused(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPostResumed(Activity activity) {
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

    @Override // p45.a
    public void u6(Activity activity) throws NoSuchMethodException, SecurityException {
        if (activity == null) {
            return;
        }
        h hVar = this.f294462d;
        ((e) hVar.f294464b).c(activity);
        ((e) hVar.f294464b).b(activity);
        if ((activity instanceof FragmentActivity) && fx1.b.m(activity.getClass().getName())) {
            Fragment fragmentC = l.c((FragmentActivity) activity);
            m2.j("HABBYGE-MALI.HellActivityStub", "onVASExit add fragment resume event [%s]", fragmentC);
            ((kq1.a) ((v) n0.c(v.class))).d1(fragmentC);
        }
    }

    @Override // p45.a
    public void x(Activity activity) throws NoSuchMethodException, SecurityException {
        if (activity == null) {
            return;
        }
        h hVar = this.f294462d;
        ((e) hVar.f294464b).a(activity);
        ((e) hVar.f294464b).d(activity);
        if ((activity instanceof FragmentActivity) && fx1.b.m(activity.getClass().getName())) {
            Fragment fragmentC = l.c((FragmentActivity) activity);
            m2.j("HABBYGE-MALI.HellActivityStub", "onVASEnter add fragment pause event [%s]", fragmentC);
            kq1.a aVar = (kq1.a) ((v) n0.c(v.class));
            if (fragmentC == null) {
                aVar.getClass();
            } else if (aVar.Ta()) {
                nr1.d.f313412d.t(fragmentC, true);
            }
        }
    }
}
