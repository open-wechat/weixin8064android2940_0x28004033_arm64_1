package com.tencent.mm.plugin.wallet_core.id_verify;

import android.content.Intent;
import android.view.View;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public class l1 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ WcPayRealnameInputAddressUI f169392d;

    public l1(WcPayRealnameInputAddressUI wcPayRealnameInputAddressUI) {
        this.f169392d = wcPayRealnameInputAddressUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/wallet_core/id_verify/WcPayRealnameInputAddressUI$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        WcPayRealnameInputAddressUI wcPayRealnameInputAddressUI = this.f169392d;
        wcPayRealnameInputAddressUI.hideVKB();
        Intent intent = new Intent();
        int i16 = WcPayRealnameInputAddressUI.f169227u;
        intent.putExtra("key_countrycode", wcPayRealnameInputAddressUI.f169233m);
        intent.putExtra("key_provincecode", wcPayRealnameInputAddressUI.f169234n);
        intent.putExtra("key_citycode", wcPayRealnameInputAddressUI.f169235o);
        intent.putExtra("key_zone", wcPayRealnameInputAddressUI.f169228e.getText());
        intent.putExtra("key_address", wcPayRealnameInputAddressUI.f169229f.getText());
        wcPayRealnameInputAddressUI.setResult(-1, intent);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WcPayRealnameInputAddressUI", "[click okbtn] countryCode: %s, provinceCode: %s \uff0ccityCode\uff1a%s , mZoneEt: %s , mAddressEt\uff1a%s", wcPayRealnameInputAddressUI.f169233m, wcPayRealnameInputAddressUI.f169234n, wcPayRealnameInputAddressUI.f169235o, wcPayRealnameInputAddressUI.f169228e.getText(), wcPayRealnameInputAddressUI.f169229f.getText());
        wcPayRealnameInputAddressUI.finish();
        ie0.a.h(this, "com/tencent/mm/plugin/wallet_core/id_verify/WcPayRealnameInputAddressUI$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
