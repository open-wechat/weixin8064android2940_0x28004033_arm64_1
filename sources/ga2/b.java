package ga2;

import kotlin.jvm.internal.o;
import wq4.th1;
import wq4.wa1;
import xd2.p;

/* loaded from: classes3.dex */
public final class b extends f {

    /* renamed from: e */
    public final int f236954e;

    /* renamed from: f */
    public final p f236955f;

    /* renamed from: g */
    public final boolean f236956g;

    /* renamed from: h */
    public final int f236957h;

    /* renamed from: i */
    public final wa1 f236958i;

    /* renamed from: m */
    public final boolean f236959m;

    /* renamed from: n */
    public final boolean f236960n;

    /* renamed from: o */
    public final boolean f236961o;

    /* JADX WARN: Illegal instructions before constructor call */
    public b(int i16, th1 th1Var, p pVar, boolean z16, int i17, wa1 wa1Var, boolean z17, boolean z18, boolean z19, int i18, kotlin.jvm.internal.i iVar) {
        th1Var = (i18 & 2) != 0 ? null : th1Var;
        pVar = (i18 & 4) != 0 ? null : pVar;
        z16 = (i18 & 8) != 0 ? false : z16;
        i17 = (i18 & 16) != 0 ? 0 : i17;
        wa1Var = (i18 & 32) != 0 ? null : wa1Var;
        z17 = (i18 & 64) != 0 ? false : z17;
        z18 = (i18 & 128) != 0 ? false : z18;
        z19 = (i18 & 256) != 0 ? false : z19;
        super(th1Var);
        this.f236954e = i16;
        this.f236955f = pVar;
        this.f236956g = z16;
        this.f236957h = i17;
        this.f236958i = wa1Var;
        this.f236959m = z17;
        this.f236960n = z18;
        this.f236961o = z19;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!o.b(b.class, obj != null ? obj.getClass() : null)) {
            return false;
        }
        o.e(obj, "null cannot be cast to non-null type com.tencent.mm.plugin.finder.live.mic.pk.data.FinderLiveMicAnchorWidgetConvertData");
        b bVar = (b) obj;
        return this.f236954e == bVar.f236954e && this.f236956g == bVar.f236956g && this.f236957h == bVar.f236957h && o.b(this.f236958i, bVar.f236958i) && this.f236959m == bVar.f236959m && this.f236960n == bVar.f236960n && this.f236961o == bVar.f236961o;
    }

    @Override // ga2.f, c75.c
    public long getItemId() {
        return this.f236964d != null ? r0.hashCode() : hashCode();
    }

    @Override // ga2.f, c75.c
    public int h() {
        return this.f236954e;
    }

    public int hashCode() {
        return b.class.hashCode();
    }
}
