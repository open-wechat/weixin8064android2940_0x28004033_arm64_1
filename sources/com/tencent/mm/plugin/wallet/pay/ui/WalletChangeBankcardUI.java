package com.tencent.mm.plugin.wallet.pay.ui;

import android.content.Intent;
import android.os.Bundle;
import android.view.KeyEvent;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.TextView;
import com.tencent.live.TXLivePluginDef;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.WalletGetUserInfoEvent;
import com.tencent.mm.autogen.events.WalletOfflineSetCardSerialEvent;
import com.tencent.mm.autogen.events.WalletRealNameResultNotifyEvent;
import com.tencent.mm.autogen.events.WalletRealNameResultNotifyMoreEvent;
import com.tencent.mm.plugin.wallet_core.id_verify.util.RealnameGuideHelper;
import com.tencent.mm.plugin.wallet_core.model.Authen;
import com.tencent.mm.plugin.wallet_core.model.Bankcard;
import com.tencent.mm.plugin.wallet_core.model.FavorPayInfo;
import com.tencent.mm.plugin.wallet_core.model.Orders;
import com.tencent.mm.plugin.wallet_core.ui.n8;
import com.tencent.mm.plugin.wallet_core.ui.o3;
import com.tencent.mm.pluginsdk.wallet.PayInfo;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.oj;
import com.tencent.mm.wallet_core.model.a2;
import com.tencent.mm.wallet_core.ui.WalletBaseUI;
import com.tencent.mm.wallet_core.ui.r1;
import dl.k10;
import java.util.ArrayList;
import java.util.List;

@tw4.a(3)
/* loaded from: classes10.dex */
public class WalletChangeBankcardUI extends WalletBaseUI implements c {
    public static final /* synthetic */ int A = 0;

    /* renamed from: e */
    public ListView f168633e;

    /* renamed from: f */
    public TextView f168634f;

    /* renamed from: g */
    public Button f168635g;

    /* renamed from: h */
    public n8 f168636h;

    /* renamed from: i */
    public ArrayList f168637i;

    /* renamed from: n */
    public int f168639n;

    /* renamed from: u */
    public String f168646u;

    /* renamed from: v */
    public FavorPayInfo f168647v;

    /* renamed from: w */
    public d f168648w;

    /* renamed from: m */
    public int f168638m = 0;

    /* renamed from: o */
    public Bankcard f168640o = null;

    /* renamed from: p */
    public o3 f168641p = null;

    /* renamed from: q */
    public Authen f168642q = null;

    /* renamed from: r */
    public Orders f168643r = null;

    /* renamed from: s */
    public PayInfo f168644s = null;

    /* renamed from: t */
    public String f168645t = null;

    /* renamed from: x */
    public com.tencent.mm.plugin.wallet_core.ui.i0 f168649x = null;

    /* renamed from: y */
    public final IListener f168650y = new AnonymousClass1(com.tencent.mm.app.b0.f50648d);

    /* renamed from: z */
    public boolean f168651z = false;

    /* renamed from: com.tencent.mm.plugin.wallet.pay.ui.WalletChangeBankcardUI$1 */
    public class AnonymousClass1 extends IListener<WalletRealNameResultNotifyEvent> {
        public AnonymousClass1(androidx.lifecycle.y yVar) {
            super(yVar);
            this.__eventId = 323604482;
        }

        @Override // com.tencent.mm.sdk.event.IListener
        public boolean callback(IEvent iEvent) {
            WalletRealNameResultNotifyEvent walletRealNameResultNotifyEvent = (WalletRealNameResultNotifyEvent) iEvent;
            m2.j("MicroMsg.WalletChangeBankcardUI", "realnameNotifyListener %s", Integer.valueOf(walletRealNameResultNotifyEvent.f52314g.f214693a));
            WalletGetUserInfoEvent walletGetUserInfoEvent = new WalletGetUserInfoEvent();
            int i16 = walletRealNameResultNotifyEvent.f52314g.f214693a;
            k10 k10Var = walletGetUserInfoEvent.f52299g;
            if (i16 == -1) {
                k10Var.f213374a = 17;
            } else if (i16 == 0) {
                k10Var.f213374a = 18;
            } else {
                k10Var.f213374a = 0;
            }
            walletGetUserInfoEvent.f52300h.f213458a = new e(this, walletRealNameResultNotifyEvent);
            walletGetUserInfoEvent.e();
            return false;
        }
    }

