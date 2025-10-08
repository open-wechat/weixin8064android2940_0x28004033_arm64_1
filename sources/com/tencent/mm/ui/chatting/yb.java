package com.tencent.mm.ui.chatting;

import android.content.Context;
import android.view.MenuItem;
import com.tencent.mm.R;
import java.io.IOException;

/* loaded from: classes7.dex */
public class yb implements tw4.t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.storage.i8 f193326d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Context f193327e;

    public yb(com.tencent.mm.storage.i8 i8Var, Context context) {
        this.f193326d = i8Var;
        this.f193327e = context;
    }

    @Override // tw4.t4
    public void onMMMenuItemSelected(MenuItem menuItem, int i16) throws IOException {
        String str = ((Object) menuItem.getTitle()) + "";
        com.tencent.mm.storage.i8 i8Var = this.f193326d;
        String strI0 = new com.tencent.mm.storage.c4(i8Var.j()).f183300d;
        if (strI0 == null || strI0.endsWith("-1")) {
            strI0 = i8Var.I0();
        }
        String str2 = strI0;
        if (str2 == null) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.LongClickBrandServiceHelper", "showAcceptEmojiConnector: filePath is null", null);
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LongClickBrandServiceHelper", "connector click[emoji]: to[%s] filePath[%s]", str, str2);
        boolean zX = ((cu1.h) ((gz.g) ((qt1.s) bv4.n0.c(qt1.s.class))).aa()).X(this.f193327e, str, str2, i8Var.getMsgId());
        Context context = this.f193327e;
        if (zX) {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(10424, 47, 64, str);
            tw4.e1.S(context, "");
        }
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(10424, 47, 64, str);
        tw4.e1.S(context, context.getString(R.string.f46520y7));
    }
}
