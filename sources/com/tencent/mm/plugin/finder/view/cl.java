package com.tencent.mm.plugin.finder.view;

import android.content.Context;
import android.content.Intent;

/* loaded from: classes.dex */
public final class cl extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ w2 f123945d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Context f123946e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f123947f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cl(w2 w2Var, Context context, String str) {
        super(1);
        this.f123945d = w2Var;
        this.f123946e = context;
        this.f123947f = str;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        if (((Boolean) obj).booleanValue()) {
            this.f123945d.h();
            Intent intent = new Intent();
            np2.c.c(this.f123946e, intent);
            intent.addFlags(67108864);
            bv4.m mVarC = bv4.n0.c(com.tencent.mm.plugin.finder.assist.j0.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            dz0.na.F8((dz0.na) mVarC, this.f123946e, this.f123947f, 2, intent, null, null, null, null, 240, null);
        }
        return oh5.f0.f319900a;
    }
}
