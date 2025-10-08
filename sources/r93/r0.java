package r93;

import android.graphics.Rect;

/* loaded from: classes9.dex */
public final class r0 implements gw4.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f343620a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f343621b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ float f343622c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Rect f343623d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ u0 f343624e;

    public r0(int i16, int i17, float f16, Rect rect, u0 u0Var) {
        this.f343620a = i16;
        this.f343621b = i17;
        this.f343622c = f16;
        this.f343623d = rect;
        this.f343624e = u0Var;
    }

    @Override // gw4.a
    public final void a(float f16) {
        float f17 = this.f343620a;
        int i16 = this.f343621b;
        float f18 = this.f343622c;
        float f19 = 1;
        float f26 = f19 - f16;
        float fHeight = (((i16 * f18) - this.f343623d.height()) / 2) * f26 * (f19 / f18);
        float f27 = i16 - fHeight;
        u0 u0Var = this.f343624e;
        t83.a aVar = u0Var.f343631d;
        if (aVar != null) {
            aVar.setMaskAlpha((int) (255 * f26));
        }
        t83.a aVar2 = u0Var.f343631d;
        if (aVar2 != null) {
            aVar2.a(0.0f, fHeight, f17, f27);
        }
        t83.a aVar3 = u0Var.f343631d;
        if (aVar3 != null) {
            int i17 = w83.e.f389837u;
            int i18 = w83.e.f389837u;
            aVar3.b(0.0f, 0.0f, 0.0f, 0.0f, (i18 * f26) / f18, (i18 * f26) / f18, (i18 * f26) / f18, (i18 * f26) / f18);
        }
        t83.a aVar4 = u0Var.f343631d;
        if (aVar4 != null) {
            aVar4.postInvalidate();
        }
    }
}
