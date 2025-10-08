package i24;

import android.view.View;
import com.tencent.mm.plugin.story.ui.view.StoryHeaderStageGroup;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class g1 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ StoryHeaderStageGroup f266408d;

    public g1(StoryHeaderStageGroup storyHeaderStageGroup) {
        this.f266408d = storyHeaderStageGroup;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/story/ui/view/StoryHeaderStageGroup$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        di5.a onDeleteClick = this.f266408d.getOnDeleteClick();
        if (onDeleteClick != null) {
            onDeleteClick.invoke();
        }
        ie0.a.h(this, "com/tencent/mm/plugin/story/ui/view/StoryHeaderStageGroup$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
