package u32;

import android.view.MenuItem;
import com.tencent.mm.api.IEmojiInfo;
import com.tencent.mm.feature.emoji.api.n6;
import com.tencent.mm.feature.emoji.api.v5;
import com.tencent.mm.feature.emoji.api.y5;
import com.tencent.mm.feature.emoji.api.z5;
import com.tencent.mm.plugin.finder.presenter.contract.CommentDrawerContract;
import tw4.t4;

/* loaded from: classes10.dex */
public final class i2 implements t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ sf2.y0 f369360d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ c75.s0 f369361e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ CommentDrawerContract.NPresenter f369362f;

    public i2(int i16, sf2.y0 y0Var, c75.s0 s0Var, int i17, CommentDrawerContract.NPresenter nPresenter) {
        this.f369360d = y0Var;
        this.f369361e = s0Var;
        this.f369362f = nPresenter;
    }

    @Override // tw4.t4
    public final void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        int itemId = menuItem.getItemId();
        sf2.y0 y0Var = this.f369360d;
        if (itemId != 0) {
            if (itemId == 1) {
                this.f369362f.A(y0Var);
                return;
            }
            return;
        }
        v5 v5Var = (v5) bv4.n0.c(v5.class);
        IEmojiInfo iEmojiInfo = y0Var.f355670r;
        String md52 = iEmojiInfo != null ? iEmojiInfo.getMd5() : null;
        if (md52 == null) {
            md52 = "";
        }
        if (((com.tencent.mm.feature.emoji.k0) v5Var).fa(md52) == null) {
            n6 n6Var = (n6) bv4.n0.c(n6.class);
            IEmojiInfo iEmojiInfo2 = y0Var.f355670r;
            String md53 = iEmojiInfo2 != null ? iEmojiInfo2.getMd5() : null;
            ((com.tencent.mm.feature.emoji.l2) n6Var).aa(md53 != null ? md53 : "", y0Var.f355670r);
            ((com.tencent.mm.feature.emoji.q0) ((z5) bv4.n0.c(z5.class))).ya(y0Var.f355670r);
        }
        ((com.tencent.mm.feature.emoji.s0) ((y5) bv4.n0.c(y5.class))).aa(this.f369361e.f20431e, y0Var.f355670r, 1000039, null);
    }
}
