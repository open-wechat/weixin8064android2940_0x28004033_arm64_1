package kr1;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.tencent.mm.sdk.platformtools.m2;
import iw1.j0;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.o;
import tr1.b;
import ym5.l;

/* loaded from: classes14.dex */
public abstract class a implements b, ur1.b, j0 {

    /* renamed from: d */
    public boolean f293740d;

    /* renamed from: e */
    public boolean f293741e;

    /* renamed from: f */
    public boolean f293742f;

    /* renamed from: g */
    public boolean f293743g;

    /* renamed from: h */
    public String f293744h;

    @Override // iw1.j0
    public void A(View view) {
        StringBuilder sb6 = new StringBuilder("[onHellViewLongSelected] view : ");
        sb6.append(view != null ? view.getClass().getSimpleName() : null);
        m2.j("Amoeba.PageLifecycleAdapter", sb6.toString(), null);
    }

    @Override // iw1.j0
    public void B(int i16) {
        m2.j("Amoeba.PageLifecycleAdapter", "[onHellActivityPopStackUnRegular] hashCode : " + i16, null);
    }

    @Override // iw1.j0
    public void C(Intent intent, Activity activity) {
        StringBuilder sb6 = new StringBuilder("[onHellActivityNewIntent] activity : ");
        sb6.append(activity != null ? activity.getClass().getSimpleName() : null);
        m2.j("Amoeba.PageLifecycleAdapter", sb6.toString(), null);
    }

    @Override // iw1.j0
    public void D(View view) {
        StringBuilder sb6 = new StringBuilder("[onHellViewItemClick] view : ");
        sb6.append(view != null ? view.getClass().getSimpleName() : null);
        m2.j("Amoeba.PageLifecycleAdapter", sb6.toString(), null);
    }

    @Override // iw1.j0
    public void E(View view) {
        StringBuilder sb6 = new StringBuilder("[onHellViewLongClick] view : ");
        sb6.append(view != null ? view.getClass().getSimpleName() : null);
        m2.j("Amoeba.PageLifecycleAdapter", sb6.toString(), null);
    }

    @Override // iw1.j0
    public void F(View view) {
        StringBuilder sb6 = new StringBuilder("[onHellViewKey] view : ");
        sb6.append(view != null ? view.getClass().getSimpleName() : null);
        m2.j("Amoeba.PageLifecycleAdapter", sb6.toString(), null);
    }

    @Override // iw1.j0
    public void G(String str) {
        StringBuilder sb6 = new StringBuilder("[onHellActivityPushStack] activity : ");
        sb6.append(str != null ? str.getClass().getSimpleName() : null);
        m2.j("Amoeba.PageLifecycleAdapter", sb6.toString(), null);
    }

    @Override // iw1.j0
    public void H(Activity activity) {
        StringBuilder sb6 = new StringBuilder("[onHellActivityPause] activity : ");
        sb6.append(activity != null ? activity.getClass().getSimpleName() : null);
        m2.j("Amoeba.PageLifecycleAdapter", sb6.toString(), null);
    }

    @Override // iw1.j0
    public void I(Activity activity) {
        StringBuilder sb6 = new StringBuilder("[onHellActivityResumed] activity : ");
        sb6.append(activity != null ? activity.getClass().getSimpleName() : null);
        m2.j("Amoeba.PageLifecycleAdapter", sb6.toString(), null);
    }

    @Override // iw1.j0
    public void J(Activity activity, Object obj) {
        StringBuilder sb6 = new StringBuilder("[onHellFragmentResume] activity : ");
        sb6.append(activity != null ? activity.getClass().getSimpleName() : null);
        m2.j("Amoeba.PageLifecycleAdapter", sb6.toString(), null);
    }

    @Override // iw1.j0
    public void K(Activity activity) {
        StringBuilder sb6 = new StringBuilder("[onHellActivityStop] activity : ");
        sb6.append(activity != null ? activity.getClass().getSimpleName() : null);
        m2.j("Amoeba.PageLifecycleAdapter", sb6.toString(), null);
    }

