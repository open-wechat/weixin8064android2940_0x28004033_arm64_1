package com.tencent.mm.plugin.finder.profile.uic;

import android.content.Context;
import android.content.Intent;
import android.view.View;

/* loaded from: classes2.dex */
public final class m1 extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Intent f117111d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f117112e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ View f117113f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m1(Intent intent, long j16, View view) {
        super(2);
        this.f117111d = intent;
        this.f117112e = j16;
        this.f117113f = view;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        Intent intent = (Intent) obj2;
        kotlin.jvm.internal.o.g(intent, "intent");
        Intent intent2 = this.f117111d;
        intent2.putExtra("CURRENT_FEED_ID", this.f117112e);
        intent2.putExtra("LAUNCH_WITH_ANIM", zBooleanValue);
        bv4.m mVarC = bv4.n0.c(dz0.qa.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        Context context = this.f117113f.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        dz0.qa.Se((dz0.qa) mVarC, context, this.f117111d, false, 4, null);
        return oh5.f0.f319900a;
    }
}
