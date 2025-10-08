package i24;

import android.text.Editable;
import android.view.KeyEvent;
import android.view.inputmethod.InputConnection;
import com.tencent.mm.plugin.story.ui.view.StoryMsgInputView;

/* loaded from: classes4.dex */
public final class l1 implements com.tencent.mm.pluginsdk.ui.k0 {

    /* renamed from: a */
    public final /* synthetic */ StoryMsgInputView f266437a;

    public l1(StoryMsgInputView storyMsgInputView) {
        this.f266437a = storyMsgInputView;
    }

    @Override // com.tencent.mm.pluginsdk.ui.k0
    public void a(String str) {
        this.f266437a.f162098g.m(str);
    }

    @Override // com.tencent.mm.pluginsdk.ui.k0
    public void b() {
        StoryMsgInputView storyMsgInputView = this.f266437a;
        InputConnection inputConnection = storyMsgInputView.f162098g.getInputConnection();
        if (inputConnection != null) {
            inputConnection.sendKeyEvent(new KeyEvent(0, 67));
        }
        InputConnection inputConnection2 = storyMsgInputView.f162098g.getInputConnection();
        if (inputConnection2 != null) {
            inputConnection2.sendKeyEvent(new KeyEvent(1, 67));
        }
    }

    @Override // com.tencent.mm.pluginsdk.ui.k0
    public void c(boolean z16) {
    }

    @Override // com.tencent.mm.pluginsdk.ui.k0
    public void d() {
        StoryMsgInputView storyMsgInputView = this.f266437a;
        if (storyMsgInputView.f162107s) {
            d24.d.f207627a.a(9);
            Editable text = storyMsgInputView.f162098g.getText();
            if (text != null) {
                storyMsgInputView.c();
                storyMsgInputView.f162098g.setText((CharSequence) null);
                storyMsgInputView.f162097f.setVisibility(8);
                di5.p commentInputCallback = storyMsgInputView.getCommentInputCallback();
                if (commentInputCallback != null) {
                    commentInputCallback.invoke(text.toString(), Boolean.TRUE);
                }
            }
        }
    }
}
