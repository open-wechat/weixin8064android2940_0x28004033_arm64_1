package e41;

import ph5.c1;

/* loaded from: classes8.dex */
public final class e0 implements k41.d {

    /* renamed from: a */
    public final /* synthetic */ f0 f218402a;

    /* renamed from: b */
    public final /* synthetic */ int f218403b;

    /* renamed from: c */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.jsapi.l f218404c;

    public e0(String str, f0 f0Var, int i16, com.tencent.mm.plugin.appbrand.jsapi.l lVar) {
        this.f218402a = f0Var;
        this.f218403b = i16;
        this.f218404c = lVar;
    }

    @Override // k41.d
    public final void a(k41.m mVar) {
        Object obj = mVar.f286167d;
        Integer num = obj instanceof Integer ? (Integer) obj : null;
        com.tencent.mm.plugin.appbrand.jsapi.l lVar = this.f218404c;
        int i16 = this.f218403b;
        f0 f0Var = this.f218402a;
        int i17 = mVar.f286164a;
        if (i17 != 0) {
            f51.d dVar = mVar.f286166c;
            String str = mVar.f286165b;
            lVar.a(i16, num != null ? f0Var.p(str, dVar, c1.k(new oh5.l("errCode", Integer.valueOf(i17)))) : f0Var.p(str, dVar, c1.h(new oh5.l("errCode", Integer.valueOf(i17)), new oh5.l("mtu", num))));
        } else if (num != null) {
            m41.a.b(f0Var, i16, lVar, c1.h(new oh5.l("mtu", num)));
        } else {
            m41.a.b(f0Var, i16, lVar, null);
        }
    }
}
