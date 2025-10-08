package xm2;

import android.app.Activity;
import java.lang.ref.WeakReference;

/* loaded from: classes2.dex */
public final class i7 implements ho4.f {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ j7 f424968d;

    public i7(j7 j7Var) {
        this.f424968d = j7Var;
    }

    @Override // ho4.f
    public void k(boolean z16) {
        WeakReference weakReferenceK = com.tencent.mm.app.x.k();
        Activity activity = weakReferenceK != null ? (Activity) weakReferenceK.get() : null;
        ho4.e eVarUc = ((ho4.k0) bv4.n0.c(ho4.k0.class)).uc();
        StringBuilder sb6 = new StringBuilder();
        sb6.append(this.f424968d.m0());
        sb6.append(' ');
        sb6.append(activity);
        sb6.append(" onPause: loss focus, session:");
        ho4.j0 j0Var = eVarUc.f263792b;
        sb6.append(j0Var != null ? ((io4.e) j0Var).f271783b : null);
        com.tencent.mm.sdk.platformtools.m2.j("FinderVideoCore", sb6.toString(), null);
        j7 j7Var = this.f424968d;
        ho4.j0 j0Var2 = eVarUc.f263792b;
        j7Var.r0(j0Var2 != null ? ((io4.e) j0Var2).f271783b : null);
    }

    @Override // ho4.f
    public void onResume() {
        WeakReference weakReferenceK = com.tencent.mm.app.x.k();
        Activity activity = weakReferenceK != null ? (Activity) weakReferenceK.get() : null;
        StringBuilder sb6 = new StringBuilder();
        j7 j7Var = this.f424968d;
        sb6.append(j7Var.m0());
        sb6.append(' ');
        sb6.append(activity);
        sb6.append(" onResume: gain focus");
        com.tencent.mm.sdk.platformtools.m2.j("FinderVideoCore", sb6.toString(), null);
        j7Var.n0();
    }

    @Override // ho4.f
    public void onStop() {
        WeakReference weakReferenceK = com.tencent.mm.app.x.k();
        Activity activity = weakReferenceK != null ? (Activity) weakReferenceK.get() : null;
        ho4.e eVarUc = ((ho4.k0) bv4.n0.c(ho4.k0.class)).uc();
        StringBuilder sb6 = new StringBuilder();
        sb6.append(this.f424968d.m0());
        sb6.append(' ');
        sb6.append(activity);
        sb6.append(" onStop: loss focus, session:");
        ho4.j0 j0Var = eVarUc.f263792b;
        sb6.append(j0Var != null ? ((io4.e) j0Var).f271783b : null);
        com.tencent.mm.sdk.platformtools.m2.j("FinderVideoCore", sb6.toString(), null);
        this.f424968d.r0(null);
    }
}
