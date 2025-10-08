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
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.tencent.kinda.gen.ITransmitKvData;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.OpenECardFinishEvent;
import com.tencent.mm.autogen.events.RequestEnterWalletEvent;
import com.tencent.mm.autogen.events.SyncOfflineTokenEvent;
import com.tencent.mm.autogen.events.WalletGetBulletinEvent;
import com.tencent.mm.autogen.events.WalletGetUserInfoEvent;
import com.tencent.mm.autogen.events.WalletRealNameResultNotifyEvent;
import com.tencent.mm.autogen.events.WebViewUIDestroyEvent;
import com.tencent.mm.autogen.events.WxPayGdprResultEvent;
import com.tencent.mm.plugin.wallet_core.model.ECardInfo;
import com.tencent.mm.plugin.wallet_core.ui.aa;
import com.tencent.mm.plugin.wallet_core.ui.ca;
import com.tencent.mm.plugin.wallet_core.ui.view.WcPayMoneyLoadingView;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.x3;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.ad;
import dl.k10;
import dl.l10;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.Collections;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

@rg0.a2
/* loaded from: classes10.dex */
public class MallIndexUIv2 extends MallIndexBaseUIv2 implements ht4.x0 {
    public RelativeLayout A;
    public Dialog G;
    public WcPayMoneyLoadingView K;
    public ProgressBar L;
    public int M;
    public ArrayList N;
    public final IListener Q;
    public boolean R;
    public final IListener S;
    public final IListener T;
    public final IListener U;
    public boolean V;
    public boolean W;

    /* renamed from: z */
    public l10 f139519z;

    /* renamed from: y */
    public boolean f139518y = false;
    public final ca B = new ca();
    public View C = null;
    public boolean D = false;
    public TextView E = null;
    public boolean F = false;
    public boolean H = false;
    public j2 I = null;

    /* renamed from: J */
    public l2 f139517J = null;
    public boolean P = false;

    /* renamed from: com.tencent.mm.plugin.mall.ui.MallIndexUIv2$1 */
    public class AnonymousClass1 extends IListener<OpenECardFinishEvent> {
        public AnonymousClass1(MallIndexUIv2 mallIndexUIv2, androidx.lifecycle.y yVar) {
            super(yVar);
            this.__eventId = 1883130380;
        }

        @Override // com.tencent.mm.sdk.event.IListener
        public boolean callback(IEvent iEvent) {
            com.tencent.mm.sdk.platformtools.m2.j("MicorMsg.MallIndexUIv2", "open ecard finish", null);
            ECardInfo.b(null);
            return false;
        }
    }

