package nz1;

import android.view.animation.Animation;
import com.tencent.mm.plugin.facedetect.ui.FaceDetectUI;

/* loaded from: classes13.dex */
public class y implements Animation.AnimationListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ FaceDetectUI f315580a;

    public y(FaceDetectUI faceDetectUI) {
        this.f315580a = faceDetectUI;
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationEnd(Animation animation) {
        int i16 = FaceDetectUI.A;
        this.f315580a.N6();
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationRepeat(Animation animation) {
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationStart(Animation animation) {
    }
}
