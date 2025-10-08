package com.tencent.mm.plugin.appbrand.jsapi.msgsubscription;

/* loaded from: classes13.dex */
public final class b implements e65.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ww0.b f77463a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ww0.e f77464b;

    public b(ww0.b bVar, ww0.e eVar) {
        this.f77463a = bVar;
        this.f77464b = eVar;
    }

    @Override // e65.e
    public final void a(Object obj) {
        String string = obj != null ? obj.toString() : null;
        ww0.b bVar = this.f77463a;
        if (bVar != null) {
            ((nw0.f) bVar).b(1, -1, string, this.f77464b);
        }
    }
}
