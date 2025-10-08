package ku1;

import com.tencent.mm.plugin.emoji.ui.v3.EmojiStoreV3SingleProductAlbumUI;

/* loaded from: classes10.dex */
public final class k0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ EmojiStoreV3SingleProductAlbumUI f294105d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k0(EmojiStoreV3SingleProductAlbumUI emojiStoreV3SingleProductAlbumUI) {
        super(1);
        this.f294105d = emojiStoreV3SingleProductAlbumUI;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        EmojiStoreV3SingleProductAlbumUI emojiStoreV3SingleProductAlbumUI = this.f294105d;
        if (zBooleanValue) {
            emojiStoreV3SingleProductAlbumUI.setMMTitle("");
        } else {
            emojiStoreV3SingleProductAlbumUI.setMMTitle(emojiStoreV3SingleProductAlbumUI.f92943i);
        }
        return oh5.f0.f319900a;
    }
}
