package xd2;

import wq4.tr1;

/* loaded from: classes3.dex */
public final class x {

    /* renamed from: a, reason: collision with root package name */
    public int f422775a;

    /* renamed from: b, reason: collision with root package name */
    public int f422776b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f422777c;

    /* renamed from: d, reason: collision with root package name */
    public tr1 f422778d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f422779e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f422780f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f422781g;

    public x(int i16, int i17, boolean z16, tr1 tr1Var, boolean z17, boolean z18, boolean z19, int i18, kotlin.jvm.internal.i iVar) {
        i16 = (i18 & 1) != 0 ? 0 : i16;
        i17 = (i18 & 2) != 0 ? -1 : i17;
        z16 = (i18 & 4) != 0 ? false : z16;
        tr1Var = (i18 & 8) != 0 ? null : tr1Var;
        z17 = (i18 & 16) != 0 ? false : z17;
        z18 = (i18 & 32) != 0 ? false : z18;
        z19 = (i18 & 64) != 0 ? false : z19;
        this.f422775a = i16;
        this.f422776b = i17;
        this.f422777c = z16;
        this.f422778d = tr1Var;
        this.f422779e = z17;
        this.f422780f = z18;
        this.f422781g = z19;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof x)) {
            return false;
        }
        x xVar = (x) obj;
        return this.f422775a == xVar.f422775a && this.f422776b == xVar.f422776b && this.f422777c == xVar.f422777c && kotlin.jvm.internal.o.b(this.f422778d, xVar.f422778d) && this.f422779e == xVar.f422779e && this.f422780f == xVar.f422780f && this.f422781g == xVar.f422781g;
    }

    public int hashCode() {
        int iHashCode = ((((Integer.hashCode(this.f422775a) * 31) + Integer.hashCode(this.f422776b)) * 31) + Boolean.hashCode(this.f422777c)) * 31;
        tr1 tr1Var = this.f422778d;
        return ((((((iHashCode + (tr1Var == null ? 0 : tr1Var.hashCode())) * 31) + Boolean.hashCode(this.f422779e)) * 31) + Boolean.hashCode(this.f422780f)) * 31) + Boolean.hashCode(this.f422781g);
    }

    public String toString() {
        StringBuilder sb6 = new StringBuilder("localStatus:");
        sb6.append(this.f422775a);
        sb6.append(",localRemainTime:");
        sb6.append(this.f422776b);
        sb6.append(",haveLottering:");
        sb6.append(this.f422777c);
        sb6.append(", lotteryInfo:");
        Object obj = this.f422778d;
        if (obj == null) {
            obj = "";
        }
        sb6.append(ah0.b0.g(obj));
        sb6.append(",lastDoneLottery:");
        sb6.append(this.f422779e);
        sb6.append(",cardShowing:");
        sb6.append(this.f422780f);
        sb6.append(",bubbleFinsh:");
        sb6.append(this.f422781g);
        return sb6.toString();
    }
}
