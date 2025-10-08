package com.tencent.mm.plugin.finder.feed;

import android.content.Context;

/* renamed from: com.tencent.mm.plugin.finder.feed.if, reason: invalid class name */
/* loaded from: classes3.dex */
public final class Cif extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ jf f101133d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Cif(jf jfVar) {
        super(0);
        this.f101133d = jfVar;
    }

    @Override // di5.a
    public Object invoke() {
        jf jfVar = this.f101133d;
        int i16 = jfVar.f101200b;
        wa2.k0 k0Var = jfVar.f101212n;
        j10 j10Var = jfVar.f101211m;
        if (i16 == 1) {
            Context context = com.tencent.mm.sdk.platformtools.a3.f181960a;
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            return new sd2.g(context, j10Var, k0Var, 1);
        }
        Context context2 = com.tencent.mm.sdk.platformtools.a3.f181960a;
        kotlin.jvm.internal.o.f(context2, "getContext(...)");
        return new jg(context2, j10Var, k0Var, 0);
    }
}
