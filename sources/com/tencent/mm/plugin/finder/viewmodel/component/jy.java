package com.tencent.mm.plugin.finder.viewmodel.component;

/* loaded from: classes8.dex */
public final class jy implements v21.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ qy f126820a;

    public jy(qy qyVar) {
        this.f126820a = qyVar;
    }

    @Override // v21.a
    public void a(w21.e eVar) {
        StringBuilder sb6 = new StringBuilder("stop fail ");
        sb6.append(eVar != null ? Integer.valueOf(eVar.f388634c) : null);
        com.tencent.mm.sdk.platformtools.m2.e("FinderProjectionScreenUIC", sb6.toString(), null);
        ah0.v.V(new iy(this.f126820a));
    }

    @Override // v21.a
    public void b(w21.e eVar) {
        com.tencent.mm.sdk.platformtools.m2.j("FinderProjectionScreenUIC", "stop success", null);
        qy qyVar = this.f126820a;
        t21.h hVar = qyVar.f127555w;
        if (hVar != null) {
            hVar.f360321e.f360333a = t21.j.Stopped;
        }
        if (hVar != null) {
            hVar.h();
        }
        t21.h hVar2 = qyVar.f127555w;
        if (hVar2 != null) {
            hVar2.i();
        }
        t21.h hVar3 = qyVar.f127555w;
        if (hVar3 != null) {
            hVar3.f360324h = null;
        }
        ah0.v.V(new sx(hVar3, qyVar, true));
        qyVar.f127555w = null;
        qyVar.f127556x = 0L;
    }
}
