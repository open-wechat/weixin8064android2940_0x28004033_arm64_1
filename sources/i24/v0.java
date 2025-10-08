package i24;

import com.tencent.mm.plugin.story.ui.view.CommentsContainer;
import com.tencent.mm.plugin.story.ui.view.StoryCommentInputView;
import com.tencent.mm.plugin.story.ui.view.StoryCommentView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.LinkedList;

/* loaded from: classes4.dex */
public final class v0 extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d */
    public final /* synthetic */ StoryCommentView f266470d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v0(StoryCommentView storyCommentView) {
        super(2);
        this.f266470d = storyCommentView;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        StoryCommentInputView storyCommentInputView;
        StoryCommentInputView storyCommentInputView2;
        StoryCommentInputView storyCommentInputView3;
        String content = (String) obj;
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        kotlin.jvm.internal.o.g(content, "content");
        StoryCommentView storyCommentView = this.f266470d;
        storyCommentView.f162085y = zBooleanValue;
        boolean z16 = storyCommentView.f162086z;
        LinkedHashMap linkedHashMap = storyCommentView.B;
        CommentsContainer commentsContainer = storyCommentView.f162067d;
        if (!z16) {
            if (zBooleanValue) {
                linkedHashMap.remove(storyCommentView.C);
                storyCommentView.A = null;
                storyCommentView.f162079s.f441061g.add(x14.l.f419421d.h(storyCommentView.f162080t, content, storyCommentView.C, storyCommentView.getSessionId(), storyCommentView.f162077q, storyCommentView.D));
                CommentsContainer.d(commentsContainer, storyCommentView.f162079s.f441061g, false, 2, null);
                commentsContainer.b();
            }
            a aVar = storyCommentView.f162084x;
            if (aVar != null) {
                aVar.dismiss();
            }
        } else if (zBooleanValue) {
            linkedHashMap.remove(storyCommentView.C);
            storyCommentView.A = null;
            x14.a aVarH = x14.l.f419421d.h(storyCommentView.f162080t, content, storyCommentView.C, storyCommentView.getSessionId(), storyCommentView.f162077q, storyCommentView.D);
            storyCommentView.f162079s.f441061g.add(aVarH);
            storyCommentView.f162079s.f441062h.add(aVarH);
            CommentsContainer.d(commentsContainer, storyCommentView.f162079s.f441061g, false, 2, null);
            a aVar2 = storyCommentView.f162084x;
            if (aVar2 != null && (storyCommentInputView3 = aVar2.f266370f) != null) {
                LinkedList storyComments = storyCommentView.f162079s.f441061g;
                kotlin.jvm.internal.o.g(storyComments, "storyComments");
                storyCommentInputView3.f162055p.v(storyComments);
            }
            a aVar3 = storyCommentView.f162084x;
            if (aVar3 != null && (storyCommentInputView2 = aVar3.f266370f) != null) {
                storyCommentInputView2.f162055p.notifyDataSetChanged();
            }
            a aVar4 = storyCommentView.f162084x;
            if (aVar4 != null && (storyCommentInputView = aVar4.f266370f) != null) {
                int size = storyCommentView.f162079s.f441061g.size() - 1;
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(Integer.valueOf(size));
                Collections.reverse(arrayList);
                ie0.a.d(storyCommentInputView, arrayList.toArray(), "com/tencent/mm/plugin/story/ui/view/StoryCommentView$commentInputCallback$1", "invoke", "(Ljava/lang/String;Z)V", "Undefined", "scrollToPosition", "(I)V");
                storyCommentInputView.f162054o.post(new h0(storyCommentInputView, ((Integer) arrayList.get(0)).intValue()));
                ie0.a.f(storyCommentInputView, "com/tencent/mm/plugin/story/ui/view/StoryCommentView$commentInputCallback$1", "invoke", "(Ljava/lang/String;Z)V", "Undefined", "scrollToPosition", "(I)V");
            }
        } else {
            a aVar5 = storyCommentView.f162084x;
            if (aVar5 != null) {
                aVar5.dismiss();
            }
        }
        return oh5.f0.f319900a;
    }
}
