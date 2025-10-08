package com.tencent.mm.plugin.wallet.balance.ui;

import android.content.Intent;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ProgressBar;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.KindaBindCardEvent;
import com.tencent.mm.autogen.events.WalletGetBulletinEvent;
import com.tencent.mm.plugin.wallet_core.model.Bankcard;
import com.tencent.mm.plugin.wallet_core.model.ECardInfo;
import com.tencent.mm.plugin.wallet_core.ui.view.WcPayMoneyLoadingView;
import com.tencent.mm.plugin.wallet_core.ui.x4;
import com.tencent.mm.pluginsdk.ui.applet.CdnImageView;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.k2;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.y2;
import com.tencent.mm.ui.oj;
import com.tencent.mm.wallet_core.ui.WalletBaseUI;
import com.tencent.mm.wallet_core.ui.WcPayBannerView;
import dl.ei;
import dl.i10;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Map;
import org.json.JSONObject;
import wq4.k75;

/* loaded from: classes10.dex */
public class WalletBalanceManagerUI extends WalletBaseUI implements rf4.i0, ht4.x0 {
    public static final /* synthetic */ int B = 0;
    public final IListener A = new IListener<KindaBindCardEvent>(com.tencent.mm.app.b0.f50648d) { // from class: com.tencent.mm.plugin.wallet.balance.ui.WalletBalanceManagerUI.14
        public AnonymousClass14(androidx.lifecycle.y yVar) {
            super(yVar);
            this.__eventId = 572563856;
        }

        @Override // com.tencent.mm.sdk.event.IListener
        public boolean callback(IEvent iEvent) {
            KindaBindCardEvent kindaBindCardEvent = (KindaBindCardEvent) iEvent;
            m2.j("MicroMsg.WalletBalanceManagerUI", "KindaBindCardEvent callback", null);
            if (kindaBindCardEvent == null) {
                return false;
            }
            com.tencent.mm.wallet_core.model.i1.a();
            WalletBalanceManagerUI walletBalanceManagerUI = WalletBalanceManagerUI.this;
            ei eiVar = kindaBindCardEvent.f51801g;
            if (eiVar != null) {
                if (eiVar.f212703a) {
                    m2.j("MicroMsg.WalletBalanceManagerUI", "KindaBindCardEvent bindCard Succ", null);
                    m2.j("MicroMsg.WalletBalanceManagerUI", "jumpFethProcess from WalletBalanceManagerUI", null);
                    com.tencent.mm.wallet_core.a.j(walletBalanceManagerUI, he4.h.class, null, null);
                    com.tencent.mm.wallet_core.ui.r1.s0(15, 1);
                } else {
                    m2.j("MicroMsg.WalletBalanceManagerUI", "KindaBindCardEvent bindCard Cancel", null);
                }
            }
            walletBalanceManagerUI.A.dead();
            return true;
        }
    };

    /* renamed from: e */
    public Button f167776e;

    /* renamed from: f */
    public Button f167777f;

    /* renamed from: g */
    public TextView f167778g;

    /* renamed from: h */
    public View f167779h;

    /* renamed from: i */
    public TextView f167780i;

    /* renamed from: m */
    public ViewGroup f167781m;

    /* renamed from: n */
    public TextView f167782n;

    /* renamed from: o */
    public WcPayMoneyLoadingView f167783o;

    /* renamed from: p */
    public ProgressBar f167784p;

    /* renamed from: q */
    public WcPayBannerView f167785q;

    /* renamed from: r */
    public Bankcard f167786r;

    /* renamed from: s */
    public rf4.s f167787s;

    /* renamed from: t */
    public ie4.a f167788t;

    /* renamed from: u */
    public ViewGroup f167789u;

    /* renamed from: v */
    public CdnImageView f167790v;

    /* renamed from: w */
    public TextView f167791w;

    /* renamed from: x */
    public CdnImageView f167792x;

    /* renamed from: y */
    public View f167793y;

    /* renamed from: z */
    public TextView f167794z;

    /* renamed from: com.tencent.mm.plugin.wallet.balance.ui.WalletBalanceManagerUI$14 */
    public class AnonymousClass14 extends IListener<KindaBindCardEvent> {
        public AnonymousClass14(androidx.lifecycle.y yVar) {
            super(yVar);
            this.__eventId = 572563856;
        }

