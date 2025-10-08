package ki1;

import android.graphics.Bitmap;
import android.widget.ImageView;
import com.tencent.mm.plugin.ball.view.FloatBallBlurView;

/* loaded from: classes13.dex */
public final class g0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FloatBallBlurView f289735d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Bitmap f289736e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g0(FloatBallBlurView floatBallBlurView, Bitmap bitmap) {
        super(0);
        this.f289735d = floatBallBlurView;
        this.f289736e = bitmap;
    }

    @Override // di5.a
    public Object invoke() {
        int i16 = FloatBallBlurView.f88042p;
        FloatBallBlurView floatBallBlurView = this.f289735d;
        floatBallBlurView.getClass();
        StringBuilder sb6 = new StringBuilder("onBlurDone bitmap: ");
        Bitmap bitmap = this.f289736e;
        sb6.append(bitmap);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FloatBallBlurView", sb6.toString(), null);
        if (bitmap == null) {
            ImageView imageView = floatBallBlurView.f88045f;
            if (imageView == null) {
                kotlin.jvm.internal.o.o("mBlurImageView");
                throw null;
            }
            imageView.setImageBitmap(null);
        } else if (bitmap.isRecycled()) {
            ImageView imageView2 = floatBallBlurView.f88045f;
            if (imageView2 == null) {
                kotlin.jvm.internal.o.o("mBlurImageView");
                throw null;
            }
            imageView2.setImageBitmap(null);
        } else {
            ImageView imageView3 = floatBallBlurView.f88045f;
            if (imageView3 == null) {
                kotlin.jvm.internal.o.o("mBlurImageView");
                throw null;
            }
            imageView3.setImageBitmap(bitmap);
            floatBallBlurView.f88051o = false;
            ImageView imageView4 = floatBallBlurView.f88045f;
            if (imageView4 == null) {
                kotlin.jvm.internal.o.o("mBlurImageView");
                throw null;
            }
            if (floatBallBlurView.f88049m && imageView4.getVisibility() != 0) {
                ImageView imageView5 = floatBallBlurView.f88045f;
                if (imageView5 == null) {
                    kotlin.jvm.internal.o.o("mBlurImageView");
                    throw null;
                }
                imageView5.setVisibility(0);
                ImageView imageView6 = floatBallBlurView.f88047h;
                if (imageView6 == null) {
                    kotlin.jvm.internal.o.o("mBottomBlurMask");
                    throw null;
                }
                imageView6.setVisibility(0);
                ImageView imageView7 = floatBallBlurView.f88047h;
                if (imageView7 == null) {
                    kotlin.jvm.internal.o.o("mBottomBlurMask");
                    throw null;
                }
                imageView7.setAlpha(1.0f);
                floatBallBlurView.f();
            }
        }
        return oh5.f0.f319900a;
    }
}
