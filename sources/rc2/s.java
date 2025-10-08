package rc2;

import android.content.DialogInterface;

/* loaded from: classes.dex */
public final class s implements DialogInterface.OnCancelListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f0 f344290d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.modelbase.n1 f344291e;

    public s(f0 f0Var, com.tencent.mm.modelbase.n1 n1Var) {
        this.f344290d = f0Var;
        this.f344291e = n1Var;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        rg0.j1.d().s(r41.e.CTRL_INDEX, this.f344290d);
        rg0.j1.d().d(this.f344291e);
    }
}
