package fl3;

import android.view.View;

/* loaded from: classes.dex */
public final class b6 implements c75.u {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f6 f231327d;

    public b6(f6 f6Var) {
        this.f231327d = f6Var;
    }

    @Override // c75.u
    public void G(View itemView, c75.c cVar, int i16) {
        x5 data = (x5) cVar;
        kotlin.jvm.internal.o.g(itemView, "itemView");
        kotlin.jvm.internal.o.g(data, "data");
        ft4.f fVarD3 = this.f231327d.D3();
        if (fVarD3 != null) {
            fVarD3.v(new y5(data));
        }
    }

    @Override // c75.u
    public boolean y(View itemView, c75.c cVar, int i16) {
        x5 data = (x5) cVar;
        kotlin.jvm.internal.o.g(itemView, "itemView");
        kotlin.jvm.internal.o.g(data, "data");
        ft4.f fVarD3 = this.f231327d.D3();
        if (fVarD3 == null) {
            return false;
        }
        fVarD3.v(new a6(data));
        return false;
    }
}
