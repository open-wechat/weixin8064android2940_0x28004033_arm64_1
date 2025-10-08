package com.tencent.mm.plugin.offline;

import android.os.Bundle;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.WalletGetUserInfoEvent;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.plugin.wallet_core.model.Authen;
import com.tencent.mm.plugin.wallet_core.model.Bankcard;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.wallet_core.ui.WalletBaseUI;
import pb0.a3;
import tw4.e1;

/* loaded from: classes10.dex */
public class u extends w95.g {

    /* renamed from: c */
    public final /* synthetic */ v f143687c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u(v vVar, MMActivity mMActivity, w95.b0 b0Var) {
        super(mMActivity, b0Var);
        this.f143687c = vVar;
    }

    @Override // w95.g
    public CharSequence a(int i16) {
        MMActivity mMActivity = this.f390010a;
        return i16 != 0 ? i16 != 1 ? "" : mMActivity.getString(R.string.kk4) : mMActivity.getString(R.string.kk5);
    }

    @Override // w95.g
    public boolean d(Object... objArr) {
        String str = (String) objArr[0];
        v vVar = this.f143687c;
        vVar.f200444c.putString("key_pwd1", str);
        Bankcard bankcardD = pd3.l.d(true);
        if (bankcardD == null) {
            m2.e("MicroMsg.OfflineProcess", "no support bank car for offline", null);
            ((a3) n0.c(a3.class)).Ma().getClass();
            bankcardD = ((a3) n0.c(a3.class)).Ma().k(null, null, true, true);
            if (bankcardD == null) {
                m2.e("MicroMsg.WalletUserInfoManger", "defaultBankcards == null", null);
            }
        }
        Bankcard bankcard = bankcardD;
        if (bankcard == null) {
            m2.e("MicroMsg.OfflineProcess", "no any bank car for offline", null);
            return false;
        }
        String string = vVar.f200444c.getString("oper");
        boolean zK = pd3.l.k();
        w95.b0 b0Var = this.f390011b;
        if (!zK) {
            m2.j("MicroMsg.OfflineProcess", "Offline is not Create ", null);
            b0Var.d(new nd3.k(bankcard, (String) objArr[0], vVar.f200444c.getInt("offline_chg_fee", 0)), true);
        } else if (string != null) {
            m2.j("MicroMsg.OfflineProcess", "oper == ".concat(string), null);
            if (string.equals("create")) {
                b0Var.d(new nd3.k(bankcard, (String) objArr[0], vVar.f200444c.getInt("offline_chg_fee", 0)), true);
            } else if (string.equals("clr")) {
                b0Var.d(new nd3.i(bankcard, str, "clr", 0, ""), true);
            } else if (string.equals("changeto")) {
                b0Var.d(new nd3.i(bankcard, str, "changeto", vVar.f200444c.getInt("offline_chg_fee"), ""), true);
            } else {
                if (!string.equals("freeze")) {
                    return false;
                }
                b0Var.d(new nd3.o(str), true);
            }
        }
        return true;
    }

    @Override // w95.g
    public boolean e(int i16, int i17, String str, n1 n1Var) {
        MMActivity mMActivity = this.f390010a;
        if (i16 != 0 || i17 != 0) {
            if (n1Var instanceof nd3.k) {
                m2.j("MicroMsg.OfflineProcess", "Offline Create is failed!", null);
                nd3.k kVar = (nd3.k) n1Var;
                if (i17 == 410) {
                    e1.z(mMActivity, str, "", mMActivity.getString(R.string.kv1), mMActivity.getString(R.string.sg), new s(this, mMActivity, kVar.f310313s), new t(this, mMActivity));
                    return true;
                }
            }
            return false;
        }
        boolean z16 = n1Var instanceof nd3.k;
        w95.b0 b0Var = this.f390011b;
        v vVar = this.f143687c;
        if (z16) {
            m2.j("MicroMsg.OfflineProcess", "Offline is Create ", null);
            b0Var.d(new nd3.p(vVar.f200444c.getInt("offline_from_scene", -1), null, 8, 0, ""), true);
            vVar.f200444c.putBoolean("is_offline_create", true);
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(22805, 3);
        } else if ((n1Var instanceof nd3.m) || (n1Var instanceof nd3.p)) {
            m2.j("MicroMsg.OfflineProcess", "OfflineQueryUser is ok ", null);
            ((WalletBaseUI) mMActivity).showLoading(false);
            WalletGetUserInfoEvent walletGetUserInfoEvent = new WalletGetUserInfoEvent();
            walletGetUserInfoEvent.f52299g.f213374a = 8;
            walletGetUserInfoEvent.f52300h.f213458a = new r(this);
            walletGetUserInfoEvent.e();
        } else if (n1Var instanceof nd3.i) {
            nd3.i iVar = (nd3.i) n1Var;
            if ("1".equals(iVar.f310298d)) {
                Bundle bundle = new Bundle();
                bundle.putParcelable("key_authen", new Authen());
                bundle.putString("key_pwd1", vVar.f200444c.getString("key_pwd1"));
                bundle.putString("key_mobile", iVar.f310299e);
                bundle.putInt("verify_scene", 1);
                bundle.putInt("offline_add_fee", vVar.f200444c.getInt("offline_chg_fee", 0));
                com.tencent.mm.wallet_core.a.j(mMActivity, f0.class, bundle, null);
                vVar.o(mMActivity, 0, vVar.f200444c);
            } else {
                vVar.f200444c.putBoolean("back_to_coin_purse_ui", true);
                b0Var.d(new nd3.m("" + System.currentTimeMillis(), vVar.f200444c.getInt("offline_from_scene", -1)), false);
            }
        } else if (n1Var instanceof nd3.o) {
            c0.da().Ba(196631, "");
            c0.da().sa().f310277b = null;
            vVar.o(mMActivity, 0, vVar.f200444c);
        }
        return true;
    }
}
