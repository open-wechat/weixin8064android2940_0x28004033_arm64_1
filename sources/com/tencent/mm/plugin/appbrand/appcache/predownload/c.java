package com.tencent.mm.plugin.appbrand.appcache.predownload;

import kotlin.Result;

/* loaded from: classes4.dex */
public final class c implements e65.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ kotlinx.coroutines.q f71350a;

    public c(kotlinx.coroutines.q qVar) {
        this.f71350a = qVar;
    }

    @Override // e65.e
    public final void a(Object obj) {
        kotlinx.coroutines.q qVar = this.f71350a;
        if (((kotlinx.coroutines.r) qVar).m()) {
            Result.Companion companion = Result.INSTANCE;
            qVar.resumeWith(Result.m311constructorimpl(Boolean.FALSE));
        }
    }
}
