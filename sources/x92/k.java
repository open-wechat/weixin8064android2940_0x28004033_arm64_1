package x92;

import com.tencent.mm.sdk.platformtools.m2;
import zd2.d4;

/* loaded from: classes3.dex */
public final class k implements i62.f {

    /* renamed from: a */
    public final /* synthetic */ l f421603a;

    public k(l lVar) {
        this.f421603a = lVar;
    }

    @Override // i62.f
    public void b(int i16, long j16) {
        l lVar = this.f421603a;
        m2.j(lVar.f421591m, "set mic setting success micSettingFlag:" + j16, null);
        ((d4) lVar.f421589h.m().a(d4.class)).T.f405535d = j16;
        ((d4) lVar.f421589h.m().a(d4.class)).T.f405537f = lVar.B.f433045u;
    }

    @Override // i62.f
    public void d(int i16, int i17, String str, int i18) {
        m2.j(this.f421603a.f421591m, "set mic setting fail, errType:" + i16 + " errCode:" + i17, null);
    }
}
