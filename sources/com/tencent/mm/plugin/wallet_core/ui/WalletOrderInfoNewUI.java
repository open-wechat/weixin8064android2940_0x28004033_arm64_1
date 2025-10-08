package com.tencent.mm.plugin.wallet_core.ui;

import android.app.Dialog;
import android.content.Intent;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.CardOfflinePayFinishButtonEvent;
import com.tencent.mm.autogen.events.ChangePayActivityViewEvent;
import com.tencent.mm.autogen.events.JsapiResultEvent;
import com.tencent.mm.autogen.events.OfflinePayResultNewEvent;
import com.tencent.mm.autogen.events.StartAppBrandUIFromOuterEvent;
import com.tencent.mm.autogen.events.WalletOfflineRealNameNotifyEvent;
import com.tencent.mm.autogen.events.WalletPayResultEvent;
import com.tencent.mm.autogen.mmdata.rpt.WCPayJSAPIPayCallbackManageStruct;
import com.tencent.mm.plugin.wallet_core.id_verify.util.RealnameGuideHelper;
import com.tencent.mm.plugin.wallet_core.model.Orders;
import com.tencent.mm.plugin.wallet_core.ui.view.WalletSuccPageAwardWidget;
import com.tencent.mm.pluginsdk.ui.applet.CdnImageView;
import com.tencent.mm.pluginsdk.wallet.PayInfo;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.wallet_core.ui.WalletTextView;
import dl.jx;
import dl.o10;
import dl.r10;
import dl.zh;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import wq4.e55;
import wq4.g13;

@tw4.a(3)
/* loaded from: classes10.dex */
public class WalletOrderInfoNewUI extends WalletOrderInfoUI {
    public static final /* synthetic */ int V1 = 0;
    public ProgressBar A1;
    public TextView B;
    public ViewGroup B1;
    public TextView C;
    public Button C1;
    public TextView D;
    public ViewGroup D1;
    public WalletTextView E;
    public TextView F;
    public Button G;
    public fl5.c G1;
    public LinearLayout H;
    public WalletSuccPageAwardWidget H1;
    public ViewGroup I;

    /* renamed from: J */
    public ViewGroup f169987J;
    public ViewGroup K;
    public ViewGroup L;
    public ViewGroup M;
    public com.tencent.mm.wallet_core.h M1;
    public ViewGroup N;
    public final IListener N1;
    public final IListener O1;
    public ViewGroup P;
    public boolean P1;
    public ViewGroup Q;
    public final IListener Q1;
    public ViewGroup R;
    public jf4.a R1;
    public ViewGroup S;
    public jf4.c S1;
    public CdnImageView T;
    public boolean T1;
    public TextView U;
    public int U1;
    public TextView V;
    public View W;
    public Button X;
    public RelativeLayout Y;
    public CdnImageView Z;

    /* renamed from: h */
    public Orders f169988h;

    /* renamed from: l1 */
    public View f169990l1;

    /* renamed from: n */
    public String f169992n;

    /* renamed from: p */
    public PayInfo f169994p;

    /* renamed from: p0 */
    public CdnImageView f169995p0;

    /* renamed from: p1 */
    public RelativeLayout f169996p1;

    /* renamed from: q */
    public String f169997q;

    /* renamed from: q1 */
    public LinearLayout f169998q1;

    /* renamed from: r */
    public String f169999r;

    /* renamed from: r1 */
    public CdnImageView f170000r1;

    /* renamed from: s */
    public String f170001s;

    /* renamed from: s1 */
    public TextView f170002s1;

    /* renamed from: t */
    public int f170003t;

    /* renamed from: t1 */
    public ImageView f170004t1;

    /* renamed from: u */
    public Orders.RecommendTinyAppInfo f170005u;

    /* renamed from: u1 */
    public ViewGroup f170006u1;

    /* renamed from: v */
    public String f170007v;

    /* renamed from: v1 */
    public TextView f170008v1;

    /* renamed from: w */
    public i6 f170009w;

    /* renamed from: w1 */
    public CheckBox f170010w1;

    /* renamed from: x0 */
    public TextView f170012x0;

    /* renamed from: x1 */
    public ViewGroup f170013x1;

    /* renamed from: y */
    public String f170014y;

    /* renamed from: y0 */
    public TextView f170015y0;

    /* renamed from: y1 */
    public CdnImageView f170016y1;

    /* renamed from: z1 */
    public TextView f170018z1;

    /* renamed from: i */
    public boolean f169989i = false;

    /* renamed from: m */
    public Set f169991m = null;

    /* renamed from: o */
    public List f169993o = null;

    /* renamed from: x */
    public final HashMap f170011x = new HashMap();

    /* renamed from: z */
    public Orders.Promotions f170017z = null;
    public String A = "-1";
    public boolean E1 = false;
    public boolean F1 = false;
    public int I1 = 0;
    public boolean J1 = false;
    public boolean K1 = false;
    public boolean L1 = false;

    /* renamed from: com.tencent.mm.plugin.wallet_core.ui.WalletOrderInfoNewUI$1 */
    public class AnonymousClass1 extends IListener<WalletOfflineRealNameNotifyEvent> {
        public AnonymousClass1(androidx.lifecycle.y yVar) {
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
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletOrderInfoNewUI", "block pass", null);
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
            WalletOrderInfoNewUI walletOrderInfoNewUI = WalletOrderInfoNewUI.this;
            PayInfo payInfo = walletOrderInfoNewUI.f169994p;
            realnameGuideHelper.d(str, str2, str3, str4, str5, payInfo == null ? 0 : payInfo.f181649e);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletOrderInfoNewUI", "receive guide", null);
            walletOrderInfoNewUI.getInput().putParcelable("key_realname_guide_helper", realnameGuideHelper);
            return false;
        }
    }

    /* renamed from: com.tencent.mm.plugin.wallet_core.ui.WalletOrderInfoNewUI$2 */
    /* loaded from: classes.dex */
    public class AnonymousClass2 extends IListener<ChangePayActivityViewEvent> {
        public AnonymousClass2(androidx.lifecycle.y yVar) {
            super(yVar);
            this.__eventId = -1936299298;
        }

