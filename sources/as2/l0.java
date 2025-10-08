package as2;

import android.app.KeyguardManager;

/* loaded from: classes7.dex */
public final class l0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l1 f8954d;

    public l0(l1 l1Var) {
        this.f8954d = l1Var;
    }

    @Override // java.lang.Runnable
    public final void run() throws IllegalStateException {
        l1 l1Var = this.f8954d;
        if (((KeyguardManager) ((oh5.n) l1Var.f8964u).getValue()).inKeyguardRestrictedInputMode()) {
            l1Var.s();
        } else {
            l1 l1Var2 = this.f8954d;
            e10.r.a(l1Var2, l1Var2.F, 100L, null, 4, null);
        }
    }
}
