package com.tencent.mm.plugin.wxcredit.ui;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.appbrand.weishi.i;
import com.tencent.mm.plugin.wallet_core.model.Bankcard;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.base.preference.Preference;
import com.tencent.mm.ui.base.preference.h0;
import com.tencent.mm.ui.base.preference.r;
import com.tencent.mm.wallet_core.h;
import com.tencent.mm.wallet_core.ui.WalletPreferenceUI;
import com.tencent.mm.wallet_core.ui.r1;
import jm4.c;
import jm4.e;
import km4.k;
import lm4.p;
import lm4.q;
import lm4.t;
import pb0.a3;
import tw4.a;
import tw4.e1;

@a(3)
/* loaded from: classes10.dex */
public class WalletWXCreditDetailUI extends WalletPreferenceUI {

    /* renamed from: h, reason: collision with root package name */
    public r f178327h;

    /* renamed from: i, reason: collision with root package name */
    public h f178328i;

    /* renamed from: m, reason: collision with root package name */
    public Bankcard f178329m;

    /* renamed from: n, reason: collision with root package name */
    public k f178330n;

    /* renamed from: o, reason: collision with root package name */
    public boolean f178331o = false;

    /* renamed from: p, reason: collision with root package name */
    public final View.OnClickListener f178332p = new lm4.r(this);

