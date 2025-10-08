package com.tencent.mm.plugin.finder.live.plugin;

import android.content.Context;

/* loaded from: classes3.dex */
public final class sz extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i00 f108323d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ wq4.h40 f108324e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f108325f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sz(i00 i00Var, wq4.h40 h40Var, String str) {
        super(0);
        this.f108323d = i00Var;
        this.f108324e = h40Var;
        this.f108325f = str;
    }

    @Override // di5.a
    public Object invoke() {
        bv4.m mVarC = bv4.n0.c(s00.x0.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        Context context = this.f108323d.f106933m.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        s00.x0.Ib((s00.x0) mVarC, context, this.f108324e, null, this.f108325f, "2", 4, null);
        return oh5.f0.f319900a;
    }
}
