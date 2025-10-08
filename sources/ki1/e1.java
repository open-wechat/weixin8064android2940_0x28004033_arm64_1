package ki1;

import com.tencent.mm.plugin.ball.view.FloatBallView;

/* loaded from: classes13.dex */
public class e1 implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FloatBallView f289720d;

    public e1(FloatBallView floatBallView) {
        this.f289720d = floatBallView;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        FloatBallView floatBallView = this.f289720d;
        floatBallView.H0(((floatBallView.getIdleAlpha() - 1.0f) * ((Float) obj).floatValue()) + 1.0f);
        return null;
    }
}
