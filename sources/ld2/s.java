package ld2;

import qb2.fd;
import qb2.id;

/* loaded from: classes3.dex */
public final class s implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ boolean f297784a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ fd f297785b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ tb2.e f297786c;

    public s(boolean z16, fd fdVar, tb2.e eVar) {
        this.f297784a = z16;
        this.f297785b = fdVar;
        this.f297786c = eVar;
    }

    @Override // a65.a
    public Object call(Object obj) {
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        if (fVar.f66520a != 0 || fVar.f66521b != 0) {
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveBoxUtil", "localLikeLog ".concat("cgi failed, revert like op"), null);
            t tVar = t.f297797a;
            boolean z16 = !this.f297784a;
            fd fdVar = this.f297785b;
            tVar.k(z16, (id) fdVar);
            ((zd2.b2) this.f297786c.a(zd2.b2.class)).W3(fdVar);
        }
        return oh5.f0.f319900a;
    }
}
