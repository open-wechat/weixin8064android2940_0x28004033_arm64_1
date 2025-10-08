package androidx.lifecycle;

import android.app.Activity;

/* loaded from: classes11.dex */
public class o0 extends g {
    final /* synthetic */ p0 this$1;

    public o0(p0 p0Var) {
        this.this$1 = p0Var;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPostResumed(Activity activity) {
        this.this$1.this$0.a();
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPostStarted(Activity activity) {
        q0 q0Var = this.this$1.this$0;
        int i16 = q0Var.f7316d + 1;
        q0Var.f7316d = i16;
        if (i16 == 1 && q0Var.f7319g) {
            q0Var.f7321i.f(m.ON_START);
            q0Var.f7319g = false;
        }
    }
}
