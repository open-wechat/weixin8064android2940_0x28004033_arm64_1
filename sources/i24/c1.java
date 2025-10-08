package i24;

import android.content.DialogInterface;
import com.tencent.mm.plugin.story.ui.view.StoryCommentInputView;
import com.tencent.mm.plugin.story.ui.view.StoryCommentView;
import java.util.ArrayList;

/* loaded from: classes4.dex */
public final class c1 implements DialogInterface.OnDismissListener {

    /* renamed from: d */
    public final /* synthetic */ StoryCommentView f266386d;

    public c1(StoryCommentView storyCommentView) {
        this.f266386d = storyCommentView;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        StoryCommentInputView storyCommentInputView;
        StoryCommentView storyCommentView = this.f266386d;
        if (!storyCommentView.f162085y) {
            StoryCommentView.c(storyCommentView);
        }
        storyCommentView.f(2);
        a aVar = storyCommentView.f162084x;
        if (aVar == null || (storyCommentInputView = aVar.f266370f) == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        g24.q qVar = storyCommentInputView.f162055p;
        qVar.v(arrayList);
        qVar.notifyDataSetChanged();
        storyCommentInputView.f162058s.a();
    }
}
