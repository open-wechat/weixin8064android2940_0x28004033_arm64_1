package i24;

import android.view.View;
import com.tencent.mm.plugin.story.ui.view.StoryCommentView;
import java.util.ArrayList;

/* loaded from: classes4.dex */
public final class m0 implements View.OnLongClickListener {

    /* renamed from: d */
    public final /* synthetic */ StoryCommentView f266439d;

    public m0(StoryCommentView storyCommentView) {
        this.f266439d = storyCommentView;
    }

    @Override // android.view.View.OnLongClickListener
    public final boolean onLongClick(View view) {
        di5.a outsideClickListener;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/story/ui/view/StoryCommentView$13", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z", this, array);
        StoryCommentView storyCommentView = this.f266439d;
        boolean zBooleanValue = false;
        if (storyCommentView.f162081u != 3 && (outsideClickListener = storyCommentView.getOutsideClickListener()) != null) {
            zBooleanValue = ((Boolean) outsideClickListener.invoke()).booleanValue();
        }
        ie0.a.i(zBooleanValue, this, "com/tencent/mm/plugin/story/ui/view/StoryCommentView$13", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z");
        return zBooleanValue;
    }
}
