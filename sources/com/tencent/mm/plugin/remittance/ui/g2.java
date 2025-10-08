package com.tencent.mm.plugin.remittance.ui;

import android.content.Context;
import android.content.Intent;
import com.tencent.mm.wallet_core.ui.WalletBaseUI;
import java.lang.ref.WeakReference;

/* loaded from: classes10.dex */
public class g2 {

    /* renamed from: a, reason: collision with root package name */
    public WeakReference f148418a;

    public static synchronized g2 b() {
        return f2.f148391a;
    }

    public boolean a(int i16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RemittanceControlLogic", "finishRemitLargeMoneyUI()\uff0cscene %s", Integer.valueOf(i16));
        Context context = (Context) this.f148418a.get();
        if (context == null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RemittanceControlLogic", "getContext() == null", null);
            return false;
        }
        if (!(context instanceof RemittanceLargeMoneyUI)) {
            return false;
        }
        com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.RemittanceControlLogic", "is RemittanceLargeMoneyUI", null);
        RemittanceLargeMoneyUI remittanceLargeMoneyUI = (RemittanceLargeMoneyUI) context;
        Intent intent = new Intent();
        intent.putExtra("key_close_scene", i16);
        remittanceLargeMoneyUI.setResult(-1, intent);
        remittanceLargeMoneyUI.finish();
        return true;
    }

    public void c(Context context) {
        Object[] objArr = new Object[1];
        objArr[0] = context != null ? context.getClass().getSimpleName() : "null";
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RemittanceControlLogic", "attach() %s", objArr);
        this.f148418a = new WeakReference(context);
    }

    public boolean d() {
        com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.RemittanceControlLogic", "showSafeProgress()", null);
        Context context = (Context) this.f148418a.get();
        if (context == null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RemittanceControlLogic", "getContext() == null", null);
            return false;
        }
        if ((context instanceof RemittanceUI) || !(context instanceof WalletBaseUI)) {
            return false;
        }
        ((WalletBaseUI) context).showSafeProgress();
        return true;
    }
}
