package com.tencent.mm.plugin.wallet_core.id_verify;

import android.content.Intent;
import android.view.View;
import java.util.ArrayList;

/* loaded from: classes4.dex */
public class v0 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ SwitchRealnameVerifyModeUI f169498d;

    public v0(SwitchRealnameVerifyModeUI switchRealnameVerifyModeUI) {
        this.f169498d = switchRealnameVerifyModeUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/wallet_core/id_verify/SwitchRealnameVerifyModeUI$8", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        Intent intent = new Intent();
        intent.putExtra("wallet_lock_jsapi_scene", 2);
        if (com.tencent.mm.wallet_core.b.a().e()) {
            ((mq4.p) bv4.n0.c(mq4.p.class)).startPaySecurityUseCase(2, null);
        } else {
            oq4.l.j(this.f169498d, "wallet", ".pwd.ui.WalletSecuritySettingUI", intent, null);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/wallet_core/id_verify/SwitchRealnameVerifyModeUI$8", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