    @Override // iw1.j0
    public void L(Intent intent, Activity activity) {
        StringBuilder sb6 = new StringBuilder("[onHellActivityCreate] activity : ");
        sb6.append(activity != null ? activity.getClass().getSimpleName() : null);
        m2.j("Amoeba.PageLifecycleAdapter", sb6.toString(), null);
    }

    @Override // iw1.j0
    public void M(Activity activity) {
        StringBuilder sb6 = new StringBuilder("[onHellActivityUserLeaveHint] activity : ");
        sb6.append(activity != null ? activity.getClass().getSimpleName() : null);
        m2.j("Amoeba.PageLifecycleAdapter", sb6.toString(), null);
        this.f293740d = true;
    }

    @Override // iw1.j0
    public void N(Object obj) {
        StringBuilder sb6 = new StringBuilder("[onHellChatFragmentFinish] fragmentObj : ");
        sb6.append(obj != null ? obj.getClass().getSimpleName() : null);
        m2.j("Amoeba.PageLifecycleAdapter", sb6.toString(), null);
    }

    @Override // iw1.j0
    public void O(String str) {
        m2.j("Amoeba.PageLifecycleAdapter", "[onHellActivityStartActivity] activityName : " + str, null);
        this.f293744h = str;
    }

    @Override // iw1.j0
    public void P(int i16) {
        m2.j("Amoeba.PageLifecycleAdapter", "[onHellFragmentExit] hashcode : " + i16, null);
    }

    @Override // iw1.j0
    public void Q(View view) {
        StringBuilder sb6 = new StringBuilder("[onHellViewSingleClick] view : ");
        sb6.append(view != null ? view.getClass().getSimpleName() : null);
        m2.j("Amoeba.PageLifecycleAdapter", sb6.toString(), null);
    }

    @Override // iw1.j0
    public void S(Activity activity, boolean z16) {
        StringBuilder sb6 = new StringBuilder("[onHellActivityWindowFocusChanged] activity : ");
        sb6.append(activity != null ? activity.getClass().getSimpleName() : null);
        sb6.append(", hasFocus : ");
        sb6.append(z16);
        m2.j("Amoeba.PageLifecycleAdapter", sb6.toString(), null);
        ar1.a aVarA = ar1.a.a();
        o.d(activity);
        String simpleName = activity.getClass().getSimpleName();
        boolean z17 = false;
        if (l.e(simpleName)) {
            aVarA.getClass();
        } else {
            if (aVarA.f8784b == null) {
                aVarA.b();
            }
            String strConcat = "s".concat(simpleName);
            String strConcat2 = "c".concat(simpleName);
            Iterator it = ((ArrayList) aVarA.f8784b).iterator();
            while (it.hasNext()) {
                String str = (String) it.next();
                if (l.c(str, strConcat) || l.c(str, strConcat2)) {
                    z17 = true;
                    break;
                }
            }
        }
        if (z17) {
            return;
        }
        this.f293741e = !z16;
    }

    @Override // iw1.j0
    public void T(Activity activity) {
        StringBuilder sb6 = new StringBuilder("[onHellActivityResume] activity : ");
        sb6.append(activity != null ? activity.getClass().getSimpleName() : null);
        m2.j("Amoeba.PageLifecycleAdapter", sb6.toString(), null);
    }

    @Override // iw1.j0
    public void U(View view) {
        StringBuilder sb6 = new StringBuilder("[onHellViewTouch] view : ");
        sb6.append(view != null ? view.getClass().getSimpleName() : null);
        m2.j("Amoeba.PageLifecycleAdapter", sb6.toString(), null);
    }

    @Override // iw1.j0
    public void V(View view) {
        StringBuilder sb6 = new StringBuilder("[onHellViewClick] view : ");
        sb6.append(view != null ? view.getClass().getSimpleName() : null);
        m2.j("Amoeba.PageLifecycleAdapter", sb6.toString(), null);
    }

