package i24;

import android.view.View;
import com.tencent.mm.plugin.story.ui.view.StoryCommentColorSelector;
import java.util.ArrayList;

/* loaded from: classes9.dex */
public final class x implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ StoryCommentColorSelector f266477d;

    public x(StoryCommentColorSelector storyCommentColorSelector) {
        this.f266477d = storyCommentColorSelector;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/story/ui/view/StoryCommentColorSelector$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        StoryCommentColorSelector storyCommentColorSelector = this.f266477d;
        storyCommentColorSelector.setSelectedColor(-16777216);
        storyCommentColorSelector.a();
        ie0.a.h(this, "com/tencent/mm/plugin/story/ui/view/StoryCommentColorSelector$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
