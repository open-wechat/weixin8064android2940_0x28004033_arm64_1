package j52;

import android.content.DialogInterface;

/* loaded from: classes.dex */
public final class z3 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h4 f277320d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ kotlinx.coroutines.q f277321e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.c0 f277322f;

    public z3(h4 h4Var, kotlinx.coroutines.q qVar, kotlin.jvm.internal.c0 c0Var) {
        this.f277320d = h4Var;
        this.f277321e = qVar;
        this.f277322f = c0Var;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i16) {
        h4 h4Var = this.f277320d;
        h4Var.B3().f277298f = false;
        h4Var.f277032h = this.f277321e;
        this.f277322f.f292771d = true;
        t3 t3Var = h4Var.B3().f277299g;
        if (t3Var != null) {
            t3Var.b();
        }
        t3 t3Var2 = h4Var.B3().f277299g;
        if (t3Var2 != null) {
            t3Var2.d();
        }
    }
}
