package i24;

import android.view.View;
import com.tencent.mm.autogen.mmdata.rpt.StoryPageExposeStruct;
import com.tencent.mm.plugin.story.ui.view.StoryCommentView;
import java.util.ArrayList;

/* loaded from: classes4.dex */
public final class t0 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ StoryCommentView f266463d;

    public t0(StoryCommentView storyCommentView) {
        this.f266463d = storyCommentView;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/story/ui/view/StoryCommentView$8", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        StoryCommentView storyCommentView = this.f266463d;
        if (!storyCommentView.f162079s.f441061g.isEmpty()) {
            if (storyCommentView.f162081u == 3) {
                storyCommentView.f(2);
                d24.d.f207627a.a(1);
            } else {
                storyCommentView.f(3);
                d24.d dVar = d24.d.f207627a;
                dVar.a(2);
                StoryPageExposeStruct storyPageExposeStruct = d24.d.f207628b;
                storyPageExposeStruct.f57995d = 4L;
                storyPageExposeStruct.f57996e = storyPageExposeStruct.b("StoryId", String.valueOf(storyCommentView.f162080t), true);
                dVar.b();
            }
        }
        ie0.a.h(this, "com/tencent/mm/plugin/story/ui/view/StoryCommentView$8", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
