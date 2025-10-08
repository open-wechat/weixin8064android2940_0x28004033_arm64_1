package com.tencent.mm.plugin.finder.convert;

import android.view.MenuItem;
import android.view.View;
import com.tencent.mm.api.IEmojiInfo;

/* loaded from: classes2.dex */
public final class h1 implements tw4.r4 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ sf2.y0 f97913a;

    public h1(int i16, sf2.y0 y0Var) {
        this.f97913a = y0Var;
    }

    @Override // tw4.r4
    public final void a(View view, int i16, MenuItem menuItem) {
        if (menuItem.getItemId() == 0) {
            kq1.a aVar = (kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class));
            aVar.pe(view, "long_press_add_to_my_sticker");
            aVar.xd(view, 40, 1, false);
            oh5.l[] lVarArr = new oh5.l[6];
            sf2.y0 y0Var = this.f97913a;
            lVarArr[0] = new oh5.l("feed_id", ah0.v.t(y0Var.f355659d.field_feedId));
            lVarArr[1] = new oh5.l("comment_id", ah0.v.t(y0Var.f355659d.y0()));
            IEmojiInfo iEmojiInfo = y0Var.f355670r;
            lVarArr[2] = new oh5.l("pid", iEmojiInfo != null ? iEmojiInfo.getGroupId() : null);
            IEmojiInfo iEmojiInfo2 = y0Var.f355670r;
            lVarArr[3] = new oh5.l("emoticon_activityid", iEmojiInfo2 != null ? iEmojiInfo2.Q() : null);
            IEmojiInfo iEmojiInfo3 = y0Var.f355670r;
            lVarArr[4] = new oh5.l("emoticon_designerid", iEmojiInfo3 != null ? iEmojiInfo3.j1() : null);
            IEmojiInfo iEmojiInfo4 = y0Var.f355670r;
            lVarArr[5] = new oh5.l("emoticon_md5", iEmojiInfo4 != null ? iEmojiInfo4.getMd5() : null);
            aVar.Xd(view, ph5.c1.j(lVarArr));
        }
    }
}
