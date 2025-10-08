package com.tencent.mm.plugin.finder.live.plugin;

import android.content.Context;
import wq4.by3;
import wq4.cy3;
import wq4.yx1;

/* loaded from: classes3.dex */
public final class pr extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ ks f107886d;

    /* renamed from: e */
    public final /* synthetic */ String f107887e;

    /* renamed from: f */
    public final /* synthetic */ String f107888f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pr(ks ksVar, String str, String str2) {
        super(0);
        this.f107886d = ksVar;
        this.f107887e = str;
        this.f107888f = str2;
    }

    @Override // di5.a
    public Object invoke() {
        by3 by3Var;
        ks ksVar = this.f107886d;
        y62.se seVar = (y62.se) ksVar.f107218d.T0(y62.se.class);
        if (seVar != null) {
            seVar.N3(this.f107887e);
        }
        nr nrVar = ksVar.f107218d;
        if (((zd2.b2) nrVar.P0(zd2.b2.class)).f443599u && (by3Var = ((zd2.b2) nrVar.P0(zd2.b2.class)).f443600v) != null && by3Var.getInteger(0) == 4) {
            qb2.d4 d4Var = qb2.d4.f334257a;
            Context context = nrVar.f3734d.getContext();
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            tb2.e eVarS0 = nrVar.S0();
            cy3 cy3Var = (cy3) by3Var.getCustom(4);
            String string = cy3Var != null ? cy3Var.getString(0) : null;
            cy3 cy3Var2 = (cy3) by3Var.getCustom(4);
            int i16 = (int) (cy3Var2 != null ? cy3Var2.getLong(2) : 0L);
            yx1 yx1Var = new yx1();
            yx1Var.set(0, this.f107888f);
            d4Var.e(context, eVarS0, string, 1, i16, null, "", 10, new com.tencent.mm.protobuf.g(yx1Var.toByteArray()), 1, new or(ksVar));
        }
        return oh5.f0.f319900a;
    }
}