    /* renamed from: com.tencent.mm.plugin.mall.ui.MallIndexUIv2$2 */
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
            MallIndexUIv2 mallIndexUIv2 = MallIndexUIv2.this;
            com.tencent.mm.sdk.platformtools.m2.j("MicorMsg.MallIndexUIv2", "real name verify callback, result: %s, isDoRealNameForBalance: %s", numValueOf, Boolean.valueOf(mallIndexUIv2.R));
            if (walletRealNameResultNotifyEvent.f52314g.f214693a == -1 && mallIndexUIv2.R) {
                mallIndexUIv2.R = false;
                MallIndexUIv2.f7(mallIndexUIv2);
            }
            return false;
        }
    }

    /* renamed from: com.tencent.mm.plugin.mall.ui.MallIndexUIv2$3 */
    /* loaded from: classes.dex */
    public class AnonymousClass3 extends IListener<WxPayGdprResultEvent> {
        public AnonymousClass3(androidx.lifecycle.y yVar) {
            super(yVar);
            this.__eventId = -553207673;
        }

        @Override // com.tencent.mm.sdk.event.IListener
        public boolean callback(IEvent iEvent) {
            MallIndexUIv2.this.H = true;
            String str = ((WxPayGdprResultEvent) iEvent).f52341g.f212277a;
            com.tencent.mm.sdk.platformtools.m2.j("MicorMsg.MallIndexUIv2", "get result %s", str);
            if (!"agree_privacy".equals(str)) {
                return false;
            }
            rg0.j1.i();
            rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_MALL_INDEX_GDPR_AGREE_BOOLEAN_SYNC, Boolean.TRUE);
            return false;
        }
    }

    /* renamed from: com.tencent.mm.plugin.mall.ui.MallIndexUIv2$4 */
    public class AnonymousClass4 extends IListener<WebViewUIDestroyEvent> {
        public AnonymousClass4(androidx.lifecycle.y yVar) {
            super(yVar);
            this.__eventId = -1681666147;
        }

        @Override // com.tencent.mm.sdk.event.IListener
        public boolean callback(IEvent iEvent) {
            com.tencent.mm.sdk.platformtools.m2.j("MicorMsg.MallIndexUIv2", "WebViewUIDestroyEvent close", null);
            MallIndexUIv2.this.U.dead();
            x3.i(new b2(this), 200L);
            return false;
        }
    }

    public MallIndexUIv2() {
        com.tencent.mm.app.b0 b0Var = com.tencent.mm.app.b0.f50648d;
        this.Q = new IListener<OpenECardFinishEvent>(this, b0Var) { // from class: com.tencent.mm.plugin.mall.ui.MallIndexUIv2.1
            public AnonymousClass1(MallIndexUIv2 this, androidx.lifecycle.y b0Var2) {
                super(b0Var2);
                this.__eventId = 1883130380;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                com.tencent.mm.sdk.platformtools.m2.j("MicorMsg.MallIndexUIv2", "open ecard finish", null);
                ECardInfo.b(null);
                return false;
            }
        };
        this.R = false;
        this.S = new IListener<WalletRealNameResultNotifyEvent>(b0Var2) { // from class: com.tencent.mm.plugin.mall.ui.MallIndexUIv2.2
            public AnonymousClass2(androidx.lifecycle.y b0Var2) {
                super(b0Var2);
                this.__eventId = 323604482;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                WalletRealNameResultNotifyEvent walletRealNameResultNotifyEvent = (WalletRealNameResultNotifyEvent) iEvent;
                Integer numValueOf = Integer.valueOf(walletRealNameResultNotifyEvent.f52314g.f214693a);
                MallIndexUIv2 mallIndexUIv2 = MallIndexUIv2.this;
                com.tencent.mm.sdk.platformtools.m2.j("MicorMsg.MallIndexUIv2", "real name verify callback, result: %s, isDoRealNameForBalance: %s", numValueOf, Boolean.valueOf(mallIndexUIv2.R));
                if (walletRealNameResultNotifyEvent.f52314g.f214693a == -1 && mallIndexUIv2.R) {
                    mallIndexUIv2.R = false;
                    MallIndexUIv2.f7(mallIndexUIv2);
                }
                return false;
            }
        };
        this.T = new IListener<WxPayGdprResultEvent>(b0Var2) { // from class: com.tencent.mm.plugin.mall.ui.MallIndexUIv2.3
            public AnonymousClass3(androidx.lifecycle.y b0Var2) {
                super(b0Var2);
                this.__eventId = -553207673;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                MallIndexUIv2.this.H = true;
                String str = ((WxPayGdprResultEvent) iEvent).f52341g.f212277a;
                com.tencent.mm.sdk.platformtools.m2.j("MicorMsg.MallIndexUIv2", "get result %s", str);
                if (!"agree_privacy".equals(str)) {
                    return false;
                }
                rg0.j1.i();
                rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_MALL_INDEX_GDPR_AGREE_BOOLEAN_SYNC, Boolean.TRUE);
                return false;
            }
        };
        this.U = new AnonymousClass4(b0Var2);
        this.V = false;
        this.W = false;
    }

    public static void f7(MallIndexUIv2 mallIndexUIv2) {
        mallIndexUIv2.getClass();
        if (nt0.w1.J()) {
            Intent intent = new Intent();
            intent.putExtra("key_scene_balance_manager", 2);
            oq4.l.j(mallIndexUIv2, "wallet_payu", ".balance.ui.WalletPayUBalanceManagerUI", intent, null);
        } else {
            ((mq4.p) bv4.n0.c(mq4.p.class)).startUseCase("walletUseCase", ITransmitKvData.create(), new g2(mallIndexUIv2));
            ((ImageView) mallIndexUIv2.findViewById(R.id.jkl)).setVisibility(8);
            rg0.j1.i();
            rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_WALLET_New_MALL_UI_REDDOT_CONFIG_BOOLEAN_SYNC, Boolean.FALSE);
            rg0.j1.i();
            rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_WALLET_New_MALL_UI_REDDOT_CONFIG_EXPIRETIME_LONG_SYNC, 0L);
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(16500, 2);
        }
        com.tencent.mm.wallet_core.ui.r1.s0(11, 1);
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(14419, mallIndexUIv2.f139489m, 2);
    }

    @Override // com.tencent.mm.plugin.mall.ui.MallIndexBaseUIv2
    public void N6() {
        removeAllOptionMenu();
        com.tencent.mm.sdk.platformtools.m2.j("MicorMsg.MallIndexUIv2", "addIconOptionMenuByMode", null);
        addIconOptionMenu(0, R.string.kuu, R.raw.icons_outlined_more, false, (MenuItem.OnMenuItemClickListener) new u1(this));
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(14872, 0, 0, "", "", 1);
    }

    @Override // com.tencent.mm.plugin.mall.ui.MallIndexBaseUIv2
    public void O6() {
        View view = this.f139495s;
        if (view == null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicorMsg.MallIndexUIv2", "header = null", null);
            return;
        }
        LinearLayout linearLayout = (LinearLayout) view.findViewById(R.id.gyc);
        if (linearLayout == null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicorMsg.MallIndexUIv2", "headerContentLayout = null", null);
            return;
        }
        if (js4.d.b()) {
            linearLayout.setBackgroundResource(R.drawable.ann);
        }
        LinearLayout linearLayout2 = (LinearLayout) this.f139495s.findViewById(R.id.jkk);
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) linearLayout2.getLayoutParams();
        LinearLayout linearLayout3 = (LinearLayout) this.f139495s.findViewById(R.id.jkg);
        LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) linearLayout3.getLayoutParams();
        int iIntValue = ((Integer) ((com.tencent.mm.plugin.wxpay.g) ((qm4.f) bv4.n0.c(qm4.f.class))).aa().i(com.tencent.mm.storage.y2.WALLET_MALL_HEADER_INTERVAL_INT_SYNC, 0)).intValue();
        com.tencent.mm.sdk.platformtools.m2.j("MicorMsg.MallIndexUIv2", "init lastInterval:%s", Integer.valueOf(iIntValue));
        if (iIntValue != 0) {
            layoutParams2.leftMargin = iIntValue;
            layoutParams.rightMargin = iIntValue;
        }
        int iIntValue2 = ((Integer) ((com.tencent.mm.plugin.wxpay.g) ((qm4.f) bv4.n0.c(qm4.f.class))).aa().i(com.tencent.mm.storage.y2.WALLET_MALL_HEADER_ITEM_WIDTH_INT_SYNC, 0)).intValue();
        com.tencent.mm.sdk.platformtools.m2.j("MicorMsg.MallIndexUIv2", "init lastWidth:%s", Integer.valueOf(iIntValue2));
        if (iIntValue2 != 0) {
            layoutParams2.width = iIntValue2;
        }
        int iIntValue3 = ((Integer) ((com.tencent.mm.plugin.wxpay.g) ((qm4.f) bv4.n0.c(qm4.f.class))).aa().i(com.tencent.mm.storage.y2.WALLET_MALL_HEADER_ITEM_HEIGHT_INT_SYNC, 0)).intValue();
        com.tencent.mm.sdk.platformtools.m2.j("MicorMsg.MallIndexUIv2", "init lastHeight:%s", Integer.valueOf(iIntValue3));
        if (iIntValue3 != 0) {
            layoutParams2.height = iIntValue3;
        }
        linearLayout2.setLayoutParams(layoutParams);
        linearLayout3.setLayoutParams(layoutParams2);
        linearLayout.post(new a2(this, linearLayout));
    }

    @Override // com.tencent.mm.plugin.mall.ui.MallIndexBaseUIv2
    public void P6() throws Resources.NotFoundException {
        int color = getResources().getColor(R.color.xr);
        setActionbarColor(color);
        hideActionbarLine();
        findViewById(R.id.m7o).setBackgroundColor(color);
    }

    @Override // com.tencent.mm.plugin.mall.ui.MallIndexBaseUIv2
    public int Q6() {
        return this.M;
    }

    @Override // com.tencent.mm.plugin.mall.ui.MallIndexBaseUIv2
    public void U6() {
        String str = sf4.d.d(1).f406174e;
        com.tencent.mm.sdk.platformtools.m2.j("MicorMsg.MallIndexUIv2", "emptyHint: %s", str);
        if (this.f139496t == null) {
            View viewInflate = ad.b(this).inflate(R.layout.bw6, (ViewGroup) null);
            this.f139496t = viewInflate;
            this.f139484e.addFooterView(viewInflate, null, false);
            TextView textView = (TextView) this.f139496t.findViewById(R.id.jky);
            com.tencent.mm.wallet_core.ui.r1.k(textView, 100);
            textView.setOnClickListener(new e2(this));
        }
        if (x8.K0(str)) {
            View view = this.f139496t;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/mall/ui/MallIndexUIv2", "initFooterView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/mall/ui/MallIndexUIv2", "initFooterView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            this.f139496t.setPadding(is4.a.f(getContext(), R.dimen.cn), 0, is4.a.f(getContext(), R.dimen.cn), 0);
            return;
        }
        View view2 = this.f139496t;
        ArrayList arrayList2 = new ArrayList();
        ThreadLocal threadLocal2 = je0.c.f279565a;
        arrayList2.add(0);
        Collections.reverse(arrayList2);
        ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/mall/ui/MallIndexUIv2", "initFooterView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(view2, "com/tencent/mm/plugin/mall/ui/MallIndexUIv2", "initFooterView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        ((TextView) this.f139496t.findViewById(R.id.jky)).setText(str);
        getWindow().getDecorView().post(new f2(this));
    }

    @Override // com.tencent.mm.plugin.mall.ui.MallIndexBaseUIv2
    public boolean V6() {
        com.tencent.mm.sdk.platformtools.m2.j("MicorMsg.MallIndexUIv2", "init BankcardList", null);
        WalletGetUserInfoEvent walletGetUserInfoEvent = new WalletGetUserInfoEvent();
        k10 k10Var = walletGetUserInfoEvent.f52299g;
        k10Var.f213374a = 1;
        k10Var.f213375b = true;
        k10Var.f213377d = 0;
        k10Var.f213376c = true;
        walletGetUserInfoEvent.f52300h.f213458a = new s1(this, walletGetUserInfoEvent);
        walletGetUserInfoEvent.b(Looper.myLooper());
        return false;
    }

    @Override // com.tencent.mm.plugin.mall.ui.MallIndexBaseUIv2
    public void W6(View view) {
        this.I = new j2(this, this, view);
        ((i60.m) ((j60.p) bv4.n0.c(j60.p.class))).getClass();
        jc3.i.ga().k(this.I);
        l2 l2Var = new l2(this, this, view);
        this.f139517J = l2Var;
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
            com.tencent.mm.sdk.platformtools.m2.j("MicorMsg.MallIndexUIv2", "hasRedDot expire, ignore reddot", null);
            rg0.j1.i();
            rg0.j1.u().d().x(y2Var, bool);
            rg0.j1.i();
            rg0.j1.u().d().x(y2Var2, 0L);
            zBooleanValue = false;
        }
        if (zBooleanValue) {
            l2Var.f139614e.setVisibility(0);
            if (!l2Var.f139664h) {
                com.tencent.mm.plugin.report.service.g0.INSTANCE.c(25075, 2, 0);
                l2Var.f139664h = true;
            }
        } else {
            l2Var.f139614e.setVisibility(8);
        }
        l2Var.p(com.tencent.mm.plugin.newtips.model.q.MMNEWTIPS_SHOWTYPE_REDPOINT, zBooleanValue);
        ((i60.m) ((j60.p) bv4.n0.c(j60.p.class))).getClass();
        jc3.i.ga().k(this.f139517J);
    }

    @Override // com.tencent.mm.plugin.mall.ui.MallIndexBaseUIv2
    public void X6() {
        View viewInflate = ad.b(this).inflate(R.layout.bw5, (ViewGroup) null);
        this.f139495s = viewInflate;
        this.f139484e.addHeaderView(viewInflate, null, false);
        O6();
    }

    @Override // com.tencent.mm.plugin.mall.ui.MallIndexBaseUIv2
    public void Y6() {
        com.tencent.mm.sdk.platformtools.m2.j("MicorMsg.MallIndexUIv2", "mark has show complain half page", null);
        this.P = true;
    }

    @Override // com.tencent.mm.plugin.mall.ui.MallIndexBaseUIv2
    public void Z6() {
        SyncOfflineTokenEvent syncOfflineTokenEvent = new SyncOfflineTokenEvent();
        syncOfflineTokenEvent.f52214g.f212662a = false;
        syncOfflineTokenEvent.e();
    }

    @Override // com.tencent.mm.plugin.mall.ui.MallIndexBaseUIv2
    public void a7() {
        String strDa = ((d73.g) ((mq4.r) bv4.n0.c(mq4.r.class))).da();
        if (x8.K0(strDa)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicorMsg.MallIndexUIv2", " cn wallet open new name \uff1a%s", Boolean.TRUE);
            setMMTitle(R.string.gr6);
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("MicorMsg.MallIndexUIv2", "get wechat user wallet entry : %s", strDa);
            setMMTitle(strDa);
        }
    }

    @Override // com.tencent.mm.plugin.mall.ui.MallIndexBaseUIv2
    public void b7() {
        WalletGetBulletinEvent walletGetBulletinEvent = new WalletGetBulletinEvent();
        walletGetBulletinEvent.f52296g.f212979a = "1";
        walletGetBulletinEvent.f181874d = new o1(this, walletGetBulletinEvent);
        walletGetBulletinEvent.e();
    }

    @Override // com.tencent.mm.plugin.mall.ui.MallIndexBaseUIv2
    public void c7() {
    }

    @Override // com.tencent.mm.plugin.mall.ui.MallIndexBaseUIv2
    public void d7() {
        com.tencent.mm.sdk.platformtools.m2.j("MicorMsg.MallIndexUIv2", "updateBalanceNum", null);
        rf4.u1 u1Var = new rf4.u1();
        if (u1Var.a()) {
            this.f139486g.setText((String) rg0.j1.u().d().m(com.tencent.mm.storage.y2.USERINFO_WALLET_RELEAY_NAME_BALANCE_CONTENT_STRING_SYNC, getString(R.string.hs5)));
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.f139486g.getLayoutParams();
            layoutParams.bottomMargin = is4.a.b(getContext(), 16);
            this.f139486g.setLayoutParams(layoutParams);
            this.f139486g.setVisibility(0);
            this.K.setVisibility(8);
            this.L.setVisibility(8);
            this.A.setVisibility(8);
            return;
        }
        if (u1Var.d()) {
            com.tencent.mm.sdk.platformtools.m2.j("MicorMsg.MallIndexUIv2", "show balance amount", null);
            long jLongValue = ((Long) ((com.tencent.mm.plugin.wxpay.g) ((qm4.f) bv4.n0.c(qm4.f.class))).aa().i(com.tencent.mm.storage.y2.USERINFO_NEW_BALANCE_LONG_SYNC, 0L)).longValue();
            if (this.K == null) {
                com.tencent.mm.sdk.platformtools.m2.s("MicorMsg.MallIndexUIv2", "moneyLoadingView is null", null);
                return;
            }
            if (u1Var.c()) {
                this.f139486g.setText(getString(R.string.kmm));
                LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) this.f139486g.getLayoutParams();
                layoutParams2.bottomMargin = is4.a.b(getContext(), 16);
                this.f139486g.setLayoutParams(layoutParams2);
                this.f139486g.setVisibility(0);
                this.K.setVisibility(8);
                this.L.setVisibility(8);
                this.A.setVisibility(8);
                this.K.f170721g = null;
            } else {
                this.f139486g.setVisibility(8);
                this.K.setVisibility(0);
                this.L.setVisibility(0);
                this.A.setVisibility(0);
            }
            if (this.K.getVisibility() == 0) {
                this.K.setMoney(com.tencent.mm.wallet_core.ui.r1.o(com.tencent.mm.wallet_core.ui.r1.i("" + jLongValue, "100", 2, RoundingMode.HALF_UP).doubleValue()));
            }
        }
    }

    @Override // com.tencent.mm.plugin.mall.ui.MallIndexBaseUIv2, com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void finish() {
        this.f139518y = true;
        super.finish();
        com.tencent.mm.sdk.platformtools.m2.o("MicorMsg.MallIndexUIv2", "[finish] %s, stack: ", this);
    }

    @Override // ht4.x0
    public void g(int i16, ht4.y0 y0Var, Object obj) {
        if (y0Var == ((com.tencent.mm.plugin.wxpay.g) ((qm4.f) bv4.n0.c(qm4.f.class))).aa() && i16 == 4) {
            com.tencent.mm.sdk.platformtools.m2.j("MicorMsg.MallIndexUIv2", "on cache update: %s", obj);
            if (obj.equals("USERINFO_NEW_BALANCE_LONG")) {
                d7();
            }
        }
    }

    public final void g7(d43.d dVar) {
        if (dVar == null || x8.K0(dVar.f208106a)) {
            return;
        }
        if (this.D) {
            TextView textView = this.E;
            if (textView != null) {
                textView.setText(R.string.gr1);
                this.E.setOnClickListener(new y1(this, dVar));
                return;
            }
            return;
        }
        View viewInflate = View.inflate(this, R.layout.bw1, null);
        this.C = viewInflate;
        viewInflate.setClickable(false);
        this.C.setEnabled(false);
        TextView textView2 = (TextView) this.C.findViewById(R.id.pew);
        this.E = textView2;
        textView2.setVisibility(0);
        this.E.setText(R.string.gr1);
        this.E.setTextColor(getResources().getColor(R.color.vo));
        this.E.setOnClickListener(new z1(this, dVar));
        ListView listView = this.f139484e;
        if (listView != null) {
            listView.addFooterView(this.C);
            this.D = true;
        }
    }

    public final boolean h7(String str) {
        if (!this.V) {
            com.tencent.mm.sdk.platformtools.m2.j("MicorMsg.MallIndexUIv2", "tryShowComplianceHalfPage, but is not onResume", null);
            return false;
        }
        if (x8.K0(str) || this.P) {
            return false;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicorMsg.MallIndexUIv2", "will show compliance half page", null);
        if (com.tencent.mm.plugin.wallet_core.utils.z.f170971a.a(str, null) != null) {
            this.P = true;
        }
        return true;
    }

    @Override // com.tencent.mm.plugin.mall.ui.MallIndexBaseUIv2, com.tencent.mm.ui.MMActivity
    public void initView() {
        super.initView();
        ListView listView = this.f139484e;
        int i16 = b.f139557a;
        listView.setPadding(i16, 0, i16, 0);
    }

    @Override // com.tencent.mm.plugin.mall.ui.MallIndexBaseUIv2, com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) {
        com.tencent.mm.sdk.platformtools.m2.j("MicorMsg.MallIndexUIv2", "onActivityResult %s %s %s", Integer.valueOf(i16), Integer.valueOf(i17), intent);
        super.onActivityResult(i16, i17, intent);
        if (i16 == 3) {
            ca caVar = this.B;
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
        if (i16 == 6) {
            if (intent == null || intent.getIntExtra("is_switch_wallet", 0) != 1) {
                return;
            }
            finish();
            RequestEnterWalletEvent requestEnterWalletEvent = new RequestEnterWalletEvent();
            requestEnterWalletEvent.f52040g.f213304a = getContext();
            requestEnterWalletEvent.e();
            return;
        }
        if (i16 == 65281 && i17 == -1) {
            if (nt0.w1.A()) {
                finish();
                return;
            }
            setResult(-1, intent);
            finish();
            RequestEnterWalletEvent requestEnterWalletEvent2 = new RequestEnterWalletEvent();
            requestEnterWalletEvent2.f52040g.f213304a = getContext();
            requestEnterWalletEvent2.e();
        }
    }

    @Override // com.tencent.mm.plugin.mall.ui.MallIndexBaseUIv2, com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        com.tencent.mm.sdk.platformtools.m2.j("MicorMsg.MallIndexUIv2", "[onCreate] %s", this);
        fixStatusbar(true);
        if (26 != Build.VERSION.SDK_INT) {
            setRequestedOrientation(1);
        }
        ((com.tencent.mm.plugin.wxpay.g) ((qm4.f) bv4.n0.c(qm4.f.class))).aa().a(this);
        ((sg4.i) ((tg4.k) bv4.n0.c(tg4.k.class))).aa().c(this, null);
        ((rd5.t0) rd5.t0.f344539d).i(new c2(this), "wxpay_mallindex_refresh_location");
        l10 l10Var = new l10();
        this.f139519z = l10Var;
        l10Var.f213459b = false;
        l10Var.f213460c = true;
        this.Q.alive();
        this.T.alive();
        rg0.j1.i();
        String str = (String) rg0.j1.u().d().m(com.tencent.mm.storage.y2.USERINFO_WALLET_PAY_MANAGE_LABEL_LIST_STRING_SYNC, "");
        ArrayList arrayList = new ArrayList();
        if (!x8.K0(str)) {
            try {
                JSONArray jSONArray = new JSONArray(str);
                for (int i16 = 0; i16 < jSONArray.length(); i16++) {
                    JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i16);
                    if (jSONObjectOptJSONObject != null) {
                        arrayList.add(rf4.x0.a(jSONObjectOptJSONObject));
                    }
                }
            } catch (JSONException e16) {
                com.tencent.mm.sdk.platformtools.m2.n("PayManageLabel", e16, "", new Object[0]);
            }
        }
        this.N = arrayList;
        this.B.f170149f = new d2(this);
        m2.f139670a = true;
        b.c(this);
        super.onCreate(bundle);
        this.S.alive();
        addSceneEndListener(2713);
        addSceneEndListener(385);
        if (cv0.c.f((String) rg0.j1.u().d().l(274436, null))) {
            rg0.j1.i();
            g7(new d43.d((String) rg0.j1.u().d().m(com.tencent.mm.storage.y2.USERINFO_MALL_INDEX_GDPR_CACHE_STRING_SYNC, "")));
            doSceneProgress(new d43.i(), false);
        }
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(16500, 1);
        ((kq1.a) ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).Ld(this, qq1.c.MallIndexUI)).sd(this, qq1.a.WxPay);
    }

    @Override // com.tencent.mm.plugin.mall.ui.MallIndexBaseUIv2, com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        com.tencent.mm.sdk.platformtools.m2.j("MicorMsg.MallIndexUIv2", "[onDestroy] %s", this);
        this.B.getClass();
        ((com.tencent.mm.plugin.wxpay.g) ((qm4.f) bv4.n0.c(qm4.f.class))).aa().e(this);
        this.Q.dead();
        this.T.dead();
        this.U.dead();
        removeSceneEndListener(2713);
        removeSceneEndListener(385);
        this.S.dead();
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        this.B.b();
        WcPayMoneyLoadingView wcPayMoneyLoadingView = this.K;
        if (wcPayMoneyLoadingView != null) {
            wcPayMoneyLoadingView.f170721g = null;
        }
        this.V = false;
    }

    @Override // com.tencent.mm.plugin.mall.ui.MallIndexBaseUIv2, com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        this.B.c();
        tg4.g gVarAa = ((sg4.i) ((tg4.k) bv4.n0.c(tg4.k.class))).aa();
        gVarAa.h(this, gVarAa.j(), null);
        super.onResume();
        d7();
        this.V = true;
        rg0.j1.i();
        int iIntValue = ((Integer) rg0.j1.u().d().m(com.tencent.mm.storage.y2.USERINFO_WALLET_REGION_TYPE_INT_SYNC, 0)).intValue();
        if (iIntValue == 0 || iIntValue == 1) {
            return;
        }
        Intent intent = new Intent();
        intent.setFlags(536870912);
        oq4.l.j(getContext(), "mall", ".ui.MallIndexOSUIv2", intent, null);
        finishWithNoAnim();
    }

    @Override // com.tencent.mm.plugin.mall.ui.MallIndexBaseUIv2, com.tencent.mm.wallet_core.ui.WalletBaseUI
    public boolean onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        super.onSceneEnd(i16, i17, str, n1Var);
        if (n1Var instanceof d43.i) {
            g7(((d43.i) n1Var).f208110d);
        } else if (n1Var instanceof jf4.e0) {
            jf4.e0 e0Var = (jf4.e0) n1Var;
            if (e0Var.isJumpRemind()) {
                e0Var.getJumpRemind().g(this, new x1(this));
                return true;
            }
            h7(e0Var.f279682y);
        }
        return true;
    }
}
