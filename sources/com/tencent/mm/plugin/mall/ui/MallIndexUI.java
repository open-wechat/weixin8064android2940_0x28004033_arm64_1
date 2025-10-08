package com.tencent.mm.plugin.mall.ui;

import android.app.Dialog;
import android.content.Intent;
import android.content.res.Resources;
import android.os.Build;
import android.os.Bundle;
import android.os.Looper;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ListView;
import android.widget.ProgressBar;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.OpenECardFinishEvent;
import com.tencent.mm.autogen.events.RequestEnterWalletEvent;
import com.tencent.mm.autogen.events.SyncOfflineTokenEvent;
import com.tencent.mm.autogen.events.WalletGetBulletinEvent;
import com.tencent.mm.autogen.events.WalletGetUserInfoEvent;
import com.tencent.mm.autogen.events.WalletRealNameResultNotifyEvent;
import com.tencent.mm.autogen.events.WxPayGdprResultEvent;
import com.tencent.mm.plugin.wallet_core.model.ECardInfo;
import com.tencent.mm.plugin.wallet_core.ui.aa;
import com.tencent.mm.plugin.wallet_core.ui.ca;
import com.tencent.mm.plugin.wallet_core.ui.view.WcPayMoneyLoadingView;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.ad;
import dl.k10;
import dl.l10;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.Collections;
import pb0.a3;

@rg0.a2
/* loaded from: classes10.dex */
public class MallIndexUI extends MallIndexBaseUI implements ht4.x0 {
    public Dialog D;
    public WcPayMoneyLoadingView G;
    public ProgressBar H;
    public final IListener I;

    /* renamed from: J */
    public boolean f139511J;
    public final IListener K;
    public final IListener L;
    public boolean M;

    /* renamed from: x */
    public l10 f139513x;

    /* renamed from: w */
    public boolean f139512w = false;

    /* renamed from: y */
    public final ca f139514y = new ca();

    /* renamed from: z */
    public View f139515z = null;
    public boolean A = false;
    public TextView B = null;
    public boolean C = false;
    public k1 E = null;
    public m1 F = null;

    /* renamed from: com.tencent.mm.plugin.mall.ui.MallIndexUI$1 */
    public class AnonymousClass1 extends IListener<OpenECardFinishEvent> {
        public AnonymousClass1(MallIndexUI mallIndexUI, androidx.lifecycle.y yVar) {
            super(yVar);
            this.__eventId = 1883130380;
        }

        @Override // com.tencent.mm.sdk.event.IListener
        public boolean callback(IEvent iEvent) {
            com.tencent.mm.sdk.platformtools.m2.j("MicorMsg.MallIndexUI", "open ecard finish", null);
            ECardInfo.b(null);
            return false;
        }
    }

    /* renamed from: com.tencent.mm.plugin.mall.ui.MallIndexUI$2 */
    /* loaded from: classes9.dex */
    public class AnonymousClass2 extends IListener<WalletRealNameResultNotifyEvent> {
        public AnonymousClass2(androidx.lifecycle.y yVar) {
            super(yVar);
            this.__eventId = 323604482;
        }

        @Override // com.tencent.mm.sdk.event.IListener
        public boolean callback(IEvent iEvent) {
            WalletRealNameResultNotifyEvent walletRealNameResultNotifyEvent = (WalletRealNameResultNotifyEvent) iEvent;
            Integer numValueOf = Integer.valueOf(walletRealNameResultNotifyEvent.f52314g.f214693a);
            MallIndexUI mallIndexUI = MallIndexUI.this;
            com.tencent.mm.sdk.platformtools.m2.j("MicorMsg.MallIndexUI", "real name verify callback, result: %s, isDoRealNameForBalance: %s", numValueOf, Boolean.valueOf(mallIndexUI.f139511J));
            if (walletRealNameResultNotifyEvent.f52314g.f214693a == -1 && mallIndexUI.f139511J) {
                mallIndexUI.f139511J = false;
                MallIndexUI.c7(mallIndexUI);
            }
            return false;
        }
    }

    /* renamed from: com.tencent.mm.plugin.mall.ui.MallIndexUI$3 */
    /* loaded from: classes.dex */
    public class AnonymousClass3 extends IListener<WxPayGdprResultEvent> {
        public AnonymousClass3(MallIndexUI mallIndexUI, androidx.lifecycle.y yVar) {
            super(yVar);
            this.__eventId = -553207673;
        }

