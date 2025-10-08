package x35;

import android.content.DialogInterface;
import com.tencent.mm.modelbase.s1;
import rg0.j1;

/* loaded from: classes7.dex */
public final class e0 implements DialogInterface.OnCancelListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ q f419925d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ d0 f419926e;

    public e0(q qVar, d0 d0Var) {
        this.f419925d = qVar;
        this.f419926e = d0Var;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        s1 s1VarD = j1.d();
        q qVar = this.f419925d;
        s1VarD.d(qVar);
        s1 s1VarD2 = j1.d();
        qVar.getClass();
        d0 d0Var = this.f419926e;
        s1VarD2.r(11965, d0Var);
        s1 s1VarD3 = j1.d();
        qVar.getClass();
        s1VarD3.s(11965, d0Var);
    }
}
