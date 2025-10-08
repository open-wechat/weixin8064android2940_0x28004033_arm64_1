package ki1;

import com.tencent.mm.R;
import com.tencent.mm.plugin.ball.view.FloatBallBlurView;

/* loaded from: classes7.dex */
public final class f0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ FloatBallBlurView f289728d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f0(FloatBallBlurView floatBallBlurView) {
        super(0);
        this.f289728d = floatBallBlurView;
    }

    @Override // di5.a
    public Object invoke() {
        return Integer.valueOf(this.f289728d.getResources().getColor(R.color.k));
    }
}
