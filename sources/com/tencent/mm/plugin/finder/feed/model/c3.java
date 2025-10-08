package com.tencent.mm.plugin.finder.feed.model;

import wq4.mo3;

/* loaded from: classes2.dex */
public final class c3 implements g32.l3 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ e3 f101880a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ pj0.r f101881b;

    public c3(e3 e3Var, pj0.r rVar) {
        this.f101880a = e3Var;
        this.f101881b = rVar;
    }

    @Override // g32.l3
    public boolean a(int i16, int i17, String str, mo3 resp) {
        kotlin.jvm.internal.o.g(resp, "resp");
        e3 e3Var = this.f101880a;
        pj0.t tVar = e3Var.f101951d;
        pj0.r rVar = this.f101881b;
        if (tVar != null && tVar.f327770f == rVar.f327763h) {
            return false;
        }
        rVar.b(pj0.u.f327774f);
        String tag = e3Var.getTAG();
        StringBuilder sb6 = new StringBuilder("[isFetchConsume] executorToken=");
        pj0.t tVar2 = e3Var.f101951d;
        sb6.append(tVar2 != null ? Integer.valueOf(tVar2.f327770f) : null);
        sb6.append(" taskToken=");
        sb6.append(rVar.f327763h);
        com.tencent.mm.sdk.platformtools.m2.s(tag, sb6.toString(), null);
        return true;
    }
}
