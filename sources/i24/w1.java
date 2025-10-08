package i24;

import com.tencent.mm.plugin.story.ui.view.StoryMsgView;

/* loaded from: classes4.dex */
public final class w1 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ StoryMsgView f266476d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w1(StoryMsgView storyMsgView) {
        super(1);
        this.f266476d = storyMsgView;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        int iIntValue = ((Number) obj).intValue();
        StoryMsgView storyMsgView = this.f266476d;
        storyMsgView.f162126i.setTranslationY(Math.min(Math.max(storyMsgView.f162126i.getTranslationY() - iIntValue, 0.0f), storyMsgView.f162122e));
        return oh5.f0.f319900a;
    }
}
