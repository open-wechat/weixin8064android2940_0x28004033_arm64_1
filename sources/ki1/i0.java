package ki1;

import android.widget.ImageView;
import com.tencent.mm.plugin.ball.view.FloatBallBlurView;

/* loaded from: classes13.dex */
public final class i0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FloatBallBlurView f289752d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i0(FloatBallBlurView floatBallBlurView) {
        super(0);
        this.f289752d = floatBallBlurView;
    }

    @Override // di5.a
    public Object invoke() {
        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.FloatBallBlurView", "onLoadImageFailed", null);
        FloatBallBlurView floatBallBlurView = this.f289752d;
        floatBallBlurView.f88051o = true;
        ImageView imageView = floatBallBlurView.f88045f;
        if (imageView == null) {
            kotlin.jvm.internal.o.o("mBlurImageView");
            throw null;
        }
        imageView.setImageBitmap(null);
        ImageView imageView2 = floatBallBlurView.f88046g;
        if (imageView2 == null) {
            kotlin.jvm.internal.o.o("mTopBlurMask");
            throw null;
        }
        imageView2.setAlpha(0.0f);
        if (floatBallBlurView.f88050n != null) {
            ImageView imageView3 = floatBallBlurView.f88047h;
            if (imageView3 == null) {
                kotlin.jvm.internal.o.o("mBottomBlurMask");
                throw null;
            }
            imageView3.setAlpha(1.0f);
            ImageView imageView4 = floatBallBlurView.f88047h;
            if (imageView4 == null) {
                kotlin.jvm.internal.o.o("mBottomBlurMask");
                throw null;
            }
            Integer num = floatBallBlurView.f88050n;
            kotlin.jvm.internal.o.d(num);
            imageView4.setBackgroundColor(num.intValue());
        } else {
            ImageView imageView5 = floatBallBlurView.f88047h;
            if (imageView5 == null) {
                kotlin.jvm.internal.o.o("mBottomBlurMask");
                throw null;
            }
            imageView5.setAlpha(0.0f);
            ImageView imageView6 = floatBallBlurView.f88047h;
            if (imageView6 == null) {
                kotlin.jvm.internal.o.o("mBottomBlurMask");
                throw null;
            }
            imageView6.setBackgroundColor(floatBallBlurView.getDefaultBottomMaskColor());
        }
        return oh5.f0.f319900a;
    }
}
