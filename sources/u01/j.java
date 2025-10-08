package u01;

import kotlin.Result;
import wq4.yf5;

/* loaded from: classes9.dex */
public final class j implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ k f368717a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ kotlinx.coroutines.q f368718b;

    public j(k kVar, kotlinx.coroutines.q qVar) {
        this.f368717a = kVar;
        this.f368718b = qVar;
    }

    @Override // a65.a
    public Object call(Object obj) {
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        gf5.k kVar = new gf5.k();
        kVar.f241471h = this.f368717a.f368722m;
        boolean[] zArr = kVar.f241472i;
        zArr[5] = true;
        kVar.f241468e = fVar.f66521b;
        zArr[2] = true;
        kVar.f241467d = fVar.f66520a;
        zArr[1] = true;
        kVar.f241470g = com.tencent.mm.protobuf.g.b(((yf5) fVar.f66523d).toByteArray());
        zArr[4] = true;
        fVar.f66525f.dead();
        ((kotlinx.coroutines.r) this.f368718b).resumeWith(Result.m311constructorimpl(kVar));
        return oh5.f0.f319900a;
    }
}
