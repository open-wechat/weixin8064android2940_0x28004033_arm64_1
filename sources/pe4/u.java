package pe4;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.WalletPayResultEvent;
import com.tencent.mm.plugin.wallet.balance.ui.WalletBalanceManagerUI;
import com.tencent.mm.plugin.wallet.balance.ui.WalletBalanceResultUI;
import com.tencent.mm.plugin.wallet.bind.ui.WalletResetInfoUI;
import com.tencent.mm.plugin.wallet.pay.ui.WalletChangeBankcardUI;
import com.tencent.mm.plugin.wallet.pay.ui.WalletPayUI;
import com.tencent.mm.plugin.wallet_core.model.Bankcard;
import com.tencent.mm.plugin.wallet_core.model.Orders;
import com.tencent.mm.plugin.wallet_core.ui.WalletBankcardIdUI;
import com.tencent.mm.plugin.wallet_core.ui.WalletCardElementUI;
import com.tencent.mm.plugin.wallet_core.ui.WalletCheckPwdUI;
import com.tencent.mm.plugin.wallet_core.ui.WalletOrderInfoUI;
import com.tencent.mm.plugin.wallet_core.ui.WalletPwdConfirmUI;
import com.tencent.mm.plugin.wallet_core.ui.WalletSelectBankcardUI;
import com.tencent.mm.plugin.wallet_core.ui.WalletSetPasswordUI;
import com.tencent.mm.plugin.wallet_core.ui.WalletSwitchVerifyPhoneUI;
import com.tencent.mm.plugin.wallet_core.ui.WalletVerifyCodeUI;
import com.tencent.mm.plugin.wallet_core.ui.WalletVerifyIdCardUI;
import com.tencent.mm.pluginsdk.wallet.PayInfo;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x3;
import com.tencent.mm.sdk.platformtools.z;
import com.tencent.mm.storage.y2;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.wallet_core.model.i1;
import com.tencent.mm.wallet_core.ui.WalletBaseUI;
import dl.r10;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import me4.f1;
import pb0.a3;
import rg0.j1;
import w95.b0;

/* loaded from: classes10.dex */
public class u extends hf4.b {

    /* renamed from: d */
    public final List f326779d = new ArrayList();

    /* renamed from: e */
    public re4.b f326780e;

    @Override // hf4.b, com.tencent.mm.wallet_core.h
    public com.tencent.mm.wallet_core.h A(Activity activity, Bundle bundle) {
        PayInfo payInfo = (PayInfo) bundle.getParcelable("key_pay_info");
        bundle.putInt("key_pay_scene", payInfo.f181649e);
        bundle.putInt("key_pay_channel", payInfo.f181651g);
        if (F(activity, bundle)) {
            m2.s("MicroMsg.PayProcess", "hy: has err. return", null);
            return this;
        }
        int i16 = bundle.getInt("key_pay_flag", 0);
        if ((i16 == 2 || i16 == 1) && payInfo.f181649e == 11) {
            i1.b(13);
        }
        m2.j("MicroMsg.PayProcess", "start pay_flag : " + bundle.getInt("key_pay_flag", 0), null);
        int i17 = bundle.getInt("key_pay_flag", 0);
        if (i17 == 1) {
            m2.j("MicroMsg.PayProcess", "start Process : PayRegBindProcess", null);
            B(activity, WalletBankcardIdUI.class, bundle);
        } else if (i17 == 2) {
            m2.j("MicroMsg.PayProcess", "start Process : PayBindProcess", null);
            B(activity, WalletCheckPwdUI.class, bundle);
        } else if (i17 == 3) {
            if (!bundle.getBoolean("key_need_verify_sms", false) || r()) {
                m2.j("MicroMsg.PayProcess", "jump to result ui!", null);
                G(activity, bundle);
            } else {
                m2.j("MicroMsg.PayProcess", "domestic and verify sms!", null);
                B(activity, WalletVerifyCodeUI.class, bundle);
            }
        }
        return this;
    }

