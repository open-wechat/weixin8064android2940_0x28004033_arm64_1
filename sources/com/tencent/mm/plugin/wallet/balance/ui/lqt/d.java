package com.tencent.mm.plugin.wallet.balance.ui.lqt;

import android.content.Context;
import wq4.e34;
import wq4.f34;

/* loaded from: classes10.dex */
public class d {

    /* renamed from: a */
    public final Context f168109a;

    /* renamed from: b */
    public com.tencent.mm.ui.widget.dialog.g0 f168110b = null;

    public d(Context context) {
        this.f168109a = null;
        this.f168109a = context;
    }

    public void a(e34 e34Var, c cVar) {
        if (e34Var == null || this.f168109a == null) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.LqtDialogHelper", "dialog or context is null", null);
            return;
        }
        int i16 = e34Var.f397884e;
        if (i16 == 1) {
            if (e34Var.f397885f == null) {
                com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.LqtDialogHelper", "dialog center_btn is null", null);
                return;
            }
            com.tencent.mm.ui.widget.dialog.g0 g0Var = this.f168110b;
            if (g0Var != null && g0Var.isShowing()) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LqtDialogHelper", "old dialog is exits", null);
                return;
            }
            Context context = this.f168109a;
            String str = e34Var.f397883d;
            f34 f34Var = e34Var.f397885f;
            this.f168110b = tw4.e1.D(context, str, "", f34Var.f398735d, false, new b(this, context, f34Var, cVar));
            return;
        }
        if (i16 != 2) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.LqtDialogHelper", "unknown dialog type", null);
            return;
        }
        if (e34Var.f397887h == null || e34Var.f397886g == null) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.LqtDialogHelper", "dialog right_btn or left_btn is null", null);
            return;
        }
        com.tencent.mm.ui.widget.dialog.g0 g0Var2 = this.f168110b;
        if (g0Var2 != null && g0Var2.isShowing()) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LqtDialogHelper", "old dialog is exits", null);
            return;
        }
        Context context2 = this.f168109a;
        String str2 = e34Var.f397883d;
        f34 f34Var2 = e34Var.f397887h;
        String str3 = f34Var2.f398735d;
        f34 f34Var3 = e34Var.f397886g;
        this.f168110b = tw4.e1.B(context2, str2, "", str3, f34Var3.f398735d, false, new b(this, context2, f34Var2, cVar), new b(this, context2, f34Var3, cVar));
    }
}