        @Override // com.tencent.mm.sdk.event.IListener
        public boolean callback(IEvent iEvent) {
            KindaBindCardEvent kindaBindCardEvent = (KindaBindCardEvent) iEvent;
            m2.j("MicroMsg.WalletBalanceManagerUI", "KindaBindCardEvent callback", null);
            if (kindaBindCardEvent == null) {
                return false;
            }
            com.tencent.mm.wallet_core.model.i1.a();
            WalletBalanceManagerUI walletBalanceManagerUI = WalletBalanceManagerUI.this;
            ei eiVar = kindaBindCardEvent.f51801g;
            if (eiVar != null) {
                if (eiVar.f212703a) {
                    m2.j("MicroMsg.WalletBalanceManagerUI", "KindaBindCardEvent bindCard Succ", null);
                    m2.j("MicroMsg.WalletBalanceManagerUI", "jumpFethProcess from WalletBalanceManagerUI", null);
                    com.tencent.mm.wallet_core.a.j(walletBalanceManagerUI, he4.h.class, null, null);
                    com.tencent.mm.wallet_core.ui.r1.s0(15, 1);
                } else {
                    m2.j("MicroMsg.WalletBalanceManagerUI", "KindaBindCardEvent bindCard Cancel", null);
                }
            }
            walletBalanceManagerUI.A.dead();
            return true;
        }
    }

    public void L6() {
        doSceneProgress(new jf4.e0(null, 10), me4.f1.aa().da().f345170h == null);
    }

