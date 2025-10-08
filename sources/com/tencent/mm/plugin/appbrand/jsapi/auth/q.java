package com.tencent.mm.plugin.appbrand.jsapi.auth;

import kotlin.Result;
import kotlin.ResultKt;

/* loaded from: classes8.dex */
public final class q implements e65.e {

    /* renamed from: a */
    public final /* synthetic */ kotlinx.coroutines.q f75224a;

    public q(kotlinx.coroutines.q qVar) {
        this.f75224a = qVar;
    }

    @Override // e65.e
    public final void a(Object obj) {
        kotlinx.coroutines.q qVar = this.f75224a;
        if (((kotlinx.coroutines.r) qVar).m()) {
            if (obj instanceof com.tencent.mm.plugin.appbrand.networking.p) {
                Result.Companion companion = Result.INSTANCE;
                kotlin.jvm.internal.o.d(obj);
                qVar.resumeWith(Result.m311constructorimpl(ResultKt.createFailure((Throwable) obj)));
            } else if (obj == null) {
                Result.Companion companion2 = Result.INSTANCE;
                qVar.resumeWith(Result.m311constructorimpl(ResultKt.createFailure(new com.tencent.mm.plugin.appbrand.networking.p(com.tencent.mm.plugin.appbrand.networking.o.UNKNOWN, -1, null, null))));
            } else {
                Result.Companion companion3 = Result.INSTANCE;
                qVar.resumeWith(Result.m311constructorimpl(ResultKt.createFailure(new com.tencent.mm.plugin.appbrand.networking.p(com.tencent.mm.plugin.appbrand.networking.o.UNKNOWN, -1, obj.toString(), null))));
            }
        }
    }
}
