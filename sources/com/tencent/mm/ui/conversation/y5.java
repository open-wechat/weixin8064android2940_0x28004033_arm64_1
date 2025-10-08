package com.tencent.mm.ui.conversation;

import android.content.Intent;
import com.tencent.mm.R;

/* loaded from: classes7.dex */
public class y5 implements com.tencent.mm.ui.widget.dialog.t1 {

    /* renamed from: a */
    public final /* synthetic */ a6 f195319a;

    public y5(a6 a6Var) {
        this.f195319a = a6Var;
    }

    @Override // com.tencent.mm.ui.widget.dialog.t1
    public void a(boolean z16, String str) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.InitHelper", "onDialogClick %s", Boolean.valueOf(z16));
        if (z16) {
            b6 b6Var = this.f195319a.f194534d;
            q5 q5Var = b6Var.f194581e;
            int i16 = b6Var.f194580d.f396256s;
            q5Var.getClass();
            String string = com.tencent.mm.sdk.platformtools.a3.f181960a.getString(R.string.k42, com.tencent.mm.sdk.platformtools.k2.d(), Integer.valueOf(i16), 1);
            Intent intent = new Intent();
            intent.putExtra("rawUrl", string);
            intent.putExtra("showShare", false);
            intent.putExtra("show_bottom", false);
            oq4.l.j(com.tencent.mm.sdk.platformtools.a3.f181960a, "webview", ".ui.tools.WebViewUI", intent, null);
            com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(1429L, 28L, 1L, false);
        }
    }
}
