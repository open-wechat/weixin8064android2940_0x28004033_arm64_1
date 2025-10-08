package i24;

import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.story.ui.view.StoryCommentInputView;
import com.tencent.mm.ui.gk;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes4.dex */
public final class a0 extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ StoryCommentInputView f266372d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Context f266373e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a0(StoryCommentInputView storyCommentInputView, Context context) {
        super(2);
        this.f266372d = storyCommentInputView;
        this.f266373e = context;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) throws Resources.NotFoundException {
        x14.a comment = (x14.a) obj;
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        kotlin.jvm.internal.o.g(comment, "comment");
        StoryCommentInputView storyCommentInputView = this.f266372d;
        di5.p commentReplyCallback = storyCommentInputView.getCommentReplyCallback();
        if (commentReplyCallback != null) {
            commentReplyCallback.invoke(comment, Boolean.valueOf(zBooleanValue));
        }
        if (zBooleanValue) {
            storyCommentInputView.setKeyboardVisibility(true);
            View view = storyCommentInputView.f162057r;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/story/ui/view/StoryCommentInputView$2", "invoke", "(Lcom/tencent/mm/plugin/story/model/comment/StoryCommentItem;Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/story/ui/view/StoryCommentInputView$2", "invoke", "(Lcom/tencent/mm/plugin/story/model/comment/StoryCommentItem;Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            storyCommentInputView.f162050h.setImageDrawable(gk.e(this.f266373e, R.raw.icons_filled_sticker, -1));
        }
        return oh5.f0.f319900a;
    }
}