    @Override // iw1.j0
    public void W(int i16) {
        m2.j("Amoeba.PageLifecycleAdapter", "[onHellFragmentPause] hashcode : " + i16, null);
    }

    @Override // iw1.j0
    public void X(Activity activity) {
        StringBuilder sb6 = new StringBuilder("[onHellActivityMoveActivityTaskToBack] activity : ");
        sb6.append(activity != null ? activity.getClass().getSimpleName() : null);
        m2.j("Amoeba.PageLifecycleAdapter", sb6.toString(), null);
    }

    @Override // iw1.j0
    public void Y(Object obj) {
        StringBuilder sb6 = new StringBuilder("[onHellFragmentEnter] fragmentObj : ");
        sb6.append(obj != null ? obj.getClass().getSimpleName() : null);
        m2.j("Amoeba.PageLifecycleAdapter", sb6.toString(), null);
    }

    @Override // iw1.j0
    public void Z(Activity activity) {
        StringBuilder sb6 = new StringBuilder("[onHellActivityFinishActivity] activity : ");
        sb6.append(activity != null ? activity.getClass().getSimpleName() : null);
        m2.j("Amoeba.PageLifecycleAdapter", sb6.toString(), null);
    }

    @Override // ur1.b
    public void a(Fragment fragment) {
        StringBuilder sb6 = new StringBuilder("[onFragmentPause] fragment : ");
        sb6.append(fragment != null ? fragment.getClass().getSimpleName() : null);
        m2.j("Amoeba.PageLifecycleAdapter", sb6.toString(), null);
    }

    @Override // iw1.j0
    public void a0(View view) {
        StringBuilder sb6 = new StringBuilder("[onHellViewDoubleClick] view : ");
        sb6.append(view != null ? view.getClass().getSimpleName() : null);
        m2.j("Amoeba.PageLifecycleAdapter", sb6.toString(), null);
    }

    @Override // ur1.b
    public void b(Fragment fragment, boolean z16) {
        StringBuilder sb6 = new StringBuilder("[onFragmentHiddenChanged] fragment : ");
        sb6.append(fragment != null ? fragment.getClass().getSimpleName() : null);
        m2.j("Amoeba.PageLifecycleAdapter", sb6.toString(), null);
    }

    @Override // ur1.b
    public void c(Fragment fragment) {
        StringBuilder sb6 = new StringBuilder("[onFragmentCreate] fragment : ");
        sb6.append(fragment != null ? fragment.getClass().getSimpleName() : null);
        m2.j("Amoeba.PageLifecycleAdapter", sb6.toString(), null);
    }

    @Override // ur1.b
    public void d(Fragment fragment) {
        StringBuilder sb6 = new StringBuilder("[onFragmentDestroyView] fragment : ");
        sb6.append(fragment != null ? fragment.getClass().getSimpleName() : null);
        m2.j("Amoeba.PageLifecycleAdapter", sb6.toString(), null);
    }

    @Override // ur1.b
    public void g(Fragment fragment, boolean z16) {
        StringBuilder sb6 = new StringBuilder("[onFragmentSetUserVisibleHint] fragment : ");
        sb6.append(fragment != null ? fragment.getClass().getSimpleName() : null);
        m2.j("Amoeba.PageLifecycleAdapter", sb6.toString(), null);
    }

    public void h(Fragment fragment) {
        StringBuilder sb6 = new StringBuilder("[onFragmentDestroy] fragment : ");
        sb6.append(fragment != null ? fragment.getClass().getSimpleName() : null);
        m2.j("Amoeba.PageLifecycleAdapter", sb6.toString(), null);
    }

    @Override // ur1.b
    public void i(Fragment fragment) {
        StringBuilder sb6 = new StringBuilder("[onFragmentResume] fragment : ");
        sb6.append(fragment != null ? fragment.getClass().getSimpleName() : null);
        m2.j("Amoeba.PageLifecycleAdapter", sb6.toString(), null);
    }

