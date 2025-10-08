package com.tencent.mm.plugin.offline;

import android.app.Activity;
import android.os.Bundle;
import com.tencent.mm.plugin.wallet_core.ui.WalletOrderInfoUI;

/* loaded from: classes10.dex */
public class b0 extends com.tencent.mm.wallet_core.h {
    /* JADX WARN: Removed duplicated region for block: B:29:0x0034  */
    @Override // com.tencent.mm.wallet_core.h
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public com.tencent.mm.wallet_core.h A(android.app.Activity r6, android.os.Bundle r7) {
        /*
            r5 = this;
            if (r7 == 0) goto L34
            java.lang.String r0 = "key_trans_id"
            java.lang.String r1 = r7.getString(r0)
            boolean r1 = com.tencent.mm.sdk.platformtools.x8.K0(r1)
            if (r1 != 0) goto Lf
            goto L36
        Lf:
            java.lang.String r0 = "key_orders"
            android.os.Parcelable r0 = r7.getParcelable(r0)
            com.tencent.mm.plugin.wallet_core.model.Orders r0 = (com.tencent.mm.plugin.wallet_core.model.Orders) r0
            if (r0 == 0) goto L34
            java.util.List r1 = r0.M
            if (r1 == 0) goto L34
            java.util.ArrayList r1 = (java.util.ArrayList) r1
            int r1 = r1.size()
            r2 = 1
            if (r1 < r2) goto L34
            java.util.List r0 = r0.M
            r1 = 0
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            java.lang.Object r0 = r0.get(r1)
            com.tencent.mm.plugin.wallet_core.model.Orders$Commodity r0 = (com.tencent.mm.plugin.wallet_core.model.Orders.Commodity) r0
            java.lang.String r0 = r0.f169684r
            goto L36
        L34:
            java.lang.String r0 = ""
        L36:
            rg0.j1.i()
            rg0.y r1 = rg0.j1.n()
            com.tencent.mm.modelbase.s1 r1 = r1.f345592b
            nd3.g r2 = new nd3.g
            java.lang.String r3 = "offlineshowpage"
            java.lang.String r4 = "push"
            r2.<init>(r3, r4, r0)
            r1.g(r2)
            java.lang.Class<com.tencent.mm.plugin.wallet_core.ui.WalletOrderInfoUI> r0 = com.tencent.mm.plugin.wallet_core.ui.WalletOrderInfoUI.class
            r5.B(r6, r0, r7)
            rg0.j1.i()
            rg0.b0 r6 = rg0.j1.u()
            com.tencent.mm.storage.r2 r6 = r6.d()
            com.tencent.mm.storage.y2 r7 = com.tencent.mm.storage.y2.USERINFO_ADDRESS_HAS_SHOW_WALLETOFFLINE2_DIALOG_BOOLEAN_SYNC
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            r6.x(r7, r0)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.offline.b0.A(android.app.Activity, android.os.Bundle):com.tencent.mm.wallet_core.h");
    }

    @Override // com.tencent.mm.wallet_core.h
    public void c(Activity activity, int i16) {
        m(activity);
    }

    @Override // com.tencent.mm.wallet_core.h
    public String e() {
        return "ShowOrderSuccessProcess";
    }

    @Override // com.tencent.mm.wallet_core.h
    public void f(Activity activity, Bundle bundle) {
        g(activity);
        if (this.f200444c.getInt("key_from_scene") == 8) {
            pd3.l.h(this.f200444c.getString("key_appid"));
        }
    }

    @Override // com.tencent.mm.wallet_core.h
    public void o(Activity activity, int i16, Bundle bundle) {
        if (activity instanceof WalletOrderInfoUI) {
            m(activity);
            f(activity, null);
        }
    }

    @Override // com.tencent.mm.wallet_core.h
    public boolean t(Activity activity, Bundle bundle) {
        return false;
    }
}
