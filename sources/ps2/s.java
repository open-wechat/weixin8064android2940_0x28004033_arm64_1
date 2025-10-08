package ps2;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes7.dex */
public final class s implements a65.a {

    /* renamed from: a */
    public final /* synthetic */ t f330554a;

    public s(t tVar) {
        this.f330554a = tVar;
    }

    @Override // a65.a
    public Object call(Object obj) {
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        t tVar = this.f330554a;
        m2.j(tVar.f330555d, "OnPreSearchSceneEnd " + fVar.f66520a + ' ' + fVar.f66521b + ' ' + fVar.f66522c + " pardusCacheExpireTime:" + tVar.f330557f, null);
        return oh5.f0.f319900a;
    }
}
