package pl3;

import android.view.View;

/* loaded from: classes.dex */
public final class j0 implements c75.u {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ n0 f328240d;

    public j0(n0 n0Var) {
        this.f328240d = n0Var;
    }

    @Override // c75.u
    public void G(View itemView, c75.c cVar, int i16) {
        f0 data = (f0) cVar;
        kotlin.jvm.internal.o.g(itemView, "itemView");
        kotlin.jvm.internal.o.g(data, "data");
        ft4.f fVarD3 = this.f328240d.D3();
        if (fVarD3 != null) {
            fVarD3.v(new g0(data));
        }
    }

    @Override // c75.u
    public boolean y(View itemView, c75.c cVar, int i16) {
        f0 data = (f0) cVar;
        kotlin.jvm.internal.o.g(itemView, "itemView");
        kotlin.jvm.internal.o.g(data, "data");
        ft4.f fVarD3 = this.f328240d.D3();
        if (fVarD3 == null) {
            return false;
        }
        fVarD3.v(new i0(data));
        return false;
    }
}
