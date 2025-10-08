package f74;

import com.tencent.mm.plugin.ting.TingFlutterActivity;

/* loaded from: classes9.dex */
public final class o4 implements p74.b {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ TingFlutterActivity f226884a;

    public o4(TingFlutterActivity tingFlutterActivity) {
        this.f226884a = tingFlutterActivity;
    }

    @Override // p74.b
    public void a() {
        TingFlutterActivity.Q6(this.f226884a, true);
    }

    @Override // p74.b
    public void onAnimationEnd() {
        TingFlutterActivity.Q6(this.f226884a, true);
    }

    @Override // p74.b
    public void onAnimationStart() {
        TingFlutterActivity tingFlutterActivity = this.f226884a;
        v4.e("onAnimationStart switchToTextureView", tingFlutterActivity.getC());
        tingFlutterActivity.P6();
    }
}