    /* JADX WARN: Removed duplicated region for block: B:14:0x0069  */
    @Override // com.tencent.mm.wallet_core.ui.WalletPreferenceUI
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean N6(int r5, int r6, java.lang.String r7, com.tencent.mm.modelbase.n1 r8) {
        /*
            r4 = this;
            r7 = 0
            if (r5 != 0) goto L8f
            if (r6 != 0) goto L8f
            boolean r5 = r8 instanceof km4.d
            r6 = 1
            if (r5 == 0) goto L76
            java.lang.Class<pb0.a3> r5 = pb0.a3.class
            bv4.m r5 = bv4.n0.c(r5)
            pb0.a3 r5 = (pb0.a3) r5
            rf4.x1 r5 = r5.Ma()
            r5.getClass()
            long r0 = java.lang.System.currentTimeMillis()
            r2 = 1000(0x3e8, double:4.94E-321)
            long r0 = r0 / r2
            r5.f345179q = r0
            km4.d r8 = (km4.d) r8
            km4.k r5 = r8.f291531d
            r4.f178330n = r5
            if (r5 == 0) goto L69
            int r5 = r5.f291539a
            r8 = 2
            if (r5 != r8) goto L69
            rg0.j1.i()
            rg0.b0 r5 = rg0.j1.u()
            com.tencent.mm.storage.r2 r5 = r5.d()
            r8 = 196658(0x30032, float:2.75577E-40)
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            java.lang.Object r5 = r5.l(r8, r0)
            java.lang.Boolean r5 = (java.lang.Boolean) r5
            boolean r5 = r5.booleanValue()
            if (r5 == 0) goto L69
            com.tencent.mm.wallet_core.h r5 = com.tencent.mm.wallet_core.a.g(r4)
            android.os.Bundle r7 = r5.f200444c
            km4.k r8 = r4.f178330n
            double r0 = r8.f291540b
            java.lang.String r8 = "key_total_amount"
            r7.putDouble(r8, r0)
            km4.k r8 = r4.f178330n
            boolean r8 = r8.f291544f
            java.lang.String r0 = "key_can_upgrade_amount"
            r7.putBoolean(r0, r8)
            java.lang.Class<com.tencent.mm.plugin.wxcredit.ui.WalletWXCreditOpenNotifyUI> r8 = com.tencent.mm.plugin.wxcredit.ui.WalletWXCreditOpenNotifyUI.class
            r5.E(r4, r8, r7, r6)
            goto L75
        L69:
            boolean r5 = r4.O6()
            if (r5 == 0) goto L75
            r4.setContentViewVisibility(r7)
            r4.P6()
        L75:
            return r6
        L76:
            boolean r5 = r8 instanceof km4.i
            if (r5 == 0) goto L88
            w95.b0 r5 = r4.M6()
            jf4.e0 r8 = new jf4.e0
            r0 = 0
            r8.<init>(r0, r7)
            r5.d(r8, r6)
            goto L8f
        L88:
            boolean r5 = r8 instanceof jf4.e0
            if (r5 == 0) goto L8f
            r4.finish()
        L8f:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.wxcredit.ui.WalletWXCreditDetailUI.N6(int, int, java.lang.String, com.tencent.mm.modelbase.n1):boolean");
    }

    public final boolean O6() {
        Bankcard bankcard = this.f178329m;
        if (bankcard == null) {
            return false;
        }
        if (bankcard.field_bankcardState == 0) {
            return true;
        }
        int i16 = bankcard.field_wxcreditState;
        k kVar = this.f178330n;
        if (kVar != null) {
            i16 = kVar.f291539a;
        }
        if (i16 == 1) {
            return (x8.H1(((a3) n0.c(a3.class)).Ma().f345179q) > 300L ? 1 : (x8.H1(((a3) n0.c(a3.class)).Ma().f345179q) == 300L ? 0 : -1)) > 0;
        }
        if (i16 == 3) {
            e1.o(this, R.string.l2d, -1, false, new p(this));
            return false;
        }
        if (i16 != 4) {
            if (i16 != 5) {
                return true;
            }
            this.f178328i.f200444c.putBoolean("key_can_unbind", false);
        }
        k kVar2 = this.f178330n;
        if (kVar2 == null) {
            return true;
        }
        this.f178328i.f200444c.putString("key_repayment_url", kVar2.f291545g);
        h hVar = this.f178328i;
        hVar.o(this, 1, hVar.f200444c);
        return false;
    }

    public final void P6() {
        if (!this.f178331o) {
            initView();
        }
        if (this.f178330n != null) {
            WalletWXCreditDetailHeaderPreference walletWXCreditDetailHeaderPreference = (WalletWXCreditDetailHeaderPreference) ((h0) this.f178327h).h("wallet_wxcredit_header");
            walletWXCreditDetailHeaderPreference.M.setText(r1.m(this.f178330n.f291541c));
            String str = this.f178329m.field_bankName;
            walletWXCreditDetailHeaderPreference.L.setText(walletWXCreditDetailHeaderPreference.f186180d.getString(R.string.f49375l35, this.f178330n.f291550l, str));
        }
        if (this.f178330n != null) {
            ((h0) this.f178327h).h("wallet_wxcredit_total_amount").S(getString(R.string.l2f, r1.m(this.f178330n.f291540b)));
            ((h0) this.f178327h).m("wallet_wxcredit_change_amount", !this.f178330n.f291544f);
            Preference preferenceH = ((h0) this.f178327h).h("wallet_wxcredit_bill");
            double d16 = this.f178330n.f291542d;
            if (d16 != 0.0d) {
                preferenceH.P(r1.m(d16));
            }
            Preference preferenceH2 = ((h0) this.f178327h).h("wallet_wxcredit_repayment");
            Preference preferenceH3 = ((h0) this.f178327h).h("wallet_wxcredit_repayment_tips");
            double d17 = this.f178330n.f291543e;
            if (d17 > 0.0d) {
                preferenceH2.P(r1.m(d17));
                preferenceH3.S(getString(R.string.f49373l33, this.f178330n.f291546h));
                ((h0) this.f178327h).m("wallet_wxcredit_repayment_tips", false);
            } else {
                ((h0) this.f178327h).m("wallet_wxcredit_repayment_tips", true);
            }
        }
        if (this.f178329m != null) {
            ((h0) this.f178327h).h("wallet_wxcredit_bank_name").S(this.f178329m.field_bankName);
        }
        ((WalletWXCreditDetailFooterPreference) ((h0) this.f178327h).h("wallet_wxcredit_footer")).N = this.f178332p;
        ((h0) this.f178327h).notifyDataSetChanged();
    }

    @Override // com.tencent.mm.ui.base.preference.MMPreference
    public int getResourceId() {
        return R.xml.f50496d6;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() {
        this.f178331o = true;
        setMMTitle(R.string.l2e);
        this.f178327h = getPreferenceScreen();
        setBackBtn(new q(this));
        addIconOptionMenu(0, R.raw.icons_outlined_more, new t(this));
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) {
        setContentViewVisibility(0);
        P6();
        super.onActivityResult(i16, i17, intent);
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletPreferenceUI, com.tencent.mm.ui.base.preference.MMPreference, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        M6().c(i.CTRL_INDEX);
        M6().c(600);
        setContentViewVisibility(4);
        h hVarG = com.tencent.mm.wallet_core.a.g(this);
        this.f178328i = hVarG;
        if (this.f178329m == null) {
            this.f178329m = (Bankcard) hVarG.f200444c.getParcelable("key_bankcard");
        }
        if (O6()) {
            if (this.f200737f == null) {
                if (this.f200738g == null) {
                    this.f200738g = com.tencent.mm.wallet_core.a.g(this);
                }
                this.f200737f = this.f200738g.p(this, this.f200736e);
            }
            if (this.f200737f.c(this.f178329m)) {
                return;
            }
            setContentViewVisibility(0);
            initView();
        }
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletPreferenceUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        M6().i(i.CTRL_INDEX);
        M6().i(600);
        super.onDestroy();
    }

    @Override // com.tencent.mm.ui.base.preference.MMPreference
    public boolean onPreferenceTreeClick(r rVar, Preference preference) {
        k kVar;
        String str = preference.f186190q;
        if ("wallet_wxcredit_change_amount".equals(str)) {
            Bundle bundle = new Bundle();
            bundle.putParcelable("key_bankcard", this.f178329m);
            com.tencent.mm.wallet_core.a.j(this, c.class, bundle, null);
            return true;
        }
        if ("wallet_wxcredit_bill".equals(str)) {
            if (this.f178330n != null) {
                Bundle bundle2 = new Bundle();
                bundle2.putString("key_url", this.f178330n.f291549k);
                com.tencent.mm.wallet_core.a.j(this, e.class, bundle2, null);
            }
        } else if ("wallet_wxcredit_card_info".equals(str)) {
            if (this.f178330n != null) {
                Bundle bundle3 = new Bundle();
                bundle3.putString("key_url", this.f178330n.f291547i);
                com.tencent.mm.wallet_core.a.j(this, e.class, bundle3, null);
            }
        } else if ("wallet_wxcredit_right".equals(str)) {
            k kVar2 = this.f178330n;
            if (kVar2 != null) {
                r1.Y(this, kVar2.f291548j, false);
            }
        } else if ("wallet_wxcredit_repayment".equals(str)) {
            k kVar3 = this.f178330n;
            if (kVar3 != null) {
                r1.Y(this, kVar3.f291545g, false);
            }
        } else if ("wallet_wxcredit_bank_name".equals(str) && (kVar = this.f178330n) != null) {
            r1.c0(this, kVar.f291552n.f291538a);
        }
        return false;
    }
}
