package com.tencent.mm.plugin.finder.drama.detail;

import com.tencent.mm.sdk.platformtools.m2;
import oh5.f0;
import wq4.hj2;

/* loaded from: classes2.dex */
public final class v extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f99504d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ t f99505e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v(long j16, t tVar) {
        super(1);
        this.f99504d = j16;
        this.f99505e = tVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        hj2 it = (hj2) obj;
        kotlin.jvm.internal.o.g(it, "it");
        StringBuilder sb6 = new StringBuilder("fetch cache success ");
        sb6.append(this.f99504d);
        sb6.append(' ');
        t tVar = this.f99505e;
        sb6.append(tVar.f99501a);
        m2.j("FinderNativeDramaPreloadCachev", sb6.toString(), null);
        tVar.f99502b = it;
        return f0.f319900a;
    }
}
