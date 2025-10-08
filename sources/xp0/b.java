package xp0;

import com.tencent.mm.api.IEmojiInfo;
import com.tencent.mm.mj_publisher.finder.movie_composing.panel.sticker.subviews.EmotionView;
import kotlin.jvm.internal.o;
import vj.w9;

/* loaded from: classes7.dex */
public final class b implements w9 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ EmotionView f425777a;

    public b(EmotionView emotionView) {
        this.f425777a = emotionView;
    }

    @Override // vj.w9
    public void a(IEmojiInfo emojiInfo) {
        o.g(emojiInfo, "emojiInfo");
        di5.l lVar = this.f425777a.f65227f;
        if (lVar != null) {
            lVar.invoke(emojiInfo);
        }
    }

    @Override // vj.w9
    public void onHide() {
        this.f425777a.getSmileyPanel().h();
    }
}
