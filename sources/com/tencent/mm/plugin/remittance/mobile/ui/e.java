package com.tencent.mm.plugin.remittance.mobile.ui;

import android.content.ComponentName;
import android.content.Intent;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes.dex */
public class e implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f f147353d;

    public e(f fVar) {
        this.f147353d = fVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        m2.j("MicroMsg.BankMobile.BankMobileRemittanceChooseUI", "kinda transfer to bank pay success, go to launcherUI", null);
        Intent intent = new Intent();
        intent.setComponent(new ComponentName(a3.f181961b, "com.tencent.mm.ui.LauncherUI"));
        intent.addFlags(67108864);
        BankMobileRemittanceChooseUI bankMobileRemittanceChooseUI = this.f147353d.f147356a;
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.d(bankMobileRemittanceChooseUI, arrayList.toArray(), "com/tencent/mm/plugin/remittance/mobile/ui/BankMobileRemittanceChooseUI$4$1", "run", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        bankMobileRemittanceChooseUI.startActivity((Intent) arrayList.get(0));
        ie0.a.f(bankMobileRemittanceChooseUI, "com/tencent/mm/plugin/remittance/mobile/ui/BankMobileRemittanceChooseUI$4$1", "run", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
    }
}
