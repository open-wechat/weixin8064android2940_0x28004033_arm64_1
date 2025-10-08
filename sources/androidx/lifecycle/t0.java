package androidx.lifecycle;

import android.app.Activity;
import android.app.Fragment;
import android.app.FragmentManager;
import android.os.Build;
import android.os.Bundle;

/* loaded from: classes11.dex */
public class t0 extends Fragment {

    /* renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ int f7326e = 0;

    /* renamed from: d, reason: collision with root package name */
    public r0 f7327d;

    /* JADX WARN: Multi-variable type inference failed */
    public static void a(Activity activity, m mVar) {
        if (activity instanceof y) {
            o lifecycle = ((y) activity).getLifecycle();
            if (lifecycle instanceof b0) {
                ((b0) lifecycle).f(mVar);
            }
        }
    }

    public static void c(Activity activity) {
        if (Build.VERSION.SDK_INT >= 29) {
            s0.registerIn(activity);
        }
        FragmentManager fragmentManager = activity.getFragmentManager();
        if (fragmentManager.findFragmentByTag("androidx.lifecycle.LifecycleDispatcher.report_fragment_tag") == null) {
            fragmentManager.beginTransaction().add(new t0(), "androidx.lifecycle.LifecycleDispatcher.report_fragment_tag").commit();
            fragmentManager.executePendingTransactions();
        }
    }

    public final void b(m mVar) {
        if (Build.VERSION.SDK_INT < 29) {
            a(getActivity(), mVar);
        }
    }

    @Override // android.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        b(m.ON_CREATE);
    }

    @Override // android.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        b(m.ON_DESTROY);
        this.f7327d = null;
    }

    @Override // android.app.Fragment
    public void onPause() {
        super.onPause();
        b(m.ON_PAUSE);
    }

    @Override // android.app.Fragment
    public void onResume() {
        super.onResume();
        r0 r0Var = this.f7327d;
        if (r0Var != null) {
            ((n0) r0Var).f7313a.a();
        }
        b(m.ON_RESUME);
    }

    @Override // android.app.Fragment
    public void onStart() {
        super.onStart();
        r0 r0Var = this.f7327d;
        if (r0Var != null) {
            q0 q0Var = ((n0) r0Var).f7313a;
            int i16 = q0Var.f7316d + 1;
            q0Var.f7316d = i16;
            if (i16 == 1 && q0Var.f7319g) {
                q0Var.f7321i.f(m.ON_START);
                q0Var.f7319g = false;
            }
        }
        b(m.ON_START);
    }

    @Override // android.app.Fragment
    public void onStop() {
        super.onStop();
        b(m.ON_STOP);
    }
}
