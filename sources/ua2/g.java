package ua2;

import android.animation.ValueAnimator;
import android.graphics.Paint;
import com.tencent.mm.plugin.finder.live.mic.voiceroom.wave.RipperAnimateView;
import kotlin.jvm.internal.c0;
import kotlin.jvm.internal.o;
import oh5.f0;
import us4.n;

/* loaded from: classes13.dex */
public final class g implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ float f371656d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f371657e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f371658f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f371659g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ a f371660h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ RipperAnimateView f371661i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ c0 f371662m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ n f371663n;

    public g(float f16, int i16, int i17, int i18, int i19, int i26, a aVar, RipperAnimateView ripperAnimateView, c0 c0Var, n nVar) {
        this.f371656d = f16;
        this.f371657e = i16;
        this.f371658f = i17;
        this.f371659g = i19;
        this.f371660h = aVar;
        this.f371661i = ripperAnimateView;
        this.f371662m = c0Var;
        this.f371663n = nVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator it) {
        o.g(it, "it");
        Object animatedValue = it.getAnimatedValue();
        o.e(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        float f16 = this.f371657e;
        float f17 = this.f371656d - ((int) ((r1 - f16) * fFloatValue));
        int i16 = this.f371658f - ((int) ((r0 - 1) * fFloatValue));
        int i17 = this.f371659g - ((int) ((r0 + 0) * fFloatValue));
        RipperAnimateView ripperAnimateView = this.f371661i;
        d dVar = ripperAnimateView.f105839f;
        if (dVar == null) {
            o.o("initData");
            throw null;
        }
        this.f371660h.b(new d(i16, dVar.f371648b, f17, i17, Paint.Style.STROKE));
        if (fFloatValue > 0.3f) {
            c0 c0Var = this.f371662m;
            if (c0Var.f292771d || !ripperAnimateView.f105842i) {
                return;
            }
            c0Var.f292771d = true;
            this.f371663n.a(f0.f319900a);
        }
    }
}
