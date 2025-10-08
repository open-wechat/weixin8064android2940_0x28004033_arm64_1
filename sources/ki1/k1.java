package ki1;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.graphics.Point;
import com.tencent.mm.plugin.ball.model.BallInfo;
import com.tencent.mm.plugin.ball.view.FloatBallView;

/* loaded from: classes13.dex */
public class k1 extends AnimatorListenerAdapter {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ BallInfo f289783d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Point f289784e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Point f289785f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ FloatBallView f289786g;

    public k1(FloatBallView floatBallView, BallInfo ballInfo, Point point, Point point2) {
        this.f289786g = floatBallView;
        this.f289783d = ballInfo;
        this.f289784e = point;
        this.f289785f = point2;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        super.onAnimationEnd(animator);
        BallInfo ballInfo = this.f289783d;
        int i16 = ballInfo.H;
        FloatBallView floatBallView = this.f289786g;
        if (i16 == 512) {
            FloatBallView.d(floatBallView, 1024);
            Point point = floatBallView.I1;
            point.x = 0;
            point.y = 0;
            floatBallView.H1 = floatBallView.E1.N.f247258b;
            ballInfo.f87639i = new Point(floatBallView.H1);
        } else if (i16 == 8) {
            FloatBallView.d(floatBallView, 16);
            Point point2 = floatBallView.I1;
            Point point3 = this.f289784e;
            int i17 = point3.x;
            Point point4 = this.f289785f;
            point2.x = Math.max(0, i17 - point4.x);
            point2.y = Math.max(0, point3.y - point4.y);
            floatBallView.H1 = floatBallView.E1.N.f247258b;
            ballInfo.f87639i = new Point(floatBallView.H1);
        }
        Point point5 = floatBallView.H1;
    }
}
