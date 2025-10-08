package ml3;

import android.view.View;

/* loaded from: classes.dex */
public final class l implements c75.u {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ q f305801d;

    public l(q qVar) {
        this.f305801d = qVar;
    }

    @Override // c75.u
    public void G(View itemView, c75.c cVar, int i16) {
        h data = (h) cVar;
        kotlin.jvm.internal.o.g(itemView, "itemView");
        kotlin.jvm.internal.o.g(data, "data");
        ft4.f fVarD3 = this.f305801d.D3();
        if (fVarD3 != null) {
            fVarD3.v(new i(data));
        }
    }

    @Override // c75.u
    public boolean y(View itemView, c75.c cVar, int i16) {
        h data = (h) cVar;
        kotlin.jvm.internal.o.g(itemView, "itemView");
        kotlin.jvm.internal.o.g(data, "data");
        ft4.f fVarD3 = this.f305801d.D3();
        if (fVarD3 == null) {
            return false;
        }
        fVarD3.v(new k(data));
        return false;
    }
}
