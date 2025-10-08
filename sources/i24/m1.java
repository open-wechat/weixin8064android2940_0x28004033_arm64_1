package i24;

import android.view.inputmethod.InputMethodManager;
import com.tencent.mm.plugin.story.ui.view.StoryMsgInputView;

/* loaded from: classes4.dex */
public final class m1 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ StoryMsgInputView f266440d;

    public m1(StoryMsgInputView storyMsgInputView) {
        this.f266440d = storyMsgInputView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        StoryMsgInputView storyMsgInputView = this.f266440d;
        InputMethodManager inputMethodManager = (InputMethodManager) storyMsgInputView.getContext().getSystemService("input_method");
        if (inputMethodManager != null) {
            inputMethodManager.showSoftInput(storyMsgInputView.f162098g, 0);
        }
    }
}
