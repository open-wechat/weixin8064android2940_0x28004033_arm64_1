package i24;

import android.view.View;
import com.tencent.mm.plugin.story.ui.view.StoryActionView;
import java.util.ArrayList;

/* loaded from: classes4.dex */
public final class o implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ StoryActionView f266444d;

    public o(StoryActionView storyActionView) {
        this.f266444d = storyActionView;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/story/ui/view/StoryActionView$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        di5.l onActionClicked = this.f266444d.getOnActionClicked();
        if (onActionClicked != null) {
            onActionClicked.invoke(0);
        }
        d24.d.f207627a.a(8);
        ie0.a.h(this, "com/tencent/mm/plugin/story/ui/view/StoryActionView$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