    public final boolean F(Activity activity, Bundle bundle) {
        int i16 = bundle.getInt("key_err_code", 0);
        m2.j("MicroMsg.PayProcess", "dealwithErr(), errCode %d", Integer.valueOf(i16));
        if (i16 == -1004) {
            this.f200444c.putInt("key_pay_flag", 3);
            this.f200444c.putInt("key_err_code", 0);
            int iIntValue = ((Integer) j1.u().d().m(y2.USERINFO_FORCE_USE_NEW_CASHIER_INT_SYNC, 0)).intValue();
            if (vs4.c.a()) {
                iIntValue = 1;
            } else {
                String str = z.f182616a;
            }
            Orders orders = (Orders) this.f200444c.getParcelable("key_orders");
            if (iIntValue == 1 || (orders != null && orders.f169662t1 == 1)) {
                Bundle bundle2 = new Bundle();
                bundle2.putBoolean("direc_change_bankcard", true);
                bundle2.putBoolean("send_cancel_event", false);
                d(activity, WalletPayUI.class, bundle2, 0);
            } else {
                B(activity, WalletChangeBankcardUI.class, bundle);
            }
            return true;
        }
        if (i16 == -1003) {
            if (f1.aa().da().w()) {
                bundle.putInt("key_pay_flag", 2);
                bundle.putInt("key_err_code", 0);
                B(activity, WalletCheckPwdUI.class, bundle);
            } else {
                bundle.putInt("key_pay_flag", 1);
                bundle.putInt("key_err_code", 0);
                B(activity, WalletBankcardIdUI.class, bundle);
            }
            return true;
        }
        if (i16 != 402 && i16 != 403 && i16 != 408) {
            if (i16 == 417) {
                bundle.putInt("key_err_code", 0);
                B(activity, WalletSwitchVerifyPhoneUI.class, bundle);
                return true;
            }
            if (i16 != 418) {
                return false;
            }
            bundle.putInt("key_err_code", 0);
            B(activity, WalletResetInfoUI.class, bundle);
            return true;
        }
        Bankcard bankcard = (Bankcard) this.f200444c.get("key_bankcard");
        if (bankcard == null || !bankcard.E0()) {
            B(activity, WalletResetInfoUI.class, bundle);
        } else if (((a3) n0.c(a3.class)).Ma().h() == null || ((a3) n0.c(a3.class)).Ma().h().size() <= 0) {
            B(activity, WalletBankcardIdUI.class, bundle);
        } else {
            m2.j("MicroMsg.PayProcess", "hy: go to select bankcard ui", null);
            Bundle bundle3 = new Bundle();
            bundle3.putBoolean("key_is_show_new_bankcard", true);
            bundle3.putInt("key_scene", 0);
            bundle3.putParcelableArrayList("key_showing_bankcards", ((a3) n0.c(a3.class)).Ma().h());
            bundle3.putString("key_top_tips", activity.getString(R.string.kz5));
            B(activity, WalletSelectBankcardUI.class, bundle3);
        }
        return true;
    }

    public final void G(Activity activity, Bundle bundle) {
        Bundle bundle2 = this.f200444c;
        if (bundle2 != null && bundle2.containsKey("key_realname_guide_helper")) {
            if (bundle == null) {
                bundle = new Bundle();
            }
            bundle.putParcelable("key_realname_guide_helper", this.f200444c.getParcelable("key_realname_guide_helper"));
        }
        int i16 = bundle.getInt("key_pay_scene", 6);
        m2.j("MicroMsg.PayProcess", "jumpToResultUI() payScene:%d", Integer.valueOf(i16));
        if (i16 == 11 || i16 == 21) {
            B(activity, WalletBalanceResultUI.class, bundle);
            return;
        }
        if (i16 == 5 || i16 == 31 || i16 == 32 || i16 == 33 || i16 == 48) {
            PayInfo payInfo = (PayInfo) bundle.getParcelable("key_pay_info");
            if (payInfo == null || payInfo.L != 1) {
                D(activity, "remittance", ".ui.RemittanceResultUI", bundle);
                return;
            } else {
                m2.j("MicroMsg.PayProcess", "is busi f2f", null);
                f(activity, bundle);
                return;
            }
        }
        if (i16 == 37 || i16 == 39 || i16 == 42 || i16 == 45 || i16 == 52 || i16 == 49) {
            f(activity, bundle);
        } else if (i16 == 56) {
            D(activity, "remittance", ".mobile.ui.MobileRemitResultUI", bundle);
        } else {
            B(activity, WalletOrderInfoUI.class, bundle);
        }
    }

