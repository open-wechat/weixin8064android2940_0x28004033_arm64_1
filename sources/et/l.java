package et;

import android.view.View;
import c75.u;

/* loaded from: classes7.dex */
public final class l implements u {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p f223712d;

    public l(p pVar) {
        this.f223712d = pVar;
    }

    @Override // c75.u
    public void G(View itemView, c75.c cVar, int i16) {
        rs.b data = (rs.b) cVar;
        kotlin.jvm.internal.o.g(itemView, "itemView");
        kotlin.jvm.internal.o.g(data, "data");
        ft4.f fVarD3 = this.f223712d.D3();
        if (fVarD3 != null) {
            fVarD3.v(new rs.c(data));
        }
    }

    @Override // c75.u
    public boolean y(View itemView, c75.c cVar, int i16) {
        rs.b data = (rs.b) cVar;
        kotlin.jvm.internal.o.g(itemView, "itemView");
        kotlin.jvm.internal.o.g(data, "data");
        ft4.f fVarD3 = this.f223712d.D3();
        if (fVarD3 == null) {
            return false;
        }
        fVarD3.v(new rs.d(data));
        return false;
    }
}
