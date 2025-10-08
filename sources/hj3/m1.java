package hj3;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import com.tencent.mm.plugin.recordvideo.ui.editor.MMEditorRecordButton;

/* loaded from: classes13.dex */
public class m1 extends AnimatorListenerAdapter {

    /* renamed from: d */
    public final /* synthetic */ AnimatorListenerAdapter f262211d;

    /* renamed from: e */
    public final /* synthetic */ MMEditorRecordButton f262212e;

    public m1(MMEditorRecordButton mMEditorRecordButton, AnimatorListenerAdapter animatorListenerAdapter) {
        this.f262212e = mMEditorRecordButton;
        this.f262211d = animatorListenerAdapter;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        this.f262212e.f146797m = false;
        AnimatorListenerAdapter animatorListenerAdapter = this.f262211d;
        if (animatorListenerAdapter != null) {
            animatorListenerAdapter.onAnimationEnd(animator);
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
        this.f262212e.f146797m = true;
        AnimatorListenerAdapter animatorListenerAdapter = this.f262211d;
        if (animatorListenerAdapter != null) {
            animatorListenerAdapter.onAnimationStart(animator);
        }
    }
}