        @Override // com.tencent.mm.sdk.event.IListener
        public boolean callback(IEvent iEvent) {
            ChangePayActivityViewEvent changePayActivityViewEvent = (ChangePayActivityViewEvent) iEvent;
            dl.x1 x1Var = changePayActivityViewEvent.f51379g;
            String str = x1Var.f214530a;
            boolean z16 = x1Var.f214531b;
            boolean z17 = x1Var.f214532c;
            boolean z18 = x1Var.f214533d;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletOrderInfoNewUI", "ChangePayActivityViewEvent callback, mActivityBtnTitle: %s, isButtonEnable: %s, isButtonHidden: %s, isActivityViewHidden: %s", str, Boolean.valueOf(z16), Boolean.valueOf(z17), Boolean.valueOf(z18));
            WalletOrderInfoNewUI walletOrderInfoNewUI = WalletOrderInfoNewUI.this;
            if (z18 && !com.tencent.mm.sdk.platformtools.x8.K0(walletOrderInfoNewUI.f170014y)) {
                walletOrderInfoNewUI.B1.setVisibility(8);
            }
            if (!com.tencent.mm.sdk.platformtools.x8.K0(walletOrderInfoNewUI.f170014y)) {
                walletOrderInfoNewUI.C1.setClickable(z16);
                walletOrderInfoNewUI.C1.setEnabled(z16);
                walletOrderInfoNewUI.C1.setOnClickListener(null);
                if (z17) {
                    walletOrderInfoNewUI.C1.setVisibility(8);
                }
            }
            changePayActivityViewEvent.f51380h.f214617a = true;
            return false;
        }
    }

    /* renamed from: com.tencent.mm.plugin.wallet_core.ui.WalletOrderInfoNewUI$3 */
    public class AnonymousClass3 extends IListener<WalletPayResultEvent> {
        public AnonymousClass3(androidx.lifecycle.y yVar) {
            super(yVar);
            this.__eventId = 520089918;
        }

        @Override // com.tencent.mm.sdk.event.IListener
        public boolean callback(IEvent iEvent) {
            WalletOrderInfoNewUI walletOrderInfoNewUI;
            PayInfo payInfo;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletOrderInfoNewUI", "receive pay result event, do finish", null);
            int i16 = ((WalletPayResultEvent) iEvent).f52306g.f213970b;
            if ((i16 != 1000 && i16 != 1001) || (payInfo = (walletOrderInfoNewUI = WalletOrderInfoNewUI.this).f169994p) == null || payInfo.f181649e != 46) {
                return false;
            }
            com.tencent.mm.wallet_core.h hVar = walletOrderInfoNewUI.M1;
            if (hVar != null) {
                hVar.z(walletOrderInfoNewUI.getContext());
            }
            com.tencent.mm.sdk.platformtools.x3.i(new w5(this), 100L);
            return false;
        }
    }

    public WalletOrderInfoNewUI() {
        com.tencent.mm.app.b0 b0Var = com.tencent.mm.app.b0.f50648d;
        this.N1 = new IListener<WalletOfflineRealNameNotifyEvent>(b0Var) { // from class: com.tencent.mm.plugin.wallet_core.ui.WalletOrderInfoNewUI.1
            public AnonymousClass1(androidx.lifecycle.y b0Var2) {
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
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletOrderInfoNewUI", "block pass", null);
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
                WalletOrderInfoNewUI walletOrderInfoNewUI = WalletOrderInfoNewUI.this;
                PayInfo payInfo = walletOrderInfoNewUI.f169994p;
                realnameGuideHelper.d(str, str2, str3, str4, str5, payInfo == null ? 0 : payInfo.f181649e);
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletOrderInfoNewUI", "receive guide", null);
                walletOrderInfoNewUI.getInput().putParcelable("key_realname_guide_helper", realnameGuideHelper);
                return false;
            }
        };
        this.O1 = new IListener<ChangePayActivityViewEvent>(b0Var2) { // from class: com.tencent.mm.plugin.wallet_core.ui.WalletOrderInfoNewUI.2
            public AnonymousClass2(androidx.lifecycle.y b0Var2) {
                super(b0Var2);
                this.__eventId = -1936299298;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                ChangePayActivityViewEvent changePayActivityViewEvent = (ChangePayActivityViewEvent) iEvent;
                dl.x1 x1Var = changePayActivityViewEvent.f51379g;
                String str = x1Var.f214530a;
                boolean z16 = x1Var.f214531b;
                boolean z17 = x1Var.f214532c;
                boolean z18 = x1Var.f214533d;
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletOrderInfoNewUI", "ChangePayActivityViewEvent callback, mActivityBtnTitle: %s, isButtonEnable: %s, isButtonHidden: %s, isActivityViewHidden: %s", str, Boolean.valueOf(z16), Boolean.valueOf(z17), Boolean.valueOf(z18));
                WalletOrderInfoNewUI walletOrderInfoNewUI = WalletOrderInfoNewUI.this;
                if (z18 && !com.tencent.mm.sdk.platformtools.x8.K0(walletOrderInfoNewUI.f170014y)) {
                    walletOrderInfoNewUI.B1.setVisibility(8);
                }
                if (!com.tencent.mm.sdk.platformtools.x8.K0(walletOrderInfoNewUI.f170014y)) {
                    walletOrderInfoNewUI.C1.setClickable(z16);
                    walletOrderInfoNewUI.C1.setEnabled(z16);
                    walletOrderInfoNewUI.C1.setOnClickListener(null);
                    if (z17) {
                        walletOrderInfoNewUI.C1.setVisibility(8);
                    }
                }
                changePayActivityViewEvent.f51380h.f214617a = true;
                return false;
            }
        };
        this.P1 = false;
        this.Q1 = new AnonymousClass3(b0Var2);
        this.T1 = false;
        this.U1 = 2;
    }

