package ku1;

import com.tencent.mm.plugin.emoji.ui.v3.EmojiStoreV3SingleProductAlbumUI;
import com.tencent.mm.plugin.emoji.ui.v3.EmojiStoreV3SingleProductRecyclerView;

/* loaded from: classes10.dex */
public final class j0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ EmojiStoreV3SingleProductAlbumUI f294103d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j0(EmojiStoreV3SingleProductAlbumUI emojiStoreV3SingleProductAlbumUI) {
        super(0);
        this.f294103d = emojiStoreV3SingleProductAlbumUI;
    }

    @Override // di5.a
    public Object invoke() {
        int i16 = EmojiStoreV3SingleProductAlbumUI.A;
        EmojiStoreV3SingleProductAlbumUI emojiStoreV3SingleProductAlbumUI = this.f294103d;
        if (emojiStoreV3SingleProductAlbumUI.f92951t != g0.f294077e) {
            emojiStoreV3SingleProductAlbumUI.setBounceEnabled(false);
            EmojiStoreV3SingleProductRecyclerView emojiStoreV3SingleProductRecyclerView = emojiStoreV3SingleProductAlbumUI.f92940f;
            if (emojiStoreV3SingleProductRecyclerView != null) {
                emojiStoreV3SingleProductRecyclerView.post(new p0(emojiStoreV3SingleProductAlbumUI));
            }
            emojiStoreV3SingleProductAlbumUI.K6();
        }
        return oh5.f0.f319900a;
    }
}
