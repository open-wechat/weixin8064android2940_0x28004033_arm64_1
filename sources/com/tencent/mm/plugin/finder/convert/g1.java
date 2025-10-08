package com.tencent.mm.plugin.finder.convert;

import android.view.MenuItem;
import com.tencent.mm.api.IEmojiInfo;
import com.tencent.mm.plugin.finder.presenter.contract.CommentDrawerContract;

/* loaded from: classes10.dex */
public final class g1 implements tw4.t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ sf2.y0 f97821d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ c75.s0 f97822e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ CommentDrawerContract.NPresenter f97823f;

    public g1(int i16, sf2.y0 y0Var, c75.s0 s0Var, int i17, CommentDrawerContract.NPresenter nPresenter) {
        this.f97821d = y0Var;
        this.f97822e = s0Var;
        this.f97823f = nPresenter;
    }

    @Override // tw4.t4
    public final void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        int itemId = menuItem.getItemId();
        sf2.y0 y0Var = this.f97821d;
        if (itemId != 0) {
            if (itemId == 1) {
                this.f97823f.A(y0Var);
                return;
            }
            return;
        }
        com.tencent.mm.feature.emoji.api.v5 v5Var = (com.tencent.mm.feature.emoji.api.v5) bv4.n0.c(com.tencent.mm.feature.emoji.api.v5.class);
        IEmojiInfo iEmojiInfo = y0Var.f355670r;
        String md52 = iEmojiInfo != null ? iEmojiInfo.getMd5() : null;
        if (md52 == null) {
            md52 = "";
        }
        if (((com.tencent.mm.feature.emoji.k0) v5Var).fa(md52) == null) {
            com.tencent.mm.feature.emoji.api.n6 n6Var = (com.tencent.mm.feature.emoji.api.n6) bv4.n0.c(com.tencent.mm.feature.emoji.api.n6.class);
            IEmojiInfo iEmojiInfo2 = y0Var.f355670r;
            String md53 = iEmojiInfo2 != null ? iEmojiInfo2.getMd5() : null;
            ((com.tencent.mm.feature.emoji.l2) n6Var).aa(md53 != null ? md53 : "", y0Var.f355670r);
            ((com.tencent.mm.feature.emoji.q0) ((com.tencent.mm.feature.emoji.api.z5) bv4.n0.c(com.tencent.mm.feature.emoji.api.z5.class))).ya(y0Var.f355670r);
        }
        ((com.tencent.mm.feature.emoji.s0) ((com.tencent.mm.feature.emoji.api.y5) bv4.n0.c(com.tencent.mm.feature.emoji.api.y5.class))).aa(this.f97822e.f20431e, y0Var.f355670r, 1000039, null);
    }
}
