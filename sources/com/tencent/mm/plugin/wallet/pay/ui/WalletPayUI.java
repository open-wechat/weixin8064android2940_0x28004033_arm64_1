package com.tencent.mm.plugin.wallet.pay.ui;

import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.os.Bundle;
import android.os.Parcelable;
import android.view.KeyEvent;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.live.TXLivePluginDef;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.WalletCloseProgressEvent;
import com.tencent.mm.autogen.events.WalletPayOrdersEvent;
import com.tencent.mm.autogen.events.WalletPayResultEvent;
import com.tencent.mm.autogen.events.WalletRealNameResultNotifyMoreEvent;
import com.tencent.mm.plugin.wallet_core.model.Authen;
import com.tencent.mm.plugin.wallet_core.model.Bankcard;
import com.tencent.mm.plugin.wallet_core.model.FavorPayInfo;
import com.tencent.mm.plugin.wallet_core.model.Orders;
import com.tencent.mm.plugin.wallet_core.ui.cashier.WcPayCashierDetailItemLayout;
import com.tencent.mm.plugin.wallet_core.ui.cashier.WcPayCashierDialog;
import com.tencent.mm.plugin.wallet_core.ui.n8;
import com.tencent.mm.plugin.wallet_core.utils.y1;
import com.tencent.mm.pluginsdk.wallet.PayInfo;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.c4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.y2;
import com.tencent.mm.ui.oj;
import com.tencent.mm.wallet_core.model.a2;
import com.tencent.mm.wallet_core.ui.MMScrollView;
import com.tencent.mm.wallet_core.ui.WalletBaseUI;
import com.tencent.mm.wallet_core.ui.r1;
import com.tencent.thumbplayer.tmediacodec.codec.CodecError;
import dl.r10;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import pb0.a3;

@tw4.a(7)
/* loaded from: classes10.dex */
public class WalletPayUI extends WalletBaseUI implements c {

    /* renamed from: w1, reason: collision with root package name */
    public static boolean f168692w1;

    /* renamed from: x1, reason: collision with root package name */
    public static final List f168693x1 = new ArrayList();
    public TextView A;
    public TextView B;
    public TextView C;
    public TextView D;
    public TextView E;
    public TextView F;
    public ImageView G;
    public TextView H;
    public TextView I;

    /* renamed from: J, reason: collision with root package name */
    public LinearLayout f168694J;
    public m1 K;
    public Dialog L;
    public com.tencent.mm.plugin.wallet_core.ui.i0 M;
    public d N;
    public TextView Q;
    public LinearLayout R;
    public String V;

    /* renamed from: p0, reason: collision with root package name */
    public te4.f f168705p0;

    /* renamed from: s1, reason: collision with root package name */
    public n1 f168712s1;

    /* renamed from: z, reason: collision with root package name */
    public Button f168724z;

    /* renamed from: e, reason: collision with root package name */
    public String f168695e = "MicroMsg.WalletPayUI";

    /* renamed from: f, reason: collision with root package name */
    public Orders f168696f = null;

    /* renamed from: g, reason: collision with root package name */
    public te4.f f168697g = null;

    /* renamed from: h, reason: collision with root package name */
    public int f168698h = 0;

    /* renamed from: i, reason: collision with root package name */
    public String f168699i = null;

    /* renamed from: m, reason: collision with root package name */
    public ArrayList f168701m = null;

    /* renamed from: n, reason: collision with root package name */
    public Bankcard f168702n = null;

    /* renamed from: o, reason: collision with root package name */
    public FavorPayInfo f168703o = null;

    /* renamed from: p, reason: collision with root package name */
    public com.tencent.mm.plugin.wallet_core.ui.g0 f168704p = null;

    /* renamed from: q, reason: collision with root package name */
    public boolean f168707q = false;

    /* renamed from: r, reason: collision with root package name */
    public boolean f168709r = false;

    /* renamed from: s, reason: collision with root package name */
    public boolean f168711s = false;

    /* renamed from: t, reason: collision with root package name */
    public boolean f168713t = false;

    /* renamed from: u, reason: collision with root package name */
    public String f168715u = "";

    /* renamed from: v, reason: collision with root package name */
    public PayInfo f168717v = null;

    /* renamed from: w, reason: collision with root package name */
    public boolean f168719w = false;

    /* renamed from: x, reason: collision with root package name */
    public Bundle f168720x = null;

    /* renamed from: y, reason: collision with root package name */
    public boolean f168722y = false;
    public long P = 0;
    public boolean S = true;
    public boolean T = false;
    public boolean U = false;
    public boolean W = false;
    public int X = -1;
    public boolean Y = false;
    public boolean Z = false;

    /* renamed from: x0, reason: collision with root package name */
    public ee4.a f168721x0 = null;

    /* renamed from: y0, reason: collision with root package name */
    public boolean f168723y0 = false;

    /* renamed from: l1, reason: collision with root package name */
    public boolean f168700l1 = false;

    /* renamed from: p1, reason: collision with root package name */
    public qe4.d f168706p1 = null;

    /* renamed from: q1, reason: collision with root package name */
    public int f168708q1 = 0;

    /* renamed from: r1, reason: collision with root package name */
    public final Runnable f168710r1 = new m0(this);

    /* renamed from: t1, reason: collision with root package name */
    public long f168714t1 = 0;

    /* renamed from: u1, reason: collision with root package name */
    public final IListener f168716u1 = new IListener<WalletRealNameResultNotifyMoreEvent>(com.tencent.mm.app.b0.f50648d) { // from class: com.tencent.mm.plugin.wallet.pay.ui.WalletPayUI.2
        {
            this.__eventId = 586120621;
        }

        @Override // com.tencent.mm.sdk.event.IListener
        public boolean callback(IEvent iEvent) {
            WalletRealNameResultNotifyMoreEvent walletRealNameResultNotifyMoreEvent = (WalletRealNameResultNotifyMoreEvent) iEvent;
            WalletPayUI walletPayUI = WalletPayUI.this;
            m2.j(walletPayUI.f168695e, "WalletRealNameResultNotifyMoreEvent %s", Integer.valueOf(walletRealNameResultNotifyMoreEvent.f52315g.f212275a));
            if (walletRealNameResultNotifyMoreEvent.f52315g.f212275a != -1) {
                return false;
            }
            walletPayUI.f168723y0 = true;
            walletPayUI.f168700l1 = true;
            walletPayUI.U6();
            return false;
        }
    };

    /* renamed from: v1, reason: collision with root package name */
    public boolean f168718v1 = false;

    public boolean M6() {
        PayInfo payInfo = this.f168717v;
        return (payInfo == null || payInfo.f181649e == 11) ? false : true;
    }

    public boolean N6() {
        List list;
        Orders orders = this.f168696f;
        if (orders == null || (list = orders.M) == null || ((ArrayList) list).size() < 1) {
            m2.s(this.f168695e, "mOrders info is Illegal!", null);
            te4.f fVar = this.f168697g;
            if (fVar != null && fVar.isJumpRemind()) {
                return false;
            }
            String string = getString(R.string.ks_);
            te4.f fVar2 = this.f168697g;
            if (fVar2 != null && !x8.K0(fVar2.f364169q)) {
                string = this.f168697g.f364169q;
            }
            m2.j(this.f168695e, "checkInfo() errMsg:%s", string);
            tw4.e1.s(getContext(), string, "", new u0(this));
            return false;
        }
        if (!this.f168713t || x8.K0(this.f168715u) || W6() != null) {
            return true;
        }
        te4.f fVar3 = this.f168697g;
        if (fVar3 != null && fVar3.isJumpRemind()) {
            return false;
        }
        m2.s(this.f168695e, "hy: should use given bankcard, but resolved as null. show error msg and quit", null);
        String string2 = getString(R.string.ks_);
        te4.f fVar4 = this.f168697g;
        if (fVar4 != null && !x8.K0(fVar4.f364169q)) {
            string2 = this.f168697g.f364169q;
        }
        m2.j(this.f168695e, "checkInfo() errMsg:%s", string2);
        tw4.e1.s(getContext(), string2, "", new v0(this));
        return false;
    }

