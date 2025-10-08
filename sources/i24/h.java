package i24;

import com.tencent.mm.plugin.story.ui.view.CommentItemView;
import com.tencent.mm.plugin.story.ui.view.CommentsContainer;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes4.dex */
public final class h extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ CommentsContainer f266410d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ CommentItemView f266411e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(CommentsContainer commentsContainer, CommentItemView commentItemView) {
        super(0);
        this.f266410d = commentsContainer;
        this.f266411e = commentItemView;
    }

    @Override // di5.a
    public Object invoke() {
        CommentsContainer commentsContainer = this.f266410d;
        String str = commentsContainer.f162005d;
        StringBuilder sb6 = new StringBuilder("LogStory: remove ");
        CommentItemView commentItemView = this.f266411e;
        sb6.append(commentItemView);
        sb6.append(' ');
        sb6.append(commentItemView.getParent());
        m2.j(str, sb6.toString(), null);
        commentsContainer.removeView(commentItemView);
        return oh5.f0.f319900a;
    }
}
