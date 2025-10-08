package com.tencent.mm.plugin.appbrand.jsapi.auth;

import kotlin.Result;
import wq4.bs3;
import wq4.yf5;

/* loaded from: classes8.dex */
public final class f1 implements e65.f {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ kotlinx.coroutines.q f75071a;

    public f1(kotlinx.coroutines.q qVar) {
        this.f75071a = qVar;
    }

    @Override // e65.f
    public void a(Object obj) {
        yf5 yf5Var = (yf5) obj;
        kotlinx.coroutines.r rVar = (kotlinx.coroutines.r) this.f75071a;
        if (rVar.m()) {
            Result.Companion companion = Result.INSTANCE;
            if (yf5Var == null) {
                throw new NullPointerException("null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.JSAuthorizeConfirmResponse");
            }
            rVar.resumeWith(Result.m311constructorimpl((bs3) yf5Var));
        }
    }
}
