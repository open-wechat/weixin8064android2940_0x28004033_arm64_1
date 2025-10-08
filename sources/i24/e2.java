package i24;

import com.tencent.mm.plugin.story.ui.view.StoryMsgView;

/* loaded from: classes4.dex */
public final class e2 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ StoryMsgView f266400d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e2(StoryMsgView storyMsgView) {
        super(0);
        this.f266400d = storyMsgView;
    }

    @Override // di5.a
    public Object invoke() {
        StoryMsgView storyMsgView = this.f266400d;
        if (storyMsgView.getCommentInputView().getInputType() != -1) {
            storyMsgView.getCommentInputView().b();
        } else {
            storyMsgView.a();
        }
        return oh5.f0.f319900a;
    }
}
