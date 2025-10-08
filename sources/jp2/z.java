package jp2;

/* loaded from: classes9.dex */
public final class z {

    /* renamed from: a, reason: collision with root package name */
    public final int f281773a;

    /* renamed from: b, reason: collision with root package name */
    public final int f281774b;

    /* renamed from: c, reason: collision with root package name */
    public final int f281775c;

    /* renamed from: d, reason: collision with root package name */
    public final int f281776d;

    /* renamed from: e, reason: collision with root package name */
    public final int f281777e;

    /* renamed from: f, reason: collision with root package name */
    public final c f281778f;

    public z(int i16, int i17, int i18, int i19, int i26, c cVar) {
        this.f281773a = i16;
        this.f281774b = i17;
        this.f281775c = i18;
        this.f281776d = i19;
        this.f281777e = i26;
        this.f281778f = cVar;
    }

    public static z a(z zVar, int i16, int i17, int i18, int i19, int i26, c cVar, int i27, Object obj) {
        if ((i27 & 1) != 0) {
            i16 = zVar.f281773a;
        }
        if ((i27 & 2) != 0) {
            i17 = zVar.f281774b;
        }
        int i28 = i17;
        if ((i27 & 4) != 0) {
            i18 = zVar.f281775c;
        }
        int i29 = i18;
        if ((i27 & 8) != 0) {
            i19 = zVar.f281776d;
        }
        int i36 = i19;
        if ((i27 & 16) != 0) {
            i26 = zVar.f281777e;
        }
        int i37 = i26;
        if ((i27 & 32) != 0) {
            cVar = zVar.f281778f;
        }
        zVar.getClass();
        return new z(i16, i28, i29, i36, i37, cVar);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof z)) {
            return false;
        }
        z zVar = (z) obj;
        return this.f281773a == zVar.f281773a && this.f281774b == zVar.f281774b && this.f281775c == zVar.f281775c && this.f281776d == zVar.f281776d && this.f281777e == zVar.f281777e && kotlin.jvm.internal.o.b(this.f281778f, zVar.f281778f);
    }

    public int hashCode() {
        int iHashCode = ((((((((Integer.hashCode(this.f281773a) * 31) + Integer.hashCode(this.f281774b)) * 31) + Integer.hashCode(this.f281775c)) * 31) + Integer.hashCode(this.f281776d)) * 31) + Integer.hashCode(this.f281777e)) * 31;
        c cVar = this.f281778f;
        return iHashCode + (cVar == null ? 0 : cVar.hashCode());
    }

    public String toString() {
        return "ProductSubViewConfig(marginTop=" + this.f281773a + ", marginLeft=" + this.f281774b + ", marginRight=" + this.f281775c + ", marginBottom=" + this.f281776d + ", maxWidthPx=" + this.f281777e + ", ext=" + this.f281778f + ')';
    }

    public /* synthetic */ z(int i16, int i17, int i18, int i19, int i26, c cVar, int i27, kotlin.jvm.internal.i iVar) {
        this((i27 & 1) != 0 ? 0 : i16, (i27 & 2) != 0 ? 0 : i17, (i27 & 4) != 0 ? 0 : i18, (i27 & 8) != 0 ? 0 : i19, (i27 & 16) == 0 ? i26 : 0, (i27 & 32) != 0 ? null : cVar);
    }
}
