package com.tencent.mm.plugin.wallet.bind.ui;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.AdapterView;
import bv4.n0;
import com.tencent.kinda.gen.ITransmitKvData;
import com.tencent.mm.autogen.events.BankcardLogoReadyEvent;
import com.tencent.mm.plugin.wallet_core.model.Bankcard;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.y2;
import com.tencent.mm.wallet_core.ui.r1;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import pb0.a3;
import rf4.u1;
import rg0.j1;

/* loaded from: classes10.dex */
public class w implements AdapterView.OnItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WalletBankcardManageUI f168629d;

    public w(WalletBankcardManageUI walletBankcardManageUI) {
        this.f168629d = walletBankcardManageUI;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView adapterView, View view, int i16, long j16) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(adapterView);
        arrayList.add(view);
        arrayList.add(Integer.valueOf(i16));
        arrayList.add(Long.valueOf(j16));
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/wallet/bind/ui/WalletBankcardManageUI$6", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V", this, array);
        final Bankcard bankcard = (Bankcard) adapterView.getAdapter().getItem(i16);
        r1.s0(18, 1);
        WalletBankcardManageUI walletBankcardManageUI = this.f168629d;
        if (bankcard != null) {
            c cVar = walletBankcardManageUI.f168536m;
            List list = cVar.f168603h;
            if (list != null && !((ArrayList) list).isEmpty()) {
                Iterator it = ((ArrayList) cVar.f168603h).iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    String str = (String) it.next();
                    if (str.equals(bankcard.field_bindSerial)) {
                        ((ArrayList) cVar.f168603h).remove(str);
                        j1.i();
                        j1.u().d().x(y2.USERINFO_WALLET_BANKCARD_SERIAL_STRING_SYNC, x8.c1(cVar.f168603h, ","));
                        break;
                    }
                }
            }
            if (bankcard.L0()) {
                if (bankcard.field_wxcreditState == 0) {
                    if (d.a(bankcard)) {
                        j1.i();
                        String str2 = (String) j1.u().d().l(196659, null);
                        StringBuilder sb6 = new StringBuilder();
                        if (TextUtils.isEmpty(str2)) {
                            sb6.append(bankcard.field_bankcardType);
                        } else {
                            sb6.append(str2);
                            sb6.append("&");
                            sb6.append(bankcard.field_bankcardType);
                        }
                        j1.i();
                        j1.u().d().w(196659, sb6.toString());
                    }
                    Bundle bundle = new Bundle();
                    bundle.putParcelable("key_bankcard", bankcard);
                    bundle.putString("key_bank_username", bankcard.field_bizUsername);
                    bundle.putString("key_bank_type", bankcard.field_bankcardType);
                    com.tencent.mm.wallet_core.a.k(walletBankcardManageUI, "wxcredit", "WXCreditOpenProcess", bundle, null);
                } else {
                    Bundle bundle2 = new Bundle();
                    bundle2.putParcelable("key_bankcard", bankcard);
                    com.tencent.mm.wallet_core.a.k(walletBankcardManageUI, "wxcredit", "WXCreditManagerProcess", bundle2, null);
                }
            } else if (bankcard.J0()) {
                walletBankcardManageUI.getClass();
                m2.j("MicroMsg.WalletBankcardManageUI", "do honey pay card back", null);
                if (dy2.h.g()) {
                    ITransmitKvData iTransmitKvDataCreate = ITransmitKvData.create();
                    iTransmitKvDataCreate.putString("card_id", bankcard.field_bindSerial);
                    ((mq4.p) n0.c(mq4.p.class)).startUseCase("honeyPayCardBackUseCase", iTransmitKvDataCreate, new x(walletBankcardManageUI));
                } else {
                    Intent intent = new Intent();
                    intent.putExtra("key_card_no", bankcard.field_bindSerial);
                    oq4.l.j(walletBankcardManageUI, "honey_pay", ".ui.HoneyPayCardBackUI", intent, null);
                }
            } else {
                u1 u1VarP = ((a3) n0.c(a3.class)).Ma().p();
                boolean z16 = (u1VarP.f345152a & 4096) > 0;
                m2.j("MicroMsg.WalletSwitchConfig", "isReportLocation, ret = %s switchBit %s", Boolean.valueOf(z16), Integer.valueOf(u1VarP.f345152a));
                if (z16) {
                    m2.j("MicroMsg.WalletBankcardManageUI", "jump to H5 bankcard detail page", null);
                    j1.i();
                    String str3 = (String) j1.u().d().m(y2.USERINFO_WALLET_BANKCARD_DETAIL_URL_STRING_SYNC, "");
                    j1.i();
                    long jLongValue = ((Long) j1.u().d().m(y2.USERINFO_WALLET_BANKCARD_DETAIL_URL_TIMESTAMP_LONG_SYNC, 0L)).longValue();
                    long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
                    if (x8.K0(str3) || jCurrentTimeMillis - jLongValue >= 7200) {
                        m2.j("MicroMsg.WalletBankcardManageUI", "listen BankcardLogoReadyEvent for newest url", null);
                        final com.tencent.mm.app.b0 b0Var = com.tencent.mm.app.b0.f50648d;
                        new IListener<BankcardLogoReadyEvent>(b0Var) { // from class: com.tencent.mm.plugin.wallet.bind.ui.WalletBankcardManageUI$6$1
                            {
                                this.__eventId = 585646942;
                            }

                            @Override // com.tencent.mm.sdk.event.IListener
                            public boolean callback(IEvent iEvent) {
                                dead();
                                m2.j("MicroMsg.WalletBankcardManageUI", "BankcardLogoReady,jump bank url", null);
                                this.f168552e.f168629d.O6(bankcard);
                                return true;
                            }
                        }.alive();
                    } else {
                        m2.j("MicroMsg.WalletBankcardManageUI", "bank's url is not null", null);
                        walletBankcardManageUI.O6(bankcard);
                    }
                } else {
                    walletBankcardManageUI.P6(bankcard);
                }
            }
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(14422, 1, bankcard.field_bankcardType);
        } else {
            walletBankcardManageUI.L6(null);
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(14422, 2);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/wallet/bind/ui/WalletBankcardManageUI$6", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V");
    }
}
