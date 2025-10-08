package y62;

import java.util.ArrayList;
import java.util.List;
import wq4.jo1;
import wq4.oo1;

/* loaded from: classes3.dex */
public final class g1 implements ld2.f1 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m1 f430693d;

    public g1(m1 m1Var) {
        this.f430693d = m1Var;
    }

    @Override // ld2.f1
    public void q(ld2.h1 giftType, List appendList) {
        oo1 oo1Var;
        kotlin.jvm.internal.o.g(giftType, "giftType");
        kotlin.jvm.internal.o.g(appendList, "appendList");
        m1 m1Var = this.f430693d;
        if (ah0.v.y(((zd2.v0) m1Var.business(zd2.v0.class)).W1, 524288)) {
            return;
        }
        ArrayList<ld2.g1> arrayList = new ArrayList();
        for (Object obj : appendList) {
            ld2.g1 g1Var = (ld2.g1) obj;
            boolean z16 = false;
            if (g1Var.f297642t) {
                jo1 jo1Var = (jo1) g1Var.f297632g.getCustom(3);
                if (((jo1Var == null || (oo1Var = (oo1) jo1Var.getCustom(23)) == null) ? 0 : oo1Var.getInteger(1)) > 0 && (kotlin.jvm.internal.o.b(g1Var.f297641s, np2.c.e(m1Var.B3())) || kotlin.jvm.internal.o.b(g1Var.f297641s, nt0.w1.s()) || kotlin.jvm.internal.o.b(g1Var.f297641s, ((zd2.v0) m1Var.business(zd2.v0.class)).x4().getString(3)))) {
                    z16 = true;
                }
            }
            if (z16) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(ph5.d0.q(arrayList, 10));
        for (ld2.g1 g1Var2 : arrayList) {
            com.tencent.mm.sdk.platformtools.m2.j(m1Var.f431229m, "batchGifts targetusername:" + g1Var2.f297641s, null);
            arrayList2.add(new n5(o5.f431394e, g1Var2, null));
        }
        com.tencent.mm.sdk.platformtools.m2.j(m1Var.f431229m, "fallingGifts ".concat(ph5.n0.e0(arrayList2, null, null, null, 0, null, f1.f430593d, 31, null)), null);
        r5 r5Var = (r5) m1Var.controller(r5.class);
        if (r5Var != null) {
            r5Var.N3(m1Var.f431229m, arrayList2);
        }
    }

    @Override // ld2.f1
    public void w() {
    }
}
