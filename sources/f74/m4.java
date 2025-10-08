package f74;

import com.tencent.mm.plugin.ting.TingFlutterActivity;

/* loaded from: classes9.dex */
public final class m4 implements p74.b {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ TingFlutterActivity f226839a;

    public m4(TingFlutterActivity tingFlutterActivity) {
        this.f226839a = tingFlutterActivity;
    }

    @Override // p74.b
    public void a() {
        TingFlutterActivity tingFlutterActivity = this.f226839a;
        v4.e("onAnimationCancel switchToSurfaceView", tingFlutterActivity.getC());
        tingFlutterActivity.O6();
    }

    @Override // p74.b
    public void onAnimationEnd() {
        v4.e("onAnimationEnd switchToSurfaceView", this.f226839a.getC());
        ((rd5.t0) rd5.t0.f344539d).B(new l4(this.f226839a));
    }

    @Override // p74.b
    public void onAnimationStart() {
        this.f226839a.P6();
    }
}
