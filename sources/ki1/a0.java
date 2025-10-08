package ki1;

import com.tencent.mm.plugin.ball.view.FloatBackgroundView;

/* loaded from: classes13.dex */
public final class a0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FloatBackgroundView f289687d;

    public a0(FloatBackgroundView floatBackgroundView) {
        this.f289687d = floatBackgroundView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        FloatBackgroundView floatBackgroundView = this.f289687d;
        floatBackgroundView.setVisibility(8);
        floatBackgroundView.f88024f = false;
    }
}
