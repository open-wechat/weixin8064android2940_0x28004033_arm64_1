package fl3;

import com.tencent.mm.storage.g9;
import com.tencent.mm.storage.h9;
import java.util.ArrayList;
import java.util.LinkedList;

/* loaded from: classes.dex */
public final class i3 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public static final i3 f231386d = new i3();

    public i3() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() throws Throwable {
        ArrayList arrayList = new ArrayList();
        g9 g9VarE0 = ((h9) ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).Na()).e0("@t.qq.com");
        if (g9VarE0 != null) {
            arrayList.add(g9VarE0.f183412b);
        }
        arrayList.add("blogapp");
        arrayList.add("tmessage");
        arrayList.add("officialaccounts");
        arrayList.add("service_officialaccounts");
        arrayList.add("helper_entry");
        arrayList.add(nt0.w1.s());
        boolean zA = com.tencent.mm.contact.d.f61766g.a();
        zu4.d dVar = zu4.e.f447591a;
        lt4.i iVarD = dVar.g().d(zA ? gl.b2.R1.l(ph5.b0.c("0")) : gl.b2.I1.t("'%@%'"));
        lt4.a aVar = gl.b2.I1;
        lt4.i iVarB = iVarD.d(aVar.s(arrayList)).b(aVar.j("weixin"));
        lt4.i0 i0Var = gl.b2.G1;
        lt4.d0 d0VarG = i0Var.g(ph5.b0.c(aVar));
        d0VarG.f300464c = "MicroMsg.RepairerMvvmDBDemoUI";
        d0VarG.f300465d = iVarB;
        d0VarG.f300467f = dVar.h();
        d0VarG.f300469h = 5L;
        d0VarG.f300470i = true;
        lt4.g0 g0VarA = d0VarG.a();
        LinkedList linkedList = new LinkedList();
        LinkedList linkedList2 = new LinkedList();
        LinkedList linkedList3 = new LinkedList();
        linkedList.add(aVar);
        lt4.h0 h0VarJ = aVar.j("weixin");
        lt4.d0 d0VarG2 = i0Var.g(linkedList);
        d0VarG2.f300465d = h0VarJ;
        d0VarG2.d(linkedList2);
        d0VarG2.b(linkedList3);
        lt4.g0 g0VarA2 = d0VarG2.a();
        String str = "SELECT * FROM (" + g0VarA.f300524a + ") UNION SELECT * FROM (" + g0VarA2.f300524a + ')';
        ArrayList arrayList2 = new ArrayList();
        String[] strArr = g0VarA.f300525b;
        if (strArr != null) {
            ph5.h0.v(arrayList2, strArr);
        }
        String[] strArr2 = g0VarA2.f300525b;
        if (strArr2 != null) {
            ph5.h0.v(arrayList2, strArr2);
        }
        String[] strArr3 = (String[]) arrayList2.toArray(new String[0]);
        long jMax = Math.max(g0VarA.f300483c, g0VarA2.f300483c);
        boolean z16 = g0VarA.f300485e || g0VarA2.f300485e;
        lt4.b1 b1Var = new lt4.b1(str + "", strArr3, jMax, g0VarA.f300484d || g0VarA2.f300484d, z16);
        try {
            b1Var.o(rg0.j1.u().f345459f, com.tencent.mm.storage.d3.class);
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.RepairerMvvmDBDemoUI", e16, "timeoutBtn", new Object[0]);
        }
        try {
            b1Var.k(rg0.j1.u().f345459f, com.tencent.mm.storage.d3.class);
        } catch (Exception e17) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.RepairerMvvmDBDemoUI", e17, "timeoutBtn", new Object[0]);
        }
        try {
            b1Var.p(rg0.j1.u().f345459f);
        } catch (Exception e18) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.RepairerMvvmDBDemoUI", e18, "timeoutBtn", new Object[0]);
        }
        try {
            b1Var.l(rg0.j1.u().f345459f);
        } catch (Exception e19) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.RepairerMvvmDBDemoUI", e19, "timeoutBtn", new Object[0]);
        }
        lt4.d0 d0VarG3 = gl.b2.G1.g(ph5.b0.c(gl.b2.M1));
        d0VarG3.f300464c = "MicroMsg.RepairerMvvmDBDemoUI";
        d0VarG3.f300465d = iVarB;
        d0VarG3.f300467f = ph5.c0.i(new lt4.d("showHead", true), new zu4.c());
        d0VarG3.f300470i = true;
        lt4.g0 g0VarA3 = d0VarG3.a();
        g0VarA3.o(rg0.j1.u().f345459f, com.tencent.mm.storage.d3.class);
        g0VarA3.k(rg0.j1.u().f345459f, com.tencent.mm.storage.d3.class);
        g0VarA3.m(rg0.j1.u().f345459f);
        g0VarA3.i(rg0.j1.u().f345459f);
        g0VarA3.n(rg0.j1.u().f345459f);
        g0VarA3.j(rg0.j1.u().f345459f);
        return oh5.f0.f319900a;
    }
}
