package com.tencent.mm.plugin.expansions;

import java.util.concurrent.ExecutorService;

/* loaded from: classes15.dex */
public class p implements o0.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.ipcinvoker.r f94226a;

    public p(t tVar, com.tencent.mm.ipcinvoker.r rVar) {
        this.f94226a = rVar;
    }

    @Override // o0.a
    public Object apply(Object obj) {
        o oVar = new o(this, (Boolean) obj);
        ExecutorService executorService = i6.m.f267158f;
        i6.n nVar = new i6.n();
        try {
            executorService.execute(new i6.l(null, nVar, oVar));
        } catch (Exception e16) {
            nVar.a(new i6.i(e16));
        }
        return null;
    }
}
