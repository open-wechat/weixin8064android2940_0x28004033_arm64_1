package com.tencent.mm.plugin.appbrand.jsapi.auth;

import kotlin.Result;
import wq4.ds3;
import wq4.yf5;

/* loaded from: classes8.dex */
public final class e1 implements e65.f {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ kotlinx.coroutines.q f74978a;

    public e1(kotlinx.coroutines.q qVar) {
        this.f74978a = qVar;
    }

    @Override // e65.f
    public void a(Object obj) {
        yf5 yf5Var = (yf5) obj;
        kotlinx.coroutines.r rVar = (kotlinx.coroutines.r) this.f74978a;
        if (rVar.m()) {
            Result.Companion companion = Result.INSTANCE;
            if (yf5Var == null) {
                throw new NullPointerException("null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.JSAuthorizeResponse");
            }
            rVar.resumeWith(Result.m311constructorimpl((ds3) yf5Var));
        }
    }
}
