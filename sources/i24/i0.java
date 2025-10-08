package i24;

import android.view.inputmethod.InputMethodManager;
import com.tencent.mm.plugin.story.ui.view.StoryCommentInputView;

/* loaded from: classes4.dex */
public final class i0 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ StoryCommentInputView f266425d;

    public i0(StoryCommentInputView storyCommentInputView) {
        this.f266425d = storyCommentInputView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        StoryCommentInputView storyCommentInputView = this.f266425d;
        InputMethodManager inputMethodManager = (InputMethodManager) storyCommentInputView.getContext().getSystemService("input_method");
        if (inputMethodManager != null) {
            inputMethodManager.showSoftInput(storyCommentInputView.f162049g, 0);
        }
    }
}
