package com.tencent.mm.plugin.appbrand.appcache.predownload;

import kotlin.Result;

/* loaded from: classes4.dex */
public final class b implements e65.f {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ kotlinx.coroutines.q f71346a;

    public b(kotlinx.coroutines.q qVar) {
        this.f71346a = qVar;
    }

    @Override // e65.f
    public void a(Object obj) {
        Boolean bool = (Boolean) obj;
        kotlinx.coroutines.r rVar = (kotlinx.coroutines.r) this.f71346a;
        if (rVar.m()) {
            rVar.resumeWith(Result.m311constructorimpl(bool));
        }
    }
}