    @Override // com.tencent.mm.wallet_core.h
    public void b(WalletBaseUI walletBaseUI) {
        ((ArrayList) this.f326779d).add(new WeakReference(walletBaseUI));
    }

    @Override // hf4.b, com.tencent.mm.wallet_core.h
    public void c(Activity activity, int i16) {
        m2.j("MicroMsg.PayProcess", "back pay_flag : " + this.f200444c.getInt("key_pay_flag", 0), null);
        if (activity instanceof WalletPwdConfirmUI) {
            d(activity, WalletSetPasswordUI.class, null, i16);
        } else {
            i1.a();
            m(activity);
        }
    }

    @Override // com.tencent.mm.wallet_core.h
    public String e() {
        return "PayProcess";
    }

    @Override // com.tencent.mm.wallet_core.h
    public void f(Activity activity, Bundle bundle) {
        PayInfo payInfo;
        PayInfo payInfo2;
        m2.j("MicroMsg.PayProcess", "end pay_flag : " + this.f200444c.getInt("key_pay_flag", 0), null);
        i1.a();
        int i16 = this.f200444c.getBoolean("intent_pay_end", false) ? -1 : 0;
        Intent intent = new Intent();
        if (bundle != null) {
            PayInfo payInfo3 = (PayInfo) this.f200444c.getParcelable("key_pay_info");
            Bundle bundle2 = new Bundle();
            bundle2.putInt("intent_pay_end_errcode", this.f200444c.getInt("intent_pay_end_errcode"));
            bundle2.putString("intent_pay_app_url", this.f200444c.getString("intent_pay_app_url"));
            bundle2.putBoolean("intent_pay_end", this.f200444c.getBoolean("intent_pay_end"));
            bundle2.putString("intent_wap_pay_jump_url", this.f200444c.getString("intent_wap_pay_jump_url"));
            bundle2.putParcelable("key_realname_guide_helper", this.f200444c.getParcelable("key_realname_guide_helper"));
            if (payInfo3 != null) {
                bundle2.putInt("pay_channel", payInfo3.f181651g);
            }
            intent.putExtras(bundle2);
        }
        intent.putExtra("key_orders", (Orders) this.f200444c.getParcelable("key_orders"));
        intent.putExtra("key_is_clear_failure", this.f200444c.getInt("key_is_clear_failure", -1));
        WalletPayResultEvent walletPayResultEvent = new WalletPayResultEvent();
        r10 r10Var = walletPayResultEvent.f52306g;
        r10Var.f213969a = intent;
        Bundle bundle3 = this.f200444c;
        String str = "";
        if (bundle3 != null && (payInfo2 = (PayInfo) bundle3.getParcelable("key_pay_info")) != null) {
            str = payInfo2.f181654m;
        }
        r10Var.f213972d = str;
        int i17 = this.f200444c.getBoolean("intent_pay_end", false) ? -1 : 0;
        r10Var.f213971c = i17;
        if (i17 == 0 && bundle != null && (payInfo = (PayInfo) bundle.getParcelable("key_pay_info")) != null) {
            se4.b.a(payInfo.f181654m, payInfo.f181649e, payInfo.f181651g);
        }
        walletPayResultEvent.e();
        k(activity, "wallet", ".pay.ui.WalletPayUI", i16, intent, false);
    }

