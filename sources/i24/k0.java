package i24;

import android.view.View;
import com.tencent.mm.plugin.story.ui.view.StoryCommentView;

/* loaded from: classes4.dex */
public final class k0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ StoryCommentView f266433d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k0(StoryCommentView storyCommentView) {
        super(1);
        this.f266433d = storyCommentView;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        View it = (View) obj;
        kotlin.jvm.internal.o.g(it, "it");
        StoryCommentView storyCommentView = this.f266433d;
        if (storyCommentView.f162081u == 3) {
            storyCommentView.f(2);
        } else {
            di5.a outsideClickListener = storyCommentView.getOutsideClickListener();
            if (outsideClickListener != null) {
            }
        }
        return oh5.f0.f319900a;
    }
}
