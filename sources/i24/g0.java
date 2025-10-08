package i24;

import android.text.Editable;
import android.view.KeyEvent;
import android.view.View;
import android.view.inputmethod.InputConnection;
import com.tencent.mm.plugin.story.ui.view.StoryCommentInputView;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes4.dex */
public final class g0 implements com.tencent.mm.pluginsdk.ui.k0 {

    /* renamed from: a */
    public final /* synthetic */ StoryCommentInputView f266407a;

    public g0(StoryCommentInputView storyCommentInputView) {
        this.f266407a = storyCommentInputView;
    }

    @Override // com.tencent.mm.pluginsdk.ui.k0
    public void a(String str) {
        this.f266407a.f162049g.m(str);
    }

    @Override // com.tencent.mm.pluginsdk.ui.k0
    public void b() {
        StoryCommentInputView storyCommentInputView = this.f266407a;
        InputConnection inputConnection = storyCommentInputView.f162049g.getInputConnection();
        if (inputConnection != null) {
            inputConnection.sendKeyEvent(new KeyEvent(0, 67));
        }
        InputConnection inputConnection2 = storyCommentInputView.f162049g.getInputConnection();
        if (inputConnection2 != null) {
            inputConnection2.sendKeyEvent(new KeyEvent(1, 67));
        }
    }

    @Override // com.tencent.mm.pluginsdk.ui.k0
    public void c(boolean z16) {
    }

    @Override // com.tencent.mm.pluginsdk.ui.k0
    public void d() {
        StoryCommentInputView storyCommentInputView = this.f266407a;
        if (storyCommentInputView.f162062w) {
            d24.d.f207627a.a(9);
            Editable text = storyCommentInputView.f162049g.getText();
            if (text != null) {
                StoryCommentInputView.a(storyCommentInputView);
                storyCommentInputView.f162049g.setText((CharSequence) null);
                storyCommentInputView.f162048f.setVisibility(8);
                View view = storyCommentInputView.f162057r;
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(4);
                Collections.reverse(arrayList);
                ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/story/ui/view/StoryCommentInputView$initSmileyPanel$1", "performSend", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(view, "com/tencent/mm/plugin/story/ui/view/StoryCommentInputView$initSmileyPanel$1", "performSend", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                di5.p commentInputCallback = storyCommentInputView.getCommentInputCallback();
                if (commentInputCallback != null) {
                    commentInputCallback.invoke(text.toString(), Boolean.TRUE);
                }
            }
        }
    }
}
