package com.tencent.mm.plugin.wallet_core.ui;

import android.app.Dialog;
import android.content.Intent;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.ScrollView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.CardOfflinePayFinishButtonEvent;
import com.tencent.mm.autogen.events.ChangePayActivityViewEvent;
import com.tencent.mm.autogen.events.JsapiResultEvent;
import com.tencent.mm.autogen.events.WalletOfflineRealNameNotifyEvent;
import com.tencent.mm.plugin.wallet_core.id_verify.util.RealnameGuideHelper;
import com.tencent.mm.plugin.wallet_core.model.Orders;
import com.tencent.mm.pluginsdk.wallet.PayInfo;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.ui.base.MaxListView;
import dl.o10;
import dl.zh;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

@tw4.a(3)
/* loaded from: classes10.dex */
public class WalletOrderInfoOldUI extends WalletOrderInfoUI {
    public String A;
    public z6 B;
    public final IListener E;
    public final nt0.y7 F;
    public final View.OnLongClickListener G;
    public final IListener H;

    /* renamed from: o */
    public Orders f170026o;

    /* renamed from: v */
    public String f170033v;

    /* renamed from: w */
    public String f170034w;

    /* renamed from: x */
    public y6 f170035x;

    /* renamed from: z */
    public PayInfo f170037z;

    /* renamed from: h */
    public LinearLayout f170022h = null;

    /* renamed from: i */
    public TextView f170023i = null;

    /* renamed from: m */
    public TextView f170024m = null;

    /* renamed from: n */
    public List f170025n = null;

    /* renamed from: p */
    public v6 f170027p = null;

    /* renamed from: q */
    public boolean f170028q = false;

    /* renamed from: r */
    public Set f170029r = null;

    /* renamed from: s */
    public boolean f170030s = true;

    /* renamed from: t */
    public boolean f170031t = false;

    /* renamed from: u */
    public final HashMap f170032u = new HashMap();

    /* renamed from: y */
    public final Map f170036y = new HashMap();
    public final HashMap C = new HashMap();
    public boolean D = false;

    /* renamed from: com.tencent.mm.plugin.wallet_core.ui.WalletOrderInfoOldUI$11 */
    /* loaded from: classes.dex */
    public class AnonymousClass11 extends IListener<ChangePayActivityViewEvent> {
        public AnonymousClass11(androidx.lifecycle.y yVar) {
            super(yVar);
            this.__eventId = -1936299298;
        }

        @Override // com.tencent.mm.sdk.event.IListener
        public boolean callback(IEvent iEvent) {
            TextView textView;
            ChangePayActivityViewEvent changePayActivityViewEvent = (ChangePayActivityViewEvent) iEvent;
            if (changePayActivityViewEvent instanceof ChangePayActivityViewEvent) {
                String str = changePayActivityViewEvent.f51379g.f214530a;
                WalletOrderInfoOldUI walletOrderInfoOldUI = WalletOrderInfoOldUI.this;
                walletOrderInfoOldUI.getClass();
                dl.x1 x1Var = changePayActivityViewEvent.f51379g;
                walletOrderInfoOldUI.f170030s = x1Var.f214531b;
                walletOrderInfoOldUI.f170031t = x1Var.f214532c;
                if (x1Var.f214533d && !com.tencent.mm.sdk.platformtools.x8.K0(walletOrderInfoOldUI.f170033v)) {
                    for (int i16 = 0; i16 < walletOrderInfoOldUI.f170025n.size(); i16++) {
                        Orders.Commodity commodity = (Orders.Commodity) walletOrderInfoOldUI.f170025n.get(i16);
                        int i17 = -1;
                        for (int i18 = 0; i18 < ((ArrayList) commodity.H).size(); i18++) {
                            Orders.Promotions promotions = (Orders.Promotions) ((ArrayList) commodity.H).get(i18);
                            if (promotions.f169741d == 1 && !com.tencent.mm.sdk.platformtools.x8.K0(promotions.f169745h) && promotions.f169745h.equals(walletOrderInfoOldUI.f170033v)) {
                                i17 = i18;
                            }
                        }
                        if (i17 >= 0) {
                            ((ArrayList) commodity.H).remove(i17);
                        }
                    }
                }
                walletOrderInfoOldUI.f170027p.notifyDataSetChanged();
                if (!com.tencent.mm.sdk.platformtools.x8.K0(walletOrderInfoOldUI.f170033v) && (textView = (TextView) walletOrderInfoOldUI.f170032u.get(walletOrderInfoOldUI.f170033v)) != null) {
                    textView.setClickable(walletOrderInfoOldUI.f170030s);
                    textView.setEnabled(walletOrderInfoOldUI.f170030s);
                    textView.setOnClickListener(null);
                    if (walletOrderInfoOldUI.f170031t) {
                        textView.setVisibility(8);
                    }
                }
                changePayActivityViewEvent.f51380h.f214617a = true;
            }
            return false;
        }
    }

