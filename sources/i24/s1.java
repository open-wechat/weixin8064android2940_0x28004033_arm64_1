package i24;

import android.view.View;
import com.tencent.mm.plugin.story.ui.view.StoryMsgView;
import java.util.ArrayList;

/* loaded from: classes4.dex */
public final class s1 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ StoryMsgView f266461d;

    public s1(StoryMsgView storyMsgView) {
        this.f266461d = storyMsgView;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/story/ui/view/StoryMsgView$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        di5.a outsideClickListener = this.f266461d.getOutsideClickListener();
        if (outsideClickListener != null) {
        }
        ie0.a.h(this, "com/tencent/mm/plugin/story/ui/view/StoryMsgView$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
