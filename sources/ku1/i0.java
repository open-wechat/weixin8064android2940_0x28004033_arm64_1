package ku1;

import androidx.recyclerview.widget.GridLayoutManager;
import com.tencent.mm.plugin.emoji.ui.v3.EmojiStoreV3SingleProductAlbumUI;

/* loaded from: classes10.dex */
public final class i0 extends androidx.recyclerview.widget.t0 {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ EmojiStoreV3SingleProductAlbumUI f294100b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ GridLayoutManager f294101c;

    public i0(EmojiStoreV3SingleProductAlbumUI emojiStoreV3SingleProductAlbumUI, GridLayoutManager gridLayoutManager) {
        this.f294100b = emojiStoreV3SingleProductAlbumUI;
        this.f294101c = gridLayoutManager;
    }

    @Override // androidx.recyclerview.widget.t0
    public int c(int i16) {
        mu1.g0 g0Var = this.f294100b.f92941g;
        Integer numValueOf = g0Var != null ? Integer.valueOf(g0Var.getItemViewType(i16)) : null;
        GridLayoutManager gridLayoutManager = this.f294101c;
        if (numValueOf != null && numValueOf.intValue() == 7) {
            return gridLayoutManager.f7537w;
        }
        if (numValueOf != null && numValueOf.intValue() == 8) {
            return gridLayoutManager.f7537w;
        }
        return 1;
    }
}
