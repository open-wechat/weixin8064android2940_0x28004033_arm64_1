package i24;

import android.view.View;
import com.tencent.mm.plugin.story.ui.view.StoryCommentView;
import com.tencent.mm.sdk.platformtools.x3;
import java.util.ArrayList;

/* loaded from: classes4.dex */
public final class l0 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ StoryCommentView f266436d;

    public l0(StoryCommentView storyCommentView) {
        this.f266436d = storyCommentView;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/story/ui/view/StoryCommentView$12", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        h2 h2Var = this.f266436d.H;
        boolean z16 = true;
        int i16 = h2Var.f266418d + 1;
        h2Var.f266418d = i16;
        if ((i16 != 1 || h2Var.f266417c != null) && i16 != 2 && i16 != 3) {
            z16 = false;
        }
        if (z16) {
            h2Var.a();
        }
        Runnable runnable = h2Var.f266420f;
        x3.l(runnable);
        x3.i(runnable, h2Var.f266419e);
        ie0.a.h(this, "com/tencent/mm/plugin/story/ui/view/StoryCommentView$12", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