    /* renamed from: com.tencent.mm.plugin.wallet_core.ui.WalletOrderInfoOldUI$3 */
    public class AnonymousClass3 extends IListener<WalletOfflineRealNameNotifyEvent> {
        public AnonymousClass3(androidx.lifecycle.y yVar) {
            super(yVar);
            this.__eventId = 201806318;
        }

        @Override // com.tencent.mm.sdk.event.IListener
        public boolean callback(IEvent iEvent) {
            WalletOfflineRealNameNotifyEvent walletOfflineRealNameNotifyEvent = (WalletOfflineRealNameNotifyEvent) iEvent;
            if (!(walletOfflineRealNameNotifyEvent instanceof WalletOfflineRealNameNotifyEvent)) {
                return false;
            }
            nd3.a0 a0Var = walletOfflineRealNameNotifyEvent.f52303g.f213736a;
            if (!a0Var.f310272f) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletOrderInfoOldUI", "block pass", null);
                return true;
            }
            boolean zEquals = "1".equals(a0Var.f310267a);
            o10 o10Var = walletOfflineRealNameNotifyEvent.f52303g;
            if (!zEquals && !"2".equals(o10Var.f213736a.f310267a)) {
                return false;
            }
            RealnameGuideHelper realnameGuideHelper = new RealnameGuideHelper();
            nd3.a0 a0Var2 = o10Var.f213736a;
            String str = a0Var2.f310267a;
            String str2 = a0Var2.f310268b;
            String str3 = a0Var2.f310269c;
            String str4 = a0Var2.f310270d;
            String str5 = a0Var2.f310271e;
            WalletOrderInfoOldUI walletOrderInfoOldUI = WalletOrderInfoOldUI.this;
            PayInfo payInfo = walletOrderInfoOldUI.f170037z;
            realnameGuideHelper.d(str, str2, str3, str4, str5, payInfo == null ? 0 : payInfo.f181649e);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletOrderInfoOldUI", "receive guide", null);
            walletOrderInfoOldUI.getInput().putParcelable("key_realname_guide_helper", realnameGuideHelper);
            return false;
        }
    }

    public WalletOrderInfoOldUI() {
        com.tencent.mm.app.b0 b0Var = com.tencent.mm.app.b0.f50648d;
        this.E = new IListener<WalletOfflineRealNameNotifyEvent>(b0Var) { // from class: com.tencent.mm.plugin.wallet_core.ui.WalletOrderInfoOldUI.3
            public AnonymousClass3(androidx.lifecycle.y b0Var2) {
                super(b0Var2);
                this.__eventId = 201806318;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                WalletOfflineRealNameNotifyEvent walletOfflineRealNameNotifyEvent = (WalletOfflineRealNameNotifyEvent) iEvent;
                if (!(walletOfflineRealNameNotifyEvent instanceof WalletOfflineRealNameNotifyEvent)) {
                    return false;
                }
                nd3.a0 a0Var = walletOfflineRealNameNotifyEvent.f52303g.f213736a;
                if (!a0Var.f310272f) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletOrderInfoOldUI", "block pass", null);
                    return true;
                }
                boolean zEquals = "1".equals(a0Var.f310267a);
                o10 o10Var = walletOfflineRealNameNotifyEvent.f52303g;
                if (!zEquals && !"2".equals(o10Var.f213736a.f310267a)) {
                    return false;
                }
                RealnameGuideHelper realnameGuideHelper = new RealnameGuideHelper();
                nd3.a0 a0Var2 = o10Var.f213736a;
                String str = a0Var2.f310267a;
                String str2 = a0Var2.f310268b;
                String str3 = a0Var2.f310269c;
                String str4 = a0Var2.f310270d;
                String str5 = a0Var2.f310271e;
                WalletOrderInfoOldUI walletOrderInfoOldUI = WalletOrderInfoOldUI.this;
                PayInfo payInfo = walletOrderInfoOldUI.f170037z;
                realnameGuideHelper.d(str, str2, str3, str4, str5, payInfo == null ? 0 : payInfo.f181649e);
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletOrderInfoOldUI", "receive guide", null);
                walletOrderInfoOldUI.getInput().putParcelable("key_realname_guide_helper", realnameGuideHelper);
                return false;
            }
        };
        this.F = new m6(this);
        this.G = new r6(this);
        this.H = new IListener<ChangePayActivityViewEvent>(b0Var2) { // from class: com.tencent.mm.plugin.wallet_core.ui.WalletOrderInfoOldUI.11
            public AnonymousClass11(androidx.lifecycle.y b0Var2) {
                super(b0Var2);
                this.__eventId = -1936299298;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                TextView textView;
                ChangePayActivityViewEvent changePayActivityViewEvent = (ChangePayActivityViewEvent) iEvent;
                if (changePayActivityViewEvent instanceof ChangePayActivityViewEvent) {
                    String str = changePayActivityViewEvent.f51379g.f214530a;
                    WalletOrderInfoOldUI walletOrderInfoOldUI = WalletOrderInfoOldUI.this;
                    walletOrderInfoOldUI.getClass();
                    dl.x1 x1Var = changePayActivityViewEvent.f51379g;
                    walletOrderInfoOldUI.f170030s = x1Var.f214531b;
                    walletOrderInfoOldUI.f170031t = x1Var.f214532c;
                    if (x1Var.f214533d && !com.tencent.mm.sdk.platformtools.x8.K0(walletOrderInfoOldUI.f170033v)) {
                        for (int i16 = 0; i16 < walletOrderInfoOldUI.f170025n.size(); i16++) {
                            Orders.Commodity commodity = (Orders.Commodity) walletOrderInfoOldUI.f170025n.get(i16);
                            int i17 = -1;
                            for (int i18 = 0; i18 < ((ArrayList) commodity.H).size(); i18++) {
                                Orders.Promotions promotions = (Orders.Promotions) ((ArrayList) commodity.H).get(i18);
                                if (promotions.f169741d == 1 && !com.tencent.mm.sdk.platformtools.x8.K0(promotions.f169745h) && promotions.f169745h.equals(walletOrderInfoOldUI.f170033v)) {
                                    i17 = i18;
                                }
                            }
                            if (i17 >= 0) {
                                ((ArrayList) commodity.H).remove(i17);
                            }
                        }
                    }
                    walletOrderInfoOldUI.f170027p.notifyDataSetChanged();
                    if (!com.tencent.mm.sdk.platformtools.x8.K0(walletOrderInfoOldUI.f170033v) && (textView = (TextView) walletOrderInfoOldUI.f170032u.get(walletOrderInfoOldUI.f170033v)) != null) {
                        textView.setClickable(walletOrderInfoOldUI.f170030s);
                        textView.setEnabled(walletOrderInfoOldUI.f170030s);
                        textView.setOnClickListener(null);
                        if (walletOrderInfoOldUI.f170031t) {
                            textView.setVisibility(8);
                        }
                    }
                    changePayActivityViewEvent.f51380h.f214617a = true;
                }
                return false;
            }
        };
    }

    @Override // com.tencent.mm.plugin.wallet_core.ui.WalletOrderInfoUI
    public void M6(String str) {
        doSceneProgress(new jf4.f0(str));
    }

    @Override // com.tencent.mm.plugin.wallet_core.ui.WalletOrderInfoUI
    public void N6(String str, int i16) {
        doSceneProgress(new jf4.f0(str, i16));
    }

    @Override // com.tencent.mm.plugin.wallet_core.ui.WalletOrderInfoUI
    public Orders O6() {
        return (Orders) getInput().getParcelable("key_orders");
    }

    @Override // com.tencent.mm.plugin.wallet_core.ui.WalletOrderInfoUI
    public boolean Q6() {
        return false;
    }

    @Override // com.tencent.mm.plugin.wallet_core.ui.WalletOrderInfoUI
    public void R6(com.tencent.mm.storage.d3 d3Var) {
        if (d3Var == null || ((int) d3Var.f61774x2) == 0) {
            return;
        }
        String strK2 = d3Var.k2();
        List list = this.f170025n;
        if (list == null || list.size() <= 0) {
            return;
        }
        Iterator it = this.f170025n.iterator();
        while (it.hasNext()) {
            ((Orders.Commodity) it.next()).f169687u = strK2;
        }
        this.f170027p.notifyDataSetChanged();
    }

    public void S6() {
        X6();
        this.D = false;
        CardOfflinePayFinishButtonEvent cardOfflinePayFinishButtonEvent = new CardOfflinePayFinishButtonEvent();
        cardOfflinePayFinishButtonEvent.f51376g.f214198a = true;
        cardOfflinePayFinishButtonEvent.e();
        Bundle bundle = new Bundle();
        bundle.putInt("intent_pay_end_errcode", getInput().getInt("intent_pay_end_errcode"));
        bundle.putString("intent_pay_app_url", getInput().getString("intent_pay_app_url"));
        bundle.putBoolean("intent_pay_end", getInput().getBoolean("intent_pay_end"));
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletOrderInfoOldUI", "pay done...feedbackData errCode:" + getInput().getInt("intent_pay_end_errcode"), null);
        for (String str : this.f170029r) {
            if (!com.tencent.mm.sdk.platformtools.x8.K0(str)) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletOrderInfoOldUI", "hy: doing netscene subscribe...appName: %s", str);
                if (this.f170026o == null || this.f170037z == null) {
                    rg0.j1.n().f345592b.g(new com.tencent.mm.wallet_core.model.a1(str));
                } else {
                    com.tencent.mm.modelbase.s1 s1Var = rg0.j1.n().f345592b;
                    Orders orders = this.f170026o;
                    String str2 = orders.f169643e;
                    String str3 = ((ArrayList) orders.M).size() > 0 ? ((Orders.Commodity) ((ArrayList) this.f170026o.M).get(0)).f169684r : "";
                    PayInfo payInfo = this.f170037z;
                    s1Var.g(new com.tencent.mm.wallet_core.model.a1(str, str2, str3, payInfo.f181649e, payInfo.f181651g, this.f170026o.A));
                }
            }
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(13033, 2, str, "", "", "");
        }
        com.tencent.mm.wallet_core.a.d(this, bundle);
        Orders orders2 = this.f170026o;
        if (orders2 == null || com.tencent.mm.sdk.platformtools.x8.K0(orders2.D)) {
            return;
        }
        String str4 = ((ArrayList) this.f170026o.M).size() > 0 ? ((Orders.Commodity) ((ArrayList) this.f170026o.M).get(0)).f169684r : "";
        Orders orders3 = this.f170026o;
        String str5 = orders3.D;
        String str6 = orders3.f169643e;
        PayInfo payInfo2 = this.f170037z;
        String strL6 = L6(str5, str6, str4, payInfo2.f181663v, payInfo2.f181664w);
        Intent intent = new Intent();
        intent.putExtra("rawUrl", strL6);
        intent.putExtra("showShare", false);
        intent.putExtra("geta8key_username", nt0.w1.s());
        intent.putExtra("stastic_scene", 8);
        oq4.l.j(this, "webview", "com.tencent.mm.plugin.webview.ui.tools.WebViewUI", intent, null);
    }

    public void T6() {
        if (!getInput().containsKey("key_realname_guide_helper")) {
            S6();
            return;
        }
        RealnameGuideHelper realnameGuideHelper = (RealnameGuideHelper) getInput().getParcelable("key_realname_guide_helper");
        if (realnameGuideHelper != null) {
            Bundle bundle = new Bundle();
            bundle.putString("realname_verify_process_jump_activity", ".ui.WalletOrderInfoOldUI");
            bundle.putString("realname_verify_process_jump_plugin", "wallet_core");
            boolean zA = realnameGuideHelper.a(this, bundle, new o6(this), null);
            getInput().remove("key_realname_guide_helper");
            if (zA) {
                return;
            }
            S6();
        }
    }

    public String U6(long j16) {
        Map map = this.f170036y;
        if (!((HashMap) map).containsKey(Long.valueOf(j16))) {
            return "-1";
        }
        return (String) ((HashMap) map).get(Long.valueOf(j16));
    }

    public void V6(Orders orders) {
        List<Orders.Commodity> list;
        this.f170029r.clear();
        if (orders == null || (list = orders.M) == null) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.WalletOrderInfoOldUI", "hy: orders is null", null);
            return;
        }
        for (Orders.Commodity commodity : list) {
            if (commodity.f169692z == 2 && !com.tencent.mm.sdk.platformtools.x8.K0(commodity.f169688v)) {
                this.f170029r.add(commodity.f169688v);
            }
        }
    }

    public final void W6() {
        List list;
        Orders orders = this.f170026o;
        if (orders == null || (list = orders.M) == null || list.size() <= 0 || ((Orders.Commodity) this.f170026o.M.get(0)).f169672J == null || com.tencent.mm.sdk.platformtools.x8.K0(((Orders.Commodity) this.f170026o.M.get(0)).f169672J.f345154a) || com.tencent.mm.sdk.platformtools.x8.K0(((Orders.Commodity) this.f170026o.M.get(0)).f169672J.f345155b)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletOrderInfoOldUI", "hy: no commodity or no link act or link act is illegal!", null);
            this.f170024m.setVisibility(8);
        } else {
            this.f170024m.setVisibility(0);
            this.f170024m.setText(((Orders.Commodity) this.f170026o.M.get(0)).f169672J.f345154a);
            this.f170024m.setOnClickListener(new q6(this));
        }
    }

    public void X6() {
        if (this.f170028q) {
            return;
        }
        JsapiResultEvent jsapiResultEvent = new JsapiResultEvent();
        zh zhVar = jsapiResultEvent.f51796g;
        zhVar.f214742a = 4;
        zhVar.f214743b = getInput().getBoolean("intent_pay_end", false) ? -1 : 0;
        jsapiResultEvent.e();
        this.f170028q = true;
    }

    public void Y6() {
        boolean z16;
        Orders orders = this.f170026o;
        if (orders != null) {
            List list = orders.M;
            this.f170025n = list;
            Iterator it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    z16 = true;
                    break;
                } else if ("1".equals(((Orders.Commodity) it.next()).f169681o)) {
                    z16 = false;
                    break;
                }
            }
            this.f170022h.setVisibility(0);
            this.f170023i.setVisibility(0);
            if (!z16) {
                this.f170023i.setText(R.string.ksv);
                return;
            }
            if (!com.tencent.mm.sdk.platformtools.x8.K0(this.f170026o.C) && !com.tencent.mm.sdk.platformtools.x8.K0(this.f170026o.C.trim())) {
                this.f170023i.setText(this.f170026o.C);
            } else if (this.f170026o.f169647i != 1) {
                this.f170023i.setText(R.string.ksu);
            } else {
                this.f170023i.setText(R.string.kst);
            }
        }
    }

    @Override // com.tencent.mm.plugin.wallet_core.ui.WalletOrderInfoUI, com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.d7k;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() {
        setMMTitle(R.string.kt8);
        showHomeBtn(false);
        enableBackMenu(false);
        String string = getString(R.string.v5);
        PayInfo payInfo = this.f170037z;
        if (payInfo == null || payInfo.f181649e != 2) {
            Orders orders = this.f170026o;
            if (orders != null && !com.tencent.mm.sdk.platformtools.x8.K0(orders.W)) {
                string = this.f170026o.W;
            }
        } else if (!com.tencent.mm.sdk.platformtools.x8.K0(payInfo.f181657p)) {
            string = getString(R.string.ig) + this.f170037z.f181657p;
        } else if (!com.tencent.mm.sdk.platformtools.x8.K0(this.f170037z.f181656o)) {
            if (!com.tencent.mm.sdk.platformtools.x8.K0(((cs.c) ((ds.i0) bv4.n0.c(ds.i0.class))).Ca(this, this.f170037z.f181656o))) {
                string = getString(R.string.ig) + ((cs.c) ((ds.i0) bv4.n0.c(ds.i0.class))).Ca(this, this.f170037z.f181656o);
            }
        }
        addTextOptionMenu(0, string, new n6(this));
        this.f170022h = (LinearLayout) findViewById(R.id.pdz);
        this.f170023i = (TextView) findViewById(R.id.pdy);
        this.f170024m = (TextView) findViewById(R.id.pdr);
        MaxListView maxListView = (MaxListView) findViewById(R.id.pd_);
        v6 v6Var = new v6(this);
        this.f170027p = v6Var;
        maxListView.setAdapter((ListAdapter) v6Var);
        Y6();
        W6();
        ((ScrollView) findViewById(R.id.pf3)).pageScroll(33);
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) {
        super.onActivityResult(i16, i17, intent);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletOrderInfoOldUI", "onActivityResult %d %d", Integer.valueOf(i16), Integer.valueOf(i17));
        if (i16 == 1) {
            z6 z6Var = this.B;
            doSceneProgress(new jf4.g0(z6Var.f170793a, z6Var.f170794b, z6Var.f170795c, z6Var.f170796d, z6Var.f170797e, z6Var.f170798f, z6Var.f170799g));
        }
    }

    @Override // com.tencent.mm.plugin.wallet_core.ui.WalletOrderInfoUI, com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        List list;
        super.onCreate(bundle);
        setContentViewVisibility(4);
        this.f170029r = new HashSet();
        com.tencent.mm.wallet_core.h hVarG = com.tencent.mm.wallet_core.a.g(this);
        this.f170037z = (PayInfo) getInput().getParcelable("key_pay_info");
        this.f170034w = getInput().getString("key_trans_id");
        getInput().getInt("key_pay_type", -1);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletOrderInfoOldUI", "mTransId %s", this.f170034w);
        Orders ordersO6 = O6();
        this.f170026o = ordersO6;
        if (ordersO6 != null) {
            setContentViewVisibility(0);
            V6(this.f170026o);
            if (hVarG != null && this.f170026o != null && this.f170037z != null) {
                boolean zS = hVarG.s();
                com.tencent.mm.plugin.wallet_core.utils.a1.d(this, getInput(), 7);
                int i16 = getInput().getInt("key_support_bankcard", 1) == 2 ? 2 : 1;
                com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
                Object[] objArr = new Object[7];
                objArr[0] = Integer.valueOf(this.f170037z.f181649e);
                objArr[1] = Boolean.valueOf(this.f170037z.f181649e == 3);
                objArr[2] = Integer.valueOf(zS ? 1 : 2);
                objArr[3] = Integer.valueOf((int) ((System.currentTimeMillis() - com.tencent.mm.wallet_core.model.n1.f200594a) / 1000));
                objArr[4] = Integer.valueOf((int) (this.f170026o.f169646h * 100.0d));
                objArr[5] = this.f170026o.f169649m;
                objArr[6] = Integer.valueOf(i16);
                g0Var.c(10691, objArr);
            }
            if ((!((pb0.a3) bv4.n0.c(pb0.a3.class)).Ma().w() && hVarG != null && hVarG.s()) || !nt0.w1.H()) {
                nt0.w1.N();
            }
            Orders orders = this.f170026o;
            if (orders == null || (list = orders.M) == null || ((ArrayList) list).size() <= 0) {
                com.tencent.mm.sdk.platformtools.m2.o("MicroMsg.WalletOrderInfoOldUI", "mOrders info is Illegal!", new Object[0]);
                tw4.e1.m(getContext(), R.string.ks_, 0, new k6(this));
            } else {
                List list2 = this.f170026o.M;
                this.f170025n = list2;
                this.f170034w = ((Orders.Commodity) ((ArrayList) list2).get(0)).f169684r;
                if (this.f170037z != null && hVarG != null) {
                    if ((hVarG.f200444c.getInt("key_pay_flag", 0) == 2) || hVarG.s()) {
                        doSceneProgress(new jf4.e0(getPayReqKey(), 21));
                    }
                }
            }
            if (this.f170034w == null && ((cq2.j2) ((cq2.e1) bv4.n0.c(cq2.e1.class))).da(this)) {
                this.D = false;
            }
        } else {
            com.tencent.mm.sdk.platformtools.m2.o("MicroMsg.WalletOrderInfoOldUI", "mOrders info is Illegal!", new Object[0]);
            tw4.e1.m(getContext(), R.string.ks_, 0, new l6(this));
        }
        initView();
        addSceneEndListener(1979);
        this.H.alive();
        this.E.alive();
        this.D = false;
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, android.app.Activity
    public Dialog onCreateDialog(int i16) {
        tw4.e1.g(getContext(), getString(R.string.ksp), getResources().getStringArray(R.array.am), "", new p6(this));
        return null;
    }

    @Override // com.tencent.mm.plugin.wallet_core.ui.WalletOrderInfoUI, com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        this.H.dead();
        this.E.dead();
        removeSceneEndListener(1979);
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyUp(int i16, KeyEvent keyEvent) {
        if (i16 != 4) {
            return super.onKeyUp(i16, keyEvent);
        }
        T6();
        return true;
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletOrderInfoOldUI", "onResume, isClickActivityTinyApp: %s", Boolean.valueOf(this.D));
        if (this.D) {
            z6 z6Var = this.B;
            doSceneProgress(new jf4.g0(z6Var.f170793a, z6Var.f170794b, z6Var.f170795c, z6Var.f170796d, z6Var.f170797e, z6Var.f170798f, z6Var.f170799g));
        }
    }

    @Override // com.tencent.mm.plugin.wallet_core.ui.WalletOrderInfoUI, com.tencent.mm.wallet_core.ui.WalletBaseUI
    public boolean onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        if ((n1Var instanceof jf4.g0) && i16 == 0 && i17 == 0) {
            jf4.g0 g0Var = (jf4.g0) n1Var;
            w6 w6Var = new w6(this, g0Var.f279688e);
            if ((com.tencent.mm.sdk.platformtools.x8.K0(w6Var.f170730a) || com.tencent.mm.sdk.platformtools.x8.K0(w6Var.f170731b)) ? false : true) {
                this.C.put(g0Var.f279687d, w6Var);
            }
            this.f170027p.notifyDataSetChanged();
        }
        if (!(n1Var instanceof jf4.f0)) {
            boolean z16 = n1Var instanceof jf4.t;
            if (z16) {
                if (i16 == 0 && i17 == 0) {
                    jf4.t tVar = (jf4.t) n1Var;
                    String str2 = tVar.f279750e;
                    Orders.Promotions promotions = tVar.f279749d;
                    ((HashMap) this.f170036y).put(Long.valueOf(promotions.f169749o), str2);
                    promotions.f169744g = tVar.f279751f;
                    if (!"-1".equals(str2) && !"0".equals(str2) && !com.tencent.mm.sdk.platformtools.x8.K0(tVar.f279752g)) {
                        tw4.e1.E(this, tVar.f279752g, "", true);
                    } else if ("0".equals(str2)) {
                        co.a.makeText(this, !com.tencent.mm.sdk.platformtools.x8.K0(tVar.f279752g) ? tVar.f279752g : getString(R.string.kuz), 0).show();
                    }
                    this.f170027p.notifyDataSetChanged();
                    return true;
                }
                if (z16) {
                    if (com.tencent.mm.sdk.platformtools.x8.K0(str)) {
                        str = getString(R.string.l0g);
                    }
                    tw4.e1.F(this, str, null, false, new j6(this));
                    return true;
                }
            }
            return false;
        }
        if (i16 == 0 && i17 == 0) {
            setContentViewVisibility(0);
            Orders orders = ((jf4.f0) n1Var).f279686d;
            this.f170026o = orders;
            if (orders != null) {
                this.f170025n = orders.M;
            }
            V6(orders);
            Objects.toString(this.f170025n);
            List list = this.f170025n;
            if (list != null && list.size() != 0) {
                Orders.Commodity commodity = (Orders.Commodity) this.f170025n.get(0);
                this.f170034w = commodity.f169684r;
                commodity.toString();
                com.tencent.mm.storage.d3 d3VarN = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa().n(commodity.f169687u, true);
                if (d3VarN == null || ((int) d3VarN.f61774x2) == 0) {
                    ((nt0.w6) nt0.x7.a()).a(commodity.f169687u, "", this.F);
                } else {
                    R6(d3VarN);
                }
                this.f170027p.notifyDataSetChanged();
                Y6();
            }
        }
        v6 v6Var = this.f170027p;
        if (v6Var != null) {
            v6Var.notifyDataSetChanged();
        }
        W6();
        return true;
    }
}
