package i24;

import android.view.View;
import com.tencent.mm.plugin.story.ui.view.StoryMsgListView;
import java.util.ArrayList;

/* loaded from: classes4.dex */
public final class n1 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ StoryMsgListView f266443d;

    public n1(StoryMsgListView storyMsgListView) {
        this.f266443d = storyMsgListView;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/story/ui/view/StoryMsgListView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        di5.a onBlankClick = this.f266443d.getOnBlankClick();
        if (onBlankClick != null) {
            onBlankClick.invoke();
        }
        ie0.a.h(this, "com/tencent/mm/plugin/story/ui/view/StoryMsgListView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
