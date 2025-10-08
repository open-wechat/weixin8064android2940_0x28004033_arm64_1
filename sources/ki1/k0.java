package ki1;

import android.graphics.Bitmap;
import android.view.View;
import com.tencent.mm.plugin.ball.view.FloatBallBlurView;

/* loaded from: classes13.dex */
public final class k0 implements qa0.v {

    /* renamed from: a */
    public final /* synthetic */ FloatBallBlurView f289782a;

    public k0(FloatBallBlurView floatBallBlurView) {
        this.f289782a = floatBallBlurView;
    }

    @Override // qa0.v
    public void a(String str, View view, Bitmap bitmap, boolean z16) {
        FloatBallBlurView floatBallBlurView = this.f289782a;
        floatBallBlurView.e(bitmap, floatBallBlurView.f88048i, true);
    }
}