    public void j(Activity activity) {
        StringBuilder sb6 = new StringBuilder("[onStartedActivityExec] activity : ");
        sb6.append(activity != null ? activity.getClass().getSimpleName() : null);
        m2.j("Amoeba.PageLifecycleAdapter", sb6.toString(), null);
    }

    @Override // tr1.b
    public void onActivityCreated(Activity activity, Bundle bundle) {
        o.g(activity, "activity");
        m2.j("Amoeba.PageLifecycleAdapter", "[onActivityCreated] activity : ".concat(activity.getClass().getSimpleName()), null);
    }

    @Override // tr1.b
    public void onActivityDestroyed(Activity activity) {
        o.g(activity, "activity");
        m2.j("Amoeba.PageLifecycleAdapter", "[onActivityDestroyed] activity : ".concat(activity.getClass().getSimpleName()), null);
    }

    @Override // tr1.b
    public void onActivityPaused(Activity activity) {
        o.g(activity, "activity");
        m2.j("Amoeba.PageLifecycleAdapter", "[onActivityPaused] activity : ".concat(activity.getClass().getSimpleName()), null);
        if (this.f293740d || !this.f293741e) {
            return;
        }
        m2.j("Amoeba.PageLifecycleAdapter", "[onEnterRecntApps]", null);
        this.f293743g = true;
    }

    @Override // tr1.b
    public void onActivityPostCreated(Activity activity, Bundle bundle) {
        o.g(activity, "activity");
        m2.j("Amoeba.PageLifecycleAdapter", "[onActivityPostCreated] activity : ".concat(activity.getClass().getSimpleName()), null);
    }

    @Override // tr1.b
    public void onActivityPostDestroyed(Activity activity) {
        o.g(activity, "activity");
        m2.j("Amoeba.PageLifecycleAdapter", "[onActivityPostDestroyed] activity : ".concat(activity.getClass().getSimpleName()), null);
    }

    @Override // tr1.b
    public void onActivityPostPaused(Activity activity) {
        o.g(activity, "activity");
        m2.j("Amoeba.PageLifecycleAdapter", "[onActivityPostPaused] activity : ".concat(activity.getClass().getSimpleName()), null);
    }

    @Override // tr1.b
    public void onActivityPostResumed(Activity activity) {
        o.g(activity, "activity");
        m2.j("Amoeba.PageLifecycleAdapter", "[onActivityPostResumed] activity : ".concat(activity.getClass().getSimpleName()), null);
    }

    @Override // tr1.b
    public void onActivityPostSaveInstanceState(Activity activity, Bundle outState) {
        o.g(activity, "activity");
        o.g(outState, "outState");
        m2.j("Amoeba.PageLifecycleAdapter", "[onActivityPostSaveInstanceState] activity : ".concat(activity.getClass().getSimpleName()), null);
    }

    @Override // tr1.b
    public void onActivityPostStarted(Activity activity) {
        o.g(activity, "activity");
        m2.j("Amoeba.PageLifecycleAdapter", "[onActivityPostStarted] activity : ".concat(activity.getClass().getSimpleName()), null);
    }

    @Override // tr1.b
    public void onActivityPostStopped(Activity activity) {
        o.g(activity, "activity");
        m2.j("Amoeba.PageLifecycleAdapter", "[onActivityPostStopped] activity : ".concat(activity.getClass().getSimpleName()), null);
    }

    @Override // tr1.b
    public void onActivityPreCreated(Activity activity, Bundle bundle) {
        o.g(activity, "activity");
        m2.j("Amoeba.PageLifecycleAdapter", "[onActivityPreCreated] activity : ".concat(activity.getClass().getSimpleName()), null);
        if (l.c(this.f293744h, activity.getClass().getCanonicalName())) {
            j(activity);
            this.f293744h = null;
        }
    }

    @Override // tr1.b
    public void onActivityPreDestroyed(Activity activity) {
        o.g(activity, "activity");
        m2.j("Amoeba.PageLifecycleAdapter", "[onActivityPreDestroyed] activity : ".concat(activity.getClass().getSimpleName()), null);
    }

