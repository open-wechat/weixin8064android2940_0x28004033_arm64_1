package com.tencent.mm.plugin.remittance.mobile.ui;

import android.content.ComponentName;
import android.content.Intent;
import android.webkit.ValueCallback;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import java.util.Collections;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class d implements ValueCallback {

    /* renamed from: a */
    public final /* synthetic */ BankMobileRemittanceChooseUI f147350a;

    public d(BankMobileRemittanceChooseUI bankMobileRemittanceChooseUI) {
        this.f147350a = bankMobileRemittanceChooseUI;
    }

    @Override // android.webkit.ValueCallback
    public void onReceiveValue(Object obj) {
        String str = (String) obj;
        m2.j("MicroMsg.BankMobile.BankMobileRemittanceChooseUI", "on receive value: %s", str);
        if (x8.K0(str)) {
            return;
        }
        try {
            String strOptString = new JSONObject(str).optString("payState", "");
            if (x8.K0(strOptString) || !strOptString.equals(oa.b.SUCCESS)) {
                return;
            }
            m2.j("MicroMsg.BankMobile.BankMobileRemittanceChooseUI", "mini program pay success, go to launcherUI", null);
            Intent intent = new Intent();
            intent.setComponent(new ComponentName(a3.f181961b, "com.tencent.mm.ui.LauncherUI"));
            intent.addFlags(67108864);
            BankMobileRemittanceChooseUI bankMobileRemittanceChooseUI = this.f147350a;
            ArrayList arrayList = new ArrayList();
            arrayList.add(intent);
            Collections.reverse(arrayList);
            ie0.a.d(bankMobileRemittanceChooseUI, arrayList.toArray(), "com/tencent/mm/plugin/remittance/mobile/ui/BankMobileRemittanceChooseUI$3", "onReceiveValue", "(Ljava/lang/String;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            bankMobileRemittanceChooseUI.startActivity((Intent) arrayList.get(0));
            ie0.a.f(bankMobileRemittanceChooseUI, "com/tencent/mm/plugin/remittance/mobile/ui/BankMobileRemittanceChooseUI$3", "onReceiveValue", "(Ljava/lang/String;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        } catch (JSONException e16) {
            m2.n("MicroMsg.BankMobile.BankMobileRemittanceChooseUI", e16, "parse mini program response error", e16);
        }
    }
}