        @Override // com.tencent.mm.sdk.event.IListener
        public boolean callback(IEvent iEvent) {
            String str = ((WxPayGdprResultEvent) iEvent).f52341g.f212277a;
            com.tencent.mm.sdk.platformtools.m2.j("MicorMsg.MallIndexUI", "get result %s", str);
            if (!"agree_privacy".equals(str)) {
                return false;
            }
            rg0.j1.i();
            rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_MALL_INDEX_GDPR_AGREE_BOOLEAN_SYNC, Boolean.TRUE);
            return false;
        }
    }

    public MallIndexUI() {
        com.tencent.mm.app.b0 b0Var = com.tencent.mm.app.b0.f50648d;
        this.I = new IListener<OpenECardFinishEvent>(this, b0Var) { // from class: com.tencent.mm.plugin.mall.ui.MallIndexUI.1
            public AnonymousClass1(MallIndexUI this, androidx.lifecycle.y b0Var2) {
                super(b0Var2);
                this.__eventId = 1883130380;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                com.tencent.mm.sdk.platformtools.m2.j("MicorMsg.MallIndexUI", "open ecard finish", null);
                ECardInfo.b(null);
                return false;
            }
        };
        this.f139511J = false;
        this.K = new IListener<WalletRealNameResultNotifyEvent>(b0Var2) { // from class: com.tencent.mm.plugin.mall.ui.MallIndexUI.2
            public AnonymousClass2(androidx.lifecycle.y b0Var2) {
                super(b0Var2);
                this.__eventId = 323604482;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                WalletRealNameResultNotifyEvent walletRealNameResultNotifyEvent = (WalletRealNameResultNotifyEvent) iEvent;
                Integer numValueOf = Integer.valueOf(walletRealNameResultNotifyEvent.f52314g.f214693a);
                MallIndexUI mallIndexUI = MallIndexUI.this;
                com.tencent.mm.sdk.platformtools.m2.j("MicorMsg.MallIndexUI", "real name verify callback, result: %s, isDoRealNameForBalance: %s", numValueOf, Boolean.valueOf(mallIndexUI.f139511J));
                if (walletRealNameResultNotifyEvent.f52314g.f214693a == -1 && mallIndexUI.f139511J) {
                    mallIndexUI.f139511J = false;
                    MallIndexUI.c7(mallIndexUI);
                }
                return false;
            }
        };
        this.L = new IListener<WxPayGdprResultEvent>(this, b0Var2) { // from class: com.tencent.mm.plugin.mall.ui.MallIndexUI.3
            public AnonymousClass3(MallIndexUI this, androidx.lifecycle.y b0Var2) {
                super(b0Var2);
                this.__eventId = -553207673;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                String str = ((WxPayGdprResultEvent) iEvent).f52341g.f212277a;
                com.tencent.mm.sdk.platformtools.m2.j("MicorMsg.MallIndexUI", "get result %s", str);
                if (!"agree_privacy".equals(str)) {
                    return false;
                }
                rg0.j1.i();
                rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_MALL_INDEX_GDPR_AGREE_BOOLEAN_SYNC, Boolean.TRUE);
                return false;
            }
        };
        this.M = false;
    }

    public static void c7(MallIndexUI mallIndexUI) {
        mallIndexUI.getClass();
        if (nt0.w1.J()) {
            Intent intent = new Intent();
            intent.putExtra("key_scene_balance_manager", 2);
            oq4.l.j(mallIndexUI, "wallet_payu", ".balance.ui.WalletPayUBalanceManagerUI", intent, null);
        } else {
            ImageView imageView = (ImageView) mallIndexUI.findViewById(R.id.jkl);
            Intent intent2 = new Intent(mallIndexUI.getContext(), (Class<?>) MallWalletUI.class);
            ArrayList arrayList = new ArrayList();
            arrayList.add(intent2);
            Collections.reverse(arrayList);
            ie0.a.d(mallIndexUI, arrayList.toArray(), "com/tencent/mm/plugin/mall/ui/MallIndexUI", "handleClickBalanceEntry", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            mallIndexUI.startActivity((Intent) arrayList.get(0));
            ie0.a.f(mallIndexUI, "com/tencent/mm/plugin/mall/ui/MallIndexUI", "handleClickBalanceEntry", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            imageView.setVisibility(8);
            rg0.j1.i();
            rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_WALLET_New_MALL_UI_REDDOT_CONFIG_BOOLEAN_SYNC, Boolean.FALSE);
            rg0.j1.i();
            rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_WALLET_New_MALL_UI_REDDOT_CONFIG_EXPIRETIME_LONG_SYNC, 0L);
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(16500, 2);
        }
        com.tencent.mm.wallet_core.ui.r1.s0(11, 1);
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(14419, mallIndexUI.f139473i, 2);
    }

    @Override // com.tencent.mm.plugin.mall.ui.MallIndexBaseUI
    public void L6() {
        removeAllOptionMenu();
        com.tencent.mm.sdk.platformtools.m2.j("MicorMsg.MallIndexUI", "addIconOptionMenuByMode", null);
        addIconOptionMenu(0, 0, R.raw.icons_outlined_more, false, (MenuItem.OnMenuItemClickListener) new x0(this));
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(14872, 0, 0, "", "", 1);
    }

    @Override // com.tencent.mm.plugin.mall.ui.MallIndexBaseUI
    public void M6() throws Resources.NotFoundException {
        int color = getResources().getColor(R.color.xr);
        setActionbarColor(color);
        hideActionbarLine();
        findViewById(R.id.m7o).setBackgroundColor(color);
    }

    @Override // com.tencent.mm.plugin.mall.ui.MallIndexBaseUI
    public void Q6() {
        this.f139479r = d43.r.aa().fa(this.f139478q).field_isShowSetting;
        if (this.f139481t == null) {
            View viewInflate = ad.b(this).inflate(R.layout.bw6, (ViewGroup) null);
            this.f139481t = viewInflate;
            this.f139469e.addFooterView(viewInflate, null, false);
            TextView textView = (TextView) this.f139481t.findViewById(R.id.jky);
            com.tencent.mm.wallet_core.ui.r1.k(textView, 100);
            textView.setOnClickListener(new c1(this));
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicorMsg.MallIndexUI", "is show setting: %s", Integer.valueOf(this.f139479r));
        if (this.f139479r == 0) {
            View view = this.f139481t;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/mall/ui/MallIndexUI", "initFooterView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/mall/ui/MallIndexUI", "initFooterView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            this.f139481t.setPadding(0, 0, 0, 0);
            return;
        }
        View view2 = this.f139481t;
        ArrayList arrayList2 = new ArrayList();
        ThreadLocal threadLocal2 = je0.c.f279565a;
        arrayList2.add(0);
        Collections.reverse(arrayList2);
        ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/mall/ui/MallIndexUI", "initFooterView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(view2, "com/tencent/mm/plugin/mall/ui/MallIndexUI", "initFooterView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        getWindow().getDecorView().post(new d1(this));
    }

    @Override // com.tencent.mm.plugin.mall.ui.MallIndexBaseUI
    public boolean R6() {
        com.tencent.mm.sdk.platformtools.m2.j("MicorMsg.MallIndexUI", "init BankcardList", null);
        WalletGetUserInfoEvent walletGetUserInfoEvent = new WalletGetUserInfoEvent();
        k10 k10Var = walletGetUserInfoEvent.f52299g;
        k10Var.f213374a = 1;
        k10Var.f213375b = true;
        k10Var.f213377d = 0;
        k10Var.f213376c = true;
        walletGetUserInfoEvent.f52300h.f213458a = new h1(this, walletGetUserInfoEvent);
        walletGetUserInfoEvent.b(Looper.myLooper());
        return false;
    }

    @Override // com.tencent.mm.plugin.mall.ui.MallIndexBaseUI
    public void S6(View view) {
        this.E = new k1(this, this, view);
        ((i60.m) ((j60.p) bv4.n0.c(j60.p.class))).getClass();
        jc3.i.ga().k(this.E);
        m1 m1Var = new m1(this, this, view);
        this.F = m1Var;
        rg0.j1.i();
        com.tencent.mm.storage.r2 r2VarD = rg0.j1.u().d();
        com.tencent.mm.storage.y2 y2Var = com.tencent.mm.storage.y2.USERINFO_WALLET_New_MALL_UI_REDDOT_CONFIG_BOOLEAN_SYNC;
        Boolean bool = Boolean.FALSE;
        boolean zBooleanValue = ((Boolean) r2VarD.m(y2Var, bool)).booleanValue();
        rg0.j1.i();
        com.tencent.mm.storage.r2 r2VarD2 = rg0.j1.u().d();
        com.tencent.mm.storage.y2 y2Var2 = com.tencent.mm.storage.y2.USERINFO_WALLET_New_MALL_UI_REDDOT_CONFIG_EXPIRETIME_LONG_SYNC;
        long jLongValue = ((Long) r2VarD2.m(y2Var2, 0L)).longValue();
        if (zBooleanValue && jLongValue > 0 && System.currentTimeMillis() >= jLongValue) {
            com.tencent.mm.sdk.platformtools.m2.j("MicorMsg.MallIndexUI", "hasRedDot expire, ignore reddot", null);
            rg0.j1.i();
            rg0.j1.u().d().x(y2Var, bool);
            rg0.j1.i();
            rg0.j1.u().d().x(y2Var2, 0L);
            zBooleanValue = false;
        }
        if (zBooleanValue) {
            m1Var.f139630e.setVisibility(0);
        } else {
            m1Var.f139630e.setVisibility(8);
        }
        m1Var.p(com.tencent.mm.plugin.newtips.model.q.MMNEWTIPS_SHOWTYPE_REDPOINT, zBooleanValue);
        ((i60.m) ((j60.p) bv4.n0.c(j60.p.class))).getClass();
        jc3.i.ga().k(this.F);
    }

    @Override // com.tencent.mm.plugin.mall.ui.MallIndexBaseUI
    public void T6() {
        View viewInflate = ad.b(this).inflate(R.layout.bw4, (ViewGroup) null);
        this.f139480s = viewInflate;
        this.f139469e.addHeaderView(viewInflate, null, false);
        LinearLayout linearLayout = (LinearLayout) this.f139480s.findViewById(R.id.gyc);
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) linearLayout.getLayoutParams();
        if (layoutParams == null) {
            layoutParams = new LinearLayout.LayoutParams(-1, -2);
        }
        layoutParams.height = b.f139562f;
        linearLayout.setLayoutParams(layoutParams);
    }

    @Override // com.tencent.mm.plugin.mall.ui.MallIndexBaseUI
    public void V6() {
        SyncOfflineTokenEvent syncOfflineTokenEvent = new SyncOfflineTokenEvent();
        syncOfflineTokenEvent.f52214g.f212662a = false;
        syncOfflineTokenEvent.e();
    }

    @Override // com.tencent.mm.plugin.mall.ui.MallIndexBaseUI
    public void W6() {
        com.tencent.mm.sdk.platformtools.m2.j("MicorMsg.MallIndexUI", " cn wallet open new name \uff1a%s", Boolean.TRUE);
        setMMTitle(R.string.gr6);
    }

    @Override // com.tencent.mm.plugin.mall.ui.MallIndexBaseUI
    public void X6() {
        ((a3) bv4.n0.c(a3.class)).Ka().x0();
        if (!(((a3) bv4.n0.c(a3.class)).Ka().x0().field_is_reg == -1)) {
            if (!(((a3) bv4.n0.c(a3.class)).Ka().x0().field_is_reg == 0)) {
                return;
            }
        }
        if (nt0.w1.J()) {
            com.tencent.mm.sdk.platformtools.m2.e("MicorMsg.MallIndexUI", "hy: user not open wallet or status unknown. try query", null);
            doSceneForceProgress(new lf4.a("", false));
        }
    }

    @Override // com.tencent.mm.plugin.mall.ui.MallIndexBaseUI
    public void Y6() {
        WalletGetBulletinEvent walletGetBulletinEvent = new WalletGetBulletinEvent();
        walletGetBulletinEvent.f52296g.f212979a = "1";
        walletGetBulletinEvent.f181874d = new e1(this, walletGetBulletinEvent);
        walletGetBulletinEvent.e();
    }

    @Override // com.tencent.mm.plugin.mall.ui.MallIndexBaseUI
    public void Z6() {
    }

    @Override // com.tencent.mm.plugin.mall.ui.MallIndexBaseUI
    public void a7() {
        com.tencent.mm.sdk.platformtools.m2.j("MicorMsg.MallIndexUI", "updateBalanceNum", null);
        rf4.u1 u1Var = new rf4.u1();
        if (u1Var.a()) {
            this.f139471g.setText((String) rg0.j1.u().d().m(com.tencent.mm.storage.y2.USERINFO_WALLET_RELEAY_NAME_BALANCE_CONTENT_STRING_SYNC, getString(R.string.hs5)));
            this.f139471g.setVisibility(0);
            this.G.setVisibility(8);
            this.H.setVisibility(8);
            return;
        }
        if (u1Var.d()) {
            com.tencent.mm.sdk.platformtools.m2.j("MicorMsg.MallIndexUI", "show balance amount", null);
            long jLongValue = ((Long) ((com.tencent.mm.plugin.wxpay.g) ((qm4.f) bv4.n0.c(qm4.f.class))).aa().i(com.tencent.mm.storage.y2.USERINFO_NEW_BALANCE_LONG_SYNC, 0L)).longValue();
            if (this.G == null) {
                com.tencent.mm.sdk.platformtools.m2.s("MicorMsg.MallIndexUI", "moneyLoadingView is null", null);
                return;
            }
            if (u1Var.c()) {
                this.f139471g.setText(getString(R.string.kmm));
                this.f139471g.setVisibility(0);
                this.G.setVisibility(8);
                this.H.setVisibility(8);
                this.G.f170721g = null;
            } else {
                this.f139471g.setVisibility(8);
                this.G.setVisibility(0);
                this.H.setVisibility(0);
            }
            if (this.G.getVisibility() == 0) {
                this.G.setMoney(com.tencent.mm.wallet_core.ui.r1.o(com.tencent.mm.wallet_core.ui.r1.i("" + jLongValue, "100", 2, RoundingMode.HALF_UP).doubleValue()));
            }
        }
    }

    public final void d7(d43.d dVar) {
        if (dVar == null || x8.K0(dVar.f208106a)) {
            return;
        }
        if (this.A) {
            TextView textView = this.B;
            if (textView != null) {
                textView.setText(R.string.gr1);
                this.B.setOnClickListener(new z0(this, dVar));
                return;
            }
            return;
        }
        View viewInflate = View.inflate(this, R.layout.bw1, null);
        this.f139515z = viewInflate;
        viewInflate.setClickable(false);
        this.f139515z.setEnabled(false);
        TextView textView2 = (TextView) this.f139515z.findViewById(R.id.pew);
        this.B = textView2;
        textView2.setVisibility(0);
        this.B.setText(R.string.gr1);
        this.B.setTextColor(getResources().getColor(R.color.vo));
        this.B.setOnClickListener(new a1(this, dVar));
        ListView listView = this.f139469e;
        if (listView != null) {
            listView.addFooterView(this.f139515z);
            this.A = true;
        }
    }

    @Override // com.tencent.mm.plugin.mall.ui.MallIndexBaseUI, com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void finish() {
        this.f139512w = true;
        super.finish();
    }

    @Override // ht4.x0
    public void g(int i16, ht4.y0 y0Var, Object obj) {
        if (y0Var == ((com.tencent.mm.plugin.wxpay.g) ((qm4.f) bv4.n0.c(qm4.f.class))).aa() && i16 == 4) {
            com.tencent.mm.sdk.platformtools.m2.j("MicorMsg.MallIndexUI", "on cache update: %s", obj);
            if (obj.equals("USERINFO_NEW_BALANCE_LONG")) {
                a7();
            }
        }
    }

    @Override // com.tencent.mm.plugin.mall.ui.MallIndexBaseUI, com.tencent.mm.ui.MMActivity
    public void initView() {
        super.initView();
        ListView listView = this.f139469e;
        int i16 = b.f139557a;
        listView.setPadding(i16, 0, i16, 0);
    }

    @Override // com.tencent.mm.plugin.mall.ui.MallIndexBaseUI, com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) {
        com.tencent.mm.sdk.platformtools.m2.j("MicorMsg.MallIndexUI", "onActivityResult %s %s %s", Integer.valueOf(i16), Integer.valueOf(i17), intent);
        super.onActivityResult(i16, i17, intent);
        if (i16 == 3) {
            ca caVar = this.f139514y;
            if (i17 == -1) {
                caVar.a(intent);
                return;
            }
            aa aaVar = caVar.f170150g;
            if (aaVar != null) {
                aaVar.cancel();
                return;
            }
            return;
        }
        if (i16 == 5) {
            rg0.j1.i();
            if (((Boolean) rg0.j1.u().d().m(com.tencent.mm.storage.y2.USERINFO_MALL_INDEX_GDPR_AGREE_BOOLEAN_SYNC, Boolean.FALSE)).booleanValue()) {
                return;
            }
            finish();
            return;
        }
        if (i16 == 6 && intent != null && intent.getIntExtra("is_switch_wallet", 0) == 1) {
            finish();
            RequestEnterWalletEvent requestEnterWalletEvent = new RequestEnterWalletEvent();
            requestEnterWalletEvent.f52040g.f213304a = getContext();
            requestEnterWalletEvent.e();
        }
    }

    @Override // com.tencent.mm.plugin.mall.ui.MallIndexBaseUI, com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) throws Resources.NotFoundException {
        fixStatusbar(true);
        if (26 != Build.VERSION.SDK_INT) {
            setRequestedOrientation(1);
        }
        ((com.tencent.mm.plugin.wxpay.g) ((qm4.f) bv4.n0.c(qm4.f.class))).aa().a(this);
        ((sg4.i) ((tg4.k) bv4.n0.c(tg4.k.class))).aa().c(this, null);
        rf4.g0.d(2);
        l10 l10Var = new l10();
        this.f139513x = l10Var;
        l10Var.f213459b = false;
        l10Var.f213460c = true;
        this.I.alive();
        this.L.alive();
        this.f139514y.f170149f = new b1(this);
        m2.f139670a = true;
        b.b(this, false, true);
        super.onCreate(bundle);
        this.K.alive();
        addSceneEndListener(2713);
        addSceneEndListener(385);
        if (cv0.c.f((String) rg0.j1.u().d().l(274436, null))) {
            rg0.j1.i();
            d7(new d43.d((String) rg0.j1.u().d().m(com.tencent.mm.storage.y2.USERINFO_MALL_INDEX_GDPR_CACHE_STRING_SYNC, "")));
            rg0.j1.i();
            ((Boolean) rg0.j1.u().d().m(com.tencent.mm.storage.y2.USERINFO_MALL_INDEX_GDPR_AGREE_BOOLEAN_SYNC, Boolean.FALSE)).booleanValue();
            doSceneProgress(new d43.i(), false);
        }
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(16500, 1);
        ((kq1.a) ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).Ld(this, qq1.c.MallIndexUI)).sd(this, qq1.a.WxPay);
    }

    @Override // com.tencent.mm.plugin.mall.ui.MallIndexBaseUI, com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        this.f139514y.getClass();
        ((com.tencent.mm.plugin.wxpay.g) ((qm4.f) bv4.n0.c(qm4.f.class))).aa().e(this);
        this.I.dead();
        this.L.dead();
        removeSceneEndListener(2713);
        removeSceneEndListener(385);
        this.K.dead();
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        this.f139514y.b();
        WcPayMoneyLoadingView wcPayMoneyLoadingView = this.G;
        if (wcPayMoneyLoadingView != null) {
            wcPayMoneyLoadingView.f170721g = null;
        }
    }

    @Override // com.tencent.mm.plugin.mall.ui.MallIndexBaseUI, com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        this.f139514y.c();
        tg4.g gVarAa = ((sg4.i) ((tg4.k) bv4.n0.c(tg4.k.class))).aa();
        gVarAa.h(this, gVarAa.j(), null);
        super.onResume();
        a7();
    }

    @Override // com.tencent.mm.plugin.mall.ui.MallIndexBaseUI, com.tencent.mm.wallet_core.ui.WalletBaseUI
    public boolean onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        super.onSceneEnd(i16, i17, str, n1Var);
        if (n1Var instanceof d43.i) {
            d7(((d43.i) n1Var).f208110d);
        } else if (n1Var instanceof jf4.e0) {
            jf4.e0 e0Var = (jf4.e0) n1Var;
            if (e0Var.isJumpRemind()) {
                e0Var.getJumpRemind().g(this, new y0(this));
            }
        }
        return true;
    }
}