    public void L6(String str) {
        this.f168642q.f169525f = str;
        boolean z16 = getInput().getBoolean("key_has_click_bind_new_card", false);
        int i16 = getInput().getInt("key_pay_flag");
        if (z16 && i16 == 3) {
            m2.j("MicroMsg.WalletChangeBankcardUI", "fix authen flag after bind card fail", null);
            this.f168642q.f169523d = 3;
        }
        if (this.f168640o != null) {
            getInput().putString("key_mobile", this.f168640o.field_mobile);
            getInput().putParcelable("key_bankcard", this.f168640o);
            Authen authen = this.f168642q;
            Bankcard bankcard = this.f168640o;
            authen.f169527h = bankcard.field_bindSerial;
            authen.f169526g = bankcard.field_bankcardType;
            FavorPayInfo favorPayInfo = this.f168647v;
            if (favorPayInfo != null) {
                authen.H = favorPayInfo.f169635d;
            } else {
                authen.H = null;
            }
            Orders orders = this.f168643r;
            me4.j0 j0Var = orders.N;
            if (j0Var != null) {
                authen.G = j0Var.f304552g;
            }
            if (orders != null && orders.f169647i == 3) {
                if (bankcard.G0()) {
                    this.f168642q.f169523d = 3;
                } else {
                    this.f168642q.f169523d = 6;
                }
                getInput().putBoolean("key_is_oversea", !this.f168640o.G0());
            }
        }
        getInput().putString("key_pwd1", str);
        getInput().putParcelable("key_authen", this.f168642q);
        re4.b bVarA = qe4.a.a(this.f168642q, this.f168643r, false);
        if (bVarA != null) {
            bVarA.setProcessName("PayProcess");
            bVarA.setProcessBundle(getInput());
            PayInfo payInfo = this.f168644s;
            int i17 = payInfo.f181649e;
            if (i17 == 6 && payInfo.f181650f == 100) {
                bVarA.setScene(100);
            } else {
                bVarA.setScene(i17);
            }
            doSceneProgress(bVarA);
        }
    }

    public void M6(boolean z16) {
        PayInfo payInfo = this.f168644s;
        this.f168637i = O6((payInfo == null || payInfo.f181649e == 11) ? false : true);
        FavorPayInfo favorPayInfo = this.f168647v;
        if (favorPayInfo != null) {
            if ((favorPayInfo.f169636e != 0) && z16) {
                String str = favorPayInfo.f169637f;
                ArrayList arrayList = new ArrayList();
                for (int i16 = 0; i16 < this.f168637i.size(); i16++) {
                    Bankcard bankcard = (Bankcard) this.f168637i.get(i16);
                    if (x8.K0(str)) {
                        if (!bankcard.field_bankcardType.equalsIgnoreCase("CFT")) {
                            arrayList.add(bankcard);
                        }
                    } else if (bankcard.field_bankcardType.equals(str)) {
                        arrayList.add(bankcard);
                    }
                }
                this.f168637i = arrayList;
            }
        }
    }

    public o3 N6() {
        return new o3(this, this.f168637i, this.f168639n, this.f168643r);
    }

    public ArrayList O6(boolean z16) {
        return this.f168638m == 8 ? rf4.l1.a(true) : rf4.l1.a(false);
    }

    public void P6(int i16) {
        ArrayList arrayList = this.f168637i;
        int size = arrayList != null ? arrayList.size() : 0;
        m2.j("MicroMsg.WalletChangeBankcardUI", "on select bankcard: %s, %s", Integer.valueOf(i16), Integer.valueOf(size));
        ArrayList arrayList2 = this.f168637i;
        if (arrayList2 != null && i16 < size) {
            Bankcard bankcard = (Bankcard) arrayList2.get(i16);
            this.f168640o = bankcard;
            PayInfo payInfo = this.f168644s;
            a2.a(payInfo != null ? payInfo.f181649e : 0, payInfo != null ? payInfo.f181654m : "", 13, bankcard.field_bindSerial);
            this.f168641p.f170520h = bankcard.field_bindSerial;
            this.f168635g.setEnabled(true);
            this.f168641p.notifyDataSetChanged();
            Q6();
            return;
        }
        if (size == i16) {
            rf4.n nVarA = rf4.n.a();
            if (nVarA.b()) {
                tw4.e1.r(this, nVarA.f345073b, getString(R.string.yv));
                return;
            }
            PayInfo payInfo2 = this.f168644s;
            a2.a(payInfo2 != null ? payInfo2.f181649e : 0, payInfo2 == null ? "" : payInfo2.f181654m, 14, "");
            getInput().putInt("key_err_code", TXLivePluginDef.ErrorCode.CODE_PLATFORMVIEWNOTFOUND);
            getInput().putBoolean("key_has_click_bind_new_card", true);
            com.tencent.mm.wallet_core.a.d(this, getInput());
        }
    }

