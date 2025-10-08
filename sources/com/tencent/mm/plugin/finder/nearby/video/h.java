package com.tencent.mm.plugin.finder.nearby.video;

import com.tencent.mm.sdk.platformtools.m2;
import g32.l3;
import wq4.mo3;

/* loaded from: classes2.dex */
public final class h implements l3 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ j f115260a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ pj0.r f115261b;

    public h(j jVar, pj0.r rVar) {
        this.f115260a = jVar;
        this.f115261b = rVar;
    }

    @Override // g32.l3
    public boolean a(int i16, int i17, String str, mo3 resp) {
        kotlin.jvm.internal.o.g(resp, "resp");
        j jVar = this.f115260a;
        pj0.t tVar = jVar.f115268f;
        pj0.r rVar = this.f115261b;
        if (tVar != null && tVar.f327770f == rVar.f327763h) {
            return false;
        }
        rVar.b(pj0.u.f327774f);
        String tag = jVar.getTAG();
        StringBuilder sb6 = new StringBuilder("[isFetchConsume] executorToken=");
        pj0.t tVar2 = jVar.f115268f;
        sb6.append(tVar2 != null ? Integer.valueOf(tVar2.f327770f) : null);
        sb6.append(" taskToken=");
        sb6.append(rVar.f327763h);
        m2.s(tag, sb6.toString(), null);
        return true;
    }
}
