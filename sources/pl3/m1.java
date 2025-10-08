package pl3;

import android.view.View;

/* loaded from: classes.dex */
public final class m1 implements c75.u {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ q1 f328258d;

    public m1(q1 q1Var) {
        this.f328258d = q1Var;
    }

    @Override // c75.u
    public void G(View itemView, c75.c cVar, int i16) {
        i1 data = (i1) cVar;
        kotlin.jvm.internal.o.g(itemView, "itemView");
        kotlin.jvm.internal.o.g(data, "data");
        ft4.f fVarD3 = this.f328258d.D3();
        if (fVarD3 != null) {
            fVarD3.v(new j1(data));
        }
    }

    @Override // c75.u
    public boolean y(View itemView, c75.c cVar, int i16) {
        i1 data = (i1) cVar;
        kotlin.jvm.internal.o.g(itemView, "itemView");
        kotlin.jvm.internal.o.g(data, "data");
        ft4.f fVarD3 = this.f328258d.D3();
        if (fVarD3 == null) {
            return false;
        }
        fVarD3.v(new l1(data));
        return false;
    }
}
