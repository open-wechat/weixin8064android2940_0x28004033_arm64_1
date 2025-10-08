package i24;

import android.text.Editable;
import android.text.TextWatcher;
import com.tencent.mm.plugin.story.ui.view.StoryMsgInputView;

/* loaded from: classes4.dex */
public final class h1 implements TextWatcher {

    /* renamed from: d */
    public final /* synthetic */ StoryMsgInputView f266414d;

    public h1(StoryMsgInputView storyMsgInputView) {
        this.f266414d = storyMsgInputView;
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
        StoryMsgInputView storyMsgInputView = this.f266414d;
        if (editable == null) {
            storyMsgInputView.f162107s = false;
            storyMsgInputView.f162100i.setVisibility(8);
            return;
        }
        int length = editable.length();
        int i16 = 60 - length;
        storyMsgInputView.f162107s = (editable.length() > 0) && i16 >= 0 && storyMsgInputView.f162098g.getLineCount() <= 10;
        if (length < 55) {
            storyMsgInputView.f162100i.setVisibility(8);
            return;
        }
        storyMsgInputView.f162100i.setVisibility(0);
        storyMsgInputView.f162100i.setText(String.valueOf(i16));
        if (i16 >= 0) {
            storyMsgInputView.f162100i.setTextColor(storyMsgInputView.f162108t);
        } else {
            storyMsgInputView.f162100i.setTextColor(storyMsgInputView.f162109u);
        }
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
    }
}
