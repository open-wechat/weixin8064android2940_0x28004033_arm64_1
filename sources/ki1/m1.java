package ki1;

import android.animation.ValueAnimator;
import android.graphics.Point;
import android.view.View;
import android.widget.FrameLayout;
import com.tencent.mm.plugin.ball.view.FloatBallView;

/* loaded from: classes13.dex */
public class m1 implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FrameLayout.LayoutParams f289812d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Point f289813e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Point f289814f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ View f289815g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ FloatBallView f289816h;

    public m1(FloatBallView floatBallView, FrameLayout.LayoutParams layoutParams, Point point, Point point2, View view) {
        this.f289816h = floatBallView;
        this.f289812d = layoutParams;
        this.f289813e = point;
        this.f289814f = point2;
        this.f289815g = view;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public void onAnimationUpdate(ValueAnimator valueAnimator) {
        float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        Point point = this.f289813e;
        int i16 = point.x;
        Point point2 = this.f289814f;
        int iA = ji1.e0.a((int) (i16 + ((point2.x - i16) * fFloatValue)));
        FrameLayout.LayoutParams layoutParams = this.f289812d;
        layoutParams.width = iA;
        layoutParams.height = ji1.e0.a((int) (point.y + (fFloatValue * (point2.y - r0))));
        int i17 = layoutParams.width;
        int i18 = layoutParams.height;
        this.f289816h.Y1.post(new l1(this));
    }
}
