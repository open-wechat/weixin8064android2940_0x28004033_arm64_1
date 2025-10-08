package i24;

import com.tencent.mm.plugin.story.ui.view.StoryMsgView;

/* loaded from: classes4.dex */
public final class x1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ StoryMsgView f266480d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x1(StoryMsgView storyMsgView) {
        super(0);
        this.f266480d = storyMsgView;
    }

    @Override // di5.a
    public Object invoke() {
        StoryMsgView storyMsgView = this.f266480d;
        if (storyMsgView.f162126i.getTranslationY() < storyMsgView.f162122e) {
            if (storyMsgView.f162126i.getTranslationY() > r1.getMeasuredHeight() / 10) {
                storyMsgView.a();
            } else {
                storyMsgView.b(storyMsgView.getCurPosition(), true);
            }
        }
        return oh5.f0.f319900a;
    }
}
