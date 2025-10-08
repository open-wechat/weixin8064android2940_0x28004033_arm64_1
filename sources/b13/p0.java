package b13;

import android.content.DialogInterface;

/* loaded from: classes13.dex */
public class p0 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ t0 f11047d;

    public p0(t0 t0Var) {
        this.f11047d = t0Var;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        s0 s0Var = this.f11047d.f11057b;
        if (s0Var != null) {
            com.tencent.mm.plugin.location.ui.impl.o0 o0Var = (com.tencent.mm.plugin.location.ui.impl.o0) s0Var;
            o0Var.X.e(false);
            x03.v0 v0Var = o0Var.Y;
            v0Var.f();
            v0Var.a(0);
            o0Var.f136183p0.c();
            o0Var.f136058d.finish();
        }
    }
}
