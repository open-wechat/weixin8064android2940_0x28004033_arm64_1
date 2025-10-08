package x83;

import android.graphics.Rect;

/* loaded from: classes9.dex */
public final class a implements gw4.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ float f421467a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f421468b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f421469c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f421470d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ float f421471e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Rect f421472f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ float f421473g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ w83.e f421474h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f421475i;

    /* renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f421476j;

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f421477k;

    public a(float f16, boolean z16, int i16, int i17, float f17, Rect rect, float f18, w83.e eVar, int i18, int i19, int i26) {
        this.f421467a = f16;
        this.f421468b = z16;
        this.f421469c = i16;
        this.f421470d = i17;
        this.f421471e = f17;
        this.f421472f = rect;
        this.f421473g = f18;
        this.f421474h = eVar;
        this.f421475i = i18;
        this.f421476j = i19;
        this.f421477k = i26;
    }

    @Override // gw4.a
    public final void a(float f16) {
        float fHeight;
        float f17;
        float f18;
        float f19 = 1;
        float f26 = this.f421467a;
        float f27 = f26 + ((f19 - f26) * f16);
        boolean z16 = this.f421468b;
        Rect rect = this.f421472f;
        float f28 = 0.0f;
        int i16 = this.f421469c;
        int i17 = this.f421470d;
        float f29 = this.f421471e;
        if (z16) {
            float f36 = i17;
            float fHeight2 = (((i16 * f29) - rect.height()) / 2) * f27 * (f19 / this.f421473g);
            float f37 = i16 - fHeight2;
            fHeight = 0.0f;
            f28 = fHeight2;
            f17 = f37;
            f18 = f36;
        } else {
            f17 = i16;
            fHeight = (((i17 * f29) - rect.height()) / 2) * f27 * (f19 / f29);
            f18 = i17 - fHeight;
        }
        float f38 = this.f421475i;
        w83.e eVar = this.f421474h;
        eVar.setPivotX(f38);
        eVar.setPivotY(this.f421476j);
        eVar.setMaskAlpha((int) (255 * f27));
        eVar.a(f28, fHeight, f17, f18);
        int i18 = w83.e.f389837u;
        float f39 = (w83.e.f389837u * f27) / f29;
        this.f421474h.b(f39, f39, f39, f39, f39, f39, f39, f39);
        eVar.setRotate(this.f421477k * f16);
        eVar.postInvalidate();
    }
}