    public final void O6(te4.f fVar) {
        PayInfo payInfo;
        Orders.SimpleCashierInfo simpleCashierInfo;
        PayInfo payInfo2;
        m2.j(this.f168695e, "stopRealname realnameGuideFlag %s guide_type %s", fVar.f364162g, Integer.valueOf(fVar.f364161f));
        if ("1".equals(fVar.f364162g) || "2".equals(fVar.f364162g)) {
            this.f168705p0 = fVar;
        } else {
            this.f168705p0 = null;
        }
        this.f168706p1 = fVar.f364167o;
        this.Y = true;
        Orders orders = fVar.f364159d;
        this.f168696f = orders;
        this.f168698h = orders != null ? ((ArrayList) orders.M).size() : 0;
        Orders orders2 = this.f168696f;
        Objects.toString(orders2 != null ? Integer.valueOf(orders2.f169647i) : "");
        N6();
        Orders orders3 = this.f168696f;
        if (orders3 != null && orders3.N != null) {
            com.tencent.mm.plugin.wallet_core.ui.g0 g0VarA = com.tencent.mm.plugin.wallet_core.ui.h0.INSTANCE.a(orders3);
            this.f168704p = g0VarA;
            if (g0VarA != null) {
                if (((LinkedList) g0VarA.i()).size() > 0) {
                    this.f168707q = true;
                }
                FavorPayInfo favorPayInfoG = this.f168704p.g(this.f168696f.N.f304552g);
                this.f168703o = favorPayInfoG;
                favorPayInfoG.f169635d = this.f168704p.a(favorPayInfoG.f169635d);
                String str = this.f168695e;
                String str2 = this.f168696f.N.f304552g;
                FavorPayInfo favorPayInfo = this.f168703o;
                String str3 = favorPayInfo.f169635d;
                m2.j(str, "onSceneEnd init favInfo id favorComposeId %s selectedFavorCompId %s selectedFavorCompId %s  mFavorPayInfo %s", str2, str3, str3, favorPayInfo.toString());
            }
        }
        Orders orders4 = this.f168696f;
        if (orders4 != null && this.f168701m != null && (payInfo2 = this.f168717v) != null) {
            com.tencent.mm.plugin.wallet_core.utils.a1.c(this, payInfo2, orders4, 1);
            com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
            Object[] objArr = new Object[5];
            objArr[0] = Integer.valueOf(this.f168717v.f181649e);
            objArr[1] = 0;
            objArr[2] = Integer.valueOf(me4.f1.aa().da().w() ? 2 : 1);
            objArr[3] = Integer.valueOf((int) (this.f168696f.f169646h * 100.0d));
            objArr[4] = this.f168696f.f169649m;
            g0Var.c(10690, objArr);
        }
        Orders orders5 = this.f168696f;
        if (orders5 != null && orders5.M != null) {
            LinkedList linkedList = new LinkedList();
            Iterator it = ((ArrayList) this.f168696f.M).iterator();
            while (it.hasNext()) {
                linkedList.add(((Orders.Commodity) it.next()).f169684r);
            }
            if (linkedList.size() > 0) {
                WalletPayOrdersEvent walletPayOrdersEvent = new WalletPayOrdersEvent();
                walletPayOrdersEvent.f52305g.getClass();
                walletPayOrdersEvent.e();
                ee4.a aVar = this.f168721x0;
                if (aVar != null) {
                    aVar.a(10001, (String) linkedList.get(0));
                }
            }
        }
        Orders orders6 = this.f168696f;
        if (orders6 != null && (simpleCashierInfo = orders6.f169664u1) != null && simpleCashierInfo.f169784d == 1 && !x8.K0(simpleCashierInfo.f169786f)) {
            this.f168713t = true;
            this.f168715u = this.f168696f.f169664u1.f169786f;
        }
        this.f168701m = me4.f1.aa().da().a(M6());
        if (x8.K0(this.f168715u)) {
            this.f168702n = me4.f1.aa().da().k(null, null, M6(), false);
        } else {
            this.f168702n = W6();
        }
        String stringExtra = getIntent().getStringExtra("key_is_use_default_card");
        if (stringExtra == null) {
            stringExtra = "";
        }
        if (!x8.K0(stringExtra)) {
            this.f168702n = X6(stringExtra);
        }
        this.f168724z.setClickable(true);
        if (x8.K0(((a3) bv4.n0.c(a3.class)).Ma().f345183u)) {
            this.H.setVisibility(8);
            this.H.setText("");
        } else {
            this.H.setVisibility(0);
            this.H.setText(((a3) bv4.n0.c(a3.class)).Ma().f345183u);
        }
        Orders orders7 = this.f168696f;
        if (orders7 != null && this.f168701m != null && (payInfo = this.f168717v) != null) {
            com.tencent.mm.plugin.wallet_core.utils.a1.c(this, payInfo, orders7, 1);
            com.tencent.mm.plugin.report.service.g0 g0Var2 = com.tencent.mm.plugin.report.service.g0.INSTANCE;
            Object[] objArr2 = new Object[5];
            objArr2[0] = Integer.valueOf(this.f168717v.f181649e);
            objArr2[1] = 0;
            objArr2[2] = Integer.valueOf(me4.f1.aa().da().w() ? 2 : 1);
            objArr2[3] = Integer.valueOf((int) (this.f168696f.f169646h * 100.0d));
            objArr2[4] = this.f168696f.f169649m;
            g0Var2.c(10690, objArr2);
        }
        if (this.T) {
            Z6(0, false);
        }
        long j16 = Y6().f181662u == null ? 0L : Y6().f181662u.getLong("wallet_pay_key_check_time");
        if (j16 > 0) {
            com.tencent.mm.plugin.report.service.g0 g0Var3 = com.tencent.mm.plugin.report.service.g0.INSTANCE;
            g0Var3.idkeyStat(641L, 4L, 1L, true);
            g0Var3.idkeyStat(641L, 5L, System.currentTimeMillis() - j16, true);
        }
        if (this.f168714t1 > 0) {
            com.tencent.mm.plugin.report.service.g0 g0Var4 = com.tencent.mm.plugin.report.service.g0.INSTANCE;
            g0Var4.idkeyStat(641L, 7L, 1L, true);
            g0Var4.idkeyStat(641L, 8L, System.currentTimeMillis() - this.f168714t1, true);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x00bf A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:21:0x00e2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void P6(boolean r17) {
        /*
            Method dump skipped, instructions count: 553
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.wallet.pay.ui.WalletPayUI.P6(boolean):void");
    }

    public void Q6() {
        Bundle extras = getIntent().getExtras();
        extras.putInt("key_pay_flag", me4.f1.aa().da().w() ? 2 : 1);
        extras.putParcelable("key_orders", this.f168696f);
        extras.putParcelable("key_pay_info", this.f168717v);
        extras.putParcelable("key_favor_pay_info", this.f168703o);
        i7(extras);
    }

    @Override // com.tencent.mm.plugin.wallet.pay.ui.c
    public void R0(boolean z16, String str, String str2) {
        m2.j(this.f168695e, "onGenFinish callback", null);
        if (!z16) {
            m2.e(this.f168695e, "onGenFinish callback, result.isSuccess is false", null);
            T6(false);
            com.tencent.mm.plugin.wallet_core.utils.a1.e();
        } else {
            m2.j(this.f168695e, "onGenFinish callback, result.isSuccess is true", null);
            PayInfo payInfo = this.f168717v;
            payInfo.A = str;
            payInfo.B = str2;
            T6(false);
            com.tencent.mm.plugin.wallet_core.utils.a1.e();
        }
    }

    public final boolean R6(te4.f fVar) {
        if (!"1".equals(fVar.f364162g)) {
            if ("2".equals(fVar.f364162g)) {
                m2.j(this.f168695e, "need upload credit", null);
                qf4.q.h(this, fVar.f364163h, fVar.f364166n, fVar.f364164i, fVar.f364165m, isTransparent(), null);
                return true;
            }
            m2.j(this.f168695e, "realnameGuideFlag =  " + fVar.f364162g, null);
            return false;
        }
        m2.j(this.f168695e, "need realname verify", null);
        this.U = true;
        Bundle bundle = new Bundle();
        bundle.putString("realname_verify_process_jump_activity", ".pay.ui.WalletPayUI");
        bundle.putString("realname_verify_process_jump_plugin", "wallet");
        String str = fVar.f364163h;
        String str2 = fVar.f364164i;
        String str3 = fVar.f364165m;
        boolean zIsTransparent = isTransparent();
        PayInfo payInfo = this.f168717v;
        return qf4.q.g(this, str, 0, str2, str3, bundle, zIsTransparent, null, null, payInfo != null ? payInfo.f181649e : 0, 2);
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0069  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void S6() {
        /*
            Method dump skipped, instructions count: 496
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.wallet.pay.ui.WalletPayUI.S6():void");
    }

    public void T6(boolean z16) {
        Bundle bundle;
        re4.b bVarA = qe4.a.a(V6(), this.f168696f, z16);
        if (this.f168696f != null) {
            Bundle bundle2 = new Bundle();
            bundle2.putString("key_reqKey", this.f168696f.f169643e);
            List list = this.f168696f.M;
            if (list != null && ((ArrayList) list).size() > 0) {
                bundle2.putString("key_TransId", ((Orders.Commodity) ((ArrayList) this.f168696f.M).get(0)).f169684r);
            }
            bundle2.putLong("key_SessionId", this.P);
            bVarA.setProcessName("PayProcess");
            bVarA.setProcessBundle(bundle2);
        }
        PayInfo payInfo = this.f168717v;
        if (payInfo != null) {
            int i16 = payInfo.f181649e;
            if (i16 == 6 && payInfo.f181650f == 100) {
                bVarA.setScene(100);
            } else {
                bVarA.setScene(i16);
            }
        }
        doSceneProgress(bVarA);
        PayInfo payInfo2 = this.f168717v;
        if (payInfo2 == null || 8 != payInfo2.f181649e || (bundle = payInfo2.f181662u) == null) {
            return;
        }
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(13956, 2, Long.valueOf(System.currentTimeMillis() - bundle.getLong("extinfo_key_9")));
    }

    public void U6() {
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(11850, 2, Integer.valueOf(this.f168717v.f181649e));
        PayInfo payInfo = this.f168717v;
        int i16 = payInfo.f181649e == 11 ? 3 : 2;
        com.tencent.mm.wallet_core.model.d1 aVar = null;
        if (payInfo == null || x8.K0(payInfo.f181654m)) {
            m2.j("MicroMsg.CgiManager", "no payInfo or reqKey", null);
        } else {
            String str = payInfo.f181654m;
            m2.j("MicroMsg.CgiManager", "qrorderinfo reqKey: %s", str);
            m2.j("MicroMsg.CgiManager", "qrorderinfo go new split cgi", null);
            aVar = str.startsWith("sns_aa_") ? new te4.a(payInfo, i16) : str.startsWith("sns_tf_") ? new te4.j(payInfo, i16) : str.startsWith("sns_ff_") ? new te4.c(payInfo, i16) : str.startsWith("ts_") ? new te4.d(payInfo, i16) : str.startsWith("sns_") ? new te4.h(payInfo, i16) : str.startsWith("offline_") ? new te4.e(payInfo, i16) : str.startsWith("up_") ? new te4.k(payInfo, i16) : str.startsWith("seb_ff_") ? new te4.g(payInfo, i16) : str.startsWith("tax_") ? new te4.i(payInfo, i16) : str.startsWith("dc_") ? new te4.b(payInfo, i16) : new te4.f(payInfo, i16);
        }
        if (aVar != null) {
            aVar.setProcessName("PayProcess");
            aVar.setProcessSessionId(this.P);
            PayInfo payInfo2 = this.f168717v;
            int i17 = payInfo2.f181649e;
            if (i17 == 6 && payInfo2.f181650f == 100) {
                aVar.setScene(100);
            } else {
                aVar.setScene(i17);
            }
            doSceneProgress(aVar, true, this.f168717v.f181653i);
        }
    }

    public Authen V6() {
        com.tencent.mm.plugin.wallet_core.ui.g0 g0Var;
        Authen authen = new Authen();
        if (a7()) {
            authen.f169523d = 3;
        } else {
            authen.f169523d = 6;
        }
        if (!x8.K0(this.f168699i)) {
            authen.f169525f = this.f168699i;
        }
        Bankcard bankcard = this.f168702n;
        if (bankcard != null) {
            authen.f169527h = bankcard.field_bindSerial;
            authen.f169526g = bankcard.field_bankcardType;
        }
        if (this.f168703o != null && (g0Var = this.f168704p) != null) {
            Map map = g0Var.f170248b;
            if (map != null && ((HashMap) map).size() > 0) {
                FavorPayInfo favorPayInfo = this.f168703o;
                authen.H = favorPayInfo.f169635d;
                authen.G = favorPayInfo.f169638g;
            }
        }
        authen.f169538v = this.f168717v;
        return authen;
    }

    public final Bankcard W6() {
        ArrayList arrayListA = me4.f1.aa().da().a(true);
        if (arrayListA.size() != 0) {
            Iterator it = arrayListA.iterator();
            while (it.hasNext()) {
                Bankcard bankcard = (Bankcard) it.next();
                String str = this.f168715u;
                boolean z16 = x8.f182599a;
                if (str == null) {
                    str = "";
                }
                if (str.equals(bankcard.field_bindSerial)) {
                    m2.j(this.f168695e, "hy: get given bankcard", null);
                    return bankcard;
                }
            }
        }
        return null;
    }

    public final Bankcard X6(String str) {
        ArrayList arrayListA = me4.f1.aa().da().a(true);
        if (arrayListA.size() != 0) {
            Iterator it = arrayListA.iterator();
            while (it.hasNext()) {
                Bankcard bankcard = (Bankcard) it.next();
                boolean z16 = x8.f182599a;
                if ((str == null ? "" : str).equals(bankcard.field_bindSerial)) {
                    m2.j(this.f168695e, "hy: get given bankcard", null);
                    return bankcard;
                }
            }
        }
        return null;
    }

    public PayInfo Y6() {
        if (this.f168717v == null) {
            this.f168717v = (PayInfo) getIntent().getParcelableExtra("key_pay_info");
        }
        return this.f168717v;
    }

    public void Z6(int i16, boolean z16) {
        com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
        g0Var.c(13958, 2);
        g0Var.c(13955, 4);
        PayInfo payInfo = this.f168717v;
        a2.a(payInfo == null ? 0 : payInfo.f181649e, payInfo == null ? "" : payInfo.f181654m, 11, "");
        Bundle input = getInput();
        input.putInt("key_main_bankcard_state", i16);
        input.putParcelable("key_orders", this.f168696f);
        input.putParcelable("key_pay_info", this.f168717v);
        input.putParcelable("key_authen", V6());
        input.putString("key_pwd1", this.f168699i);
        input.putInt("key_pay_flag", 3);
        input.putInt("key_err_code", TXLivePluginDef.ErrorCode.CODE_VALUEISNULL);
        input.putParcelable("key_favor_pay_info", this.f168703o);
        input.putBoolean("key_is_filter_bank_type", z16);
        Bankcard bankcard = this.f168702n;
        if (bankcard != null) {
            input.putString("key_is_cur_bankcard_bind_serial", bankcard.field_bindSerial);
        }
        i7(input);
    }

    public boolean a7() {
        Orders orders;
        Bankcard bankcard = this.f168702n;
        if (bankcard != null && (orders = this.f168696f) != null && orders.f169647i == 3) {
            return bankcard.G0();
        }
        Orders orders2 = this.f168696f;
        if (orders2 != null) {
            int i16 = orders2.f169647i;
            ht4.e0 e0Var = Bankcard.f169543t3;
            if (!((i16 & 2) > 0)) {
                return true;
            }
        }
        return false;
    }

    public final boolean b7() {
        Bundle extras = getIntent().getExtras();
        if (extras == null || !extras.containsKey("intent_pay_end")) {
            if (extras != null && extras.getBoolean("key_is_realname_verify_process")) {
                return extras.getInt("realname_verify_process_ret", 0) == -1;
            }
            m2.j(this.f168695e, "hy: pay not end", null);
            return false;
        }
        m2.j(this.f168695e, "hy: pay end. finish the activity", null);
        if (extras.getBoolean("intent_pay_end", false)) {
            extras.getInt("intent_pay_end_errcode");
            extras.getString("intent_pay_app_url");
            extras.getBoolean("intent_pay_end", false);
            h7(-1, getIntent());
            this.f168709r = true;
        } else {
            h7(0, getIntent());
            this.f168709r = false;
        }
        return true;
    }

    public void c7(int i16) {
        this.f168708q1 = i16;
        String str = this.f168695e;
        Integer numValueOf = Integer.valueOf(i16);
        boolean z16 = x8.f182599a;
        m2.j(str, "markForceFinish errorType %s %s", numValueOf, c4.b(true));
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI
    public boolean checkProcLife() {
        return false;
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI
    public void cleanUiData(int i16) throws Resources.NotFoundException {
        if (i16 == 0) {
            if (isTransparent()) {
                finish();
            }
        } else if (i16 == 1) {
            f7(false);
        }
    }

    public final boolean d7() {
        Orders orders;
        int iIntValue = ((Integer) rg0.j1.u().d().m(y2.USERINFO_FORCE_USE_NEW_CASHIER_INT_SYNC, 0)).intValue();
        if (vs4.c.a()) {
            iIntValue = 1;
        } else {
            String str = com.tencent.mm.sdk.platformtools.z.f182616a;
        }
        return iIntValue == 1 || ((orders = this.f168696f) != null && orders.f169662t1 == 1);
    }

    public void e7(boolean z16, int i16, String str) {
        me4.f1.aa().da().w();
        if (!z16) {
            Q6();
            return;
        }
        if (x8.K0(str)) {
            str = Bankcard.D0(this, i16);
        }
        tw4.e1.z(this, str, "", getString(R.string.f49328kv1), getString(R.string.f46319sg), new l0(this), new n0(this));
    }

    /* JADX WARN: Failed to analyze thrown exceptions
    java.util.ConcurrentModificationException
    	at java.base/java.util.ArrayList$Itr.checkForComodification(ArrayList.java:1095)
    	at java.base/java.util.ArrayList$Itr.next(ArrayList.java:1049)
    	at jadx.core.dex.visitors.MethodThrowsVisitor.processInstructions(MethodThrowsVisitor.java:131)
    	at jadx.core.dex.visitors.MethodThrowsVisitor.visit(MethodThrowsVisitor.java:69)
    	at jadx.core.dex.visitors.MethodThrowsVisitor.checkInsn(MethodThrowsVisitor.java:179)
    	at jadx.core.dex.visitors.MethodThrowsVisitor.processInstructions(MethodThrowsVisitor.java:132)
    	at jadx.core.dex.visitors.MethodThrowsVisitor.visit(MethodThrowsVisitor.java:69)
    	at jadx.core.dex.visitors.MethodThrowsVisitor.checkInsn(MethodThrowsVisitor.java:179)
    	at jadx.core.dex.visitors.MethodThrowsVisitor.processInstructions(MethodThrowsVisitor.java:132)
    	at jadx.core.dex.visitors.MethodThrowsVisitor.visit(MethodThrowsVisitor.java:69)
     */
    public void f7(boolean z16) throws Resources.NotFoundException {
        me4.b bVar;
        if (N6()) {
            this.f168718v1 = false;
            String str = this.f168695e;
            boolean z17 = x8.f182599a;
            m2.j(str, "pay with old bankcard! from statck %s", c4.b(true));
            PayInfo payInfo = this.f168717v;
            a2.a(payInfo == null ? 0 : payInfo.f181649e, payInfo == null ? "" : payInfo.f181654m, 8, "");
            if (this.L != null) {
                m2.s(this.f168695e, "close previous cashier dialog", null);
                this.L.dismiss();
            }
            this.f168718v1 = false;
            if (!d7()) {
                n8 n8VarV = n8.v(this, !this.f168713t, this.f168696f, this.f168703o, this.f168702n, this.f168717v, this.V, new i0(this), new j0(this), new k0(this));
                this.L = n8VarV;
                this.M = n8VarV;
                return;
            }
            WcPayCashierDialog wcPayCashierDialog = new WcPayCashierDialog(getContext());
            this.L = wcPayCashierDialog;
            PayInfo payInfo2 = this.f168717v;
            Orders orders = this.f168696f;
            FavorPayInfo favorPayInfo = this.f168703o;
            Bankcard bankcard = this.f168702n;
            boolean z18 = !this.f168713t;
            m2.j("MicroMsg.WcPayCashierDialog", "set view data: %s, %s, %s", Boolean.valueOf(z18), Boolean.valueOf(z16), bankcard);
            wcPayCashierDialog.L = payInfo2;
            wcPayCashierDialog.M = orders;
            wcPayCashierDialog.N = favorPayInfo;
            if (!z16) {
                wcPayCashierDialog.P = bankcard;
            }
            wcPayCashierDialog.R = z18;
            wcPayCashierDialog.V = "";
            wcPayCashierDialog.p();
            wcPayCashierDialog.t();
            wcPayCashierDialog.q();
            if (wcPayCashierDialog.S && (bVar = wcPayCashierDialog.M.N.f304565w) != null && bVar.f304477e == 1) {
                wcPayCashierDialog.f170182t.setUrl(bVar.f304484o);
                wcPayCashierDialog.f170183u.setText(bVar.f304479g);
                if (!x8.K0(bVar.f304480h)) {
                    wcPayCashierDialog.f170183u.setTextColor(y1.b(bVar.f304480h, true));
                }
                wcPayCashierDialog.f170185w.setText(bVar.f304481i);
                if (!x8.K0(bVar.f304482m)) {
                    wcPayCashierDialog.f170185w.setTextColor(y1.b(bVar.f304482m, true));
                }
                wcPayCashierDialog.f170185w.setOnClickListener(new vf4.t(wcPayCashierDialog, bVar));
                wcPayCashierDialog.y(0);
            } else {
                wcPayCashierDialog.y(8);
            }
            wcPayCashierDialog.o();
            wcPayCashierDialog.w();
            if (wcPayCashierDialog.U) {
                m2.j("MicroMsg.WcPayCashierDialog", "don't show foreign currency", null);
                WcPayCashierDetailItemLayout wcPayCashierDetailItemLayout = wcPayCashierDialog.D;
                if (wcPayCashierDetailItemLayout != null) {
                    wcPayCashierDialog.f170175n.removeView(wcPayCashierDetailItemLayout);
                    wcPayCashierDialog.D = null;
                }
            } else if (!x8.K0(wcPayCashierDialog.M.f169648l1) && !x8.K0(wcPayCashierDialog.M.f169654p1)) {
                WcPayCashierDetailItemLayout wcPayCashierDetailItemLayout2 = new WcPayCashierDetailItemLayout(wcPayCashierDialog.getContext());
                wcPayCashierDialog.D = wcPayCashierDetailItemLayout2;
                wcPayCashierDialog.f170175n.addView(wcPayCashierDetailItemLayout2, 0);
                wcPayCashierDialog.D.f170160e.setVisibility(8);
                wcPayCashierDialog.D.f170162g.setVisibility(8);
                wcPayCashierDialog.D.f170159d.setText(R.string.l3t);
                wcPayCashierDialog.D.a();
                if (!wcPayCashierDialog.M.f169648l1.equals("CNY") || x8.K0(wcPayCashierDialog.M.f169670y0)) {
                    StringBuilder sb6 = new StringBuilder(wcPayCashierDialog.M.f169654p1);
                    sb6.append(wcPayCashierDialog.M.f169670y0);
                    wcPayCashierDialog.D.f170161f.setText(sb6);
                } else {
                    StringBuilder sb7 = new StringBuilder(wcPayCashierDialog.M.f169654p1);
                    sb7.append(wcPayCashierDialog.M.f169670y0);
                    if (!x8.K0(wcPayCashierDialog.M.f169658r1) && !x8.K0(wcPayCashierDialog.M.f169660s1)) {
                        Orders orders2 = wcPayCashierDialog.M;
                        sb7.append(String.format("(%s%s)", orders2.f169660s1, orders2.f169656q1));
                    }
                    wcPayCashierDialog.D.f170161f.setText(sb7);
                }
            }
            wcPayCashierDialog.u(wcPayCashierDialog.M.field_infos);
            wcPayCashierDialog.v();
            wcPayCashierDialog.x();
            wcPayCashierDialog.g();
            if (z16) {
                wcPayCashierDialog.setOnShowListener(new vf4.m(wcPayCashierDialog));
            }
            wcPayCashierDialog.f170178p0 = new h0(this);
            wcPayCashierDialog.show();
            addDialog(wcPayCashierDialog);
        }
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void finish() {
        String str = this.f168695e;
        Integer numValueOf = Integer.valueOf(hashCode());
        boolean z16 = x8.f182599a;
        m2.j(str, "finish %s %s mPayResultType:%s", numValueOf, c4.b(true), Integer.valueOf(this.mPayResultType));
        cancelQRPay();
        Orders orders = this.f168696f;
        if (orders != null && !((ArrayList) orders.M).isEmpty()) {
            getIntent().putExtra("key_trans_id", ((Orders.Commodity) ((ArrayList) this.f168696f.M).get(0)).f169684r);
        }
        if (this.f168717v != null) {
            getIntent().putExtra("key_reqKey", this.f168717v.f181654m);
        }
        if (this.f168709r) {
            if (this.f168696f != null) {
                getIntent().putExtra("key_total_fee", this.f168696f.f169646h);
            }
            getIntent().putExtra("key_pay_reslut_type", 1);
            h7(-1, getIntent());
            setResult(-1, getIntent());
        } else {
            PayInfo payInfo = this.f168717v;
            if (payInfo != null && payInfo.f181649e == 8 && this.f168696f != null) {
                payInfo.K = 0;
                doSceneProgress(qe4.a.a(V6(), this.f168696f, true), false);
                Bundle bundle = this.f168717v.f181662u;
                if (bundle != null) {
                    com.tencent.mm.plugin.report.service.g0.INSTANCE.c(13956, 3, Long.valueOf(System.currentTimeMillis() - bundle.getLong("extinfo_key_9")));
                }
            }
            h7(0, getIntent());
            getIntent().putExtra("key_pay_reslut_type", this.mPayResultType);
            int i16 = this.f168708q1;
            if (i16 == 1) {
                getIntent().putExtra("key_pay_reslut_type", 1000);
            } else if (i16 == 2) {
                getIntent().putExtra("key_pay_reslut_type", 1001);
            }
            setResult(0, getIntent());
            if (me4.f1.aa().da().y()) {
                PayInfo payInfo2 = this.f168717v;
                a2.a(payInfo2 != null ? payInfo2.f181649e : 0, payInfo2 == null ? "" : payInfo2.f181654m, 18, "");
            } else if (me4.f1.aa().da().x()) {
                PayInfo payInfo3 = this.f168717v;
                a2.a(payInfo3 != null ? payInfo3.f181649e : 0, payInfo3 == null ? "" : payInfo3.f181654m, 4, "");
            } else {
                PayInfo payInfo4 = this.f168717v;
                a2.a(payInfo4 != null ? payInfo4.f181649e : 0, payInfo4 == null ? "" : payInfo4.f181654m, 7, "");
            }
            Iterator it = ((ArrayList) com.tencent.mm.wallet_core.a.f("PayProcess")).iterator();
            while (it.hasNext()) {
                com.tencent.mm.wallet_core.h hVar = (com.tencent.mm.wallet_core.h) it.next();
                hVar.a("specEndProcessWithoutFinish");
                Bundle bundle2 = hVar.f200444c;
                if (bundle2 != null) {
                    bundle2.clear();
                }
                com.tencent.mm.wallet_core.a.i(hVar.getClass().hashCode());
                hVar.x();
            }
        }
        com.tencent.mm.wallet_core.h process = getProcess();
        if (process != null) {
            WeakReference weakReference = process.f200443b;
            if (this == (weakReference != null ? (Context) weakReference.get() : null)) {
                m2.j(this.f168695e, "remove process end callback to prevent ui leak", null);
                process.f200442a = null;
                process.f200443b = null;
            }
        }
        super.finish();
    }

    public void g7(boolean z16, int i16, String str) throws Resources.NotFoundException {
        if (z16) {
            if (x8.K0(str)) {
                str = Bankcard.D0(this, i16);
            }
            tw4.e1.z(this, str, "", getString(R.string.kvg), getString(R.string.f46319sg), new o0(this, i16), new p0(this));
        } else if (d7()) {
            f7(true);
        } else {
            Z6(i16, false);
        }
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI
    public boolean getCancelable() {
        return false;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getForceOrientation() {
        return 1;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.d7u;
    }

    public final void h7(int i16, Intent intent) {
        Orders orders;
        PayInfo payInfo = this.f168717v;
        if (payInfo != null && payInfo.f181649e == 46 && (orders = this.f168696f) != null) {
            intent.putExtra("key_total_fee", orders.f169646h);
            m2.j(this.f168695e, "sentCancelEvent set fee:%s", Double.valueOf(this.f168696f.f169646h));
        }
        WalletPayResultEvent walletPayResultEvent = new WalletPayResultEvent();
        r10 r10Var = walletPayResultEvent.f52306g;
        r10Var.f213969a = intent;
        int i17 = this.f168708q1;
        if (i17 == 1) {
            r10Var.f213970b = 1000;
        } else if (i17 == 2) {
            r10Var.f213970b = 1001;
        }
        r10Var.f213971c = i16;
        PayInfo payInfo2 = this.f168717v;
        r10Var.f213972d = payInfo2 == null ? "" : payInfo2.f181654m;
        r10Var.f213974f = 1;
        if (payInfo2 != null && i16 == 0) {
            se4.b.a(payInfo2.f181654m, payInfo2.f181649e, payInfo2.f181651g);
        }
        walletPayResultEvent.e();
    }

    public void i7(Bundle bundle) {
        this.f168711s = true;
        Orders orders = this.f168696f;
        if (orders != null) {
            bundle.putInt("key_support_bankcard", orders.f169647i);
            bundle.putString("key_reqKey", this.f168696f.f169643e);
            List list = this.f168696f.M;
            if (list != null && ((ArrayList) list).size() > 0) {
                bundle.putString("key_TransId", ((Orders.Commodity) ((ArrayList) this.f168696f.M).get(0)).f169684r);
            }
            bundle.putLong("key_SessionId", this.P);
        }
        PayInfo payInfo = this.f168717v;
        if (payInfo != null) {
            bundle.putInt("key_scene", payInfo.f181649e);
        }
        bundle.putBoolean("key_is_oversea", true ^ a7());
        bundle.putInt("is_deduct_open", this.X);
        com.tencent.mm.wallet_core.a.j(this, pe4.u.class, bundle, new a1(this));
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() {
        oj.h0(getWindow());
        MMScrollView mMScrollView = (MMScrollView) findViewById(R.id.f43808pf3);
        mMScrollView.a(mMScrollView, mMScrollView);
        Button button = (Button) findViewById(R.id.pei);
        this.f168724z = button;
        button.setClickable(false);
        this.f168724z.setEnabled(false);
        this.A = (TextView) findViewById(R.id.pe8);
        this.B = (TextView) findViewById(R.id.pe7);
        this.D = (TextView) findViewById(R.id.pdo);
        this.I = (TextView) findViewById(R.id.pdk);
        this.C = (TextView) findViewById(R.id.pdw);
        this.H = (TextView) findViewById(R.id.pee);
        this.C.getPaint().setFlags(16);
        this.E = (TextView) findViewById(R.id.pej);
        TextView textView = (TextView) findViewById(R.id.pef);
        this.F = textView;
        textView.setOnClickListener(new c1(this));
        ImageView imageView = (ImageView) findViewById(R.id.pdh);
        this.G = imageView;
        imageView.setOnClickListener(new d1(this));
        this.f168694J = (LinearLayout) findViewById(R.id.pdt);
        this.K = new m1(this);
        this.f168724z.setOnClickListener(new e1(this));
        this.f168724z.setText(R.string.kuy);
        this.Q = (TextView) findViewById(R.id.ksn);
        this.R = (LinearLayout) findViewById(R.id.ksm);
        m7();
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI
    public boolean isTransparent() {
        Bankcard bankcard;
        if (!this.Y) {
            m2.j(this.f168695e, "get isTransparent5", null);
            return true;
        }
        String str = this.f168695e;
        Object[] objArr = new Object[2];
        objArr[0] = Boolean.valueOf(Y6() == null || !Y6().f181652h);
        boolean z16 = x8.f182599a;
        objArr[1] = c4.b(true);
        m2.j(str, "case 1 %s,  stack %s", objArr);
        me4.f1.aa().da().w();
        ArrayList arrayList = this.f168701m;
        if (arrayList != null) {
            arrayList.size();
        }
        Bankcard bankcard2 = this.f168702n;
        if (bankcard2 != null) {
            String str2 = bankcard2.field_forbidWord;
        }
        if (Y6() == null || !Y6().f181652h) {
            m2.j(this.f168695e, "get isTransparent1", null);
            return false;
        }
        int i16 = this.f168717v.f181649e;
        if (i16 == 45 || i16 == 52) {
            m2.j(this.f168695e, "lqt must be transparent", null);
            return true;
        }
        if (!me4.f1.aa().da().w()) {
            m2.j(this.f168695e, "get isTransparent2", null);
            return false;
        }
        ArrayList arrayList2 = this.f168701m;
        if (arrayList2 == null || (arrayList2.size() != 0 && ((bankcard = this.f168702n) == null || x8.K0(bankcard.field_forbidWord)))) {
            m2.j(this.f168695e, "get isTransparent4", null);
            return true;
        }
        String str3 = this.f168695e;
        Object[] objArr2 = new Object[2];
        ArrayList arrayList3 = this.f168701m;
        objArr2[0] = Boolean.valueOf(arrayList3 != null && arrayList3.size() == 0);
        Bankcard bankcard3 = this.f168702n;
        objArr2[1] = Boolean.valueOf((bankcard3 == null || x8.K0(bankcard3.field_forbidWord)) ? false : true);
        m2.j(str3, "get isTransparent3 1 %s 2 %s", objArr2);
        return false;
    }

    public void j7() {
        String string;
        boolean z16;
        boolean z17;
        double d16;
        me4.l0 l0VarF = this.f168704p.f(this.f168703o.f169635d);
        List listI = this.f168704p.i();
        me4.j0 j0Var = this.f168704p.f170247a;
        if (l0VarF != null) {
            d16 = l0VarF.f304575m;
            if (d16 > 0.0d) {
                string = l0VarF.f304577o;
                z17 = true;
                if (x8.K0(l0VarF.f304578p)) {
                    z16 = false;
                } else {
                    string = string + "," + l0VarF.f304578p;
                    z16 = true;
                }
            } else {
                string = "";
                z16 = false;
                z17 = false;
            }
        } else {
            string = "";
            z16 = false;
            z17 = false;
            d16 = 0.0d;
        }
        if (!z17 && ((LinkedList) listI).size() > 0) {
            StringBuilder sb6 = new StringBuilder();
            sb6.append(string);
            sb6.append(z16 ? "," : "");
            sb6.append(getContext().getString(R.string.kwr));
            string = sb6.toString();
        }
        if (d16 <= 0.0d || j0Var == null || j0Var.f304555m != 0) {
            this.A.setText(r1.o(this.f168696f.f169646h));
            this.D.setText(r1.l(this.f168696f.f169649m));
            this.C.setVisibility(8);
        } else {
            if (l0VarF != null) {
                this.A.setText(r1.o(l0VarF.f304574i));
            }
            this.D.setText(r1.l(this.f168696f.f169649m));
            TextView textView = this.C;
            Orders orders = this.f168696f;
            textView.setText(r1.n(orders.f169646h, orders.f169649m));
            this.C.setVisibility(0);
        }
        if (x8.K0(string)) {
            return;
        }
        this.I.setText(string);
    }

    public final void k7() {
        if (this.S) {
            this.f168724z.setOnClickListener(new c0(this));
        } else {
            this.f168724z.setOnClickListener(new d0(this));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x01ed  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void l7() {
        /*
            Method dump skipped, instructions count: 892
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.wallet.pay.ui.WalletPayUI.l7():void");
    }

    public void m7() {
        List list;
        Orders orders = this.f168696f;
        if (orders != null && (list = orders.M) != null && ((ArrayList) list).size() > 0) {
            this.A.setText(r1.o(this.f168696f.f169646h));
            this.D.setText(r1.l(this.f168696f.f169649m));
            this.K.a();
            if (((ArrayList) this.f168696f.M).size() > 1) {
                this.G.setVisibility(0);
                this.B.setText(getString(R.string.f49332kw0, ((Orders.Commodity) ((ArrayList) this.f168696f.M).get(0)).f169677h, ((ArrayList) this.f168696f.M).size() + ""));
            } else {
                this.B.setText(((Orders.Commodity) ((ArrayList) this.f168696f.M).get(0)).f169677h);
                this.G.setVisibility(8);
            }
            this.f168719w = false;
            int i16 = this.f168696f.f169652p;
        }
        PayInfo payInfo = this.f168717v;
        if (payInfo != null && payInfo.f181649e == 48) {
            this.B.setText(R.string.hox);
        }
        this.E.setVisibility(8);
        this.F.setVisibility(8);
        this.Q.setVisibility(8);
        this.R.setVisibility(8);
        this.f168724z.setText(R.string.kuy);
        Bankcard bankcard = this.f168702n;
        if (bankcard == null || !bankcard.E0()) {
            if (me4.f1.aa().da().y()) {
                l7();
            }
        } else if (!x8.K0(this.f168702n.field_forbidWord)) {
            this.E.setText(this.f168702n.field_forbidWord);
            this.E.setVisibility(4);
            this.F.setVisibility(8);
            if (me4.f1.aa().da().x()) {
                l7();
            }
        } else if (me4.f1.aa().da().x()) {
            l7();
        }
        boolean z16 = me4.f1.aa().da().x() || me4.f1.aa().da().y();
        LinearLayout linearLayout = (LinearLayout) findViewById(R.id.pdl);
        if (!z16 || this.f168703o == null || this.f168704p == null || !this.f168707q || this.f168696f == null) {
            linearLayout.setVisibility(8);
        } else {
            j7();
            this.I.setOnClickListener(new j1(this));
            linearLayout.setVisibility(0);
        }
        if (this.f168696f == null || this.f168701m == null || this.f168717v == null) {
            this.f168724z.setClickable(false);
            this.f168724z.setEnabled(false);
        } else {
            this.f168724z.setClickable(true);
            this.f168724z.setEnabled(true);
        }
        if (this.f168696f == null) {
            this.F.setVisibility(8);
        }
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI
    public boolean needConfirmFinish() {
        return true;
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) throws ClassNotFoundException {
        Orders.DeductInfo deductInfo;
        m2.j(this.f168695e, "onAcvityResult requestCode:" + i16 + ", resultCode:" + i17, null);
        if (i16 != 0) {
            if (i16 != 1) {
                return;
            }
            this.L.dismiss();
            this.f168722y = false;
            U6();
            return;
        }
        if (i17 == -1) {
            if (intent != null) {
                int intExtra = intent.getIntExtra("auto_deduct_flag", -1);
                this.X = intExtra;
                Orders orders = this.f168696f;
                if (orders != null && (deductInfo = orders.S) != null) {
                    deductInfo.f169695f = intExtra;
                }
                PayInfo payInfoY6 = Y6();
                int i18 = this.X;
                payInfoY6.H = i18;
                if (i18 == 1) {
                    Y6().I = intent.getStringExtra("deduct_bank_type");
                    Y6().f181647J = intent.getStringExtra("deduct_bind_serial");
                }
            }
            this.W = true;
            onProgressFinish();
        } else {
            finish();
        }
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(13958, 3);
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0174  */
    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onCreate(android.os.Bundle r25) {
        /*
            Method dump skipped, instructions count: 539
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.wallet.pay.ui.WalletPayUI.onCreate(android.os.Bundle):void");
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        d dVar = this.N;
        if (dVar != null) {
            dVar.a();
            d dVar2 = this.N;
            dVar2.f168739c = null;
            dVar2.f168738b = null;
        }
        this.f168716u1.dead();
        this.M = null;
        getWindow().getDecorView().removeCallbacks(this.f168710r1);
        ArrayList arrayList = (ArrayList) f168693x1;
        arrayList.remove(this.f168712s1);
        f168692w1 = false;
        long jCurrentTimeMillis = System.currentTimeMillis();
        for (n1 n1Var : (n1[]) arrayList.toArray(new n1[arrayList.size()])) {
            WalletPayUI walletPayUI = (WalletPayUI) n1Var.f168776b.get();
            if (walletPayUI != null && jCurrentTimeMillis - n1Var.f168775a > 600000) {
                m2.s(this.f168695e, "has old payui, both finish", null);
                com.tencent.mm.plugin.report.service.g0.INSTANCE.B(965L, 2L, 1L);
                arrayList.remove(n1Var);
                walletPayUI.c7(1);
                walletPayUI.finish();
            }
        }
        PayInfo payInfo = this.f168717v;
        if (payInfo != null) {
            String str = payInfo.N;
            Map map = qe4.b.f336349a;
            if (!x8.K0(str)) {
                ((ConcurrentHashMap) qe4.b.f336351c).remove(str);
            }
        }
        setAuthState(false);
        super.onDestroy();
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyUp(int i16, KeyEvent keyEvent) {
        PayInfo payInfo;
        if (i16 != 4) {
            return super.onKeyUp(i16, keyEvent);
        }
        if (isAuthDoing()) {
            m2.s(this.f168695e, "block when authening", null);
            return true;
        }
        if (this.L == null || (payInfo = this.f168717v) == null || !payInfo.f181652h || this.mNetSceneMgr.g()) {
            hideVKB();
            showDialog(1000);
        } else {
            finish();
        }
        return true;
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onNewIntent(Intent intent) throws Resources.NotFoundException {
        boolean z16;
        m2.j(this.f168695e, "onNewIntent", null);
        setIntent(intent);
        if (!b7()) {
            m2.s(this.f168695e, "hy: pay not end if judge from intent, but should finish this ui, and set cancel event", null);
            if (intent.getBooleanExtra("send_cancel_event", true)) {
                h7(0, getIntent());
            }
            this.f168709r = false;
        }
        if (intent.getBooleanExtra("direc_change_bankcard", false)) {
            f7(true);
            return;
        }
        if (intent.getBooleanExtra("intent_bind_end", false)) {
            this.T = true;
            z16 = true;
        } else {
            z16 = false;
        }
        if (z16) {
            m2.j(this.f168695e, "isFromBindCard is true", null);
            U6();
            return;
        }
        if (intent.getBooleanExtra("key_is_realname_verify_process", false)) {
            m2.j(this.f168695e, "isFromRealNameVerify is true", null);
            finish();
        } else {
            m2.e(this.f168695e, "isFromBindCard is false,isFromRealNameVerify is false", null);
        }
        finish();
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        com.tencent.mm.plugin.wallet_core.ui.i0 i0Var = this.M;
        if (i0Var != null) {
            i0Var.onActivityPause();
        }
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI
    public boolean onProgressFinish() throws ClassNotFoundException {
        Orders orders;
        boolean z16;
        m2.j(this.f168695e, "onProgressFinish isFromH5RealNameVerify %s", Boolean.valueOf(this.f168723y0));
        new WalletCloseProgressEvent().e();
        Orders orders2 = this.f168696f;
        boolean z17 = (orders2 == null || orders2.S == null || this.W) ? false : true;
        if (!z17) {
            if (isTransparent()) {
                setContentViewVisibility(4);
                oj.m0(this, 0);
                z16 = false;
            } else {
                setContentViewVisibility(0);
                oj.m0(this, getActionbarColor());
                z16 = true;
            }
            if (!z16) {
                PayInfo payInfo = this.f168717v;
                a2.a(payInfo == null ? 0 : payInfo.f181649e, payInfo == null ? "" : payInfo.f181654m, 2, "");
            }
        }
        if (this.f168723y0) {
            P6(true);
            return true;
        }
        if (this.U) {
            return true;
        }
        if (z17) {
            Intent intent = new Intent(this, (Class<?>) WalletPayDeductUI.class);
            intent.putExtra("orders", this.f168696f);
            startActivityForResult(intent, 0);
            return true;
        }
        if (getContentView().getVisibility() != 0) {
            if (this.f168722y || !N6()) {
                return true;
            }
            P6(true);
            this.f168722y = true;
            return true;
        }
        if (getContentView().getVisibility() == 0 && (orders = this.f168696f) != null && orders.S != null && this.f168724z.isEnabled() && !this.Z) {
            this.f168724z.performClick();
            this.Z = true;
        }
        return false;
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        Dialog dialog;
        m2.j(this.f168695e, "hy: onResume isFromH5RealNameVerify %s", Boolean.valueOf(this.f168723y0));
        if (!isProcessing()) {
            if (!x8.K0(this.f168715u)) {
                this.f168702n = W6();
            } else if (this.f168702n == null) {
                this.f168702n = me4.f1.aa().da().k(null, null, M6(), false);
            } else {
                this.f168702n = me4.f1.aa().da().k(null, this.f168702n.field_bindSerial, M6(), false);
            }
        }
        if (this.f168700l1) {
            m2.j(this.f168695e, "onResume isResumePassFinish", null);
            this.f168700l1 = false;
        } else if (!this.f168711s || getContentViewVisibility() == 0 || ((dialog = this.L) != null && dialog.isShowing())) {
            com.tencent.mm.plugin.wallet_core.ui.i0 i0Var = this.M;
            if (i0Var != null) {
                i0Var.B0();
            }
        } else {
            m2.j(this.f168695e, "hy: has started process and is transparent and no pwd appeared. finish self", null);
            finish();
        }
        super.onResume();
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, w95.f
    public void onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var, boolean z16) {
        super.onSceneEnd(i16, i17, str, n1Var, z16);
        if (n1Var instanceof re4.b) {
            setAuthState(false);
        }
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI
    public boolean shouldEnsureSoterConnection() {
        return true;
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI
    public boolean onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) throws Resources.NotFoundException {
        String string;
        Orders orders;
        int i18;
        boolean z16;
        int i19;
        int i26;
        m2.j(this.f168695e, "errorType %s errCode %s, errmsg %s, scene %s", Integer.valueOf(i16), Integer.valueOf(i17), str, n1Var);
        if (i16 == 0 && i17 == 0) {
            if (n1Var instanceof te4.f) {
                this.mPayResultType = 1;
                te4.f fVar = (te4.f) n1Var;
                this.f168697g = fVar;
                if (fVar.isJumpRemind()) {
                    com.tencent.mm.wallet_core.model.p0 jumpRemind = fVar.getJumpRemind();
                    jumpRemind.a();
                    jumpRemind.i(this, new q0(this, jumpRemind, fVar));
                    return true;
                }
                O6(fVar);
            } else if (n1Var instanceof re4.b) {
                this.mPayResultType = 1;
                re4.b bVar = (re4.b) n1Var;
                Bundle input = getInput();
                input.putParcelable("key_pay_info", this.f168717v);
                input.putParcelable("key_bankcard", this.f168702n);
                input.putString("key_bank_type", this.f168702n.field_bankcardType);
                if (!x8.K0(this.f168699i)) {
                    input.putString("key_pwd1", this.f168699i);
                }
                input.putString("kreq_token", bVar.C);
                Authen authen = bVar.B;
                input.putParcelable("key_authen", authen);
                input.putBoolean("key_need_verify_sms", !bVar.f344672z);
                input.putInt("key_can_verify_tail", bVar.F);
                input.putString("key_verify_tail_wording", bVar.G);
                getInput().putBoolean("key_block_bind_new_card", bVar.H == 1);
                if (x8.K0(bVar.D)) {
                    input.putString("key_mobile", this.f168702n.field_mobile);
                } else {
                    input.putString("key_mobile", bVar.D);
                }
                input.putString("key_QADNA_URL", bVar.E);
                if (bVar.isPaySuccess) {
                    ee4.a aVar = this.f168721x0;
                    if (aVar != null) {
                        aVar.a(CodecError.CONFIG_SURFACE_NULL, "");
                        ee4.a aVar2 = this.f168721x0;
                        aVar2.getClass();
                        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(13455, aVar2.f220763a, Long.valueOf(System.currentTimeMillis()), aVar2.f220765c);
                    }
                    input.putParcelable("key_orders", bVar.A);
                    PayInfo payInfo = this.f168717v;
                    if (payInfo != null) {
                        m2.j(this.f168695e, "payscene %d", Integer.valueOf(payInfo.f181649e));
                        if (8 == this.f168717v.f181649e) {
                            rg0.j1.i();
                            rg0.j1.u().d().x(y2.USERINFO_ADDRESS_HAS_SHOW_WALLETOFFLINE2_DIALOG_BOOLEAN_SYNC, Boolean.TRUE);
                        }
                    }
                } else {
                    input.putParcelable("key_orders", this.f168696f);
                }
                Bundle bundle = new Bundle();
                bundle.putString("pwd", this.f168699i);
                dq2.o oVar = (dq2.o) rg0.j1.s(dq2.o.class);
                dq2.a aVar3 = (dq2.a) oVar;
                aVar3.getClass();
                if (cq2.m0.a()) {
                    i26 = 1;
                } else {
                    i26 = aVar3.a() ? 2 : 0;
                }
                bundle.putInt("key_open_biometric_type", i26);
                oVar.w8(authen.f169538v.f181665x == 1, true, this.f168717v.f181667z, bundle);
                input.putInt("key_pay_flag", 3);
                Parcelable parcelable = bVar.f200704s;
                if (parcelable != null) {
                    input.putParcelable("key_realname_guide_helper", parcelable);
                }
                i7(input);
                return true;
            }
            m7();
            return true;
        }
        if (n1Var instanceof re4.b) {
            Bundle bundle2 = new Bundle();
            bundle2.putString("pwd", this.f168699i);
            ((fq2.a) rg0.j1.s(fq2.a.class)).A7(this.f168717v.f181665x == 1, false, bundle2);
            if (i17 != -1 && i17 != -500) {
                this.mPayResultType = 2;
            } else {
                this.mPayResultType = 3;
            }
            switch (i17) {
                case 402:
                case 403:
                case 408:
                    re4.b bVar2 = (re4.b) n1Var;
                    Bundle input2 = getInput();
                    this.f168720x = input2;
                    input2.putParcelable("key_pay_info", this.f168717v);
                    this.f168720x.putParcelable("key_bankcard", this.f168702n);
                    if (!x8.K0(this.f168699i)) {
                        this.f168720x.putString("key_pwd1", this.f168699i);
                    }
                    this.f168720x.putString("kreq_token", bVar2.C);
                    this.f168720x.putParcelable("key_authen", bVar2.B);
                    this.f168720x.putBoolean("key_need_verify_sms", !bVar2.f344672z);
                    this.f168720x.putString("key_mobile", this.f168702n.field_mobile);
                    this.f168720x.putInt("key_err_code", i17);
                    this.f168720x.putParcelable("key_orders", this.f168696f);
                    if (x8.K0(str)) {
                        Bankcard bankcard = this.f168702n;
                        string = getString(R.string.kvx, bankcard.field_desc, bankcard.field_mobile);
                    } else {
                        string = str;
                    }
                    tw4.e1.z(this, string, "", getString(R.string.kvw), getString(R.string.f46319sg), new r0(this), new s0(this));
                    break;
                case 404:
                    Bankcard bankcard2 = this.f168702n;
                    if (bankcard2 != null && (orders = this.f168696f) != null) {
                        bankcard2.G2 = orders.f169643e;
                        PayInfo payInfo2 = this.f168717v;
                        if (payInfo2 != null && ((i19 = payInfo2.f181649e) == 45 || i19 == 52)) {
                            tw4.e1.x(getContext(), str, "", getString(R.string.f46478x1), new t0(this, i17));
                            break;
                        } else {
                            ArrayList arrayList = this.f168701m;
                            if (arrayList != null) {
                                z16 = true;
                                if (arrayList.size() > 1) {
                                    g7(true, 4, str);
                                    break;
                                } else {
                                    i18 = 4;
                                }
                            } else {
                                i18 = 4;
                                z16 = true;
                            }
                            e7(z16, i18, str);
                            break;
                        }
                    }
                    break;
                case 100000:
                case 100001:
                case 100102:
                    this.f168717v.E = i17;
                    f7(false);
                    break;
                case 100100:
                case 100101:
                    PayInfo payInfo3 = this.f168717v;
                    payInfo3.E = i17;
                    boolean z17 = i17 == 100100;
                    if (this.N == null) {
                        this.N = new d(this, this);
                    }
                    this.N.b(z17, payInfo3.C, payInfo3.f181654m);
                    m2.j(this.f168695e, "mRegenFingerPrintRsaKey.genRsaKey isGenRsa is " + z17, null);
                    break;
            }
            return true;
        }
        if (!(n1Var instanceof te4.f)) {
            return false;
        }
        this.Y = true;
        if (isTransparent()) {
            setContentViewVisibility(4);
            oj.m0(this, 0);
        } else {
            setContentViewVisibility(0);
            oj.m0(this, getActionbarColor());
        }
        if (i17 == 416) {
            m2.e(this.f168695e, "errCode is 416 need real name verify!", null);
            this.mPayResultType = 2;
            this.U = true;
            Bundle bundle3 = new Bundle();
            bundle3.putString("realname_verify_process_jump_activity", ".pay.ui.WalletPayUI");
            bundle3.putString("realname_verify_process_jump_plugin", "wallet");
            PayInfo payInfo4 = this.f168717v;
            return qf4.q.a(this, i17, str, n1Var, bundle3, false, null, null, payInfo4 != null ? payInfo4.f181649e : 0);
        }
        this.mPayResultType = 3;
        m2.j(this.f168695e, "errCode is %d , not need real name verify!", Integer.valueOf(i17));
        return false;
    }
}
