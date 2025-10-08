package com.tencent.mm.pluginsdk.ui.span;

import android.view.MenuItem;
import android.view.View;
import com.tencent.mm.sdk.platformtools.x8;
import tw4.r4;

/* loaded from: classes.dex */
public class l0 implements r4 {
    @Override // tw4.r4
    public void a(View view, int i16, MenuItem menuItem) {
        int itemId = menuItem.getItemId();
        String str = itemId != 1 ? itemId != 2 ? itemId != 3 ? "" : "email_actionsheet_copy_link" : "email_actionsheet_send_using_default_mail" : "email_actionsheet_send_using_qq_mail";
        if (x8.K0(str)) {
            return;
        }
        ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).pe(view, str);
        ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).ae(view, 8, 28603);
    }
}
