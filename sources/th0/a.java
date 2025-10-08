package th0;

/* loaded from: classes3.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public final boolean f364363a;

    /* renamed from: b, reason: collision with root package name */
    public final String f364364b;

    /* renamed from: c, reason: collision with root package name */
    public final float f364365c;

    /* renamed from: d, reason: collision with root package name */
    public final String f364366d;

    /* renamed from: e, reason: collision with root package name */
    public final String f364367e;

    /* renamed from: f, reason: collision with root package name */
    public final float f364368f;

    /* renamed from: g, reason: collision with root package name */
    public final float f364369g;

    /* renamed from: h, reason: collision with root package name */
    public final float f364370h;

    /* renamed from: i, reason: collision with root package name */
    public final float f364371i;

    /* renamed from: j, reason: collision with root package name */
    public final String f364372j;

    /* renamed from: k, reason: collision with root package name */
    public final int f364373k;

    public a(boolean z16, String sdkUserId, float f16, String gestureId, String randomId, float f17, float f18, float f19, float f26, String giftComboId, int i16) {
        kotlin.jvm.internal.o.g(sdkUserId, "sdkUserId");
        kotlin.jvm.internal.o.g(gestureId, "gestureId");
        kotlin.jvm.internal.o.g(randomId, "randomId");
        kotlin.jvm.internal.o.g(giftComboId, "giftComboId");
        this.f364363a = z16;
        this.f364364b = sdkUserId;
        this.f364365c = f16;
        this.f364366d = gestureId;
        this.f364367e = randomId;
        this.f364368f = f17;
        this.f364369g = f18;
        this.f364370h = f19;
        this.f364371i = f26;
        this.f364372j = giftComboId;
        this.f364373k = i16;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f364363a == aVar.f364363a && kotlin.jvm.internal.o.b(this.f364364b, aVar.f364364b) && Float.compare(this.f364365c, aVar.f364365c) == 0 && kotlin.jvm.internal.o.b(this.f364366d, aVar.f364366d) && kotlin.jvm.internal.o.b(this.f364367e, aVar.f364367e) && Float.compare(this.f364368f, aVar.f364368f) == 0 && Float.compare(this.f364369g, aVar.f364369g) == 0 && Float.compare(this.f364370h, aVar.f364370h) == 0 && Float.compare(this.f364371i, aVar.f364371i) == 0 && kotlin.jvm.internal.o.b(this.f364372j, aVar.f364372j) && this.f364373k == aVar.f364373k;
    }

    public int hashCode() {
        return (((((((((((((((((((Boolean.hashCode(this.f364363a) * 31) + this.f364364b.hashCode()) * 31) + Float.hashCode(this.f364365c)) * 31) + this.f364366d.hashCode()) * 31) + this.f364367e.hashCode()) * 31) + Float.hashCode(this.f364368f)) * 31) + Float.hashCode(this.f364369g)) * 31) + Float.hashCode(this.f364370h)) * 31) + Float.hashCode(this.f364371i)) * 31) + this.f364372j.hashCode()) * 31) + Integer.hashCode(this.f364373k);
    }

    public String toString() {
        return "GestureSeiData(isSuccess=" + this.f364363a + ", sdkUserId=" + this.f364364b + ", aspect=" + this.f364365c + ", gestureId=" + this.f364366d + ", randomId=" + this.f364367e + ", transX=" + this.f364368f + ", transY=" + this.f364369g + ", rotation=" + this.f364370h + ", scale=" + this.f364371i + ", giftComboId=" + this.f364372j + ", renderMode=" + this.f364373k + ')';
    }
}