    public void Q6() {
        m2.j("MicroMsg.WalletChangeBankcardUI", "pay with old bankcard!", null);
        getInput().getString("key_pwd1");
        this.f168651z = false;
        setContentViewVisibility(4);
        n8 n8VarV = n8.v(this, true, this.f168643r, this.f168647v, this.f168640o, this.f168644s, null, new j(this), new k(this), new l(this));
        this.f168636h = n8VarV;
        this.f168649x = n8VarV;
    }

    @Override // com.tencent.mm.plugin.wallet.pay.ui.c
    public void R0(boolean z16, String str, String str2) {
        m2.j("MicroMsg.WalletChangeBankcardUI", "onGenFinish callback", null);
        if (!z16) {
            m2.e("MicroMsg.WalletChangeBankcardUI", "onGenFinish callback, result.isSuccess is false", null);
            L6(this.f168646u);
            return;
        }
        m2.j("MicroMsg.WalletChangeBankcardUI", "onGenFinish callback, result.isSuccess is true", null);
        PayInfo payInfo = this.f168644s;
        payInfo.A = str;
        payInfo.B = str2;
        L6(this.f168646u);
    }

    public final void R6(int i16) {
        if (-1 == i16) {
            com.tencent.mm.wallet_core.h hVarG = com.tencent.mm.wallet_core.a.g(this);
            if (hVarG != null) {
                hVarG.c(this, 1);
            } else {
                finish();
            }
            WalletRealNameResultNotifyMoreEvent walletRealNameResultNotifyMoreEvent = new WalletRealNameResultNotifyMoreEvent();
            walletRealNameResultNotifyMoreEvent.f52315g.f212275a = i16;
            walletRealNameResultNotifyMoreEvent.e();
        }
    }

