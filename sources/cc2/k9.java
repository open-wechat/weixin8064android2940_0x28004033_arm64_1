package cc2;

import java.util.LinkedList;
import qb2.nc;
import wq4.b12;
import wq4.hf1;
import wq4.ns0;

/* loaded from: classes.dex */
public final class k9 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ p8 f22391d;

    /* renamed from: e */
    public final /* synthetic */ m9 f22392e;

    /* renamed from: f */
    public final /* synthetic */ boolean f22393f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k9(p8 p8Var, m9 m9Var, boolean z16) {
        super(1);
        this.f22391d = p8Var;
        this.f22392e = m9Var;
        this.f22393f = z16;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // di5.l
    public Object invoke(Object obj) {
        LinkedList<ns0> list;
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        p8 p8Var = this.f22391d;
        String str = p8Var.f22515a;
        StringBuilder sb6 = new StringBuilder("p2p switch resp.isSuccess=");
        sb6.append(fVar != null ? Boolean.valueOf(fVar.b()) : null);
        com.tencent.mm.sdk.platformtools.m2.j(str, sb6.toString(), null);
        byte b16 = fVar != null && fVar.b();
        oh5.f0 f0Var = oh5.f0.f319900a;
        String str2 = p8Var.f22515a;
        if (b16 == true) {
            hf1 hf1Var = (hf1) fVar.f66523d;
            if (hf1Var == null || (list = hf1Var.getList(1)) == null) {
                return null;
            }
            for (ns0 ns0Var : list) {
                if (ns0Var.getInteger(0) == 1) {
                    int integer = ns0Var.getInteger(1);
                    if (integer == 0) {
                        b12 b12Var = (b12) ((zd2.x0) this.f22392e.f209953a.c(zd2.x0.class)).f444317q.getCustom(9);
                        boolean z16 = this.f22393f;
                        if (b12Var != null) {
                            b12Var.set(2, Integer.valueOf(z16 ? 1 : 0));
                        }
                        if (wh0.p.W == null) {
                            wh0.p.W = new wh0.p();
                        }
                        wh0.p pVar = wh0.p.W;
                        kotlin.jvm.internal.o.d(pVar);
                        pVar.c(z16);
                        ei0.v0 v0Var = nc.f334685c;
                        ni0.s sVar = v0Var instanceof ni0.s ? (ni0.s) v0Var : null;
                        if (sVar != null) {
                            sVar.R0();
                        }
                        com.tencent.mm.sdk.platformtools.m2.j(str2, "real success", null);
                    } else {
                        com.tencent.mm.sdk.platformtools.m2.j(str2, "retCode=" + integer, null);
                    }
                }
            }
        } else {
            com.tencent.mm.sdk.platformtools.m2.j(str2, "p2p switch operation failed", null);
        }
        return f0Var;
    }
}
