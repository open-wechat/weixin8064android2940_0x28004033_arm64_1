package lq;

import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.s1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.storage.d4;
import com.tencent.mm.storage.r4;
import ph5.b0;
import rg0.j1;

/* loaded from: classes10.dex */
public final class h implements u0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ n f299204d;

    public h(n nVar) {
        this.f299204d = nVar;
    }

    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, n1 n1Var) {
        s1 s1Var = j1.n().f345592b;
        n nVar = this.f299204d;
        Integer num = nVar.f299218h != null ? 698 : null;
        kotlin.jvm.internal.o.d(num);
        s1Var.s(num.intValue(), this);
        du1.g gVar = nVar.f299218h;
        if (gVar == null || n1Var != gVar) {
            return;
        }
        if (gVar != null && gVar.f216074g == 3) {
            if (i16 != 0 || i17 != 0) {
                n.a(nVar, false);
                return;
            }
            bq.t.g().n(true);
            bq.t.g().l(true);
            uu4.l lVarC = r4.f().c();
            String md52 = nVar.f299213c.getMd5();
            kotlin.jvm.internal.o.f(md52, "getMd5(...)");
            lVarC.m3(0, b0.c(md52));
            d4.f183316j.g();
            n.a(nVar, true);
        }
    }
}