    public void S6() {
        this.f168634f = (TextView) findViewById(R.id.hdt);
        FavorPayInfo favorPayInfo = this.f168647v;
        if (favorPayInfo != null && !x8.K0(favorPayInfo.f169639h)) {
            this.f168634f.setVisibility(0);
            this.f168634f.setText(this.f168647v.f169639h);
        } else if (getInput().getInt("key_main_bankcard_state", 0) == 0) {
            this.f168634f.setVisibility(8);
        } else {
            this.f168634f.setVisibility(0);
            this.f168634f.setText(this.f168645t);
        }
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI
    public void cleanUiData(int i16) {
        if (i16 != 0) {
            if (i16 != 1) {
                m2.s("MicroMsg.WalletChangeBankcardUI", "hy: clean ui data not handled", null);
                return;
            } else {
                getInput().putString("key_pwd1", "");
                Q6();
                return;
            }
        }
        cancelQRPay();
        com.tencent.mm.wallet_core.h hVarG = com.tencent.mm.wallet_core.a.g(this);
        if (hVarG != null) {
            hVarG.f(this, getInput());
        } else {
            finish();
        }
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getForceOrientation() {
        return 1;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.d5w;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() {
        Button button = (Button) findViewById(R.id.kqi);
        this.f168635g = button;
        button.setEnabled(false);
        this.f168635g.setOnClickListener(new g(this));
        if (x8.K0(getInput().getString("key_pwd1"))) {
            this.f168635g.setText(R.string.x1);
        } else {
            this.f168635g.setText(R.string.kwt);
        }
        this.f168633e = (ListView) findViewById(R.id.mps);
        o3 o3VarN6 = N6();
        this.f168641p = o3VarN6;
        this.f168633e.setAdapter((ListAdapter) o3VarN6);
        this.f168633e.setOnItemClickListener(new h(this));
        ImageView imageView = (ImageView) findViewById(R.id.p_w);
        imageView.setClickable(true);
        imageView.setOnClickListener(new i(this));
        oj.o0(((TextView) findViewById(R.id.pf1)).getPaint(), 0.8f);
        S6();
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI
    public boolean isTransparent() {
        boolean z16;
        if (super.isTransparent()) {
            return true;
        }
        PayInfo payInfo = this.f168644s;
        if (payInfo != null && (z16 = payInfo.f181652h)) {
            if (z16) {
                return true;
            }
            me4.f1.aa().da().w();
        }
        return false;
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI
    public boolean needConfirmFinish() {
        return true;
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) {
        super.onActivityResult(i16, i17, intent);
        m2.j("MicroMsg.WalletChangeBankcardUI", "onActivityResult %d %d", Integer.valueOf(i16), Integer.valueOf(i17));
        if (i16 == 1) {
            R6(-1);
        }
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        o3 o3Var;
        List list;
        super.onCreate(bundle);
        setMMTitle(R.string.kzl);
        Bundle input = getInput();
        input.putInt("key_err_code", 0);
        this.f168639n = input.getInt("key_support_bankcard", 1);
        this.f168642q = (Authen) input.getParcelable("key_authen");
        this.f168643r = (Orders) input.getParcelable("key_orders");
        this.f168644s = (PayInfo) input.getParcelable("key_pay_info");
        this.f168647v = (FavorPayInfo) input.getParcelable("key_favor_pay_info");
        PayInfo payInfo = this.f168644s;
        int i16 = payInfo == null ? 0 : payInfo.f181649e;
        this.f168638m = i16;
        m2.j("MicroMsg.WalletChangeBankcardUI", "pay_scene %d", Integer.valueOf(i16));
        if (getInput().getBoolean("key_is_filter_bank_type")) {
            M6(true);
        } else {
            PayInfo payInfo2 = this.f168644s;
            this.f168637i = O6((payInfo2 == null || payInfo2.f181649e == 11) ? false : true);
        }
        Orders orders = this.f168643r;
        if (orders != null && (list = orders.M) != null && ((ArrayList) list).size() > 0) {
            Orders orders2 = this.f168643r;
            this.f168645t = getString(R.string.kjs, r1.n(orders2.f169646h, orders2.f169649m), ((Orders.Commodity) ((ArrayList) this.f168643r.M).get(0)).f169677h);
        }
        initView();
        com.tencent.mm.wallet_core.model.n1.d(7, 0);
        this.f168650y.alive();
        if (!getInput().getBoolean("key_is_filter_bank_type") || (o3Var = this.f168641p) == null) {
            return;
        }
        o3Var.f170522m = false;
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        d dVar = this.f168648w;
        if (dVar != null) {
            dVar.a();
            d dVar2 = this.f168648w;
            dVar2.f168739c = null;
            dVar2.f168738b = null;
        }
        this.f168650y.dead();
        this.f168649x = null;
        super.onDestroy();
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyUp(int i16, KeyEvent keyEvent) {
        if (i16 == 4 && this.f168647v != null && this.f168637i.size() == 0) {
            FavorPayInfo favorPayInfo = this.f168647v;
            int i17 = 0;
            if ((favorPayInfo == null || favorPayInfo.f169636e == 0) ? false : true) {
                m2.j("MicroMsg.WalletChangeBankcardUI", "favor need bankcard bind but usr cancel", null);
                String string = getInput().getString("key_is_cur_bankcard_bind_serial");
                if (x8.K0(string)) {
                    m2.e("MicroMsg.WalletChangeBankcardUI", "curBankcardBindSerial null & finish", null);
                    return super.onKeyUp(i16, keyEvent);
                }
                ArrayList arrayListO6 = O6(true);
                if (this.f168640o == null) {
                    while (true) {
                        if (i17 >= arrayListO6.size()) {
                            break;
                        }
                        if (string.equals(((Bankcard) arrayListO6.get(i17)).field_bindSerial)) {
                            m2.j("MicroMsg.WalletChangeBankcardUI", "get cur bankcard, bind_serial:".concat(string), null);
                            this.f168640o = (Bankcard) arrayListO6.get(i17);
                            break;
                        }
                        i17++;
                    }
                    if (this.f168640o == null) {
                        m2.e("MicroMsg.WalletChangeBankcardUI", "mDefaultBankcard still null & finish", null);
                        return super.onKeyUp(i16, keyEvent);
                    }
                }
                Q6();
                return true;
            }
        }
        return super.onKeyUp(i16, keyEvent);
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        com.tencent.mm.plugin.wallet_core.ui.i0 i0Var = this.f168649x;
        if (i0Var != null) {
            i0Var.onActivityPause();
        }
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI
    public boolean onProgressFinish() {
        return true;
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        getInput().putInt("key_err_code", 0);
        super.onResume();
        com.tencent.mm.plugin.wallet_core.ui.i0 i0Var = this.f168649x;
        if (i0Var != null) {
            i0Var.B0();
        }
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI
    public boolean onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        if (i16 != 0 || i17 != 0) {
            Bundle bundle = new Bundle();
            bundle.putString("pwd", this.f168646u);
            getInput().putBoolean("key_need_verify_sms", false);
            ((fq2.a) rg0.j1.s(fq2.a.class)).A7(this.f168642q.f169538v.f181665x == 1, true, bundle);
            switch (i17) {
                case 100000:
                case 100001:
                case 100102:
                    this.f168644s.E = i17;
                    Q6();
                    break;
                case 100100:
                case 100101:
                    PayInfo payInfo = this.f168644s;
                    payInfo.E = i17;
                    boolean z16 = i17 == 100100;
                    if (this.f168648w == null) {
                        this.f168648w = new d(this, this);
                    }
                    this.f168648w.b(z16, payInfo.C, payInfo.f181654m);
                    m2.j("MicroMsg.WalletChangeBankcardUI", "mRegenFingerPrintRsaKey.genRsaKey isGenRsa is " + z16, null);
                    break;
            }
            return true;
        }
        if (n1Var instanceof te4.f) {
            return true;
        }
        if (n1Var instanceof re4.b) {
            Bundle input = getInput();
            re4.b bVar = (re4.b) n1Var;
            if (!x8.K0(this.f168646u)) {
                input.putString("key_pwd1", this.f168646u);
            }
            input.putString("kreq_token", bVar.C);
            Authen authen = bVar.B;
            input.putParcelable("key_authen", authen);
            input.putBoolean("key_need_verify_sms", !bVar.f344672z);
            input.putParcelable("key_pay_info", this.f168644s);
            input.putInt("key_pay_flag", 3);
            input.putInt("key_can_verify_tail", bVar.F);
            input.putString("key_verify_tail_wording", bVar.G);
            RealnameGuideHelper realnameGuideHelper = bVar.f200704s;
            getInput().putBoolean("key_block_bind_new_card", bVar.H == 1);
            if (x8.K0(bVar.D)) {
                input.putString("key_mobile", this.f168640o.field_mobile);
            } else {
                input.putString("key_mobile", bVar.D);
            }
            input.putString("key_QADNA_URL", bVar.E);
            if (realnameGuideHelper != null) {
                input.putParcelable("key_realname_guide_helper", realnameGuideHelper);
            }
            Bundle bundle2 = new Bundle();
            bundle2.putString("pwd", this.f168646u);
            cq2.a aVar = (cq2.a) ((fq2.a) rg0.j1.s(fq2.a.class));
            bundle2.putInt("key_open_biometric_type", aVar.a() ? 1 : aVar.b() ? 2 : 0);
            aVar.A7(authen.f169538v.f181665x == 1, true, bundle2);
            if (bVar.isPaySuccess) {
                input.putParcelable("key_orders", bVar.A);
                PayInfo payInfo2 = this.f168644s;
                if (payInfo2 != null && payInfo2.f181649e == 8) {
                    WalletOfflineSetCardSerialEvent walletOfflineSetCardSerialEvent = new WalletOfflineSetCardSerialEvent();
                    walletOfflineSetCardSerialEvent.f52304g.f213807a = this.f168642q.f169527h;
                    walletOfflineSetCardSerialEvent.e();
                }
            }
            com.tencent.mm.wallet_core.a.d(this, input);
            return true;
        }
        return false;
    }
}
