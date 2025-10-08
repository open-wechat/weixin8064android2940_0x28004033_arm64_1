package i24;

import android.view.View;
import com.tencent.mm.plugin.story.ui.view.StoryCommentColorSelector;
import java.util.ArrayList;

/* loaded from: classes9.dex */
public final class w implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ StoryCommentColorSelector f266473d;

    public w(StoryCommentColorSelector storyCommentColorSelector) {
        this.f266473d = storyCommentColorSelector;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/story/ui/view/StoryCommentColorSelector$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        StoryCommentColorSelector storyCommentColorSelector = this.f266473d;
        storyCommentColorSelector.setSelectedColor(-1);
        storyCommentColorSelector.a();
        ie0.a.h(this, "com/tencent/mm/plugin/story/ui/view/StoryCommentColorSelector$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
