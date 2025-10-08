package com.tencent.mm.plugin.wallet.bind.ui;

import android.content.Intent;
import android.view.MenuItem;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.x2;
import com.tencent.mm.wallet_core.ui.r1;
import tw4.t4;

/* loaded from: classes6.dex */
public class p implements t4 {

    /* renamed from: d */
    public final /* synthetic */ q f168621d;

    public p(q qVar) {
        this.f168621d = qVar;
    }

    @Override // tw4.t4
    public void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        int itemId = menuItem.getItemId();
        m2.j("MicroMsg.WalletBankcardManageUI", "operType\uff1a%s", Integer.valueOf(itemId));
        if (itemId != 0) {
            return;
        }
        Intent intent = new Intent();
        intent.putExtra(x2.f199149r, true);
        intent.putExtra("rawUrl", "https://payapp.weixin.qq.com/kfweb/helpcenter/dispatch?scene_code=CommIssueBankCard");
        r1.W(this.f168621d.f168622d.getContext(), intent);
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(14422, 3);
    }
}
