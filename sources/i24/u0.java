package i24;

import android.view.View;
import com.tencent.mm.plugin.story.ui.view.StoryCommentView;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;

/* loaded from: classes4.dex */
public final class u0 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ StoryCommentView f266466d;

    public u0(StoryCommentView storyCommentView) {
        this.f266466d = storyCommentView;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/story/ui/view/StoryCommentView$9", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        int[] iArr = StoryCommentView.N;
        m2.j("MicroMsg.StoryCommentView", "CommentBubble click", null);
        StoryCommentView.b(this.f266466d, true);
        ie0.a.h(this, "com/tencent/mm/plugin/story/ui/view/StoryCommentView$9", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