    public static void T6(WalletOrderInfoNewUI walletOrderInfoNewUI) {
        Object[] objArr = new Object[1];
        Orders.Promotions promotions = walletOrderInfoNewUI.f170017z;
        objArr[0] = Long.valueOf(promotions != null ? promotions.f169749o : 0L);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletOrderInfoNewUI", "onClickActivity, activityId: %s", objArr);
        Orders.Promotions promotions2 = walletOrderInfoNewUI.f170017z;
        if (promotions2 == null || promotions2.f169749o <= 0) {
            return;
        }
        walletOrderInfoNewUI.F1 = true;
        if (walletOrderInfoNewUI.A.equals("-1") || walletOrderInfoNewUI.A.equals("3")) {
            com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
            g0Var.c(13472, walletOrderInfoNewUI.f169997q, Integer.valueOf(walletOrderInfoNewUI.f170017z.f169750p), 1, Long.valueOf(walletOrderInfoNewUI.f170017z.f169749o), Long.valueOf(walletOrderInfoNewUI.f170017z.f169757w));
            Orders.Promotions promotions3 = walletOrderInfoNewUI.f170017z;
            g0Var.c(13033, 2, "", promotions3.f169745h, promotions3.f169743f, "");
            if (!com.tencent.mm.sdk.platformtools.x8.K0(walletOrderInfoNewUI.f170017z.f169755u) && !com.tencent.mm.sdk.platformtools.x8.K0(walletOrderInfoNewUI.f170017z.f169756v)) {
                Orders.Promotions promotions4 = walletOrderInfoNewUI.f170017z;
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletOrderInfoNewUI", "promotion jump tiny app, username: %s, path: %s, version: %s", promotions4.f169755u, promotions4.f169756v, Integer.valueOf(promotions4.f169758x));
                String str = walletOrderInfoNewUI.f170017z.f169749o + "";
                String str2 = walletOrderInfoNewUI.f170017z.f169751q + "";
                String str3 = walletOrderInfoNewUI.f170017z.f169752r + "";
                String str4 = walletOrderInfoNewUI.f170017z.f169753s + "";
                String payReqKey = walletOrderInfoNewUI.getPayReqKey();
                String str5 = walletOrderInfoNewUI.f169997q;
                Orders.Promotions promotions5 = walletOrderInfoNewUI.f170017z;
                walletOrderInfoNewUI.f170009w = new i6(str, str2, str3, str4, payReqKey, str5, promotions5.f169757w, promotions5.f169760z);
                StartAppBrandUIFromOuterEvent startAppBrandUIFromOuterEvent = new StartAppBrandUIFromOuterEvent();
                Orders.Promotions promotions6 = walletOrderInfoNewUI.f170017z;
                String str6 = promotions6.f169755u;
                jx jxVar = startAppBrandUIFromOuterEvent.f52195g;
                jxVar.f213336a = str6;
                String str7 = promotions6.f169756v;
                jxVar.f213337b = str7 != null ? str7 : "";
                jxVar.f213339d = w51.d.CTRL_INDEX;
                jxVar.f213340e = walletOrderInfoNewUI.f169992n;
                jxVar.f213338c = 0;
                int i16 = promotions6.f169758x;
                if (i16 > 0) {
                    jxVar.f213344i = i16;
                }
                jxVar.f213341f = walletOrderInfoNewUI;
                startAppBrandUIFromOuterEvent.e();
                g0Var.c(14118, walletOrderInfoNewUI.f169992n, walletOrderInfoNewUI.getPayReqKey(), 2);
                return;
            }
            Orders.Promotions promotions7 = walletOrderInfoNewUI.f170017z;
            int i17 = promotions7.f169750p;
            if (i17 == 1) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletOrderInfoNewUI", "doSceneSendPayAward, getAwardParams==null: %s, %s", Boolean.valueOf(com.tencent.mm.sdk.platformtools.x8.K0(promotions7.f169759y)), promotions7.f169759y);
                if (com.tencent.mm.sdk.platformtools.x8.K0(promotions7.f169759y)) {
                    walletOrderInfoNewUI.doSceneForceProgress(new jf4.t(promotions7, walletOrderInfoNewUI.getPayReqKey(), walletOrderInfoNewUI.f169992n, promotions7.f169757w));
                    return;
                } else {
                    walletOrderInfoNewUI.doSceneForceProgress(new jf4.n(promotions7.f169759y, promotions7.f169749o));
                    return;
                }
            }
            if (i17 != 2 || com.tencent.mm.sdk.platformtools.x8.K0(promotions7.f169745h)) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.WalletOrderInfoNewUI", "promotion's activityActionType != ACTION_TYPE_NORMAL and url is null,unknow option", null);
                return;
            }
            HashMap map = walletOrderInfoNewUI.f170011x;
            if (map.containsKey(walletOrderInfoNewUI.f170017z.f169749o + "")) {
                h6 h6Var = (h6) map.get(walletOrderInfoNewUI.f170017z.f169749o + "");
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletOrderInfoNewUI", "go to new url %s", h6Var.f170275a);
                String str8 = h6Var.f170275a;
                if (com.tencent.mm.sdk.platformtools.x8.K0(str8)) {
                    walletOrderInfoNewUI.X6(walletOrderInfoNewUI.f170017z.f169745h);
                    return;
                } else {
                    walletOrderInfoNewUI.X6(str8);
                    return;
                }
            }
            String str9 = walletOrderInfoNewUI.f170017z.f169745h;
            walletOrderInfoNewUI.f170014y = str9;
            String str10 = walletOrderInfoNewUI.f170017z.f169749o + "";
            String str11 = walletOrderInfoNewUI.f170017z.f169751q + "";
            String str12 = walletOrderInfoNewUI.f170017z.f169752r + "";
            String str13 = walletOrderInfoNewUI.f170017z.f169753s + "";
            String payReqKey2 = walletOrderInfoNewUI.getPayReqKey();
            String str14 = walletOrderInfoNewUI.f169997q;
            Orders.Promotions promotions8 = walletOrderInfoNewUI.f170017z;
            i6 i6Var = new i6(str10, str11, str12, str13, payReqKey2, str14, promotions8.f169757w, promotions8.f169760z);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletOrderInfoNewUI", "jumpToH5: %s", str9);
            walletOrderInfoNewUI.Y6();
            walletOrderInfoNewUI.f170009w = i6Var;
            com.tencent.mm.wallet_core.ui.r1.Z(walletOrderInfoNewUI, str9, false, 1);
        }
    }

    @Override // com.tencent.mm.plugin.wallet_core.ui.WalletOrderInfoUI
    public boolean Q6() {
        return false;
    }

    public void S6() {
        int i16;
        Bundle bundle;
        Y6();
        CardOfflinePayFinishButtonEvent cardOfflinePayFinishButtonEvent = new CardOfflinePayFinishButtonEvent();
        cardOfflinePayFinishButtonEvent.f51376g.f214198a = true;
        cardOfflinePayFinishButtonEvent.e();
        OfflinePayResultNewEvent offlinePayResultNewEvent = new OfflinePayResultNewEvent();
        offlinePayResultNewEvent.f51903g.f212503a = "ok";
        offlinePayResultNewEvent.e();
        Bundle bundle2 = new Bundle();
        bundle2.putInt("intent_pay_end_errcode", getInput().getInt("intent_pay_end_errcode"));
        bundle2.putString("intent_pay_app_url", getInput().getString("intent_pay_app_url"));
        bundle2.putBoolean("intent_pay_end", getInput().getBoolean("intent_pay_end"));
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletOrderInfoNewUI", "pay done...feedbackData errCode:" + getInput().getInt("intent_pay_end_errcode"), null);
        for (String str : this.f169991m) {
            if (!com.tencent.mm.sdk.platformtools.x8.K0(str)) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletOrderInfoNewUI", "hy: doing netscene subscribe...appName: %s", str);
                if (this.f169988h == null || this.f169994p == null) {
                    rg0.j1.n().f345592b.g(new com.tencent.mm.wallet_core.model.a1(str));
                } else {
                    com.tencent.mm.modelbase.s1 s1Var = rg0.j1.n().f345592b;
                    Orders orders = this.f169988h;
                    String str2 = orders.f169643e;
                    String str3 = ((ArrayList) orders.M).size() > 0 ? ((Orders.Commodity) ((ArrayList) this.f169988h.M).get(0)).f169684r : "";
                    PayInfo payInfo = this.f169994p;
                    s1Var.g(new com.tencent.mm.wallet_core.model.a1(str, str2, str3, payInfo.f181649e, payInfo.f181651g, this.f169988h.A));
                }
            }
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(13033, 2, str, "", "", "");
        }
        com.tencent.mm.wallet_core.h hVar = this.M1;
        if (hVar != null) {
            hVar.o(this, 0, bundle2);
            this.M1 = null;
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletOrderInfoNewUI", "process is null! finish directly", null);
            finish();
        }
        PayInfo payInfo2 = this.f169994p;
        if (payInfo2 != null && ((i16 = payInfo2.f181649e) == 46 || i16 == 3)) {
            WCPayJSAPIPayCallbackManageStruct wCPayJSAPIPayCallbackManageStruct = new WCPayJSAPIPayCallbackManageStruct();
            int i17 = this.f169994p.f181649e;
            if (i17 == 46) {
                wCPayJSAPIPayCallbackManageStruct.f59170d = 2L;
            } else if (i17 == 3) {
                wCPayJSAPIPayCallbackManageStruct.f59170d = 1L;
            }
            Orders orders2 = this.f169988h;
            if (orders2 != null && orders2.Y == 0) {
                wCPayJSAPIPayCallbackManageStruct.f59171e = 1L;
            } else if (orders2 != null && orders2.Y == 1) {
                wCPayJSAPIPayCallbackManageStruct.f59171e = 2L;
            } else if (orders2 != null && orders2.Y == 0 && !com.tencent.mm.sdk.platformtools.x8.K0(orders2.f169668x0) && !com.tencent.mm.sdk.platformtools.x8.K0(this.f169988h.f169653p0)) {
                wCPayJSAPIPayCallbackManageStruct.f59171e = 3L;
            }
            PayInfo payInfo3 = this.f169994p;
            if (payInfo3 != null && (bundle = payInfo3.f181662u) != null) {
                String string = bundle.getString("extinfo_key_20", "");
                if (!com.tencent.mm.sdk.platformtools.x8.K0(string)) {
                    wCPayJSAPIPayCallbackManageStruct.f59172f = wCPayJSAPIPayCallbackManageStruct.b("SourceH5Url", string, false);
                }
                String string2 = this.f169994p.f181662u.getString("extinfo_key_21", "");
                if (!com.tencent.mm.sdk.platformtools.x8.K0(string2)) {
                    wCPayJSAPIPayCallbackManageStruct.f59174h = wCPayJSAPIPayCallbackManageStruct.b("SourceAppPath", string2, true);
                }
                String string3 = this.f169994p.f181662u.getString("extinfo_key_22", "");
                if (!com.tencent.mm.sdk.platformtools.x8.K0(string3)) {
                    wCPayJSAPIPayCallbackManageStruct.f59173g = wCPayJSAPIPayCallbackManageStruct.b("SourceAppUsername", string3, true);
                }
            }
            Orders orders3 = this.f169988h;
            if (orders3 != null && orders3.Y == 0 && !com.tencent.mm.sdk.platformtools.x8.K0(orders3.f169668x0) && !com.tencent.mm.sdk.platformtools.x8.K0(this.f169988h.f169653p0)) {
                wCPayJSAPIPayCallbackManageStruct.f59176j = wCPayJSAPIPayCallbackManageStruct.b("TargetAppPath", this.f169988h.f169668x0, true);
                wCPayJSAPIPayCallbackManageStruct.f59175i = wCPayJSAPIPayCallbackManageStruct.b("TargetAppUsername", this.f169988h.f169653p0, true);
            }
            wCPayJSAPIPayCallbackManageStruct.k();
            Orders orders4 = this.f169988h;
            if (orders4 != null && orders4.Y == 0 && !com.tencent.mm.sdk.platformtools.x8.K0(orders4.f169668x0) && !com.tencent.mm.sdk.platformtools.x8.K0(this.f169988h.f169653p0)) {
                StartAppBrandUIFromOuterEvent startAppBrandUIFromOuterEvent = new StartAppBrandUIFromOuterEvent();
                Orders orders5 = this.f169988h;
                String str4 = orders5.f169653p0;
                jx jxVar = startAppBrandUIFromOuterEvent.f52195g;
                jxVar.f213336a = str4;
                jxVar.f213337b = orders5.f169668x0;
                jxVar.f213339d = w51.d.CTRL_INDEX;
                jxVar.f213340e = this.f169992n;
                jxVar.f213338c = 0;
                jxVar.f213341f = this;
                startAppBrandUIFromOuterEvent.e();
                return;
            }
        }
        Orders orders6 = this.f169988h;
        if (orders6 != null && !com.tencent.mm.sdk.platformtools.x8.K0(orders6.D)) {
            String str5 = ((ArrayList) this.f169988h.M).size() > 0 ? ((Orders.Commodity) ((ArrayList) this.f169988h.M).get(0)).f169684r : "";
            Orders orders7 = this.f169988h;
            String str6 = orders7.D;
            String str7 = orders7.f169643e;
            PayInfo payInfo4 = this.f169994p;
            String strL6 = L6(str6, str7, str5, payInfo4.f181663v, payInfo4.f181664w);
            Intent intent = new Intent();
            intent.putExtra("rawUrl", strL6);
            intent.putExtra("showShare", false);
            intent.putExtra("geta8key_username", nt0.w1.s());
            intent.putExtra("stastic_scene", 8);
            com.tencent.mm.wallet_core.ui.r1.W(getContext(), intent);
        }
        if (this.f170013x1.getVisibility() != 0 || this.G1.f231580r == null) {
            return;
        }
        com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
        Object[] objArr = new Object[6];
        objArr[0] = this.f169997q;
        objArr[1] = this.f170018z1.getText();
        objArr[2] = Integer.valueOf(this.G1.f231580r.f231581d == 0 ? 1 : 2);
        objArr[3] = Integer.valueOf(this.J1 ? 1 : 2);
        objArr[4] = Integer.valueOf(this.U1);
        objArr[5] = Long.valueOf(System.currentTimeMillis());
        g0Var.c(17271, objArr);
    }

    public final void U6() {
        this.S.getVisibility();
        this.I.getVisibility();
        this.f170006u1.getVisibility();
        this.B1.getVisibility();
        this.D1.post(new e6(this));
    }

    public void V6() {
        if (!getInput().containsKey("key_realname_guide_helper")) {
            S6();
            return;
        }
        RealnameGuideHelper realnameGuideHelper = (RealnameGuideHelper) getInput().getParcelable("key_realname_guide_helper");
        if (realnameGuideHelper != null) {
            Bundle bundle = new Bundle();
            bundle.putString("realname_verify_process_jump_activity", ".ui.WalletOrderInfoNewUI");
            bundle.putString("realname_verify_process_jump_plugin", "wallet_core");
            boolean zA = realnameGuideHelper.a(this, bundle, new x5(this), null);
            boolean zC = realnameGuideHelper.c(this, bundle, new y5(this), null, false);
            getInput().remove("key_realname_guide_helper");
            if (zA || zC) {
                return;
            }
            S6();
        }
    }

    public void W6(Orders orders) {
        List<Orders.Commodity> list;
        this.f169991m.clear();
        if (orders == null || (list = orders.M) == null) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.WalletOrderInfoNewUI", "hy: orders is null", null);
            return;
        }
        for (Orders.Commodity commodity : list) {
            if (commodity.f169692z == 2 && !com.tencent.mm.sdk.platformtools.x8.K0(commodity.f169688v)) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletOrderInfoNewUI", "hy: has username and is force recommend", null);
                this.f169991m.add(commodity.f169688v);
            }
        }
    }

    public void X6(String str) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletOrderInfoNewUI", "jumpToH5: %s", str);
        Y6();
        com.tencent.mm.wallet_core.ui.r1.Y(this, str, true);
    }

    public void Y6() {
        if (this.f169989i) {
            return;
        }
        JsapiResultEvent jsapiResultEvent = new JsapiResultEvent();
        zh zhVar = jsapiResultEvent.f51796g;
        zhVar.f214742a = 4;
        zhVar.f214743b = getInput().getBoolean("intent_pay_end", false) ? -1 : 0;
        zhVar.f214744c = new Intent();
        Orders orders = this.f169988h;
        if (orders != null) {
            zhVar.f214744c.putExtra("key_jsapi_close_page_after_pay", orders.Y);
        }
        Orders orders2 = this.f169988h;
        if (orders2 != null && orders2.Y == 0 && !com.tencent.mm.sdk.platformtools.x8.K0(orders2.f169668x0) && !com.tencent.mm.sdk.platformtools.x8.K0(this.f169988h.f169653p0)) {
            zhVar.f214744c.putExtra("key_jsapi_close_page_after_pay", 1);
        }
        com.tencent.mm.wallet_core.h hVar = this.M1;
        if (hVar != null) {
            zhVar.f214744c.putExtra("key_is_clear_failure", hVar.f200444c.getInt("key_is_clear_failure", -1));
        }
        jsapiResultEvent.e();
        this.f169989i = true;
    }

    public final void Z6() {
        List list;
        boolean z16;
        if (this.f169988h == null || (list = this.f169993o) == null || list.size() <= 0) {
            return;
        }
        Iterator it = this.f169993o.iterator();
        while (true) {
            if (!it.hasNext()) {
                z16 = true;
                break;
            } else if ("1".equals(((Orders.Commodity) it.next()).f169681o)) {
                z16 = false;
                break;
            }
        }
        this.B.setVisibility(0);
        this.B.setTextSize(1, 17.0f);
        if (!z16) {
            this.B.setText(R.string.ksv);
            return;
        }
        if (!com.tencent.mm.sdk.platformtools.x8.K0(this.f169988h.C) && !com.tencent.mm.sdk.platformtools.x8.K0(this.f169988h.C.trim())) {
            this.B.setText(this.f169988h.C);
        } else if (this.f169988h.f169647i != 1) {
            this.B.setText(R.string.ksu);
        } else {
            this.B.setText(R.string.kst);
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:203:0x0184  */
    /* JADX WARN: Removed duplicated region for block: B:251:0x0290  */
    /* JADX WARN: Removed duplicated region for block: B:257:0x02f4  */
    /* JADX WARN: Removed duplicated region for block: B:280:0x03b8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void a7(boolean r26) {
        /*
            Method dump skipped, instructions count: 1134
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.wallet_core.ui.WalletOrderInfoNewUI.a7(boolean):void");
    }

    public final void b7() {
        if (this.f170013x1.getVisibility() != 0) {
            return;
        }
        if (this.J1) {
            if (!com.tencent.mm.sdk.platformtools.x8.K0(this.G1.f231580r.f231589o)) {
                this.f170016y1.setUrl(this.G1.f231580r.f231589o);
            }
            if (com.tencent.mm.sdk.platformtools.x8.K0(this.G1.f231580r.f231591q)) {
                return;
            }
            this.f170018z1.setText(this.G1.f231580r.f231591q);
            if (!com.tencent.mm.sdk.platformtools.x8.K0(this.G1.f231580r.f231590p)) {
                this.f170018z1.setTextColor(com.tencent.mm.plugin.wallet_core.utils.y1.b(this.G1.f231580r.f231590p, true));
            }
            long j16 = this.G1.f231580r.f231585h;
            if (j16 > 0) {
                this.f170018z1.setTextSize(1, j16);
                return;
            }
            return;
        }
        if (!com.tencent.mm.sdk.platformtools.x8.K0(this.G1.f231580r.f231583f)) {
            this.f170016y1.setUrl(this.G1.f231580r.f231583f);
        }
        if (com.tencent.mm.sdk.platformtools.x8.K0(this.G1.f231580r.f231582e)) {
            return;
        }
        this.f170018z1.setText(this.G1.f231580r.f231582e);
        if (!com.tencent.mm.sdk.platformtools.x8.K0(this.G1.f231580r.f231584g)) {
            this.f170018z1.setTextColor(com.tencent.mm.plugin.wallet_core.utils.y1.b(this.G1.f231580r.f231584g, true));
        }
        long j17 = this.G1.f231580r.f231585h;
        if (j17 > 0) {
            this.f170018z1.setTextSize(1, j17);
        }
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void finish() {
        boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletOrderInfoNewUI", "finish this %s %s", this, new com.tencent.mm.sdk.platformtools.c4());
        if (this.P1) {
            return;
        }
        this.P1 = true;
        super.finish();
    }

    @Override // com.tencent.mm.plugin.wallet_core.ui.WalletOrderInfoUI, com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.d7q;
    }

    /* JADX WARN: Removed duplicated region for block: B:427:0x053b  */
    /* JADX WARN: Removed duplicated region for block: B:483:0x06ec  */
    @Override // com.tencent.mm.ui.MMActivity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void initView() throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 3070
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.wallet_core.ui.WalletOrderInfoNewUI.initView():void");
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) {
        super.onActivityResult(i16, i17, intent);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletOrderInfoNewUI", "onActivityResult %d %d", Integer.valueOf(i16), Integer.valueOf(i17));
        if (i16 == 1) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletOrderInfoNewUI", "do query pay arawrd, query_award_status_params==null: %s, isCallQueryPayAward: %s", Boolean.valueOf(com.tencent.mm.sdk.platformtools.x8.K0(this.f170009w.f170305i)), Boolean.valueOf(this.K1));
            if (this.K1) {
                return;
            }
            this.K1 = true;
            if (com.tencent.mm.sdk.platformtools.x8.K0(this.f170009w.f170305i)) {
                i6 i6Var = this.f170009w;
                doSceneProgress(new jf4.g0(i6Var.f170297a, i6Var.f170298b, i6Var.f170299c, i6Var.f170300d, i6Var.f170301e, i6Var.f170302f, i6Var.f170303g));
            } else {
                i6 i6Var2 = this.f170009w;
                doSceneProgress(new jf4.q(i6Var2.f170305i, i6Var2.f170297a));
            }
        }
    }

    @Override // com.tencent.mm.plugin.wallet_core.ui.WalletOrderInfoUI, com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) throws Throwable {
        Orders.SimpleCashierInfo simpleCashierInfo;
        int i16;
        String str;
        List list;
        super.onCreate(bundle);
        if (eo.h.c(21)) {
            if (eo.h.c(23)) {
                getWindow().setStatusBarColor(getResources().getColor(R.color.c));
                getWindow().getDecorView().setSystemUiVisibility(8192);
            } else {
                getWindow().setStatusBarColor(getResources().getColor(R.color.c));
            }
        }
        setContentViewVisibility(4);
        this.f169991m = new HashSet();
        com.tencent.mm.wallet_core.h hVarG = com.tencent.mm.wallet_core.a.g(this);
        this.f169994p = (PayInfo) getInput().getParcelable("key_pay_info");
        this.f169992n = getInput().getString("key_trans_id");
        getInput().getInt("key_pay_type", -1);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletOrderInfoNewUI", "mTransId %s", this.f169992n);
        Orders ordersO6 = O6();
        this.f169988h = ordersO6;
        if (ordersO6 != null) {
            setContentViewVisibility(0);
            W6(this.f169988h);
            if (hVarG == null || this.f169988h == null || this.f169994p == null) {
                str = "mOrders info is Illegal!";
            } else {
                boolean zS = hVarG.s();
                com.tencent.mm.plugin.wallet_core.utils.a1.d(this, getInput(), 7);
                int i17 = getInput().getInt("key_support_bankcard", 1) == 2 ? 2 : 1;
                com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
                Object[] objArr = new Object[7];
                objArr[0] = Integer.valueOf(this.f169994p.f181649e);
                objArr[1] = Boolean.valueOf(this.f169994p.f181649e == 3);
                objArr[2] = Integer.valueOf(zS ? 1 : 2);
                str = "mOrders info is Illegal!";
                objArr[3] = Integer.valueOf((int) ((System.currentTimeMillis() - com.tencent.mm.wallet_core.model.n1.f200594a) / 1000));
                objArr[4] = Integer.valueOf((int) (this.f169988h.f169646h * 100.0d));
                objArr[5] = this.f169988h.f169649m;
                objArr[6] = Integer.valueOf(i17);
                g0Var.c(10691, objArr);
            }
            if ((!((pb0.a3) bv4.n0.c(pb0.a3.class)).Ma().w() && hVarG != null && hVarG.s()) || !nt0.w1.H()) {
                nt0.w1.N();
            }
            Orders orders = this.f169988h;
            if (orders == null || (list = orders.M) == null || ((ArrayList) list).size() <= 0) {
                com.tencent.mm.sdk.platformtools.m2.o("MicroMsg.WalletOrderInfoNewUI", str, new Object[0]);
                tw4.e1.m(getContext(), R.string.ks_, 0, new f6(this));
            } else {
                List list2 = this.f169988h.M;
                this.f169993o = list2;
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletOrderInfoNewUI", "init data commoditys size: %s", Integer.valueOf(((ArrayList) list2).size()));
                this.f169992n = ((Orders.Commodity) ((ArrayList) this.f169993o).get(0)).f169684r;
                this.f169997q = ((Orders.Commodity) ((ArrayList) this.f169993o).get(0)).f169684r;
                if (this.f169994p != null && hVarG != null) {
                    if ((hVarG.f200444c.getInt("key_pay_flag", 0) == 2) || hVarG.s()) {
                        doSceneProgress(new jf4.e0(getPayReqKey(), 21));
                    }
                }
            }
            ((cq2.j2) ((cq2.e1) bv4.n0.c(cq2.e1.class))).da(this);
        } else {
            com.tencent.mm.sdk.platformtools.m2.o("MicroMsg.WalletOrderInfoNewUI", "mOrders info is Illegal!", new Object[0]);
            tw4.e1.m(getContext(), R.string.ks_, 0, new g6(this));
        }
        initView();
        this.M1 = getProcess();
        Z6();
        PayInfo payInfo = this.f169994p;
        if (payInfo != null && payInfo.f181649e == 46) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletOrderInfoNewUI", "early send result", null);
            WalletPayResultEvent walletPayResultEvent = new WalletPayResultEvent();
            Intent intent = new Intent();
            intent.putExtras(getInput());
            Orders orders2 = this.f169988h;
            if (orders2 != null) {
                intent.putExtra("key_total_fee", orders2.f169646h);
            }
            com.tencent.mm.wallet_core.h hVar = this.M1;
            if (hVar != null) {
                i16 = -1;
                intent.putExtra("key_is_clear_failure", hVar.f200444c.getInt("key_is_clear_failure", -1));
            } else {
                i16 = -1;
            }
            r10 r10Var = walletPayResultEvent.f52306g;
            r10Var.f213969a = intent;
            r10Var.f213974f = 1;
            r10Var.f213972d = getPayReqKey();
            r10Var.f213971c = intent.getBooleanExtra("intent_pay_end", false) ? i16 : 0;
            walletPayResultEvent.e();
        }
        Orders orders3 = this.f169988h;
        if (orders3 != null && (simpleCashierInfo = orders3.f169664u1) != null && simpleCashierInfo.f169784d == 1) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletOrderInfoNewUI", "simple cashier", null);
            S6();
            return;
        }
        addSceneEndListener(1979);
        addSceneEndListener(2948);
        addSceneEndListener(2710);
        this.O1.alive();
        this.N1.alive();
        this.Q1.alive();
        this.L1 = true;
        PayInfo payInfo2 = this.f169994p;
        com.tencent.mm.wallet_core.model.a2.a(payInfo2 != null ? payInfo2.f181649e : 0, payInfo2 == null ? "" : payInfo2.f181654m, 16, "");
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, android.app.Activity
    public Dialog onCreateDialog(int i16) {
        tw4.e1.g(getContext(), getString(R.string.ksp), getResources().getStringArray(R.array.am), "", new s5(this));
        return null;
    }

    @Override // com.tencent.mm.plugin.wallet_core.ui.WalletOrderInfoUI, com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        fl5.d dVar;
        super.onDestroy();
        if (!this.P1) {
            OfflinePayResultNewEvent offlinePayResultNewEvent = new OfflinePayResultNewEvent();
            offlinePayResultNewEvent.f51903g.f212503a = "ok";
            offlinePayResultNewEvent.e();
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletOrderInfoNewUI", "do follow card bd mch", null);
        fl5.c cVar = this.G1;
        if (cVar != null && (dVar = cVar.f231580r) != null) {
            new jf4.b(dVar.f231586i, dVar.f231581d, this.I1).j().i(new v5(this));
        }
        this.O1.dead();
        this.N1.dead();
        removeSceneEndListener(1979);
        removeSceneEndListener(2948);
        removeSceneEndListener(2710);
        this.Q1.dead();
        if (WalletSuccPageAwardWidget.e(this.G1)) {
            this.H1.j();
        }
        jf4.a aVar = this.R1;
        if (aVar != null) {
            aVar.e();
        }
        jf4.c cVar2 = this.S1;
        if (cVar2 != null) {
            cVar2.e();
        }
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyUp(int i16, KeyEvent keyEvent) {
        if (i16 != 4) {
            return super.onKeyUp(i16, keyEvent);
        }
        V6();
        return true;
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletOrderInfoNewUI", "onResume, isFirstInit: %s activityPromotions: %s, isClickTinyappActivity: %s, isClickActivity: %s, recommendTinyAppInfo: %s, exposureInfo: %s", Boolean.valueOf(this.L1), this.f170017z, Boolean.valueOf(this.E1), Boolean.valueOf(this.F1), this.f170005u, this.G1);
        if (WalletSuccPageAwardWidget.e(this.G1)) {
            this.H1.k();
            return;
        }
        if (this.L1) {
            this.L1 = false;
            return;
        }
        Orders.Promotions promotions = this.f170017z;
        if (promotions == null || !this.F1) {
            if (!this.E1 || this.f170005u == null) {
                return;
            }
            doSceneProgress(new jf4.g0(this.f170005u.f169767m + "", this.f170005u.f169768n + "", this.f170005u.f169769o + "", this.f170005u.f169770p + "", getPayReqKey(), this.f169997q, this.f170005u.f169771q));
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletOrderInfoNewUI", "do query payAward, queryAwardStatusParams==null: %s %s, isCallQueryPayAward: %s", Boolean.valueOf(com.tencent.mm.sdk.platformtools.x8.K0(promotions.f169760z)), this.f170017z.f169760z, Boolean.valueOf(this.K1));
        if (this.K1) {
            return;
        }
        this.K1 = true;
        if (!com.tencent.mm.sdk.platformtools.x8.K0(this.f170017z.f169760z)) {
            doSceneProgress(new jf4.q(this.f170017z.f169760z, this.f170017z.f169749o + ""));
            return;
        }
        doSceneProgress(new jf4.g0(this.f170017z.f169749o + "", this.f170017z.f169751q + "", this.f170017z.f169752r + "", this.f170017z.f169753s + "", getPayReqKey(), this.f169997q, this.f170017z.f169757w));
    }

    @Override // com.tencent.mm.plugin.wallet_core.ui.WalletOrderInfoUI, com.tencent.mm.wallet_core.ui.WalletBaseUI
    public boolean onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        String str2;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletOrderInfoNewUI", "onSceneEnd, errType: %s, errCode: %s, scene: %s", Integer.valueOf(i16), Integer.valueOf(i17), n1Var);
        if (WalletSuccPageAwardWidget.e(this.G1)) {
            str2 = str;
            if (this.H1.l(i16, i17, str2, n1Var)) {
                return true;
            }
        } else {
            str2 = str;
        }
        boolean z16 = n1Var instanceof jf4.g0;
        HashMap map = this.f170011x;
        if (z16) {
            if (i16 == 0 && i17 == 0) {
                jf4.g0 g0Var = (jf4.g0) n1Var;
                h6 h6Var = new h6(g0Var.f279688e);
                i6 i6Var = this.f170009w;
                String str3 = g0Var.f279687d;
                if (i6Var != null || this.E1) {
                    map.put(str3, h6Var);
                    a7(false);
                    U6();
                }
            }
            this.K1 = false;
        } else {
            if (!(n1Var instanceof jf4.q)) {
                if (n1Var instanceof jf4.t) {
                    if (i16 != 0 || i17 != 0) {
                        tw4.e1.F(this, com.tencent.mm.sdk.platformtools.x8.K0(str) ? getString(R.string.l0g) : str2, null, false, new z5(this));
                        return true;
                    }
                    jf4.t tVar = (jf4.t) n1Var;
                    String str4 = tVar.f279750e;
                    Orders.Promotions promotions = this.f170017z;
                    if (promotions != null) {
                        long j16 = promotions.f169749o;
                        Orders.Promotions promotions2 = tVar.f279749d;
                        if (j16 == promotions2.f169749o) {
                            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletOrderInfoNewUI", "activityAwardState: %s", promotions);
                            this.A = str4;
                            String str5 = promotions2.f169744g;
                            a7(false);
                            U6();
                            if (!com.tencent.mm.sdk.platformtools.x8.K0(tVar.f279751f) && !"3".equals(str4)) {
                                this.X.setText(tVar.f279751f);
                            }
                        }
                    }
                    if (!"-1".equals(str4) && !"0".equals(str4) && !com.tencent.mm.sdk.platformtools.x8.K0(tVar.f279752g)) {
                        tw4.e1.E(this, tVar.f279752g, "", true);
                        return true;
                    }
                    if ("0".equals(str4)) {
                        co.a.makeText(this, !com.tencent.mm.sdk.platformtools.x8.K0(tVar.f279752g) ? tVar.f279752g : getString(R.string.kuz), 0).show();
                    }
                    return true;
                }
                if (!(n1Var instanceof jf4.n)) {
                    return false;
                }
                if (i16 != 0 || i17 != 0) {
                    tw4.e1.F(this, com.tencent.mm.sdk.platformtools.x8.K0(str) ? getString(R.string.l0g) : str2, null, false, new a6(this));
                    return true;
                }
                jf4.n nVar = (jf4.n) n1Var;
                g13 g13Var = nVar.f279729d;
                if (g13Var.f399557d == 0) {
                    String str6 = g13Var.f399559f + "";
                    Orders.Promotions promotions3 = this.f170017z;
                    if (promotions3 != null && promotions3.f169749o == nVar.f279732g) {
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletOrderInfoNewUI", "activityAwardState: %s", promotions3);
                        this.A = str6;
                        a7(false);
                        U6();
                        if (!com.tencent.mm.sdk.platformtools.x8.K0(g13Var.f399561h) && !"3".equals(str6)) {
                            this.X.setText(g13Var.f399561h);
                        }
                    }
                    if (!"-1".equals(str6) && !"0".equals(str6) && !com.tencent.mm.sdk.platformtools.x8.K0(g13Var.f399560g)) {
                        tw4.e1.E(this, g13Var.f399560g, "", true);
                        return true;
                    }
                    if ("0".equals(str6)) {
                        co.a.makeText(this, !com.tencent.mm.sdk.platformtools.x8.K0(g13Var.f399560g) ? g13Var.f399560g : getString(R.string.kuz), 0).show();
                    }
                }
                return true;
            }
            if (i16 == 0 && i17 == 0) {
                jf4.q qVar = (jf4.q) n1Var;
                e55 e55Var = qVar.f279741d;
                if (e55Var.f397954d == 0) {
                    h6 h6Var2 = new h6(e55Var);
                    i6 i6Var2 = this.f170009w;
                    String str7 = qVar.f279744g;
                    if (i6Var2 != null) {
                        map.put(str7 + "", h6Var2);
                        a7(false);
                        U6();
                    } else if (this.E1) {
                        map.put(str7 + "", h6Var2);
                        a7(false);
                        U6();
                    }
                }
            }
            this.K1 = false;
        }
        return false;
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.MMActivity
    public void setContentViewVisibility(int i16) {
        View contentView = getContentView();
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Integer.valueOf(i16));
        Collections.reverse(arrayList);
        ie0.a.d(contentView, arrayList.toArray(), "com/tencent/mm/plugin/wallet_core/ui/WalletOrderInfoNewUI", "setContentViewVisibility", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        contentView.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(contentView, "com/tencent/mm/plugin/wallet_core/ui/WalletOrderInfoNewUI", "setContentViewVisibility", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }
}
