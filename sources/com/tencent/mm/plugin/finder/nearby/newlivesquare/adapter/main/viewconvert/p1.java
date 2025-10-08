package com.tencent.mm.plugin.finder.nearby.newlivesquare.adapter.main.viewconvert;

import com.tencent.mm.protocal.protobuf.FinderObject;

/* loaded from: classes2.dex */
public final class p1 implements oj0.c {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ FinderObject f114932a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.h0 f114933b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ vg2.b f114934c;

    public p1(FinderObject finderObject, kotlin.jvm.internal.h0 h0Var, vg2.b bVar) {
        this.f114932a = finderObject;
        this.f114933b = h0Var;
        this.f114934c = bVar;
    }

    @Override // oj0.c
    public void a(sj0.a aVar, mj0.n nVar, rj0.e eVar) {
        StringBuilder sb6 = new StringBuilder("onImageLoadFinish from ");
        sb6.append(eVar != null ? Integer.valueOf(eVar.f346456a) : null);
        sb6.append(" feedId: ");
        sb6.append(ah0.v.t(this.f114932a.getId()));
        sb6.append(" url: ");
        sb6.append((String) this.f114933b.f292782d);
        com.tencent.mm.sdk.platformtools.m2.j("LiveReplayConvert", sb6.toString(), null);
        this.f114934c.f381535s.set(1, Long.valueOf(((int) r3.getLong(1)) | 1));
    }

    @Override // oj0.c
    public void b(sj0.a aVar, mj0.n nVar) {
    }
}
