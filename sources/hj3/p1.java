package hj3;

import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.view.ViewPropertyAnimator;
import com.tencent.mm.plugin.recordvideo.ui.editor.MMEditorRecordButton;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes13.dex */
public class p1 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ MMEditorRecordButton f262227d;

    public p1(MMEditorRecordButton mMEditorRecordButton) {
        this.f262227d = mMEditorRecordButton;
    }

    @Override // java.lang.Runnable
    public void run() {
        MMEditorRecordButton mMEditorRecordButton = this.f262227d;
        m2.j("MicroMsg.MMSightRecordButton", "startTransition, isDown: %s", Boolean.valueOf(mMEditorRecordButton.f146801q));
        if (mMEditorRecordButton.f146801q) {
            mMEditorRecordButton.f146797m = true;
            ViewPropertyAnimator viewPropertyAnimator = mMEditorRecordButton.f146798n;
            if (viewPropertyAnimator != null) {
                viewPropertyAnimator.cancel();
                mMEditorRecordButton.f146798n = null;
            }
            ViewPropertyAnimator viewPropertyAnimatorAnimate = mMEditorRecordButton.f146793f.animate();
            float f16 = MMEditorRecordButton.C;
            ViewPropertyAnimator viewPropertyAnimatorScaleY = viewPropertyAnimatorAnimate.scaleX(f16).scaleY(f16);
            mMEditorRecordButton.f146798n = viewPropertyAnimatorScaleY;
            viewPropertyAnimatorScaleY.setDuration(150L).start();
            if (mMEditorRecordButton.f146803s != mMEditorRecordButton.f146802r) {
                ValueAnimator valueAnimator = mMEditorRecordButton.f146799o;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                }
                ObjectAnimator objectAnimatorOfArgb = ObjectAnimator.ofArgb(mMEditorRecordButton.f146805u, "color", mMEditorRecordButton.f146802r, mMEditorRecordButton.f146803s);
                mMEditorRecordButton.f146799o = objectAnimatorOfArgb;
                objectAnimatorOfArgb.setDuration(150L);
                mMEditorRecordButton.f146799o.start();
            }
        }
    }
}
