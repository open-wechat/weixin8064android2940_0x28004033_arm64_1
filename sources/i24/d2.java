package i24;

import android.view.View;
import com.tencent.mm.plugin.story.ui.view.StoryMsgView;
import java.util.ArrayList;

/* loaded from: classes4.dex */
public final class d2 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ StoryMsgView f266392d;

    public d2(StoryMsgView storyMsgView) {
        this.f266392d = storyMsgView;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/story/ui/view/StoryMsgView$initBackArea$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        StoryMsgView storyMsgView = this.f266392d;
        if (storyMsgView.getCommentInputView().getInputType() != -1) {
            storyMsgView.getCommentInputView().b();
        } else {
            storyMsgView.a();
        }
        ie0.a.h(this, "com/tencent/mm/plugin/story/ui/view/StoryMsgView$initBackArea$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
