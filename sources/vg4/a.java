package vg4;

import android.app.Activity;
import android.content.Intent;
import com.tencent.mm.autogen.events.WalletLockProtectEvent;
import com.tencent.mm.plugin.walletlock.fingerprint.ui.FingerprintWalletLockUI;
import com.tencent.mm.plugin.walletlock.model.i;
import com.tencent.mm.plugin.walletlock.model.l;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.storage.y2;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import dl.m10;
import java.util.ArrayList;
import java.util.Collections;
import rg0.j1;
import tg4.e;
import tg4.f;

/* loaded from: classes10.dex */
public class a extends com.tencent.mm.plugin.walletlock.model.a {
    @Override // com.tencent.mm.plugin.walletlock.model.a, tg4.g
    public boolean c(Activity activity, f fVar) {
        if (fVar != null && !((i) fVar).a(activity)) {
            return false;
        }
        WalletLockProtectEvent walletLockProtectEvent = new WalletLockProtectEvent();
        m10 m10Var = walletLockProtectEvent.f52301g;
        m10Var.f213567a = 0;
        m10Var.f213568b = activity;
        walletLockProtectEvent.e();
        if (((Integer) walletLockProtectEvent.f52302h.f213642a).intValue() != 17) {
            return false;
        }
        Intent intent = new Intent(activity, (Class<?>) FingerprintWalletLockUI.class);
        intent.addFlags(131072);
        intent.putExtra("action", "action.verify_pattern");
        intent.putExtra("next_action", "next_action.goto_protected_page");
        intent.putExtra("page_intent", activity.getIntent());
        intent.putExtra(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, m(activity));
        intent.setPackage(a3.f181961b);
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.d(activity, arrayList.toArray(), "com/tencent/mm/plugin/walletlock/faceid/FaceIdLockImpl", "protectMeOnCreate", "(Landroid/app/Activity;Lcom/tencent/mm/plugin/walletlock/api/IWalletLock$GuardFilter;)Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        activity.startActivity((Intent) arrayList.get(0));
        ie0.a.f(activity, "com/tencent/mm/plugin/walletlock/faceid/FaceIdLockImpl", "protectMeOnCreate", "(Landroid/app/Activity;Lcom/tencent/mm/plugin/walletlock/api/IWalletLock$GuardFilter;)Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        activity.finish();
        return true;
    }

    @Override // com.tencent.mm.plugin.walletlock.model.a, tg4.g
    public void e(Activity activity, int i16, int i17) {
        super.e(activity, i16, i17);
    }

    @Override // com.tencent.mm.plugin.walletlock.model.a, tg4.g
    public boolean f() {
        return ((Boolean) j1.u().d().m(y2.USERINFO_WALLETLOCK_FACEID_IS_OPENED_BOOLEAN_SYNC, Boolean.FALSE)).booleanValue();
    }

    @Override // com.tencent.mm.plugin.walletlock.model.a, tg4.g
    public void h(Activity activity, f fVar, e eVar) {
    }

    @Override // com.tencent.mm.plugin.walletlock.model.a, tg4.g
    public void init() {
        l lVar = l.instance;
        lVar.k(true);
        lVar.m(3);
    }

    @Override // com.tencent.mm.plugin.walletlock.model.a, tg4.g
    public f j() {
        if (i.f171332a == null) {
            i.f171332a = new i();
        }
        return i.f171332a;
    }
}
