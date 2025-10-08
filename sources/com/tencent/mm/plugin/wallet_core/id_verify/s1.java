package com.tencent.mm.plugin.wallet_core.id_verify;

import android.view.View;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.sb;
import com.tencent.mm.wallet_core.ui.WalletBaseUI;

/* loaded from: classes10.dex */
public class s1 extends sb {

    /* renamed from: e */
    public final /* synthetic */ WcPayRealnameVerifyCodeUI f169471e;

    public s1(WcPayRealnameVerifyCodeUI wcPayRealnameVerifyCodeUI) {
        this.f169471e = wcPayRealnameVerifyCodeUI;
    }

    @Override // com.tencent.mm.ui.sb
    public void a(View view) {
        WcPayRealnameVerifyCodeUI wcPayRealnameVerifyCodeUI = this.f169471e;
        WcPayRealnameVerifyCodeUI.L6(wcPayRealnameVerifyCodeUI);
        if (wcPayRealnameVerifyCodeUI.f169252h.isEnabled()) {
            w95.g netController = wcPayRealnameVerifyCodeUI.getNetController();
            if (!(netController instanceof u)) {
                com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.WcPayRealNameVerifyCodeUI", "wrong controller", null);
                return;
            }
            u uVar = (u) netController;
            String text = wcPayRealnameVerifyCodeUI.f169249e.getText();
            String str = wcPayRealnameVerifyCodeUI.f169257p;
            String text2 = wcPayRealnameVerifyCodeUI.f169250f.getText();
            uVar.getClass();
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RealNameVerifyProcess", "do check verify code", null);
            ((WalletBaseUI) uVar.f390010a).showProgress();
            a aVar = uVar.f169480d;
            String string = aVar.f200444c.getString("realname_verify_process_req_key", "");
            if (!x8.K0(aVar.f169303l)) {
                string = aVar.f169303l;
            }
            new pf4.c(string, text, str, text2).j().s(new s(uVar));
        }
    }
}
