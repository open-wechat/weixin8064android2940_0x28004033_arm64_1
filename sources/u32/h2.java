package u32;

import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.view.FinderEmojiView;
import tw4.g4;
import tw4.o4;

/* loaded from: classes2.dex */
public final class h2 implements o4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderEmojiView f369351d;

    public h2(FinderEmojiView finderEmojiView, int i16, int i17) {
        this.f369351d = finderEmojiView;
    }

    @Override // tw4.o4
    public final void onCreateMMMenu(g4 g4Var) {
        if (this.f369351d.getStatus() == 1) {
            g4Var.a(0, R.string.ndn);
        }
        g4Var.a(1, R.string.f46365tr);
    }
}
