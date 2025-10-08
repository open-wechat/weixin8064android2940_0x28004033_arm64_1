package ji1;

import com.tencent.mm.R;
import com.tencent.mm.plugin.ball.model.BallInfo;
import com.tencent.mm.plugin.ball.view.FloatBallBlurView;
import com.tencent.mm.sdk.platformtools.a3;

/* loaded from: classes13.dex */
public abstract class b {

    /* renamed from: a, reason: collision with root package name */
    public static final int f280140a = is4.a.f(a3.f181960a, R.dimen.f37326a00);

    /* renamed from: b, reason: collision with root package name */
    public static final int f280141b = is4.a.f(a3.f181960a, R.dimen.f37325zz);

    public static final void a(BallInfo.BallBlurInfo blurInfo, FloatBallBlurView floatBallBlurView) {
        kotlin.jvm.internal.o.g(blurInfo, "blurInfo");
        if (floatBallBlurView != null) {
            floatBallBlurView.setBottomMaskColor(blurInfo.f87656f);
            String str = blurInfo.f87654d;
            if (str == null || str.length() == 0) {
                floatBallBlurView.setBitmap(blurInfo.f87655e);
            } else {
                floatBallBlurView.setImageUrl(blurInfo.f87654d);
            }
        }
    }
}
