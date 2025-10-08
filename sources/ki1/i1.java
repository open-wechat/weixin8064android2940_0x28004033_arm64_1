package ki1;

import android.animation.ValueAnimator;
import com.tencent.mm.plugin.ball.view.FloatBallView;

/* loaded from: classes13.dex */
public class i1 implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f289753d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f289754e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f289755f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f289756g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ boolean f289757h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ boolean f289758i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ boolean f289759m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ boolean f289760n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ boolean f289761o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ float f289762p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ float f289763q;

    /* renamed from: r, reason: collision with root package name */
    public final /* synthetic */ FloatBallView f289764r;

    public i1(FloatBallView floatBallView, int i16, int i17, int i18, int i19, boolean z16, boolean z17, boolean z18, boolean z19, boolean z26, float f16, float f17) {
        this.f289764r = floatBallView;
        this.f289753d = i16;
        this.f289754e = i17;
        this.f289755f = i18;
        this.f289756g = i19;
        this.f289757h = z16;
        this.f289758i = z17;
        this.f289759m = z18;
        this.f289760n = z19;
        this.f289761o = z26;
        this.f289762p = f16;
        this.f289763q = f17;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public void onAnimationUpdate(ValueAnimator valueAnimator) {
        float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        float f16 = this.f289754e;
        int i16 = this.f289753d;
        float f17 = i16;
        int i17 = ((int) (((f16 * 1.0f) - f17) * fFloatValue)) + i16;
        int i18 = this.f289755f;
        int i19 = ((int) (((this.f289756g * 1.0f) - i18) * fFloatValue)) + i18;
        FloatBallView floatBallView = this.f289764r;
        boolean z16 = this.f289757h;
        if (z16) {
            int i26 = FloatBallView.f88097n2;
            floatBallView.I0(floatBallView.Z(i17), i17, i19, false, false);
        }
        this.f289764r.z0(i17, i19, false, false, true, this.f289758i);
        if (this.f289759m && !floatBallView.f88121g2 && fFloatValue > 0.5f) {
            boolean z17 = this.f289760n;
            if (z17 && floatBallView.K != 0) {
                floatBallView.K = 0;
                floatBallView.f88110J.setRotation(0);
            } else if (!z17 && floatBallView.K != 180) {
                floatBallView.K = 180;
                floatBallView.f88110J.setRotation(180);
            }
        }
        if (!this.f289761o || z16) {
            return;
        }
        float f18 = i17;
        floatBallView.getClass();
        Boolean bool = ji1.w.f280213a;
        float fMax = Math.max(0.0f, Math.min(1.0f, (f18 - f17) / (f16 - f17)));
        float f19 = this.f289763q;
        float f26 = this.f289762p;
        floatBallView.Y0(f26 + (fMax * (f19 - f26)));
    }
}
