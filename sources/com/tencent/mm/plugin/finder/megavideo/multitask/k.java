package com.tencent.mm.plugin.finder.megavideo.multitask;

import android.content.Context;
import android.os.Bundle;
import bv4.n0;
import java.util.Map;
import kotlin.jvm.internal.h0;
import kotlin.jvm.internal.q;
import oh5.f0;

/* loaded from: classes2.dex */
public final class k extends q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ Context f113944d;

    /* renamed from: e */
    public final /* synthetic */ Map f113945e;

    /* renamed from: f */
    public final /* synthetic */ Bundle f113946f;

    /* renamed from: g */
    public final /* synthetic */ h0 f113947g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(Context context, Map map, Bundle bundle, h0 h0Var) {
        super(0);
        this.f113944d = context;
        this.f113945e = map;
        this.f113946f = bundle;
        this.f113947g = h0Var;
    }

    @Override // di5.a
    public Object invoke() {
        n00.o oVar = (n00.o) n0.c(n00.o.class);
        Context context = this.f113944d;
        kotlin.jvm.internal.o.f(context, "$context");
        ((qq2.h0) oVar).Pa(context, this.f113945e, false, this.f113946f, null, (String) this.f113947g.f292782d);
        return f0.f319900a;
    }
}