    @Override // hf4.b, com.tencent.mm.wallet_core.h
    public void o(Activity activity, int i16, Bundle bundle) {
        if (F(activity, bundle)) {
            m2.j("MicroMsg.PayProcess", "deal with the err!", null);
            return;
        }
        boolean z16 = activity instanceof WalletSwitchVerifyPhoneUI;
        if (z16) {
            if (this.f200444c.getBoolean("key_forward_to_id_verify", false)) {
                m2.j("MicroMsg.PayProcess", "go to verify id tail", null);
                B(activity, WalletVerifyIdCardUI.class, this.f200444c);
                return;
            }
        } else if (activity instanceof WalletVerifyIdCardUI) {
            G(activity, bundle);
        }
        int i17 = bundle.containsKey("key_pay_flag") ? bundle.getInt("key_pay_flag", 0) : this.f200444c.getInt("key_pay_flag", 0);
        m2.j("MicroMsg.PayProcess", "forward pay_flag : " + i17, null);
        if (i17 == 1) {
            m2.j("MicroMsg.PayProcess", "forwardUnreg()", null);
            if (activity instanceof WalletSetPasswordUI) {
                B(activity, WalletPwdConfirmUI.class, bundle);
                return;
            }
            if (activity instanceof WalletPwdConfirmUI) {
                G(activity, bundle);
                return;
            }
            if (!(activity instanceof WalletCardElementUI)) {
                if (activity instanceof WalletBalanceResultUI) {
                    h(activity, WalletBalanceManagerUI.class, -1, null, true);
                    return;
                } else {
                    super.o(activity, 0, bundle);
                    return;
                }
            }
            if (r()) {
                m2.j("MicroMsg.PayProcess", "oversea, set pwd", null);
                B(activity, WalletSetPasswordUI.class, bundle);
                return;
            } else {
                m2.j("MicroMsg.PayProcess", "domestic, verify code", null);
                B(activity, WalletVerifyCodeUI.class, bundle);
                return;
            }
        }
        if (i17 == 2) {
            m2.j("MicroMsg.PayProcess", "forwardBind()", null);
            if ((activity instanceof WalletCheckPwdUI) || (activity instanceof WalletSelectBankcardUI) || z16) {
                B(activity, WalletBankcardIdUI.class, bundle);
                return;
            }
            if (activity instanceof WalletVerifyCodeUI) {
                G(activity, bundle);
                return;
            }
            if (!(activity instanceof WalletCardElementUI)) {
                if (activity instanceof WalletBalanceResultUI) {
                    h(activity, WalletBalanceManagerUI.class, -1, null, true);
                    return;
                } else {
                    super.o(activity, 0, bundle);
                    return;
                }
            }
            if (r()) {
                m2.j("MicroMsg.PayProcess", "oversea, jump to result ui!", null);
                G(activity, bundle);
                return;
            } else {
                m2.j("MicroMsg.PayProcess", "domestic, verify code!", null);
                B(activity, WalletVerifyCodeUI.class, bundle);
                return;
            }
        }
        if (i17 != 3) {
            return;
        }
        m2.j("MicroMsg.PayProcess", "forwardBound()", null);
        if (activity instanceof WalletVerifyCodeUI) {
            G(activity, bundle);
            return;
        }
        if ((activity instanceof WalletResetInfoUI) || (activity instanceof WalletChangeBankcardUI)) {
            if ((!bundle.getBoolean("key_need_verify_sms", false) || r()) && !bundle.getBoolean("key_is_changing_balance_phone_num")) {
                m2.j("MicroMsg.PayProcess", "jump to result ui!", null);
                G(activity, bundle);
                return;
            } else {
                m2.j("MicroMsg.PayProcess", "need verify code after reset info or change bank card info!", null);
                B(activity, WalletVerifyCodeUI.class, bundle);
                return;
            }
        }
        if (activity instanceof WalletBalanceResultUI) {
            h(activity, WalletBalanceManagerUI.class, -1, null, true);
        } else if (!(activity instanceof WalletSelectBankcardUI) && !z16) {
            super.o(activity, 0, bundle);
        } else {
            m2.j("MicroMsg.PayProcess", "need verify code after select bank card!", null);
            B(activity, WalletVerifyCodeUI.class, bundle);
        }
    }

