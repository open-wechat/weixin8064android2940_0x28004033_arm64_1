package i24;

import android.text.Editable;
import android.text.TextWatcher;
import com.tencent.mm.plugin.story.ui.view.StoryCommentInputView;

/* loaded from: classes4.dex */
public final class b0 implements TextWatcher {

    /* renamed from: d */
    public final /* synthetic */ StoryCommentInputView f266378d;

    public b0(StoryCommentInputView storyCommentInputView) {
        this.f266378d = storyCommentInputView;
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
        StoryCommentInputView storyCommentInputView = this.f266378d;
        if (editable == null) {
            storyCommentInputView.f162062w = false;
            storyCommentInputView.f162052m.setVisibility(8);
            return;
        }
        int length = editable.length();
        int i16 = 60 - length;
        storyCommentInputView.f162062w = (editable.length() > 0) && i16 >= 0 && storyCommentInputView.f162049g.getLineCount() <= 10;
        if (length < 55) {
            storyCommentInputView.f162052m.setVisibility(8);
            return;
        }
        storyCommentInputView.f162052m.setVisibility(0);
        storyCommentInputView.f162052m.setText(String.valueOf(i16));
        if (i16 >= 0) {
            storyCommentInputView.f162052m.setTextColor(storyCommentInputView.f162063x);
        } else {
            storyCommentInputView.f162052m.setTextColor(storyCommentInputView.f162064y);
        }
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
    }
}
