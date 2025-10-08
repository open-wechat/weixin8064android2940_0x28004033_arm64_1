package i24;

import android.view.View;
import com.tencent.mm.plugin.story.ui.view.StoryCommentInputView;
import java.util.ArrayList;

/* loaded from: classes4.dex */
public final class f0 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ StoryCommentInputView f266402d;

    public f0(StoryCommentInputView storyCommentInputView) {
        this.f266402d = storyCommentInputView;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/story/ui/view/StoryCommentInputView$7", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        StoryCommentInputView storyCommentInputView = this.f266402d;
        storyCommentInputView.setKeyboardVisibility(false);
        di5.p commentInputCallback = storyCommentInputView.getCommentInputCallback();
        if (commentInputCallback != null) {
            commentInputCallback.invoke("", Boolean.FALSE);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/story/ui/view/StoryCommentInputView$7", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
