package hj3;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import com.tencent.mm.plugin.recordvideo.ui.editor.MMEditorRecordButton;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes13.dex */
public class q1 extends AnimatorListenerAdapter {

    /* renamed from: d */
    public final /* synthetic */ long f262230d;

    /* renamed from: e */
    public final /* synthetic */ MMEditorRecordButton f262231e;

    public q1(MMEditorRecordButton mMEditorRecordButton, long j16) {
        this.f262231e = mMEditorRecordButton;
        this.f262230d = j16;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        MMEditorRecordButton mMEditorRecordButton = this.f262231e;
        if (mMEditorRecordButton.f146791d <= 0 || this.f262230d > 500 || mMEditorRecordButton.f146796i) {
            if (mMEditorRecordButton.f146796i) {
                mMEditorRecordButton.getClass();
                return;
            } else {
                m2.j("MicroMsg.MMSightRecordButton", "error action up", null);
                mMEditorRecordButton.getClass();
                return;
            }
        }
        m2.j("MicroMsg.MMSightRecordButton", "on Simple Tap, isDispatchSimpleTap: %s, isDispatchLongPress: %s", Boolean.valueOf(mMEditorRecordButton.f146795h), Boolean.valueOf(mMEditorRecordButton.f146796i));
        mMEditorRecordButton.f146795h = true;
        if (mMEditorRecordButton.f146796i) {
            return;
        }
        mMEditorRecordButton.getClass();
    }
}
