package i24;

import android.content.DialogInterface;
import com.tencent.mm.plugin.story.ui.view.StoryCommentInputView;
import com.tencent.mm.plugin.story.ui.view.StoryCommentView;
import java.util.ArrayList;

/* loaded from: classes4.dex */
public final class a1 implements DialogInterface.OnDismissListener {

    /* renamed from: d */
    public final /* synthetic */ StoryCommentView f266374d;

    public a1(StoryCommentView storyCommentView) {
        this.f266374d = storyCommentView;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        StoryCommentInputView storyCommentInputView;
        StoryCommentInputView storyCommentInputView2;
        StoryCommentView storyCommentView = this.f266374d;
        storyCommentView.f(2);
        if (!storyCommentView.f162085y) {
            a aVar = storyCommentView.f162084x;
            storyCommentView.A = (aVar == null || (storyCommentInputView2 = aVar.f266370f) == null) ? null : storyCommentInputView2.getContent();
        }
        a aVar2 = storyCommentView.f162084x;
        if (aVar2 == null || (storyCommentInputView = aVar2.f266370f) == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        g24.q qVar = storyCommentInputView.f162055p;
        qVar.v(arrayList);
        qVar.notifyDataSetChanged();
        storyCommentInputView.f162058s.a();
    }
}
