package ku1;

import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.plugin.emoji.ui.v3.EmojiStoreV3HomeBaseFragment;

/* loaded from: classes10.dex */
public final class o implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ EmojiStoreV3HomeBaseFragment f294112d;

    public o(EmojiStoreV3HomeBaseFragment emojiStoreV3HomeBaseFragment) {
        this.f294112d = emojiStoreV3HomeBaseFragment;
    }

    @Override // java.lang.Runnable
    public final void run() {
        EmojiStoreV3HomeBaseFragment emojiStoreV3HomeBaseFragment = this.f294112d;
        String str = emojiStoreV3HomeBaseFragment.f92902d;
        mu1.s sVarP = emojiStoreV3HomeBaseFragment.P();
        RecyclerView recyclerView = emojiStoreV3HomeBaseFragment.f92909n;
        sVarP.w(recyclerView != null ? recyclerView.getLayoutManager() : null);
    }
}
