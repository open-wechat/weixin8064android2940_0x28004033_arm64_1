package i24;

import android.content.res.Resources;
import com.tencent.mm.plugin.story.ui.view.StoryMsgView;

/* loaded from: classes4.dex */
public final class t1 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ StoryMsgView f266464d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t1(StoryMsgView storyMsgView) {
        super(1);
        this.f266464d = storyMsgView;
    }

    @Override // di5.l
    public Object invoke(Object obj) throws Resources.NotFoundException {
        int iIntValue = ((Number) obj).intValue();
        StoryMsgView storyMsgView = this.f266464d;
        if (storyMsgView.f162126i.getVisibility() == 0) {
            storyMsgView.f162123f.setCurrentItem(iIntValue);
        } else {
            storyMsgView.b(iIntValue, false);
        }
        return oh5.f0.f319900a;
    }
}
