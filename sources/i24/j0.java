package i24;

import android.view.View;
import com.tencent.mm.plugin.story.ui.view.StoryCommentView;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;

/* loaded from: classes4.dex */
public final class j0 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ StoryCommentView f266429d;

    public j0(StoryCommentView storyCommentView) {
        this.f266429d = storyCommentView;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/story/ui/view/StoryCommentView$10", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        int[] iArr = StoryCommentView.N;
        m2.j("MicroMsg.StoryCommentView", "commentEditGroup click", null);
        this.f266429d.f(1);
        d24.d.f207627a.a(8);
        ie0.a.h(this, "com/tencent/mm/plugin/story/ui/view/StoryCommentView$10", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
