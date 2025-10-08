package eb5;

/* loaded from: classes14.dex */
public final class p {

    /* renamed from: a */
    public final int f220305a;

    /* renamed from: b */
    public final boolean f220306b;

    /* renamed from: c */
    public final boolean f220307c;

    /* renamed from: d */
    public final boolean f220308d;

    /* renamed from: e */
    public final boolean f220309e;

    /* renamed from: f */
    public final boolean f220310f;

    /* renamed from: g */
    public final boolean f220311g;

    /* renamed from: h */
    public final boolean f220312h;

    /* renamed from: i */
    public final boolean f220313i;

    /* renamed from: j */
    public final boolean f220314j;

    /* renamed from: k */
    public final boolean f220315k;

    /* renamed from: l */
    public final boolean f220316l;

    /* renamed from: m */
    public final boolean f220317m;

    /* renamed from: n */
    public final boolean f220318n;

    /* renamed from: o */
    public final boolean f220319o;

    /* renamed from: p */
    public final boolean f220320p;

    /* renamed from: q */
    public final oh5.g f220321q;

    /* JADX WARN: Type inference failed for: r0v1 */
    /* JADX WARN: Type inference failed for: r0v2, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r0v3 */
    public p(int i16) {
        this.f220305a = i16;
        ?? r06 = (i16 & 1) != 0 ? 1 : 0;
        this.f220306b = r06;
        boolean z16 = (i16 & 2) != 0;
        this.f220307c = z16;
        boolean z17 = (i16 & 4) != 0;
        this.f220308d = z17;
        boolean z18 = (i16 & 8) != 0;
        this.f220309e = z18;
        boolean z19 = (i16 & 16) != 0;
        this.f220310f = z19;
        boolean z26 = (i16 & 32) != 0;
        this.f220311g = z26;
        boolean z27 = (i16 & 2048) != 0;
        this.f220312h = z27;
        boolean z28 = (i16 & 64) != 0;
        this.f220313i = z28;
        boolean z29 = (i16 & 128) != 0;
        this.f220314j = z29;
        boolean z36 = (i16 & 256) != 0;
        this.f220315k = z36;
        boolean z37 = (i16 & 512) != 0;
        this.f220316l = z37;
        boolean z38 = (i16 & 1024) != 0;
        this.f220317m = z38;
        int i17 = z16 ? r06 + 1 : r06;
        i17 = z17 ? i17 + 1 : i17;
        i17 = z18 ? i17 + 1 : i17;
        i17 = z19 ? i17 + 1 : i17;
        i17 = z26 ? i17 + 1 : i17;
        i17 = z27 ? i17 + 1 : i17;
        i17 = z28 ? i17 + 1 : i17;
        i17 = z29 ? i17 + 1 : i17;
        i17 = z36 ? i17 + 1 : i17;
        i17 = z37 ? i17 + 1 : i17;
        i17 = z38 ? i17 + 1 : i17;
        this.f220318n = i17 == 0;
        this.f220319o = i17 == 1 && r06 != 0;
        if (i17 != 1 || z16) {
        }
        this.f220320p = i17 == 1 && z17;
        this.f220321q = oh5.h.a(new o(this));
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && p.class == obj.getClass() && this.f220305a == ((p) obj).f220305a;
    }

    public int hashCode() {
        return this.f220305a;
    }

    public String toString() {
        return "ResetParamsDiffResult(" + ((String) ((oh5.n) this.f220321q).getValue()) + ')';
    }
}
