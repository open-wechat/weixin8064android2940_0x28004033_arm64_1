package com.tencent.mm.plugin.wallet_ecard.ui;

import android.os.Bundle;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.wallet_core.model.Bankcard;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public class l implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ WalletECardLogoutUI f171013d;

    public l(WalletECardLogoutUI walletECardLogoutUI) {
        this.f171013d = walletECardLogoutUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/wallet_ecard/ui/WalletECardLogoutUI$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        int i16 = WalletECardLogoutUI.f170990p;
        WalletECardLogoutUI walletECardLogoutUI = this.f171013d;
        walletECardLogoutUI.getClass();
        m2.j("MicroMsg.WalletECardLogoutUI", "do logout", null);
        Bundle bundle = new Bundle();
        bundle.putBoolean("key_is_show_detail", false);
        Bankcard bankcard = new Bankcard();
        bankcard.field_bindSerial = walletECardLogoutUI.f170997n;
        bankcard.field_bankcardType = walletECardLogoutUI.f170998o;
        bundle.putParcelable("key_bankcard", bankcard);
        bundle.putInt(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, 2);
        bundle.putString("key_check_pwd_title", walletECardLogoutUI.getString(R.string.kk6));
        com.tencent.mm.wallet_core.a.j(walletECardLogoutUI, je4.b.class, bundle, null);
        ie0.a.h(this, "com/tencent/mm/plugin/wallet_ecard/ui/WalletECardLogoutUI$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