    @Override // com.tencent.mm.wallet_core.h
    public w95.g p(MMActivity mMActivity, b0 b0Var) {
        if (mMActivity instanceof WalletPayUI) {
            return new l(this, (WalletBaseUI) mMActivity, b0Var);
        }
        if (mMActivity instanceof WalletCheckPwdUI) {
            return new m(this, (WalletBaseUI) mMActivity, b0Var);
        }
        if (mMActivity instanceof WalletBankcardIdUI) {
            return new n(this, (WalletBaseUI) mMActivity, b0Var);
        }
        if (mMActivity instanceof WalletCardElementUI) {
            return new o(this, (WalletBaseUI) mMActivity, b0Var);
        }
        if (mMActivity instanceof WalletVerifyCodeUI) {
            return new p(this, (WalletBaseUI) mMActivity, b0Var);
        }
        if (mMActivity instanceof WalletBalanceResultUI) {
            return new q(this, (WalletBaseUI) mMActivity, b0Var);
        }
        if (mMActivity instanceof WalletPwdConfirmUI) {
            return new r(this, (WalletBaseUI) mMActivity, b0Var);
        }
        if (mMActivity instanceof WalletChangeBankcardUI) {
            return new s(this, (WalletBaseUI) mMActivity, b0Var);
        }
        if (mMActivity instanceof WalletSelectBankcardUI) {
            return new b(this, mMActivity, b0Var);
        }
        if (mMActivity instanceof WalletResetInfoUI) {
            return new c(this, (WalletBaseUI) mMActivity, b0Var);
        }
        if (mMActivity instanceof WalletSwitchVerifyPhoneUI) {
            return new d(this, (WalletBaseUI) mMActivity, b0Var);
        }
        if (mMActivity instanceof WalletVerifyIdCardUI) {
            return new e(this, (WalletBaseUI) mMActivity, b0Var);
        }
        return null;
    }

    @Override // hf4.b, com.tencent.mm.wallet_core.h
    public int q(MMActivity mMActivity, int i16) {
        return R.string.kvo;
    }

