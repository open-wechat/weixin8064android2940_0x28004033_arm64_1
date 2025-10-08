package com.tencent.mm.plugin.wallet.balance.model.lqt;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import com.tencent.kinda.gen.ITransmitKvData;
import com.tencent.mm.R;
import com.tencent.mm.plugin.wallet.balance.ui.lqt.WalletLqtCheckPwdInputDialogUI;
import com.tencent.mm.plugin.wallet_core.model.Bankcard;
import com.tencent.mm.pluginsdk.wallet.PayInfo;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.wallet_core.ui.WalletBaseUI;
import java.util.HashMap;
import java.util.Map;
import wq4.d34;
import wq4.g35;

/* loaded from: classes10.dex */
public class v2 {

    /* renamed from: a, reason: collision with root package name */
    public final h2 f167702a;

    /* renamed from: b, reason: collision with root package name */
    public final WalletBaseUI f167703b;

    /* renamed from: c, reason: collision with root package name */
    public String f167704c;

    /* renamed from: d, reason: collision with root package name */
    public String f167705d;

    /* renamed from: e, reason: collision with root package name */
    public int f167706e;

    /* renamed from: f, reason: collision with root package name */
    public int f167707f;

    /* renamed from: g, reason: collision with root package name */
    public String f167708g;

    /* renamed from: h, reason: collision with root package name */
    public int f167709h;

    /* renamed from: i, reason: collision with root package name */
    public Bankcard f167710i;

    /* renamed from: j, reason: collision with root package name */
    public int f167711j;

    /* renamed from: k, reason: collision with root package name */
    public int f167712k;

    /* renamed from: l, reason: collision with root package name */
    public e65.b f167713l;

    /* renamed from: m, reason: collision with root package name */
    public final Map f167714m;

    /* renamed from: n, reason: collision with root package name */
    public boolean f167715n;

    /* renamed from: o, reason: collision with root package name */
    public g35 f167716o;

    /* renamed from: p, reason: collision with root package name */
    public Bankcard f167717p;

    public v2() {
        this.f167702a = null;
        this.f167703b = null;
        this.f167714m = new HashMap();
        this.f167715n = false;
    }

