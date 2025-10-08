package ki1;

import com.tencent.mm.plugin.ball.view.FloatBallBlurView;

/* loaded from: classes13.dex */
public final class m0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ FloatBallBlurView f289810d;

    /* renamed from: e */
    public final /* synthetic */ String f289811e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m0(FloatBallBlurView floatBallBlurView, String str) {
        super(0);
        this.f289810d = floatBallBlurView;
        this.f289811e = str;
    }

    @Override // di5.a
    public Object invoke() {
        FloatBallBlurView floatBallBlurView = this.f289810d;
        String str = this.f289811e;
        floatBallBlurView.e(FloatBallBlurView.a(floatBallBlurView, str), str, false);
        return oh5.f0.f319900a;
    }
}
