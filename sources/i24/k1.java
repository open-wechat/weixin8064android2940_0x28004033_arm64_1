package i24;

import android.text.Editable;
import android.view.KeyEvent;
import android.widget.TextView;
import com.tencent.mm.plugin.story.ui.view.StoryMsgInputView;

/* loaded from: classes4.dex */
public final class k1 implements TextView.OnEditorActionListener {

    /* renamed from: d */
    public final /* synthetic */ StoryMsgInputView f266434d;

    public k1(StoryMsgInputView storyMsgInputView) {
        this.f266434d = storyMsgInputView;
    }

    @Override // android.widget.TextView.OnEditorActionListener
    public final boolean onEditorAction(TextView textView, int i16, KeyEvent keyEvent) {
        if (4 != i16 && keyEvent.getAction() != 66) {
            return true;
        }
        StoryMsgInputView storyMsgInputView = this.f266434d;
        if (!storyMsgInputView.f162107s) {
            return true;
        }
        d24.d.f207627a.a(9);
        Editable text = storyMsgInputView.f162098g.getText();
        if (text == null) {
            return true;
        }
        storyMsgInputView.c();
        storyMsgInputView.f162098g.setText((CharSequence) null);
        di5.p commentInputCallback = storyMsgInputView.getCommentInputCallback();
        if (commentInputCallback == null) {
            return true;
        }
        commentInputCallback.invoke(text.toString(), Boolean.TRUE);
        return true;
    }
}