    public void a() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LqtSaveFetchLogic", "%s pre redeem finish get redeemListId: %s", Integer.valueOf(hashCode()), this.f167708g);
        WalletBaseUI walletBaseUI = this.f167703b;
        Intent intent = new Intent(walletBaseUI, (Class<?>) WalletLqtCheckPwdInputDialogUI.class);
        intent.putExtra("lqt_fetch_pwd_title", walletBaseUI.getString(R.string.kph));
        intent.putExtra("lqt_fetch_pwd_money", (this.f167707f / 100.0d) + "");
        intent.putExtra("lqt_redeem_listid", this.f167708g);
        walletBaseUI.startActivityForResult(intent, 456);
    }

    public final void b(String str, int i16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LqtSaveFetchLogic", "doQueryPurchaseResult", null);
        WalletBaseUI walletBaseUI = this.f167703b;
        walletBaseUI.showLoading(false);
        String stringExtra = walletBaseUI.getIntent().getStringExtra("operate_id");
        e2 e2Var = this.f167702a.f167621c;
        String str2 = this.f167704c;
        String str3 = this.f167705d;
        int i17 = this.f167706e;
        int i18 = this.f167709h;
        int i19 = this.f167712k;
        e2Var.getClass();
        Integer numValueOf = Integer.valueOf(i17);
        Integer numValueOf2 = Integer.valueOf(i18);
        Integer numValueOf3 = Integer.valueOf(i19);
        Integer numValueOf4 = Integer.valueOf(i16);
        e65.q qVar = new e65.q();
        qVar.y(str2, str3, numValueOf, numValueOf2, stringExtra, numValueOf3, numValueOf4);
        qVar.u(e2Var);
        ((e65.q) qVar.s(new t2(this, str))).p(new s2(this));
    }

    public final void c(g35 g35Var, Bankcard bankcard) {
        int i16 = g35Var.f399597i;
        int i17 = 52;
        if (i16 == 2) {
            String str = g35Var.f399594f;
            int i18 = g35Var.f399596h;
            if (bankcard == null) {
                bankcard = this.f167710i;
            }
            if (!this.f167715n || this.f167713l == null) {
                this.f167713l = e65.u.b();
            }
            this.f167713l.b();
            if (i18 > 0) {
                i17 = i18;
            } else if (this.f167709h == 0) {
                i17 = 45;
            }
            String str2 = bankcard != null ? bankcard.field_bindSerial : "";
            String str3 = bankcard != null ? bankcard.field_bankcardType : "";
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LqtSaveFetchLogic", "doKindaSaveLqt, startInWxAppPayUseCase reqKey:%s bindSerial:%s bankType:%s", str, str2, str3);
            Bundle bundle = new Bundle();
            bundle.putString("prepayId", str);
            bundle.putString("bindSerial", str2);
            bundle.putString("bankType", str3);
            bundle.putInt("payScene", i17);
            bundle.putInt("payChannel", 0);
            if (this.f167712k == 14) {
                bundle.putInt("enableDuplicate", 1);
            } else {
                bundle.putInt("enableDuplicate", 0);
            }
            ((mq4.p) bv4.n0.c(mq4.p.class)).startInWxAppPayUseCase(this.f167703b, bundle);
            return;
        }
        if (i16 == 3) {
            ITransmitKvData iTransmitKvDataCreate = ITransmitKvData.create();
            iTransmitKvDataCreate.putInt("payScene", 45);
            if (!TextUtils.isEmpty(g35Var.f399594f)) {
                iTransmitKvDataCreate.putString("prepay_id", g35Var.f399594f);
            }
            iTransmitKvDataCreate.putString("bankType", bankcard.field_bankcardType);
            iTransmitKvDataCreate.putString("bindSerial", bankcard.field_bindSerial);
            if (this.f167712k == 14) {
                iTransmitKvDataCreate.putBool("enableDuplicate", true);
            }
            if (!this.f167715n || this.f167713l == null) {
                this.f167713l = e65.u.b();
            }
            this.f167713l.b();
            ((mq4.p) bv4.n0.c(mq4.p.class)).startUseCase("jointPay", iTransmitKvDataCreate, new p2(this, g35Var, bankcard));
            return;
        }
        String str4 = g35Var.f399594f;
        int i19 = g35Var.f399596h;
        if (bankcard == null) {
            bankcard = this.f167710i;
        }
        if (!this.f167715n || this.f167713l == null) {
            this.f167713l = e65.u.b();
        }
        this.f167713l.b();
        if (i19 > 0) {
            i17 = i19;
        } else if (this.f167709h == 0) {
            i17 = 45;
        }
        WalletBaseUI walletBaseUI = this.f167703b;
        String str5 = bankcard != null ? bankcard.field_bindSerial : "";
        if (x8.K0(str4)) {
            return;
        }
        PayInfo payInfo = new PayInfo();
        payInfo.f181654m = str4;
        payInfo.f181656o = "";
        payInfo.f181657p = null;
        payInfo.f181649e = i17;
        payInfo.f181661t = null;
        payInfo.f181651g = 0;
        mq4.z.f(walletBaseUI, true, str5, payInfo, null, new Intent(), 123);
    }

    public void d(String str) {
        if (this.f167711j == 1) {
            rg0.j1.i();
            rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_LQT_DEFAULTCARD_SAVE_STRING_SYNC, str);
        } else {
            rg0.j1.i();
            rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_LQT_DEFAULTCARD_FETCH_STRING_SYNC, str);
        }
        l0 l0Var = l0.f167643q;
        boolean z16 = false;
        boolean z17 = this.f167711j == 1;
        l0Var.a(z17);
        d34 d34Var = z17 ? l0Var.f167646a : l0Var.f167647b;
        if (d34Var != null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LqtBindQueryInfoCache", "isReqAgainAfterDeal: %s", Boolean.valueOf(d34Var.f397039i));
            z16 = d34Var.f397039i;
        }
        if (z16) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LqtSaveFetchLogic", "saveOrfetchDone, req again after deal", null);
            e(this.f167711j, this.f167709h, 1);
        }
    }

    public void e(int i16, int i17, int i18) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LqtSaveFetchLogic", "updateBindBankcard, mode: %s, accountType: %s", Integer.valueOf(i16), Integer.valueOf(i17));
        e65.b bVarB = e65.u.b();
        this.f167713l = bVarB;
        bVarB.b();
        if (i16 == 1) {
            new j(i17, i18).j().s(new j2(this, i18));
        } else {
            new k(i17, i18).j().s(new k2(this));
        }
    }

    public v2(c2 c2Var, h2 h2Var, WalletBaseUI walletBaseUI, int i16, int i17) {
        this.f167702a = null;
        this.f167703b = null;
        this.f167714m = new HashMap();
        this.f167715n = false;
        this.f167702a = h2Var;
        this.f167703b = walletBaseUI;
        this.f167711j = i16;
    }
}
