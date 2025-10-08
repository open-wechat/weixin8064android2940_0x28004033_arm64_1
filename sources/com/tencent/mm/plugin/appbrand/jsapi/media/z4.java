package com.tencent.mm.plugin.appbrand.jsapi.media;

/* loaded from: classes8.dex */
public final class z4 implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.jsapi.l f77321a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f77322b;

    public z4(com.tencent.mm.plugin.appbrand.jsapi.l lVar, boolean z16) {
        this.f77321a = lVar;
        this.f77322b = z16;
    }

    @Override // a65.a
    public Object call(Object obj) throws Exception {
        com.tencent.mm.vfs.r6 r6Var = (com.tencent.mm.vfs.r6) obj;
        if (!this.f77321a.isRunning()) {
            e65.u.b().a(new Exception("component not running"));
        } else {
            if (!this.f77322b) {
                return r6Var;
            }
            try {
                return new com.tencent.mm.vfs.r6(p7.e(r6Var.o()));
            } catch (Exception e16) {
                if (vs4.c.a()) {
                    throw e16;
                }
                e65.u.b().a(e16);
            }
        }
        return null;
    }
}
