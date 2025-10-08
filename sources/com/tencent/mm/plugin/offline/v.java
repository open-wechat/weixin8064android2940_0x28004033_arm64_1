package com.tencent.mm.plugin.offline;

import android.app.Activity;
import android.os.Bundle;
import com.tencent.mm.plugin.wallet_core.ui.WalletCheckPwdUI;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.wallet_core.ui.WalletBaseUI;

/* loaded from: classes10.dex */
public class v extends com.tencent.mm.wallet_core.h {
    @Override // com.tencent.mm.wallet_core.h
    public com.tencent.mm.wallet_core.h A(Activity activity, Bundle bundle) {
        B(activity, WalletCheckPwdUI.class, bundle);
        return this;
    }

    @Override // com.tencent.mm.wallet_core.h
    public void c(Activity activity, int i16) {
        if (activity != null) {
            activity.finish();
        }
    }

    @Override // com.tencent.mm.wallet_core.h
    public String e() {
        return "OfflineProcess";
    }

    @Override // com.tencent.mm.wallet_core.h
    public void f(Activity activity, Bundle bundle) {
        m(activity);
        if (bundle == null || !bundle.getBoolean("is_offline_create")) {
            return;
        }
        pd3.l.v((WalletBaseUI) activity);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0012  */
    @Override // com.tencent.mm.wallet_core.h
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void m(android.app.Activity r10) {
        /*
            r9 = this;
            if (r10 == 0) goto L5e
            android.os.Bundle r0 = r9.f200444c
            java.lang.String r1 = "offline_from_scene"
            r2 = -1
            int r0 = r0.getInt(r1, r2)
            r1 = 2
            r2 = 1
            if (r0 != r2) goto L10
            goto L21
        L10:
            if (r0 != r1) goto L14
        L12:
            r1 = r2
            goto L21
        L14:
            r1 = 3
            if (r0 != r1) goto L18
            goto L21
        L18:
            r1 = 4
            if (r0 != r1) goto L1d
            r1 = 6
            goto L21
        L1d:
            r3 = 8
            if (r0 != r3) goto L12
        L21:
            com.tencent.mm.plugin.report.service.g0 r3 = com.tencent.mm.plugin.report.service.g0.INSTANCE
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            java.lang.Object[] r1 = new java.lang.Object[]{r1}
            r4 = 14096(0x3710, float:1.9753E-41)
            r3.c(r4, r1)
            java.lang.ref.WeakReference r1 = r9.f200443b
            java.lang.Object r1 = r1.get()
            android.content.Context r1 = (android.content.Context) r1
            boolean r3 = r1 instanceof com.tencent.mm.plugin.offline.ui.WalletOfflineCoinPurseUI
            if (r3 == 0) goto L41
            com.tencent.mm.plugin.offline.ui.WalletOfflineCoinPurseUI r1 = (com.tencent.mm.plugin.offline.ui.WalletOfflineCoinPurseUI) r1
            r1.finish()
        L41:
            android.content.Intent r7 = new android.content.Intent
            java.lang.Class<com.tencent.mm.plugin.offline.ui.WalletOfflineEntranceUI> r1 = com.tencent.mm.plugin.offline.ui.WalletOfflineEntranceUI.class
            r7.<init>(r10, r1)
            java.lang.String r1 = "key_from_scene"
            r7.putExtra(r1, r0)
            java.lang.String r0 = "is_offline_create"
            r7.putExtra(r0, r2)
            java.lang.Class<com.tencent.mm.plugin.offline.ui.WalletOfflineEntranceUI> r5 = com.tencent.mm.plugin.offline.ui.WalletOfflineEntranceUI.class
            r8 = 1
            r6 = -1
            r3 = r9
            r4 = r10
            r3.h(r4, r5, r6, r7, r8)
            r10.finish()
        L5e:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.offline.v.m(android.app.Activity):void");
    }

    @Override // com.tencent.mm.wallet_core.h
    public void o(Activity activity, int i16, Bundle bundle) {
        if (activity instanceof WalletCheckPwdUI) {
            m(activity);
        }
    }

    @Override // com.tencent.mm.wallet_core.h
    public w95.g p(MMActivity mMActivity, w95.b0 b0Var) {
        if (mMActivity instanceof WalletCheckPwdUI) {
            return new u(this, mMActivity, b0Var);
        }
        return null;
    }

    @Override // com.tencent.mm.wallet_core.h
    public boolean t(Activity activity, Bundle bundle) {
        return false;
    }
}
