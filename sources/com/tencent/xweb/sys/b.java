package com.tencent.xweb.sys;

import s5.e0;

/* loaded from: classes6.dex */
public class b implements zf5.c {

    /* renamed from: a, reason: collision with root package name */
    public final r5.a f204536a;

    /* renamed from: b, reason: collision with root package name */
    public a f204537b;

    /* renamed from: c, reason: collision with root package name */
    public r f204538c;

    public b(r5.a aVar) {
        this.f204536a = aVar;
    }

    @Override // zf5.c
    public zf5.b getCookieManager() {
        a aVar = this.f204537b;
        if (aVar != null) {
            return aVar;
        }
        r5.a aVar2 = this.f204536a;
        if (aVar2 == null) {
            return null;
        }
        s5.t tVar = (s5.t) aVar2;
        if (!e0.f351883g.b()) {
            throw e0.a();
        }
        a aVar3 = new a(tVar.f351892a.getCookieManager());
        this.f204537b = aVar3;
        return aVar3;
    }

    @Override // zf5.c
    public zf5.e getWebStorage() {
        r rVar = this.f204538c;
        if (rVar != null) {
            return rVar;
        }
        r5.a aVar = this.f204536a;
        if (aVar == null) {
            return null;
        }
        s5.t tVar = (s5.t) aVar;
        if (!e0.f351883g.b()) {
            throw e0.a();
        }
        r rVar2 = new r(tVar.f351892a.getWebStorage());
        this.f204538c = rVar2;
        return rVar2;
    }
}
