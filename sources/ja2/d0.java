package ja2;

import com.tencent.mm.sdk.platformtools.m2;
import zd2.d4;

/* loaded from: classes3.dex */
public final class d0 implements i62.f {

    /* renamed from: a */
    public final /* synthetic */ int f278829a;

    /* renamed from: b */
    public final /* synthetic */ h0 f278830b;

    public d0(int i16, h0 h0Var) {
        this.f278829a = i16;
        this.f278830b = h0Var;
    }

    @Override // i62.f
    public void b(int i16, long j16) {
        StringBuilder sb6 = new StringBuilder("set pk mic setting success:");
        int i17 = this.f278829a;
        sb6.append(i17);
        m2.j("FinderLiveMicAnchorWidget", sb6.toString(), null);
        ((d4) this.f278830b.f278839d.a(d4.class)).T.f405540i = i17;
    }

    @Override // i62.f
    public void d(int i16, int i17, String str, int i18) {
        m2.s("FinderLiveMicAnchorWidget", "set pk mic setting fail, errType:" + i16 + " errCode:" + i17, null);
    }
}
