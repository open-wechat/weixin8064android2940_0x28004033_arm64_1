package li0;

import kotlin.jvm.internal.o;

/* loaded from: classes3.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public final String f298258a;

    /* renamed from: b, reason: collision with root package name */
    public final float f298259b;

    /* renamed from: c, reason: collision with root package name */
    public final String f298260c;

    /* renamed from: d, reason: collision with root package name */
    public final String f298261d;

    /* renamed from: e, reason: collision with root package name */
    public final float f298262e;

    /* renamed from: f, reason: collision with root package name */
    public final float f298263f;

    /* renamed from: g, reason: collision with root package name */
    public final float f298264g;

    /* renamed from: h, reason: collision with root package name */
    public final float f298265h;

    /* renamed from: i, reason: collision with root package name */
    public final String f298266i;

    /* renamed from: j, reason: collision with root package name */
    public final String f298267j;

    public a(String sdkUserId, float f16, String gestureId, String randomId, float f17, float f18, float f19, float f26, String giftComboId, String giftSoundId) {
        o.g(sdkUserId, "sdkUserId");
        o.g(gestureId, "gestureId");
        o.g(randomId, "randomId");
        o.g(giftComboId, "giftComboId");
        o.g(giftSoundId, "giftSoundId");
        this.f298258a = sdkUserId;
        this.f298259b = f16;
        this.f298260c = gestureId;
        this.f298261d = randomId;
        this.f298262e = f17;
        this.f298263f = f18;
        this.f298264g = f19;
        this.f298265h = f26;
        this.f298266i = giftComboId;
        this.f298267j = giftSoundId;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return o.b(this.f298258a, aVar.f298258a) && Float.compare(this.f298259b, aVar.f298259b) == 0 && o.b(this.f298260c, aVar.f298260c) && o.b(this.f298261d, aVar.f298261d) && Float.compare(this.f298262e, aVar.f298262e) == 0 && Float.compare(this.f298263f, aVar.f298263f) == 0 && Float.compare(this.f298264g, aVar.f298264g) == 0 && Float.compare(this.f298265h, aVar.f298265h) == 0 && o.b(this.f298266i, aVar.f298266i) && o.b(this.f298267j, aVar.f298267j);
    }

    public int hashCode() {
        return (((((((((((((((((this.f298258a.hashCode() * 31) + Float.hashCode(this.f298259b)) * 31) + this.f298260c.hashCode()) * 31) + this.f298261d.hashCode()) * 31) + Float.hashCode(this.f298262e)) * 31) + Float.hashCode(this.f298263f)) * 31) + Float.hashCode(this.f298264g)) * 31) + Float.hashCode(this.f298265h)) * 31) + this.f298266i.hashCode()) * 31) + this.f298267j.hashCode();
    }

    public String toString() {
        return "GestureSei(sdkUserId=" + this.f298258a + ", aspect=" + this.f298259b + ", gestureId=" + this.f298260c + ", randomId=" + this.f298261d + ", transX=" + this.f298262e + ", transY=" + this.f298263f + ", rotation=" + this.f298264g + ", scale=" + this.f298265h + ", giftComboId=" + this.f298266i + ", giftSoundId=" + this.f298267j + ')';
    }
}
