package l83;

import android.animation.ValueAnimator;
import android.view.ViewGroup;
import android.widget.RelativeLayout;

/* loaded from: classes12.dex */
public final class m implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ float A;

    /* renamed from: d */
    public final /* synthetic */ p f296631d;

    /* renamed from: e */
    public final /* synthetic */ float f296632e;

    /* renamed from: f */
    public final /* synthetic */ float f296633f;

    /* renamed from: g */
    public final /* synthetic */ float f296634g;

    /* renamed from: h */
    public final /* synthetic */ float f296635h;

    /* renamed from: i */
    public final /* synthetic */ float f296636i;

    /* renamed from: m */
    public final /* synthetic */ float f296637m;

    /* renamed from: n */
    public final /* synthetic */ float f296638n;

    /* renamed from: o */
    public final /* synthetic */ float f296639o;

    /* renamed from: p */
    public final /* synthetic */ float f296640p;

    /* renamed from: q */
    public final /* synthetic */ float f296641q;

    /* renamed from: r */
    public final /* synthetic */ float f296642r;

    /* renamed from: s */
    public final /* synthetic */ float f296643s;

    /* renamed from: t */
    public final /* synthetic */ float f296644t;

    /* renamed from: u */
    public final /* synthetic */ float f296645u;

    /* renamed from: v */
    public final /* synthetic */ float f296646v;

    /* renamed from: w */
    public final /* synthetic */ float f296647w;

    /* renamed from: x */
    public final /* synthetic */ int f296648x;

    /* renamed from: y */
    public final /* synthetic */ int f296649y;

    /* renamed from: z */
    public final /* synthetic */ float f296650z;

    public m(p pVar, float f16, float f17, float f18, float f19, float f26, float f27, float f28, float f29, float f36, float f37, float f38, float f39, float f46, float f47, float f48, float f49, int i16, int i17, float f56, float f57) {
        this.f296631d = pVar;
        this.f296632e = f16;
        this.f296633f = f17;
        this.f296634g = f18;
        this.f296635h = f19;
        this.f296636i = f26;
        this.f296637m = f27;
        this.f296638n = f28;
        this.f296639o = f29;
        this.f296640p = f36;
        this.f296641q = f37;
        this.f296642r = f38;
        this.f296643s = f39;
        this.f296644t = f46;
        this.f296645u = f47;
        this.f296646v = f48;
        this.f296647w = f49;
        this.f296648x = i16;
        this.f296649y = i17;
        this.f296650z = f56;
        this.A = f57;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator it) {
        kotlin.jvm.internal.o.g(it, "it");
        p pVar = this.f296631d;
        pVar.f296655c.setX((it.getAnimatedFraction() * this.f296632e) + this.f296633f);
        pVar.f296655c.setY((it.getAnimatedFraction() * this.f296634g) + this.f296635h);
        pVar.f296656d.setX((it.getAnimatedFraction() * this.f296636i) + this.f296637m);
        pVar.f296656d.setY((it.getAnimatedFraction() * this.f296638n) + this.f296639o);
        pVar.d().setX((it.getAnimatedFraction() * this.f296640p) + this.f296641q);
        pVar.d().setY((it.getAnimatedFraction() * this.f296642r) + this.f296643s);
        pVar.c().setX((it.getAnimatedFraction() * this.f296644t) + this.f296645u);
        pVar.c().setY((it.getAnimatedFraction() * this.f296646v) + this.f296647w);
        ViewGroup.LayoutParams layoutParams = pVar.c().getLayoutParams();
        layoutParams.width = (int) ((it.getAnimatedFraction() * this.f296648x) + this.f296649y);
        pVar.c().setLayoutParams(layoutParams);
        RelativeLayout relativeLayoutC = pVar.c();
        float animatedFraction = it.getAnimatedFraction();
        float f16 = this.f296650z;
        float f17 = this.A;
        relativeLayoutC.setAlpha((animatedFraction * f16) + f17);
        pVar.d().setAlpha((it.getAnimatedFraction() * f16) + f17);
    }
}
