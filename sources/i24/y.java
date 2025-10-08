package i24;

import android.view.View;
import com.tencent.mm.plugin.story.ui.view.StoryCommentColorSelector;
import com.tencent.mm.plugin.story.ui.view.StoryCommentView;
import java.util.ArrayList;
import java.util.Random;

/* loaded from: classes9.dex */
public final class y implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ StoryCommentColorSelector f266481d;

    public y(StoryCommentColorSelector storyCommentColorSelector) {
        this.f266481d = storyCommentColorSelector;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/story/ui/view/StoryCommentColorSelector$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        StoryCommentColorSelector storyCommentColorSelector = this.f266481d;
        storyCommentColorSelector.getClass();
        storyCommentColorSelector.setSelectedColor(StoryCommentView.N[new Random().nextInt(8)]);
        storyCommentColorSelector.a();
        ie0.a.h(this, "com/tencent/mm/plugin/story/ui/view/StoryCommentColorSelector$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
