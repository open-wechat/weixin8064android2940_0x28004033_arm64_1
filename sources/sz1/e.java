package sz1;

import android.view.animation.AnimationSet;
import android.view.animation.ScaleAnimation;
import android.view.animation.TranslateAnimation;
import com.tencent.mm.plugin.facedetectaction.ui.FaceActionUI;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes13.dex */
public class e implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ j f359797d;

    public e(j jVar) {
        this.f359797d = jVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        FaceActionUI faceActionUI = this.f359797d.f359807a;
        uz1.q qVar = faceActionUI.A;
        if (qVar != null) {
            m2.j("MicroMsg.FaceReflectCam", "stopPreview ,isPreview %s camera:%s", Boolean.valueOf(qVar.f377049q), qVar.f377042g);
            if (qVar.f377042g != null) {
                qVar.f377049q = false;
                qVar.f377042g.l();
                qVar.f377042g.g(null);
                qVar.f377038J.removeCallbacksAndMessages(null);
                com.tencent.mm.plugin.facedetect.model.s.f94498d.c();
            }
        }
        faceActionUI.f94638e.setVisibility(8);
        faceActionUI.f94639f.setVisibility(0);
        TranslateAnimation translateAnimation = new TranslateAnimation(0.0f, 0.0f, 0.0f, faceActionUI.f94647q.getHeight());
        translateAnimation.setDuration(2000L);
        translateAnimation.setRepeatMode(2);
        translateAnimation.setRepeatCount(-1);
        ScaleAnimation scaleAnimation = new ScaleAnimation(0.0f, 1.0f, 1.0f, 1.0f, 1, 0.5f, 1, 0.5f);
        scaleAnimation.setDuration(1000L);
        scaleAnimation.setRepeatMode(2);
        scaleAnimation.setRepeatCount(-1);
        AnimationSet animationSet = new AnimationSet(true);
        animationSet.addAnimation(translateAnimation);
        animationSet.addAnimation(scaleAnimation);
        animationSet.setAnimationListener(new o(faceActionUI));
        animationSet.setRepeatCount(-1);
        faceActionUI.f94649s.startAnimation(animationSet);
    }
}
