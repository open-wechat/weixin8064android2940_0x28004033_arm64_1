package com.tencent.mm.plugin.finder.profile.uic;

import android.content.Context;
import android.content.Intent;
import android.view.View;

/* loaded from: classes2.dex */
public final class n1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Intent f117141d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f117142e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ View f117143f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n1(Intent intent, long j16, View view) {
        super(0);
        this.f117141d = intent;
        this.f117142e = j16;
        this.f117143f = view;
    }

    @Override // di5.a
    public Object invoke() {
        Intent intent = this.f117141d;
        intent.putExtra("CURRENT_FEED_ID", this.f117142e);
        intent.putExtra("LAUNCH_WITH_ANIM", true);
        bv4.m mVarC = bv4.n0.c(dz0.qa.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        Context context = this.f117143f.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        dz0.qa.Se((dz0.qa) mVarC, context, this.f117141d, false, 4, null);
        return oh5.f0.f319900a;
    }
}
