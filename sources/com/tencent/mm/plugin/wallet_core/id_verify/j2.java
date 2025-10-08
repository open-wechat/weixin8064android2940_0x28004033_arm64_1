package com.tencent.mm.plugin.wallet_core.id_verify;

import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.wallet_core.id_verify.model.Profession;
import com.tenpay.android.wechat.TenpaySecureEncrypt;
import java.util.ArrayList;
import wq4.l75;

/* loaded from: classes10.dex */
public class j2 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WcPayRealnameVerifyIdInputUI f169380d;

    public j2(WcPayRealnameVerifyIdInputUI wcPayRealnameVerifyIdInputUI) {
        this.f169380d = wcPayRealnameVerifyIdInputUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/wallet_core/id_verify/WcPayRealnameVerifyIdInputUI$16", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        WcPayRealnameVerifyIdInputUI wcPayRealnameVerifyIdInputUI = this.f169380d;
        WcPayRealnameVerifyIdInputUI.L6(wcPayRealnameVerifyIdInputUI);
        wcPayRealnameVerifyIdInputUI.hideTenpayKB();
        wcPayRealnameVerifyIdInputUI.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WcPayRealnameVerifyIdInputUI", "click next btn\uff1ado verify real name", null);
        String string = wcPayRealnameVerifyIdInputUI.getInput().getString("key_realname_sessionid");
        String str = wcPayRealnameVerifyIdInputUI.getString(R.string.j1n).equals(wcPayRealnameVerifyIdInputUI.B.f169441e.getValue()) ? "1" : "2";
        boolean zIsShown = wcPayRealnameVerifyIdInputUI.f169268n.isShown();
        TenpaySecureEncrypt tenpaySecureEncrypt = wcPayRealnameVerifyIdInputUI.U;
        wcPayRealnameVerifyIdInputUI.doSceneProgress(new pf4.g((String) wcPayRealnameVerifyIdInputUI.B.f169440d.getValue(), (String) wcPayRealnameVerifyIdInputUI.B.f169443g.getValue(), wcPayRealnameVerifyIdInputUI.V, ((l75) wcPayRealnameVerifyIdInputUI.B.f169442f.getValue()).f403820d.f413185d, (Profession) wcPayRealnameVerifyIdInputUI.B.f169450q.getValue(), (String) wcPayRealnameVerifyIdInputUI.B.f169445i.getValue(), (String) wcPayRealnameVerifyIdInputUI.B.f169446m.getValue(), (String) wcPayRealnameVerifyIdInputUI.B.f169447n.getValue(), zIsShown ? tenpaySecureEncrypt.desedeEncode(String.format("%04d%02d%02d", Integer.valueOf(wcPayRealnameVerifyIdInputUI.M), Integer.valueOf(wcPayRealnameVerifyIdInputUI.N), Integer.valueOf(wcPayRealnameVerifyIdInputUI.P)), com.tencent.mm.wallet_core.ui.r1.D()) : "", ((Integer) wcPayRealnameVerifyIdInputUI.B.f169454u.getValue()).intValue(), wcPayRealnameVerifyIdInputUI.f169271q.isShown() ? tenpaySecureEncrypt.desedeEncode(String.format("%04d%02d%02d", Integer.valueOf(wcPayRealnameVerifyIdInputUI.Q), Integer.valueOf(wcPayRealnameVerifyIdInputUI.R), Integer.valueOf(wcPayRealnameVerifyIdInputUI.S)), com.tencent.mm.wallet_core.ui.r1.D()) : "", (String) wcPayRealnameVerifyIdInputUI.B.f169456w.getValue(), string, (String) wcPayRealnameVerifyIdInputUI.B.f169452s.getValue(), (String) wcPayRealnameVerifyIdInputUI.B.f169449p.getValue(), str, wcPayRealnameVerifyIdInputUI.getInput().getBoolean("key_marketing_switch_closed", false), (String) wcPayRealnameVerifyIdInputUI.B.f169453t.getValue(), wcPayRealnameVerifyIdInputUI.W, wcPayRealnameVerifyIdInputUI.f169267m.isShown() ? tenpaySecureEncrypt.desedeEncode(String.format("%04d%02d%02d", Integer.valueOf(wcPayRealnameVerifyIdInputUI.f169261J), Integer.valueOf(wcPayRealnameVerifyIdInputUI.K), Integer.valueOf(wcPayRealnameVerifyIdInputUI.L)), com.tencent.mm.wallet_core.ui.r1.D()) : ""), true);
        ie0.a.h(this, "com/tencent/mm/plugin/wallet_core/id_verify/WcPayRealnameVerifyIdInputUI$16", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
