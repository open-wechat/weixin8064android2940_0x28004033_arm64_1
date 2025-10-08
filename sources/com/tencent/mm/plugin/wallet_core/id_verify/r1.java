package com.tencent.mm.plugin.wallet_core.id_verify;

import android.view.View;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public class r1 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ WcPayRealnameVerifyCodeUI f169465d;

    public r1(WcPayRealnameVerifyCodeUI wcPayRealnameVerifyCodeUI) {
        this.f169465d = wcPayRealnameVerifyCodeUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/wallet_core/id_verify/WcPayRealnameVerifyCodeUI$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        WcPayRealnameVerifyCodeUI wcPayRealnameVerifyCodeUI = this.f169465d;
        if (wcPayRealnameVerifyCodeUI.f169256o == null) {
            wcPayRealnameVerifyCodeUI.f169256o = new a2(wcPayRealnameVerifyCodeUI, 60000L, 1000L);
        }
        wcPayRealnameVerifyCodeUI.f169258q = true;
        wcPayRealnameVerifyCodeUI.f169251g.setEnabled(false);
        wcPayRealnameVerifyCodeUI.f169256o.start();
        w95.g netController = wcPayRealnameVerifyCodeUI.getNetController();
        if (netController instanceof u) {
            u uVar = (u) netController;
            String text = wcPayRealnameVerifyCodeUI.f169249e.getText();
            String str = wcPayRealnameVerifyCodeUI.f169257p;
            uVar.getClass();
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RealNameVerifyProcess", "do resend verify code", null);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RealNameVerifyProcess", "do send sms: %s", text);
            a aVar = uVar.f169480d;
            String string = aVar.f200444c.getString("realname_verify_process_req_key", "");
            if (!x8.K0(aVar.f169303l)) {
                string = aVar.f169303l;
            }
            new pf4.b(text, str, uVar.f169479c, string).j().s(new t(uVar));
            int i16 = uVar.f169479c;
            if (i16 == 0) {
                uVar.f169479c = i16 + 1;
            }
        } else {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.WcPayRealNameVerifyCodeUI", "wrong controller", null);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/wallet_core/id_verify/WcPayRealnameVerifyCodeUI$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
