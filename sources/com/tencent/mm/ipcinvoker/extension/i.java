package com.tencent.mm.ipcinvoker.extension;

import com.tencent.mm.ipcinvoker.r;

/* loaded from: classes6.dex */
public class i implements r, xe0.a {

    /* renamed from: d, reason: collision with root package name */
    public final r f64352d;

    /* renamed from: e, reason: collision with root package name */
    public final xe0.a f64353e;

    public i(r rVar) {
        this.f64352d = rVar;
        if (rVar instanceof xe0.a) {
            this.f64353e = (xe0.a) rVar;
        }
    }

    @Override // com.tencent.mm.ipcinvoker.r
    public void a(Object obj) {
        r rVar = this.f64352d;
        if (rVar != null) {
            rVar.a(new XIPCInvoker$WrapperParcelable(null, obj));
        }
    }

    @Override // xe0.a
    public void c(xe0.b bVar) {
        xe0.a aVar = this.f64353e;
        if (aVar == null) {
            return;
        }
        aVar.c(bVar);
    }
}