    @Override // tr1.b
    public void onActivityPrePaused(Activity activity) {
        o.g(activity, "activity");
        m2.j("Amoeba.PageLifecycleAdapter", "[onActivityPrePaused] activity : ".concat(activity.getClass().getSimpleName()), null);
    }

    @Override // tr1.b
    public void onActivityPreResumed(Activity activity) {
        o.g(activity, "activity");
        m2.j("Amoeba.PageLifecycleAdapter", "[onActivityPreResumed] activity : ".concat(activity.getClass().getSimpleName()), null);
        this.f293740d = false;
        this.f293741e = false;
    }

    @Override // tr1.b
    public void onActivityPreSaveInstanceState(Activity activity, Bundle outState) {
        o.g(activity, "activity");
        o.g(outState, "outState");
        m2.j("Amoeba.PageLifecycleAdapter", "[onActivityPreSaveInstanceState] activity : ".concat(activity.getClass().getSimpleName()), null);
    }

    @Override // tr1.b
    public void onActivityPreStarted(Activity activity) {
        o.g(activity, "activity");
        m2.j("Amoeba.PageLifecycleAdapter", "[onActivityPreStarted] activity : ".concat(activity.getClass().getSimpleName()), null);
    }

    @Override // tr1.b
    public void onActivityPreStopped(Activity activity) {
        o.g(activity, "activity");
        m2.j("Amoeba.PageLifecycleAdapter", "[onActivityPreStopped] activity : ".concat(activity.getClass().getSimpleName()), null);
    }

    @Override // tr1.b
    public void onActivityResumed(Activity activity) {
        o.g(activity, "activity");
        m2.j("Amoeba.PageLifecycleAdapter", "[onActivityResumed] activity : ".concat(activity.getClass().getSimpleName()), null);
    }

    @Override // tr1.b
    public void onActivitySaveInstanceState(Activity activity, Bundle outState) {
        o.g(activity, "activity");
        o.g(outState, "outState");
        m2.j("Amoeba.PageLifecycleAdapter", "[onActivitySaveInstanceState] activity : ".concat(activity.getClass().getSimpleName()), null);
    }

    @Override // tr1.b
    public void onActivityStarted(Activity activity) {
        o.g(activity, "activity");
        m2.j("Amoeba.PageLifecycleAdapter", "[onActivityStarted] activity : ".concat(activity.getClass().getSimpleName()), null);
    }

    @Override // tr1.b
    public void onActivityStopped(Activity activity) {
        o.g(activity, "activity");
        m2.j("Amoeba.PageLifecycleAdapter", "[onActivityStopped] activity : ".concat(activity.getClass().getSimpleName()), null);
    }

    @Override // iw1.j0
    public void r(String str, int i16, long j16) {
        m2.j("Amoeba.PageLifecycleAdapter", "[onHellFrontToBack] activityName : " + str, null);
    }

    @Override // iw1.j0
    public void w(String str, int i16, long j16) {
        m2.j("Amoeba.PageLifecycleAdapter", "[onHellBackToFront] activityName : " + str, null);
    }

    @Override // iw1.j0
    public void x(Activity activity) {
        StringBuilder sb6 = new StringBuilder("[onHellActivityPaused] activity : ");
        sb6.append(activity != null ? activity.getClass().getSimpleName() : null);
        m2.j("Amoeba.PageLifecycleAdapter", sb6.toString(), null);
    }

    @Override // iw1.j0
    public void y(View view) {
        StringBuilder sb6 = new StringBuilder("[onHellViewItemLongClick] view : ");
        sb6.append(view != null ? view.getClass().getSimpleName() : null);
        m2.j("Amoeba.PageLifecycleAdapter", sb6.toString(), null);
    }

    @Override // iw1.j0
    public void z(Activity activity) {
        StringBuilder sb6 = new StringBuilder("[onHellActivityDestroy] activity : ");
        sb6.append(activity != null ? activity.getClass().getSimpleName() : null);
        m2.j("Amoeba.PageLifecycleAdapter", sb6.toString(), null);
    }
}
