package com.tencent.mm.plugin.appbrand.jsapi.auth;

import android.content.Context;
import com.tencent.mm.plugin.appbrand.jsapi.auth.entity.MMAuthScopeRiskInfo;

/* loaded from: classes8.dex */
public final class r1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ s1 f75237d;

    /* renamed from: e */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.y f75238e;

    /* renamed from: f */
    public final /* synthetic */ MMAuthScopeRiskInfo f75239f;

    /* renamed from: g */
    public final /* synthetic */ kotlinx.coroutines.q f75240g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r1(s1 s1Var, com.tencent.mm.plugin.appbrand.y yVar, MMAuthScopeRiskInfo mMAuthScopeRiskInfo, kotlinx.coroutines.q qVar) {
        super(0);
        this.f75237d = s1Var;
        this.f75238e = yVar;
        this.f75239f = mMAuthScopeRiskInfo;
        this.f75240g = qVar;
    }

    @Override // di5.a
    public Object invoke() {
        f0 f0Var = m0.f75169a;
        s1 s1Var = this.f75237d;
        com.tencent.mm.plugin.appbrand.y yVar = this.f75238e;
        Context contextC = s1Var.c(yVar);
        MMAuthScopeRiskInfo mMAuthScopeRiskInfo = this.f75239f;
        f0Var.a(contextC, mMAuthScopeRiskInfo.f74989f, mMAuthScopeRiskInfo.f74991h, mMAuthScopeRiskInfo.f74990g, l0.f75159a.a(s1Var.c(yVar), mMAuthScopeRiskInfo), new q1(this.f75240g));
        return oh5.f0.f319900a;
    }
}
