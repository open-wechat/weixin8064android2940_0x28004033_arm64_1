package ku1;

import com.tencent.mm.plugin.emoji.ui.v3.EmojiStoreV3SingleProductAlbumUI;
import java.util.List;

/* loaded from: classes10.dex */
public final class p0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ EmojiStoreV3SingleProductAlbumUI f294115d;

    public p0(EmojiStoreV3SingleProductAlbumUI emojiStoreV3SingleProductAlbumUI) {
        this.f294115d = emojiStoreV3SingleProductAlbumUI;
    }

    @Override // java.lang.Runnable
    public final void run() {
        mu1.g0 g0Var = this.f294115d.f92941g;
        if (g0Var != null) {
            List list = g0Var.f307008e;
            if (!(!list.isEmpty()) || ((mu1.n0) ph5.n0.g0(list)).getType() == 8) {
                return;
            }
            list.add(g0Var.f307015o);
            g0Var.notifyItemChanged(g0Var.getItemCount() - 1);
        }
    }
}
