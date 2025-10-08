package com.tencent.mm.plugin.walletlock.model;

import android.app.Activity;
import android.content.Intent;
import com.tencent.mm.plugin.walletlock.ui.WalletLockSettingUI;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes10.dex */
public class a implements tg4.g {
    @Override // tg4.g
    public void a(Activity activity, Intent intent, int i16) {
        intent.setClass(activity, WalletLockSettingUI.class);
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Integer.valueOf(i16));
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.k(activity, arrayList.toArray(), "com/tencent/mm/plugin/walletlock/model/BaseWalletLockImpl", "startWalletLockManagerUIForResult", "(Landroid/app/Activity;Landroid/content/Intent;I)V", "android/app/Activity", "startActivityForResult", "(Landroid/content/Intent;I)V");
    }

    @Override // tg4.g
    public boolean b() {
        return false;
    }

    @Override // tg4.g
    public boolean c(Activity activity, tg4.f fVar) {
        return false;
    }

    @Override // tg4.g
    public void d(Activity activity, int i16) {
    }

    @Override // tg4.g
    public void e(Activity activity, int i16, int i17) {
        m2.j("MicroMsg.BaseWalletLockImpl", "enterNewWalletLockProcessForResult walletLockType: %d, requestCode: %d", Integer.valueOf(i16), Integer.valueOf(i17));
        if (i16 == 1) {
            if (i16 != 1) {
                return;
            }
            Intent intent = new Intent();
            intent.putExtra("action", "action.verify_paypwd");
            intent.putExtra("next_action", "next_action.switch_on_pattern");
            intent.putExtra("key_wallet_lock_type", 1);
            oq4.l.n(activity, "wallet", ".pwd.ui.WalletLockCheckPwdUI", intent, i17);
            return;
        }
        if (i16 == 2 && i16 == 2) {
            Intent intent2 = new Intent();
            intent2.putExtra("action", "action.verify_paypwd");
            intent2.putExtra("next_action", "next_action.switch_on_pattern");
            intent2.putExtra("key_wallet_lock_type", 2);
            m2.j("MicroMsg.FingerprintLockImpl", "enterNewWalletLockProcessForResult start check pwd ui, wallet lock type: %d", Integer.valueOf(i16));
            oq4.l.n(activity, "wallet", ".pwd.ui.WalletLockCheckPwdUI", intent2, i17);
        }
    }

    @Override // tg4.g
    public boolean f() {
        return false;
    }

    @Override // tg4.g
    public void g(Activity activity) {
    }

    @Override // tg4.g
    public void h(Activity activity, tg4.f fVar, tg4.e eVar) {
    }

    @Override // tg4.g
    public void i(Activity activity, int i16) {
        m2.j("MicroMsg.BaseWalletLockImpl", "enterNewWalletLockProcess walletLockType: %d", Integer.valueOf(i16));
        if (i16 == 1) {
            if (i16 != 1) {
                return;
            }
            Intent intent = new Intent();
            intent.putExtra("action", "action.verify_paypwd");
            intent.putExtra("next_action", "next_action.switch_on_pattern");
            intent.putExtra("key_wallet_lock_type", 1);
            oq4.l.j(activity, "wallet", ".pwd.ui.WalletLockCheckPwdUI", intent, null);
            return;
        }
        if (i16 == 2 && i16 == 2) {
            Intent intent2 = new Intent();
            intent2.putExtra("action", "action.verify_paypwd");
            intent2.putExtra("next_action", "next_action.switch_on_pattern");
            intent2.putExtra("key_wallet_lock_type", 2);
            oq4.l.j(activity, "wallet", ".pwd.ui.WalletLockCheckPwdUI", intent2, null);
        }
    }

    @Override // tg4.g
    public void init() {
        l.instance.m(0);
    }

    @Override // tg4.g
    public tg4.f j() {
        return null;
    }

    @Override // tg4.g
    public void k(int i16) {
    }

    @Override // tg4.g
    public void l(Activity activity, Intent intent) {
        intent.setClass(activity, WalletLockSettingUI.class);
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.d(activity, arrayList.toArray(), "com/tencent/mm/plugin/walletlock/model/BaseWalletLockImpl", "startWalletLockManagerUI", "(Landroid/app/Activity;Landroid/content/Intent;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        activity.startActivity((Intent) arrayList.get(0));
        ie0.a.f(activity, "com/tencent/mm/plugin/walletlock/model/BaseWalletLockImpl", "startWalletLockManagerUI", "(Landroid/app/Activity;Landroid/content/Intent;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
    }

    public int m(Activity activity) {
        m2.j("MicroMsg.BaseWalletLockImpl", "activity %s", activity.getClass().getSimpleName());
        if (activity.getClass().getSimpleName().equals("MallIndexUI") || activity.getClass().getSimpleName().equals("MallIndexUIv2")) {
            return 1;
        }
        return activity.getClass().getSimpleName().equals("WalletOfflineCoinPurseUI") ? 2 : -1;
    }
}