    /* JADX WARN: Removed duplicated region for block: B:124:0x0114  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x0217  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void M6() {
        /*
            Method dump skipped, instructions count: 638
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.wallet.balance.ui.WalletBalanceManagerUI.M6():void");
    }

    public void N6() {
        startActivity(WalletBalanceSaveUI.class);
    }

    public final void O6(rf4.a1 a1Var) {
        if (a1Var == null) {
            this.f167789u.setVisibility(8);
            return;
        }
        if (x8.K0(a1Var.f344975f)) {
            this.f167790v.setVisibility(8);
        } else {
            this.f167790v.setUrl(a1Var.f344975f);
            this.f167790v.setVisibility(0);
        }
        if (x8.K0(a1Var.f344976g)) {
            this.f167792x.setVisibility(8);
        } else {
            this.f167792x.setUrl(a1Var.f344976g);
            this.f167792x.setVisibility(0);
        }
        this.f167791w.setText(a1Var.f344970a);
        if (!x8.K0(a1Var.f344971b)) {
            if (oj.C()) {
                this.f167791w.setTextColor(oj.d(x8.L(a1Var.f344971b, -16777216)));
            } else {
                this.f167791w.setTextColor(x8.L(a1Var.f344971b, -16777216));
            }
        }
        this.f167791w.setTextSize(1, a1Var.f344972c);
        if (!x8.K0(a1Var.f344973d)) {
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setShape(0);
            if (oj.C()) {
                gradientDrawable.setColor(oj.d(x8.L(a1Var.f344973d, -1)));
            } else {
                gradientDrawable.setColor(x8.L(a1Var.f344973d, -1));
            }
            gradientDrawable.setCornerRadius(is4.a.b(getContext(), 4));
            this.f167789u.setBackground(gradientDrawable);
        }
        this.f167789u.setVisibility(0);
        this.f167789u.setOnClickListener(new u0(this, a1Var));
        this.f167781m.setVisibility(8);
    }

    public final void P6(boolean z16) {
        long jLongValue = ((Long) ((com.tencent.mm.plugin.wxpay.g) ((qm4.f) bv4.n0.c(qm4.f.class))).aa().i(y2.USERINFO_NEW_BALANCE_LONG_SYNC, 0L)).longValue();
        this.f167783o.e(com.tencent.mm.wallet_core.ui.r1.o(com.tencent.mm.wallet_core.ui.r1.i("" + jLongValue, "100", 2, RoundingMode.HALF_UP).doubleValue()), !z16);
    }

    public void Q6(boolean z16) {
        P6(z16);
        Bankcard bankcard = me4.f1.aa().da().f345170h;
        this.f167786r = bankcard;
        if (bankcard != null) {
            rf4.u1 u1VarP = me4.f1.aa().da().p();
            boolean z17 = (u1VarP.f345152a & 4) > 0;
            m2.j("MicroMsg.WalletSwitchConfig", "isBalanceFetchOn, ret = %s switchBit %s", Boolean.valueOf(z17), Integer.valueOf(u1VarP.f345152a));
            if (z17) {
                this.f167776e.setVisibility(0);
                if (((Long) ((com.tencent.mm.plugin.wxpay.g) ((qm4.f) bv4.n0.c(qm4.f.class))).aa().i(y2.USERINFO_NEW_BALANCE_LONG_SYNC, 0L)).longValue() <= 0) {
                    this.f167776e.setEnabled(false);
                }
            } else {
                this.f167776e.setVisibility(8);
            }
        }
        View viewFindViewById = findViewById(R.id.ixd);
        rg0.j1.i();
        if (((Integer) rg0.j1.u().d().m(y2.USERINFO_LQT_LINK_RED_DOT_INT, -1)).intValue() == 1) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/wallet/balance/ui/WalletBalanceManagerUI", "updateView", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/wallet/balance/ui/WalletBalanceManagerUI", "updateView", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        } else {
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(8);
            Collections.reverse(arrayList2);
            ie0.a.d(viewFindViewById, arrayList2.toArray(), "com/tencent/mm/plugin/wallet/balance/ui/WalletBalanceManagerUI", "updateView", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/wallet/balance/ui/WalletBalanceManagerUI", "updateView", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        rg0.j1.i();
        int iIntValue = ((Integer) rg0.j1.u().d().l(196660, 0)).intValue();
        rg0.j1.i();
        m2.j("MicroMsg.WalletSwitchConfig", "WalletSwitchConfig2 " + iIntValue + "balanceShow:" + ((Integer) rg0.j1.u().d().m(y2.USERINFO_WALLET_BALANCE_SHOW_INT, 0)).intValue(), null);
        boolean z18 = (32768 & iIntValue) > 0;
        m2.j("MicroMsg.WalletSwitchConfig", "isShowRealnameGuide, ret = %s switchBit %s", Boolean.valueOf(z18), Integer.valueOf(iIntValue));
        if (z18) {
            rg0.j1.i();
            String str = (String) rg0.j1.u().d().m(y2.USERINFO_WALLET_RELEAY_NAME_TIP_CONTENT_STRING_SYNC, getString(R.string.hs6));
            View view = this.f167779h;
            ArrayList arrayList3 = new ArrayList();
            arrayList3.add(0);
            Collections.reverse(arrayList3);
            ie0.a.d(view, arrayList3.toArray(), "com/tencent/mm/plugin/wallet/balance/ui/WalletBalanceManagerUI", "updateView", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList3.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/wallet/balance/ui/WalletBalanceManagerUI", "updateView", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            this.f167780i.setTextColor(getResources().getColor(R.color.a_p));
            this.f167780i.setText(str);
            this.f167779h.setOnClickListener(new z0(this));
            return;
        }
        rf4.v1 v1Var = me4.f1.aa().da().f345168f;
        boolean z19 = (v1Var != null ? v1Var.field_lqt_cell_is_show : 0) == 1;
        rf4.v1 v1Var2 = me4.f1.aa().da().f345168f;
        String str2 = v1Var2 != null ? v1Var2.field_lqt_cell_lqt_title : null;
        rf4.v1 v1Var3 = me4.f1.aa().da().f345168f;
        String str3 = v1Var3 != null ? v1Var3.field_lqt_cell_lqt_wording : null;
        m2.j("MicroMsg.WalletBalanceManagerUI", "isShowLqtCell:%s lqtCellTitle:%s lqtCellWording:%s", Boolean.valueOf(z19), str2, str3);
        if (z19 && (!x8.K0(str2) || !x8.K0(str3))) {
            View view2 = this.f167779h;
            ArrayList arrayList4 = new ArrayList();
            arrayList4.add(8);
            Collections.reverse(arrayList4);
            ie0.a.d(view2, arrayList4.toArray(), "com/tencent/mm/plugin/wallet/balance/ui/WalletBalanceManagerUI", "updateView", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList4.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/plugin/wallet/balance/ui/WalletBalanceManagerUI", "updateView", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            return;
        }
        if (me4.f1.aa().da().u() && !x8.K0(me4.f1.aa().da().m())) {
            View view3 = this.f167779h;
            ArrayList arrayList5 = new ArrayList();
            arrayList5.add(0);
            Collections.reverse(arrayList5);
            ie0.a.d(view3, arrayList5.toArray(), "com/tencent/mm/plugin/wallet/balance/ui/WalletBalanceManagerUI", "updateView", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view3.setVisibility(((Integer) arrayList5.get(0)).intValue());
            ie0.a.f(view3, "com/tencent/mm/plugin/wallet/balance/ui/WalletBalanceManagerUI", "updateView", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            this.f167779h.setOnClickListener(new a1(this));
            this.f167780i.setText(me4.f1.aa().da().m());
            return;
        }
        rf4.x1 x1VarDa = me4.f1.aa().da();
        if (x1VarDa != null) {
            rf4.u1 u1VarP2 = x1VarDa.p();
            boolean z26 = (u1VarP2.f345152a & 1024) > 0;
            m2.j("MicroMsg.WalletSwitchConfig", "isSupportLCT, ret = %s switchBit %s", Boolean.valueOf(z26), Integer.valueOf(u1VarP2.f345152a));
            if (z26 && !TextUtils.isEmpty(x1VarDa.m())) {
                rf4.v1 v1Var4 = x1VarDa.f345168f;
                if (!TextUtils.isEmpty(v1Var4 != null ? v1Var4.field_lct_url : null)) {
                    View view4 = this.f167779h;
                    ArrayList arrayList6 = new ArrayList();
                    arrayList6.add(0);
                    Collections.reverse(arrayList6);
                    ie0.a.d(view4, arrayList6.toArray(), "com/tencent/mm/plugin/wallet/balance/ui/WalletBalanceManagerUI", "updateView", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    view4.setVisibility(((Integer) arrayList6.get(0)).intValue());
                    ie0.a.f(view4, "com/tencent/mm/plugin/wallet/balance/ui/WalletBalanceManagerUI", "updateView", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    this.f167780i.setText(x1VarDa.m());
                    this.f167779h.setOnClickListener(new b1(this, x1VarDa));
                    return;
                }
            }
        }
        View view5 = this.f167779h;
        ArrayList arrayList7 = new ArrayList();
        arrayList7.add(8);
        Collections.reverse(arrayList7);
        ie0.a.d(view5, arrayList7.toArray(), "com/tencent/mm/plugin/wallet/balance/ui/WalletBalanceManagerUI", "updateView", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view5.setVisibility(((Integer) arrayList7.get(0)).intValue());
        ie0.a.f(view5, "com/tencent/mm/plugin/wallet/balance/ui/WalletBalanceManagerUI", "updateView", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    @Override // rf4.i0
    public void U5(int i16, Map map, Object[] objArr) {
        if (i16 != 12 && i16 == 43 && objArr != null && objArr.length > 0) {
            O6((rf4.a1) objArr[0]);
        }
    }

    @Override // ht4.x0
    public void g(int i16, ht4.y0 y0Var, Object obj) {
        if (y0Var == ((com.tencent.mm.plugin.wxpay.g) ((qm4.f) bv4.n0.c(qm4.f.class))).aa() && i16 == 4) {
            m2.j("MicroMsg.WalletBalanceManagerUI", "on cache update: %s", obj);
            if (obj.equals("USERINFO_NEW_BALANCE_LONG")) {
                P6(false);
            }
        }
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.d59;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() {
        setMMTitle("");
        this.f167783o = (WcPayMoneyLoadingView) findViewById(R.id.pa4);
        this.f167784p = (ProgressBar) findViewById(R.id.pcr);
        this.f167778g = (TextView) findViewById(R.id.p_z);
        this.f167783o.setLoadingPb(this.f167784p);
        this.f167783o.setPrefixSymbol(getString(R.string.kyi));
        getLifecycle().a(this.f167783o);
        Button button = (Button) findViewById(R.id.kao);
        this.f167777f = button;
        button.setOnClickListener(new w0(this));
        Button button2 = (Button) findViewById(R.id.pa1);
        this.f167776e = button2;
        button2.setOnClickListener(new x0(this));
        this.f167793y = findViewById(R.id.pa2);
        this.f167794z = (TextView) findViewById(R.id.p_y);
        TextView textView = (TextView) findViewById(R.id.pa3);
        if (!k2.d().equals("zh_CN") ? true : x8.P0(a3.f181960a)) {
            textView.setVisibility(8);
        } else {
            textView.setOnClickListener(new y0(this));
            textView.setVisibility(0);
            com.tencent.mm.wallet_core.ui.r1.d(textView);
        }
        ((TextView) findViewById(R.id.pf2)).setText(nt0.w1.J() ? R.string.kwm : R.string.kwn);
        this.f167781m = (ViewGroup) findViewById(R.id.ac_);
        this.f167782n = (TextView) findViewById(R.id.aca);
        this.f167779h = findViewById(R.id.i0y);
        this.f167780i = (TextView) findViewById(R.id.i0z);
        this.f167789u = (ViewGroup) findViewById(R.id.acl);
        this.f167791w = (TextView) findViewById(R.id.acj);
        this.f167790v = (CdnImageView) findViewById(R.id.ack);
        this.f167792x = (CdnImageView) findViewById(R.id.aci);
        WcPayBannerView wcPayBannerView = (WcPayBannerView) findViewById(R.id.pga);
        this.f167785q = wcPayBannerView;
        wcPayBannerView.a();
        final WalletGetBulletinEvent walletGetBulletinEvent = new WalletGetBulletinEvent();
        walletGetBulletinEvent.f52296g.f212979a = "2";
        walletGetBulletinEvent.f181874d = new Runnable() { // from class: com.tencent.mm.plugin.wallet.balance.ui.WalletBalanceManagerUI$$a
            @Override // java.lang.Runnable
            public final void run() {
                int i16 = WalletBalanceManagerUI.B;
                WalletBalanceManagerUI walletBalanceManagerUI = this.f167795d;
                walletBalanceManagerUI.getClass();
                WalletGetBulletinEvent walletGetBulletinEvent2 = walletGetBulletinEvent;
                i10 i10Var = walletGetBulletinEvent2.f52297h;
                if (i10Var.f213118d == 2) {
                    walletBalanceManagerUI.f167785q.setBannerData(i10Var.f213119e);
                } else {
                    if (x8.K0(i10Var.f213115a)) {
                        return;
                    }
                    TextView textView2 = walletBalanceManagerUI.f167778g;
                    i10 i10Var2 = walletGetBulletinEvent2.f52297h;
                    com.tencent.mm.wallet_core.ui.r1.u0(null, textView2, i10Var2.f213115a, i10Var2.f213116b, i10Var2.f213117c);
                }
            }
        };
        walletGetBulletinEvent.e();
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        ECardInfo eCardInfoA;
        fixStatusbar(true);
        super.onCreate(bundle);
        ((com.tencent.mm.plugin.wxpay.g) ((qm4.f) bv4.n0.c(qm4.f.class))).aa().a(this);
        setActionbarColor(getResources().getColor(R.color.aaw));
        hideActionbarLine();
        k75 k75Var = null;
        ((sg4.i) ((tg4.k) bv4.n0.c(tg4.k.class))).aa().c(this, null);
        setBackBtn(new t0(this), R.raw.actionbar_icon_dark_back);
        getIntent().getIntExtra("key_scene_balance_manager", 0);
        String str = (String) rg0.j1.u().d().m(y2.USERINFO_WALLET_REALNAME_INFO_JSON_STRING_SYNC, null);
        if (!x8.K0(str)) {
            try {
                k75 k75Var2 = new k75();
                JSONObject jSONObject = new JSONObject(str);
                k75Var2.f402954d = jSONObject.optInt("guide_flag");
                k75Var2.f402955e = jSONObject.optString("guide_wording");
                k75Var2.f402956f = jSONObject.optString("left_button_wording");
                k75Var2.f402957g = jSONObject.optString("right_button_wording");
                k75Var2.f402958h = jSONObject.optString("upload_credit_url");
                k75Var = k75Var2;
            } catch (Exception e16) {
                m2.n("MicroMsg.ECardInfo", e16, "", new Object[0]);
            }
        }
        if (k75Var != null) {
            int i16 = k75Var.f402954d;
            if (i16 == 1) {
                qf4.q.g(this, k75Var.f402955e, 0, k75Var.f402956f, k75Var.f402957g, new Bundle(), isTransparent(), null, null, 0, 2);
            } else if (i16 == 3 && (eCardInfoA = ECardInfo.a()) != null) {
                x4.a(this, eCardInfoA, 1);
            }
        }
        addSceneEndListener(com.tencent.mm.plugin.appbrand.weishi.i.CTRL_INDEX);
        ((pb0.a3) bv4.n0.c(pb0.a3.class)).Fa().a(this);
        initView();
        com.tencent.mm.wallet_core.model.n1.d(2, 0);
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(11850, 6, 0);
        com.tencent.mm.wallet_core.ui.r1.s0(10, 1);
        O6(rf4.a1.a());
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        removeSceneEndListener(com.tencent.mm.plugin.appbrand.weishi.i.CTRL_INDEX);
        ((pb0.a3) bv4.n0.c(pb0.a3.class)).Fa().b(this);
        ((com.tencent.mm.plugin.wxpay.g) ((qm4.f) bv4.n0.c(qm4.f.class))).aa().e(this);
        ie4.a aVar = this.f167788t;
        if (aVar != null) {
            aVar.e();
        }
        this.f167788t = null;
        super.onDestroy();
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onNewIntent(Intent intent) {
        m2.j("MicroMsg.WalletBalanceManagerUI", "jumpFethProcess from bind ui flag:" + intent.getIntExtra("from_bind_ui", 0), null);
        if (intent.getIntExtra("from_bind_ui", 0) == 1) {
            com.tencent.mm.wallet_core.a.j(this, he4.h.class, null, null);
            com.tencent.mm.wallet_core.ui.r1.s0(15, 1);
        }
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        this.f167783o.f170721g = null;
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        um4.a aVar = new um4.a(true, true, 300L, this.f167776e, 0, um4.d.f374399g.toString(), this, false, 0, 0);
        um4.a aVar2 = new um4.a(true, true, 300L, this.f167777f, 0, um4.d.f374398f.toString(), this, false, 0, 0);
        com.tencent.mm.wallet_core.ui.c0 c0Var = (com.tencent.mm.wallet_core.ui.c0) component(com.tencent.mm.wallet_core.ui.c0.class);
        tm4.n nVar = tm4.n.f365914f;
        c0Var.C3(nVar, aVar);
        ((com.tencent.mm.wallet_core.ui.c0) component(com.tencent.mm.wallet_core.ui.c0.class)).C3(nVar, aVar2);
        Q6(true);
        L6();
        m2.j("MicroMsg.WalletBalanceManagerUI", "do query balance menu", null);
        ie4.a aVar3 = this.f167788t;
        if (aVar3 != null) {
            aVar3.e();
        }
        ie4.a aVar4 = new ie4.a();
        this.f167788t = aVar4;
        aVar4.j().s(new v0(this));
        super.onResume();
        tg4.g gVarAa = ((sg4.i) ((tg4.k) bv4.n0.c(tg4.k.class))).aa();
        gVarAa.h(this, gVarAa.j(), null);
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI
    public boolean onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        if (i16 == 0 && i17 == 0 && !(n1Var instanceof ke4.b) && (n1Var instanceof jf4.e0)) {
            rf4.s sVar = ((jf4.e0) n1Var).f279678u;
            this.f167787s = sVar;
            if (sVar == null || this.f167789u.isShown() || x8.K0(this.f167787s.f345112a)) {
                this.f167781m.setVisibility(8);
            } else {
                this.f167782n.setText(this.f167787s.f345112a);
                this.f167781m.setOnClickListener(new p0(this));
                this.f167781m.setVisibility(0);
            }
            Q6(false);
            M6();
        }
        return false;
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.plugin.secdata.ui.MMSecDataActivity, com.tencent.mm.plugin.mvvmbase.BaseMvvmActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity
    public void superImportUIComponents(HashSet hashSet) {
        super.superImportUIComponents(hashSet);
        hashSet.add(fe4.c.class);
    }
}
