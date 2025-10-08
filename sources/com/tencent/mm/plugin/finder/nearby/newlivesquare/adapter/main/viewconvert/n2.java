package com.tencent.mm.plugin.finder.nearby.newlivesquare.adapter.main.viewconvert;

import com.tencent.mm.protocal.protobuf.FinderObject;

/* loaded from: classes2.dex */
public final class n2 implements oj0.c {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ boolean f114902a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ FinderObject f114903b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f114904c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ vg2.b f114905d;

    public n2(boolean z16, FinderObject finderObject, String str, vg2.b bVar) {
        this.f114902a = z16;
        this.f114903b = finderObject;
        this.f114904c = str;
        this.f114905d = bVar;
    }

    @Override // oj0.c
    public void a(sj0.a aVar, mj0.n nVar, rj0.e eVar) {
        if (this.f114902a) {
            StringBuilder sb6 = new StringBuilder("onImageLoadFinish from ");
            sb6.append(eVar != null ? Integer.valueOf(eVar.f346456a) : null);
            sb6.append(" feedId: ");
            sb6.append(ah0.v.t(this.f114903b.getId()));
            sb6.append(" url: ");
            sb6.append(this.f114904c);
            com.tencent.mm.sdk.platformtools.m2.j("Finder.LivingConvert", sb6.toString(), null);
            this.f114905d.f381535s.set(1, Long.valueOf(((int) r3.getLong(1)) | 1));
        }
    }

    @Override // oj0.c
    public void b(sj0.a aVar, mj0.n nVar) {
    }
}
