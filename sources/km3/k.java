package km3;

import android.view.View;
import c75.u;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.d3;

/* loaded from: classes.dex */
public final class k implements u {

    /* renamed from: d */
    public final /* synthetic */ n f291497d;

    public k(n nVar) {
        this.f291497d = nVar;
    }

    @Override // c75.u
    public void G(View itemView, c75.c cVar, int i16) {
        p data = (p) cVar;
        kotlin.jvm.internal.o.g(itemView, "itemView");
        kotlin.jvm.internal.o.g(data, "data");
        String strK2 = "";
        boolean zK0 = x8.K0("");
        d3 d3Var = data.f291510e;
        if (zK0) {
            strK2 = d3Var.k2();
            kotlin.jvm.internal.o.f(strK2, "getDisplayNick(...)");
        }
        if (x8.K0(strK2)) {
            kotlin.jvm.internal.o.f(d3Var.y0(), "getAlias(...)");
        }
        String strH1 = d3Var.h1();
        kotlin.jvm.internal.o.f(strH1, "getUsername(...)");
        int i17 = n.C;
        n nVar = this.f291497d;
        nVar.dismiss();
        jm3.i iVar = (jm3.i) nVar.f291500r;
        iVar.getClass();
        iVar.f281275a.invoke(Boolean.valueOf(iVar.f281276b.f292771d), strH1, iVar.f281277c.f292782d);
    }
}
