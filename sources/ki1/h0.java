package ki1;

import android.graphics.Bitmap;
import com.tencent.mm.plugin.ball.view.FloatBallBlurView;

/* loaded from: classes13.dex */
public final class h0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ FloatBallBlurView f289742d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h0(FloatBallBlurView floatBallBlurView) {
        super(1);
        this.f289742d = floatBallBlurView;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        ah0.v.V(new g0(this.f289742d, (Bitmap) obj));
        return oh5.f0.f319900a;
    }
}
