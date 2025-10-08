package com.tencent.mm.plugin.finder.live.plugin;

import wq4.cu2;
import wq4.cx1;

/* loaded from: classes3.dex */
public final class x70 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ Object f108958d;

    /* renamed from: e */
    public final /* synthetic */ y70 f108959e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x70(Object obj, y70 y70Var) {
        super(0);
        this.f108958d = obj;
        this.f108959e = y70Var;
    }

    @Override // di5.a
    public Object invoke() {
        a80 a80Var;
        Object obj = this.f108958d;
        boolean z16 = obj instanceof qd2.k0;
        y70 y70Var = this.f108959e;
        if (z16) {
            com.tencent.mm.sdk.platformtools.m2.j(y70Var.f109107t, "update coupon " + obj, null);
            y70Var.w1().e((qd2.k0) obj, true);
        } else if (obj instanceof qd2.m0) {
            com.tencent.mm.sdk.platformtools.m2.j(y70Var.f109107t, "update goods  " + obj, null);
            qd2.m0 item = (qd2.m0) obj;
            zk2.m3.f(y70Var.w1(), item.f335606v, true, false, 4, null);
            a80 a80Var2 = (a80) y70Var.W0(a80.class);
            boolean z17 = false;
            if (a80Var2 != null) {
                uk2.h1 h1Var = a80Var2.f105943r;
                if (h1Var != null && h1Var.h().isShowing) {
                    z17 = true;
                }
            }
            if (z17 && (a80Var = (a80) y70Var.W0(a80.class)) != null) {
                cu2 productInfo = item.f335606v;
                kotlin.jvm.internal.o.g(productInfo, "productInfo");
                uk2.h1 h1Var2 = a80Var.f105943r;
                if (h1Var2 != null) {
                    Object objC = ((zd2.c6) h1Var2.f373698f.a(zd2.c6.class)).f443652o.c(new uk2.m0(productInfo));
                    qd2.m0 m0Var = objC instanceof qd2.m0 ? (qd2.m0) objC : null;
                    if (m0Var != null) {
                        m0Var.f335606v.set(53, (cx1) productInfo.getCustom(53));
                        h1Var2.M.Q(-1, m0Var.f335606v, 6);
                    } else {
                        com.tencent.mm.sdk.platformtools.m2.e("Finder.LiveShoppingListPlugin", "onUpdateCountdownAnim for product " + productInfo.getString(1) + " real product not found", null);
                    }
                }
            }
            zk2.m3 m3VarW1 = y70Var.w1();
            m3VarW1.getClass();
            kotlin.jvm.internal.o.g(item, "item");
            StringBuilder sb6 = new StringBuilder("on bubble update, animInfo = ");
            cx1 cx1Var = (cx1) item.f335606v.getCustom(53);
            sb6.append(cx1Var != null ? cx1Var.toJSON() : null);
            com.tencent.mm.sdk.platformtools.m2.j(m3VarW1.f445660h, sb6.toString(), null);
            cx1 cx1Var2 = (cx1) item.f335606v.getCustom(53);
            if (cx1Var2 != null) {
                ((zd2.c6) m3VarW1.f445659g.P0(zd2.c6.class)).f443669w1.put(Long.valueOf(item.f335607w), cx1Var2);
                m3VarW1.A.b(item.f335607w, cx1Var2, "bubble");
            }
        }
        return oh5.f0.f319900a;
    }
}
