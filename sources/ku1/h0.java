package ku1;

import com.tencent.mm.plugin.emoji.ui.v3.EmojiStoreV3SingleProductAlbumUI;
import com.tencent.mm.plugin.emoji.ui.v3.EmojiStoreV3SingleProductRecyclerView;

/* loaded from: classes10.dex */
public final class h0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ EmojiStoreV3SingleProductAlbumUI f294082d;

    public h0(EmojiStoreV3SingleProductAlbumUI emojiStoreV3SingleProductAlbumUI) {
        this.f294082d = emojiStoreV3SingleProductAlbumUI;
    }

    @Override // java.lang.Runnable
    public final void run() {
        EmojiStoreV3SingleProductAlbumUI emojiStoreV3SingleProductAlbumUI = this.f294082d;
        mu1.g0 g0Var = emojiStoreV3SingleProductAlbumUI.f92941g;
        if (g0Var != null) {
            EmojiStoreV3SingleProductRecyclerView emojiStoreV3SingleProductRecyclerView = emojiStoreV3SingleProductAlbumUI.f92940f;
            g0Var.v(emojiStoreV3SingleProductRecyclerView != null ? emojiStoreV3SingleProductRecyclerView.getLayoutManager() : null);
        }
    }
}
