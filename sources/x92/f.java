package x92;

import com.tencent.mm.sdk.platformtools.m2;
import zd2.d4;

/* loaded from: classes3.dex */
public final class f implements i62.f {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ h f421587a;

    public f(h hVar) {
        this.f421587a = hVar;
    }

    @Override // i62.f
    public void b(int i16, long j16) {
        h hVar = this.f421587a;
        m2.j(hVar.f421591m, "set mic setting success micSettingFlag:" + j16, null);
        ((d4) hVar.f421589h.m().a(d4.class)).T.f405535d = j16;
    }

    @Override // i62.f
    public void d(int i16, int i17, String str, int i18) {
        m2.j(this.f421587a.f421591m, "set mic setting fail, errType:" + i16 + " errCode:" + i17, null);
    }
}
