package i24;

import android.text.Editable;
import android.view.KeyEvent;
import android.view.View;
import android.widget.TextView;
import com.tencent.mm.plugin.story.ui.view.StoryCommentInputView;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes4.dex */
public final class e0 implements TextView.OnEditorActionListener {

    /* renamed from: d */
    public final /* synthetic */ StoryCommentInputView f266398d;

    public e0(StoryCommentInputView storyCommentInputView) {
        this.f266398d = storyCommentInputView;
    }

    @Override // android.widget.TextView.OnEditorActionListener
    public final boolean onEditorAction(TextView textView, int i16, KeyEvent keyEvent) {
        if (4 == i16 || keyEvent.getAction() == 66) {
            StoryCommentInputView storyCommentInputView = this.f266398d;
            if (storyCommentInputView.f162062w) {
                d24.d.f207627a.a(9);
                Editable text = storyCommentInputView.f162049g.getText();
                if (text != null) {
                    StoryCommentInputView.a(storyCommentInputView);
                    storyCommentInputView.f162049g.setText((CharSequence) null);
                    View view = storyCommentInputView.f162057r;
                    ArrayList arrayList = new ArrayList();
                    ThreadLocal threadLocal = je0.c.f279565a;
                    arrayList.add(4);
                    Collections.reverse(arrayList);
                    ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/story/ui/view/StoryCommentInputView$6", "onEditorAction", "(Landroid/widget/TextView;ILandroid/view/KeyEvent;)Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    view.setVisibility(((Integer) arrayList.get(0)).intValue());
                    ie0.a.f(view, "com/tencent/mm/plugin/story/ui/view/StoryCommentInputView$6", "onEditorAction", "(Landroid/widget/TextView;ILandroid/view/KeyEvent;)Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    di5.p commentInputCallback = storyCommentInputView.getCommentInputCallback();
                    if (commentInputCallback != null) {
                        commentInputCallback.invoke(text.toString(), Boolean.TRUE);
                    }
                }
            }
        }
        return false;
    }
}
