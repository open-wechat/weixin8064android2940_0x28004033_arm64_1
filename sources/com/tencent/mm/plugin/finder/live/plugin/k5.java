package com.tencent.mm.plugin.finder.live.plugin;

import android.content.Context;
import android.content.Intent;

/* loaded from: classes3.dex */
public final class k5 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ o5 f107130d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k5(o5 o5Var) {
        super(1);
        this.f107130d = o5Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        String licenseUrl = (String) obj;
        kotlin.jvm.internal.o.g(licenseUrl, "licenseUrl");
        Intent intent = new Intent();
        intent.putExtra("rawUrl", licenseUrl);
        o5 o5Var = this.f107130d;
        qb2.dd ddVarV0 = o5Var.V0();
        if (ddVarV0 != null) {
            Context context = o5Var.f3734d.getContext();
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            ((qb2.e4) ddVarV0).U(context, intent, null);
        }
        return oh5.f0.f319900a;
    }
}
