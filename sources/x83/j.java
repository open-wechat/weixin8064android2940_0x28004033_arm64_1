package x83;

import android.graphics.Rect;

/* loaded from: classes9.dex */
public final class j implements gw4.a {

    /* renamed from: a */
    public final /* synthetic */ boolean f421498a;

    /* renamed from: b */
    public final /* synthetic */ int f421499b;

    /* renamed from: c */
    public final /* synthetic */ int f421500c;

    /* renamed from: d */
    public final /* synthetic */ float f421501d;

    /* renamed from: e */
    public final /* synthetic */ Rect f421502e;

    /* renamed from: f */
    public final /* synthetic */ o f421503f;

    /* renamed from: g */
    public final /* synthetic */ int f421504g;

    /* renamed from: h */
    public final /* synthetic */ int f421505h;

    /* renamed from: i */
    public final /* synthetic */ int f421506i;

    public j(boolean z16, int i16, int i17, float f16, Rect rect, o oVar, int i18, int i19, int i26) {
        this.f421498a = z16;
        this.f421499b = i16;
        this.f421500c = i17;
        this.f421501d = f16;
        this.f421502e = rect;
        this.f421503f = oVar;
        this.f421504g = i18;
        this.f421505h = i19;
        this.f421506i = i26;
    }

    @Override // gw4.a
    public final void a(float f16) {
        float fHeight;
        float f17;
        float f18;
        boolean z16 = this.f421498a;
        float f19 = 0.0f;
        Rect rect = this.f421502e;
        int i16 = this.f421500c;
        int i17 = this.f421499b;
        float f26 = this.f421501d;
        if (z16) {
            float fWidth = (((i17 * f26) - rect.width()) / 2) * f16 * (1 / f26);
            float f27 = i17 - fWidth;
            fHeight = 0.0f;
            f19 = fWidth;
            f17 = f27;
            f18 = i16 - 0.0f;
        } else {
            f17 = i17;
            fHeight = (((i16 * f26) - rect.height()) / 2) * f16 * (1 / f26);
            f18 = i16 - fHeight;
        }
        o oVar = this.f421503f;
        w83.e eVar = oVar.f421523d;
        if (eVar != null) {
            eVar.setMaskAlpha((int) (255 * f16));
        }
        w83.e eVar2 = oVar.f421523d;
        if (eVar2 != null) {
            eVar2.a(f19, fHeight, f17, f18);
        }
        int i18 = w83.e.f389837u;
        float f28 = (w83.e.f389837u * f16) / f26;
        w83.e eVar3 = oVar.f421523d;
        if (eVar3 != null) {
            eVar3.b(f28, f28, f28, f28, f28, f28, f28, f28);
        }
        w83.e eVar4 = oVar.f421523d;
        if (eVar4 != null) {
            eVar4.setPivotX(this.f421504g);
        }
        w83.e eVar5 = oVar.f421523d;
        if (eVar5 != null) {
            eVar5.setPivotY(this.f421505h);
        }
        w83.e eVar6 = oVar.f421523d;
        if (eVar6 != null) {
            eVar6.setRotate(this.f421506i * f16);
        }
        w83.e eVar7 = oVar.f421523d;
        if (eVar7 != null) {
            eVar7.postInvalidate();
        }
    }
}
