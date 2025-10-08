package kc4;

import android.view.View;
import com.tencent.mm.sdk.platformtools.m2;
import di5.l;
import kotlin.jvm.internal.e0;
import kotlin.jvm.internal.q;
import oh5.f0;

/* loaded from: classes3.dex */
public final class a extends q implements l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b f288392d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ View f288393e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ float f288394f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ e0 f288395g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ float f288396h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ float f288397i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ int f288398m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ float f288399n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ float f288400o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ float f288401p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(b bVar, View view, float f16, e0 e0Var, float f17, float f18, int i16, float f19, float f26, float f27) {
        super(1);
        this.f288392d = bVar;
        this.f288393e = view;
        this.f288394f = f16;
        this.f288395g = e0Var;
        this.f288396h = f17;
        this.f288397i = f18;
        this.f288398m = i16;
        this.f288399n = f19;
        this.f288400o = f26;
        this.f288401p = f27;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        float fFloatValue = ((Number) obj).floatValue();
        this.f288392d.getClass();
        m2.j("MicroMsg.PreviewTransformCalculateHandler", "onDrawerTranslation closePercent:" + fFloatValue, null);
        float f16 = (!Float.isNaN(fFloatValue) && fFloatValue <= 1.0f) ? fFloatValue < 0.0f ? 0.0f : fFloatValue : 1.0f;
        float f17 = this.f288395g.f292774d;
        float f18 = this.f288398m;
        float f19 = this.f288396h;
        float f26 = f19 > 1.0f ? ((f19 - 1.0f) * f16) + 1.0f : f19 < 1.0f ? 1.0f - ((1.0f - f19) * f16) : 1.0f;
        float f27 = this.f288397i;
        float f28 = f27 > 1.0f ? ((f27 - 1.0f) * f16) + 1.0f : f27 < 1.0f ? 1.0f - ((1.0f - f27) * f16) : 1.0f;
        float f29 = this.f288400o + (f18 * f16);
        float f36 = this.f288401p + (f16 * this.f288399n);
        View view = this.f288393e;
        view.setPivotX(this.f288394f);
        view.setPivotY(f17);
        view.setScaleX(f26);
        view.setScaleY(f28);
        view.setTranslationX(f29);
        view.setTranslationY(f36);
        if (fFloatValue == 0.0f) {
            m2.j("MicroMsg.PreviewTransformCalculateHandler", "onDrawerTranslation end", null);
        } else {
            if (fFloatValue == 1.0f) {
                m2.j("MicroMsg.PreviewTransformCalculateHandler", "onDrawerTranslation start", null);
            }
        }
        return f0.f319900a;
    }
}
