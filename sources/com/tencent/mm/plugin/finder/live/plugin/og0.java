package com.tencent.mm.plugin.finder.live.plugin;

import wq4.su1;

/* loaded from: classes3.dex */
public final class og0 extends kotlin.jvm.internal.q implements di5.q {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ rg0 f107728d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public og0(rg0 rg0Var) {
        super(3);
        this.f107728d = rg0Var;
    }

    @Override // di5.q
    public Object invoke(Object obj, Object obj2, Object obj3) throws Exception {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        String str = (String) obj2;
        gf5.dc0 dc0Var = (gf5.dc0) obj3;
        rg0 rg0Var = this.f107728d;
        if (zBooleanValue) {
            su1 su1Var = rg0Var.f108105v;
            if (su1Var != null) {
                su1Var.set(7, dc0Var != null ? dc0Var.getUrl() : null);
            }
            oc2.k kVar = rg0Var.f108106w;
            if (kVar != null) {
                kVar.f317855h = rg0Var.f108105v;
                kVar.x();
            }
        } else {
            String str2 = rg0Var.f108099p;
            StringBuilder sb6 = new StringBuilder("fetch song url for listenId ");
            su1 su1Var2 = rg0Var.f108105v;
            sb6.append(su1Var2 != null ? su1Var2.getString(9) : null);
            sb6.append(" failed. ErrorMsg ");
            sb6.append(str);
            com.tencent.mm.sdk.platformtools.m2.s(str2, sb6.toString(), null);
        }
        return oh5.f0.f319900a;
    }
}