    @Override // hf4.b, com.tencent.mm.wallet_core.h
    public boolean t(Activity activity, Bundle bundle) {
        this.f200444c.getInt("key_pay_flag", 0);
        int i16 = this.f200444c.getInt("key_pay_flag", 0);
        if (i16 == 1 || i16 == 2) {
            return activity instanceof WalletOrderInfoUI;
        }
        return false;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:42:0x007c  */
    @Override // hf4.b, com.tencent.mm.wallet_core.h
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean w(com.tencent.mm.wallet_core.ui.WalletBaseUI r10, int r11, java.lang.String r12) {
        /*
            r9 = this;
            java.lang.Integer r2 = java.lang.Integer.valueOf(r11)
            java.lang.Object[] r2 = new java.lang.Object[]{r2}
            java.lang.String r3 = "onReceiveErr(), errCode %d"
            java.lang.String r4 = "MicroMsg.PayProcess"
            com.tencent.mm.sdk.platformtools.m2.j(r4, r3, r2)
            r2 = 0
            r3 = 408(0x198, float:5.72E-43)
            r7 = 1
            if (r11 == r3) goto L7c
            switch(r11) {
                case 402: goto L7c;
                case 403: goto L7c;
                case 404: goto L1a;
                default: goto L18;
            }
        L18:
            goto Ld6
        L1a:
            r1 = 0
            java.lang.String r2 = "404 pay error, cancel pay or change!"
            com.tencent.mm.sdk.platformtools.m2.j(r4, r2, r1)
            me4.f1 r1 = me4.f1.aa()
            rf4.x1 r1 = r1.da()
            java.util.ArrayList r1 = r1.h()
            r2 = 2131779307(0x7f105eeb, float:1.9190167E38)
            if (r1 == 0) goto L5a
            boolean r1 = r1.isEmpty()
            if (r1 == 0) goto L38
            goto L5a
        L38:
            java.lang.String r3 = ""
            r1 = 2131779981(0x7f10618d, float:1.9191534E38)
            java.lang.String r4 = r10.getString(r1)
            java.lang.String r5 = r10.getString(r2)
            pe4.i r6 = new pe4.i
            r6.<init>(r9, r10)
            pe4.j r8 = new pe4.j
            r8.<init>(r9, r10)
            r0 = r10
            r1 = r12
            r2 = r3
            r3 = r4
            r4 = r5
            r5 = r6
            r6 = r8
            tw4.e1.z(r0, r1, r2, r3, r4, r5, r6)
            goto L7b
        L5a:
            java.lang.String r3 = ""
            r1 = 2131779962(0x7f10617a, float:1.9191496E38)
            java.lang.String r4 = r10.getString(r1)
            java.lang.String r5 = r10.getString(r2)
            pe4.g r6 = new pe4.g
            r6.<init>(r9, r10)
            pe4.h r8 = new pe4.h
            r8.<init>(r9, r10)
            r0 = r10
            r1 = r12
            r2 = r3
            r3 = r4
            r4 = r5
            r5 = r6
            r6 = r8
            tw4.e1.z(r0, r1, r2, r3, r4, r5, r6)
        L7b:
            return r7
        L7c:
            android.os.Bundle r3 = r9.f200444c
            java.lang.String r4 = "key_pay_flag"
            int r3 = r3.getInt(r4, r2)
            r4 = 3
            if (r3 != r4) goto L89
            r3 = r7
            goto L8a
        L89:
            r3 = r2
        L8a:
            if (r3 == 0) goto Ld6
            android.os.Bundle r3 = r9.f200444c
            java.lang.String r4 = "key_bankcard"
            android.os.Parcelable r3 = r3.getParcelable(r4)
            if (r3 == 0) goto Ld6
            android.os.Bundle r2 = r9.f200444c
            android.os.Parcelable r2 = r2.getParcelable(r4)
            com.tencent.mm.plugin.wallet_core.model.Bankcard r2 = (com.tencent.mm.plugin.wallet_core.model.Bankcard) r2
            boolean r3 = com.tencent.mm.sdk.platformtools.x8.K0(r12)
            if (r3 == 0) goto Lb4
            java.lang.String r3 = r2.field_desc
            java.lang.String r2 = r2.field_mobile
            java.lang.Object[] r2 = new java.lang.Object[]{r3, r2}
            r3 = 2131780007(0x7f1061a7, float:1.9191587E38)
            java.lang.String r2 = r10.getString(r3, r2)
            goto Lb5
        Lb4:
            r2 = r12
        Lb5:
            java.lang.String r3 = ""
            r4 = 2131780006(0x7f1061a6, float:1.9191585E38)
            java.lang.String r4 = r10.getString(r4)
            r5 = 2131756005(0x7f1003e5, float:1.9142905E38)
            java.lang.String r5 = r10.getString(r5)
            pe4.f r6 = new pe4.f
            r6.<init>(r9, r11, r10)
            r8 = 0
            r0 = r10
            r1 = r2
            r2 = r3
            r3 = r4
            r4 = r5
            r5 = r6
            r6 = r8
            tw4.e1.z(r0, r1, r2, r3, r4, r5, r6)
            return r7
        Ld6:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: pe4.u.w(com.tencent.mm.wallet_core.ui.WalletBaseUI, int, java.lang.String):boolean");
    }

    @Override // com.tencent.mm.wallet_core.h
    public void x() {
        x3.i(new k(this), 200L);
    }

    @Override // com.tencent.mm.wallet_core.h
    public void y(WalletBaseUI walletBaseUI) {
        List list = this.f326779d;
        Iterator it = ((ArrayList) list).iterator();
        while (it.hasNext()) {
            WeakReference weakReference = (WeakReference) it.next();
            if (weakReference.get() == walletBaseUI) {
                ((ArrayList) list).remove(weakReference);
                return;
            }
        }
    }
}
