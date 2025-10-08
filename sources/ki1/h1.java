package ki1;

import com.tencent.mm.plugin.ball.view.FloatBallView;

/* loaded from: classes13.dex */
public class h1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ float f289743d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ FloatBallView f289744e;

    public h1(FloatBallView floatBallView, float f16) {
        this.f289744e = floatBallView;
        this.f289743d = f16;
    }

    @Override // java.lang.Runnable
    public void run() {
        float f16 = this.f289743d;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FloatBallView", "setFloatBallAlpha when animation ends, alpha:%s", Float.valueOf(f16));
        this.f289744e.setFloatBallAlphaInternal(f16);
    }
}
