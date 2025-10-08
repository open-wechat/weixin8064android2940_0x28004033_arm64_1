package com.tencent.mm.plugin.scanner.ui;

import android.content.Context;
import android.content.Intent;
import com.tencent.mm.app.p7;

/* loaded from: classes9.dex */
public class m4 implements com.tencent.mm.modelbase.u0 {

    /* renamed from: d */
    public final Context f150255d;

    /* renamed from: e */
    public String f150256e;

    /* renamed from: f */
    public q20.k f150257f;

    /* renamed from: g */
    public com.tencent.mm.ui.widget.dialog.r3 f150258g;

    /* renamed from: h */
    public final com.tencent.mm.sdk.platformtools.e4 f150259h = new com.tencent.mm.sdk.platformtools.e4(new l4(this), false);

    public m4(Context context) {
        this.f150255d = context;
    }

    public final void a(String str, int i16, byte[] bArr) {
        Intent intent = new Intent();
        intent.putExtra("rawUrl", str);
        intent.putExtra("useJs", true);
        intent.putExtra("vertical_scroll", true);
        intent.putExtra("geta8key_session_id", i16);
        intent.putExtra("geta8key_cookie", bArr);
        ((p7) com.tencent.mm.plugin.scanner.h1.a()).z(intent, this.f150255d);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        this.f150259h.d();
        com.tencent.mm.ui.widget.dialog.r3 r3Var = this.f150258g;
        if (r3Var != null) {
            r3Var.dismiss();
        }
        rg0.j1.d().s(233, this);
        q20.k kVar = (q20.k) n1Var;
        if (i16 == 0 && i17 == 0) {
            com.tencent.mm.modelsimple.j0 j0Var = (com.tencent.mm.modelsimple.j0) kVar;
            String strS = j0Var.S();
            if (strS == null || strS.length() == 0) {
                a(this.f150256e, j0Var.Q(), j0Var.M());
                return;
            } else {
                a(strS, j0Var.Q(), j0Var.M());
                return;
            }
        }
        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.scanner.ViewMMURL", "getA8Key fail, errType = " + i16 + ", errCode = " + i17, null);
        com.tencent.mm.modelsimple.j0 j0Var2 = (com.tencent.mm.modelsimple.j0) kVar;
        a(this.f150256e, j0Var2.Q(), j0Var2.M());
    }
}
