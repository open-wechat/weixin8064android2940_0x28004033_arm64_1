package com.tencent.mm.plugin.wallet.balance.ui.lqt;

import android.animation.ObjectAnimator;
import android.app.Dialog;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.View;
import android.view.WindowManager;
import android.view.animation.LinearInterpolator;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.KindaBindCardEvent;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import com.tencent.mm.plugin.wallet_core.model.Bankcard;
import com.tencent.mm.plugin.wallet_core.ui.WalletCheckPwdNewUI;
import com.tencent.mm.pluginsdk.ui.applet.CdnImageView;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.lk;
import com.tencent.mm.wallet_core.keyboard.WcPayKeyboard;
import com.tencent.mm.wallet_core.ui.formview.WalletFormView;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import com.tenpay.android.wechat.TenpaySecureEditText;
import dl.ei;
import java.io.IOException;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import wq4.az4;
import wq4.e25;
import wq4.ip3;
import wq4.kw4;
import wq4.o95;
import wq4.ys;

/* loaded from: classes10.dex */
public class WalletLqtPlanAddUI extends WalletLqtBasePresenterUI implements v95.v {

    /* renamed from: l1 */
    public static final /* synthetic */ int f167957l1 = 0;
    public View A;
    public int D;
    public String F;
    public String G;
    public e25 I;
    public LinearLayout K;
    public long L;
    public int M;
    public String N;
    public String P;
    public String[] Q;
    public Button R;
    public Button S;
    public Button T;
    public RelativeLayout U;
    public com.tencent.mm.wallet_core.ui.m Z;

    /* renamed from: f */
    public ScrollView f167959f;

    /* renamed from: g */
    public TextView f167960g;

    /* renamed from: h */
    public TextView f167961h;

    /* renamed from: i */
    public TextView f167962i;

    /* renamed from: m */
    public TextView f167963m;

    /* renamed from: n */
    public WalletFormView f167964n;

    /* renamed from: o */
    public TextView f167965o;

    /* renamed from: p */
    public CdnImageView f167966p;

    /* renamed from: p0 */
    public ye4.d f167967p0;

    /* renamed from: q */
    public TextView f167968q;

    /* renamed from: r */
    public LinearLayout f167969r;

    /* renamed from: s */
    public TextView f167970s;

    /* renamed from: t */
    public LinearLayout f167971t;

    /* renamed from: u */
    public Button f167972u;

    /* renamed from: v */
    public CheckBox f167973v;

    /* renamed from: w */
    public LinearLayout f167974w;

    /* renamed from: x */
    public WcPayKeyboard f167975x;

    /* renamed from: y */
    public View f167977y;

    /* renamed from: z */
    public View f167979z;
    public final com.tencent.mm.plugin.wallet.balance.model.lqt.t1 B = (com.tencent.mm.plugin.wallet.balance.model.lqt.t1) this.f167917e.a(this, com.tencent.mm.plugin.wallet.balance.model.lqt.t1.class);
    public int C = 0;
    public boolean E = false;
    public final List H = new ArrayList();

    /* renamed from: J */
    public kw4 f167958J = new kw4();
    public List V = new ArrayList();
    public boolean W = false;
    public boolean X = true;
    public boolean Y = true;

    /* renamed from: x0 */
    public final HashMap f167976x0 = new HashMap();

    /* renamed from: y0 */
    public final IListener f167978y0 = new IListener<KindaBindCardEvent>(com.tencent.mm.app.b0.f50648d) { // from class: com.tencent.mm.plugin.wallet.balance.ui.lqt.WalletLqtPlanAddUI.26
        public AnonymousClass26(androidx.lifecycle.y yVar) {
            super(yVar);
            this.__eventId = 572563856;
        }

        @Override // com.tencent.mm.sdk.event.IListener
        public boolean callback(IEvent iEvent) throws Throwable {
            KindaBindCardEvent kindaBindCardEvent = (KindaBindCardEvent) iEvent;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletLqtPlanAddUI", "KindaBindCardEvent callback", null);
            if (kindaBindCardEvent == null) {
                return false;
            }
            com.tencent.mm.wallet_core.model.i1.a();
            WalletLqtPlanAddUI walletLqtPlanAddUI = WalletLqtPlanAddUI.this;
            ei eiVar = kindaBindCardEvent.f51801g;
            if (eiVar != null) {
                if (eiVar.f212703a) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletLqtPlanAddUI", "KindaBindCardEvent bindCard Succ", null);
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletLqtPlanAddUI", "bind card serial: %s", eiVar.f212705c);
                    String str = eiVar.f212705c;
                    int i16 = WalletLqtPlanAddUI.f167957l1;
                    Bankcard bankcardT6 = walletLqtPlanAddUI.T6(str);
                    if (bankcardT6 != null) {
                        kw4 kw4Var = walletLqtPlanAddUI.f167958J;
                        kw4Var.f403514h = bankcardT6.field_bindSerial;
                        kw4Var.f403512f = bankcardT6.field_bankcardType;
                        kw4Var.f403521r = bankcardT6.field_bankName;
                        kw4Var.f403513g = bankcardT6.field_bankcardTail;
                        walletLqtPlanAddUI.W6();
                    }
                    walletLqtPlanAddUI.S6(false);
                } else {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletLqtPlanAddUI", "KindaBindCardEvent bindCard Cancel", null);
                }
            }
            walletLqtPlanAddUI.f167978y0.dead();
            return true;
        }
    };

    /* renamed from: com.tencent.mm.plugin.wallet.balance.ui.lqt.WalletLqtPlanAddUI$26 */
    public class AnonymousClass26 extends IListener<KindaBindCardEvent> {
        public AnonymousClass26(androidx.lifecycle.y yVar) {
            super(yVar);
            this.__eventId = 572563856;
        }

        @Override // com.tencent.mm.sdk.event.IListener
        public boolean callback(IEvent iEvent) throws Throwable {
            KindaBindCardEvent kindaBindCardEvent = (KindaBindCardEvent) iEvent;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletLqtPlanAddUI", "KindaBindCardEvent callback", null);
            if (kindaBindCardEvent == null) {
                return false;
            }
            com.tencent.mm.wallet_core.model.i1.a();
            WalletLqtPlanAddUI walletLqtPlanAddUI = WalletLqtPlanAddUI.this;
            ei eiVar = kindaBindCardEvent.f51801g;
            if (eiVar != null) {
                if (eiVar.f212703a) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletLqtPlanAddUI", "KindaBindCardEvent bindCard Succ", null);
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletLqtPlanAddUI", "bind card serial: %s", eiVar.f212705c);
                    String str = eiVar.f212705c;
                    int i16 = WalletLqtPlanAddUI.f167957l1;
                    Bankcard bankcardT6 = walletLqtPlanAddUI.T6(str);
                    if (bankcardT6 != null) {
                        kw4 kw4Var = walletLqtPlanAddUI.f167958J;
                        kw4Var.f403514h = bankcardT6.field_bindSerial;
                        kw4Var.f403512f = bankcardT6.field_bankcardType;
                        kw4Var.f403521r = bankcardT6.field_bankName;
                        kw4Var.f403513g = bankcardT6.field_bankcardTail;
                        walletLqtPlanAddUI.W6();
                    }
                    walletLqtPlanAddUI.S6(false);
                } else {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletLqtPlanAddUI", "KindaBindCardEvent bindCard Cancel", null);
                }
            }
            walletLqtPlanAddUI.f167978y0.dead();
            return true;
        }
    }

    static {
        is4.a.b(com.tencent.mm.sdk.platformtools.a3.f181960a, 48);
        is4.a.b(com.tencent.mm.sdk.platformtools.a3.f181960a, 8);
    }

    public static void O6(WalletLqtPlanAddUI walletLqtPlanAddUI, az4 az4Var, boolean z16) throws Throwable {
        Bankcard bankcardT6;
        walletLqtPlanAddUI.getClass();
        ip3 ip3Var = az4Var.f395175f;
        walletLqtPlanAddUI.I = az4Var.f395176g;
        walletLqtPlanAddUI.P = az4Var.f395181o;
        walletLqtPlanAddUI.F = az4Var.f395184r;
        walletLqtPlanAddUI.G = az4Var.f395186t;
        walletLqtPlanAddUI.V = az4Var.f395189w;
        LinkedList linkedList = az4Var.f395178i;
        if (linkedList != null && !linkedList.isEmpty()) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletLqtPlanAddUI", "array size: %s", linkedList);
            ArrayList arrayList = (ArrayList) walletLqtPlanAddUI.H;
            arrayList.clear();
            ArrayList arrayList2 = new ArrayList();
            if (!linkedList.isEmpty()) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.BankcardParser", "record size: %s", Integer.valueOf(linkedList.size()));
                Iterator it = linkedList.iterator();
                while (it.hasNext()) {
                    arrayList2.add(rf4.i.b((ys) it.next()));
                }
            }
            Iterator it5 = arrayList2.iterator();
            while (it5.hasNext()) {
                Bankcard bankcard = (Bankcard) it5.next();
                if (bankcard.field_support_lqt_turn_in == 1) {
                    arrayList.add(bankcard);
                } else {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletLqtPlanAddUI", "not support: %s", bankcard.field_bankcardTypeName);
                }
            }
        }
        if (z16 && (bankcardT6 = walletLqtPlanAddUI.T6(az4Var.f395177h)) != null) {
            kw4 kw4Var = walletLqtPlanAddUI.f167958J;
            kw4Var.f403514h = az4Var.f395177h;
            kw4Var.f403512f = bankcardT6.field_bankcardType;
            kw4Var.f403521r = bankcardT6.field_bankName;
            kw4Var.f403513g = bankcardT6.field_bankcardTail;
        }
        kw4 kw4Var2 = walletLqtPlanAddUI.f167958J;
        kw4Var2.f403519p = az4Var.f395180n;
        int i16 = walletLqtPlanAddUI.D;
        if (i16 == 1 || i16 == 3) {
            kw4Var2.f403510d = az4Var.f395182p;
            kw4Var2.f403511e = az4Var.f395183q;
        }
        if (!x8.K0(az4Var.f395184r)) {
            walletLqtPlanAddUI.f167960g.setText(az4Var.f395184r);
        }
        if (!x8.K0(az4Var.f395185s)) {
            walletLqtPlanAddUI.f167961h.setText(az4Var.f395185s);
        }
        if (!x8.K0(az4Var.f395187u)) {
            walletLqtPlanAddUI.f167962i.setText(az4Var.f395187u);
        }
        if (!x8.K0(az4Var.f395188v)) {
            walletLqtPlanAddUI.f167963m.setText(az4Var.f395188v);
        }
        walletLqtPlanAddUI.Z6();
        walletLqtPlanAddUI.f167959f.postDelayed(new s2(walletLqtPlanAddUI), 100L);
        if (walletLqtPlanAddUI.V.isEmpty()) {
            walletLqtPlanAddUI.R.setText(walletLqtPlanAddUI.getString(R.string.kqp, "" + walletLqtPlanAddUI.V6(20000L)));
            walletLqtPlanAddUI.S.setText(walletLqtPlanAddUI.getString(R.string.kqp, "" + walletLqtPlanAddUI.V6(80000L)));
            walletLqtPlanAddUI.T.setText(walletLqtPlanAddUI.getString(R.string.kqp, "" + walletLqtPlanAddUI.V6(2000000L)));
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletLqtPlanAddUI", "mRecommendedAmt Money: %s\uff0c%s,%s", Long.valueOf(((o95) walletLqtPlanAddUI.V.get(0)).f406388d), Long.valueOf(((o95) walletLqtPlanAddUI.V.get(1)).f406388d), Long.valueOf(((o95) walletLqtPlanAddUI.V.get(2)).f406388d));
        walletLqtPlanAddUI.R.setText(walletLqtPlanAddUI.getString(R.string.kqp, "" + walletLqtPlanAddUI.V6(((o95) walletLqtPlanAddUI.V.get(0)).f406388d)));
        walletLqtPlanAddUI.S.setText(walletLqtPlanAddUI.getString(R.string.kqp, "" + walletLqtPlanAddUI.V6(((o95) walletLqtPlanAddUI.V.get(1)).f406388d)));
        walletLqtPlanAddUI.T.setText(walletLqtPlanAddUI.getString(R.string.kqp, "" + walletLqtPlanAddUI.V6(((o95) walletLqtPlanAddUI.V.get(2)).f406388d)));
    }

    public static void P6(WalletLqtPlanAddUI walletLqtPlanAddUI) {
        walletLqtPlanAddUI.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletLqtPlanAddUI", "go to bindcard", null);
        Bundle bundle = new Bundle();
        bundle.putInt("key_bind_scene", 20);
        boolean z16 = true;
        bundle.putBoolean("key_need_bind_response", true);
        bundle.putBoolean("key_is_bind_bankcard", true);
        if (com.tencent.mm.wallet_core.b.a().b()) {
            walletLqtPlanAddUI.f167978y0.alive();
            com.tencent.mm.wallet_core.model.n1.d(6, bundle.getInt("key_bind_scene"));
            com.tencent.mm.wallet_core.model.i1.b(bundle.getInt("key_bind_scene"));
            ((mq4.p) bv4.n0.c(mq4.p.class)).startBindCardUseCase(walletLqtPlanAddUI, bundle);
        } else {
            z16 = false;
        }
        if (z16) {
            return;
        }
        com.tencent.mm.wallet_core.a.j(walletLqtPlanAddUI, f.class, bundle, new m3(walletLqtPlanAddUI));
    }

    public static void Q6(WalletLqtPlanAddUI walletLqtPlanAddUI) {
        double dF = x8.F(walletLqtPlanAddUI.f167964n.getText(), 0.0d);
        Bankcard bankcardT6 = walletLqtPlanAddUI.T6(walletLqtPlanAddUI.f167958J.f403514h);
        Integer numValueOf = Integer.valueOf(walletLqtPlanAddUI.D);
        Double dValueOf = Double.valueOf(dF);
        kw4 kw4Var = walletLqtPlanAddUI.f167958J;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletLqtPlanAddUI", "mode: %s, money: %s, bankcard: %s, day: %s", numValueOf, dValueOf, kw4Var.f403512f, Integer.valueOf(kw4Var.f403510d));
        if (bankcardT6 == null || walletLqtPlanAddUI.f167958J.f403510d < 1 || dF <= 0.0d || dF > bankcardT6.field_onceQuotaKind) {
            walletLqtPlanAddUI.f167972u.setEnabled(false);
            return;
        }
        if (walletLqtPlanAddUI.D == 2) {
            if (com.tencent.mm.wallet_core.ui.r1.j0("" + dF, "100", 2, RoundingMode.HALF_UP).doubleValue() == walletLqtPlanAddUI.L) {
                kw4 kw4Var2 = walletLqtPlanAddUI.f167958J;
                if (kw4Var2.f403510d == walletLqtPlanAddUI.M && kw4Var2.f403514h.equals(walletLqtPlanAddUI.N)) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletLqtPlanAddUI", "no changed old", null);
                    walletLqtPlanAddUI.f167972u.setEnabled(false);
                    return;
                }
            }
        }
        walletLqtPlanAddUI.f167972u.setEnabled(true);
    }

    public static void R6(WalletLqtPlanAddUI walletLqtPlanAddUI, Boolean bool) {
        ObjectAnimator objectAnimatorOfFloat;
        ObjectAnimator objectAnimatorOfFloat2;
        walletLqtPlanAddUI.getClass();
        if (bool.booleanValue()) {
            objectAnimatorOfFloat = ObjectAnimator.ofFloat(walletLqtPlanAddUI.U, "translationY", 0.0f, (-walletLqtPlanAddUI.f167975x.getHeight()) + 10);
            objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(walletLqtPlanAddUI.A, "translationY", 0.0f, (-walletLqtPlanAddUI.f167975x.getHeight()) / 5);
        } else {
            objectAnimatorOfFloat = ObjectAnimator.ofFloat(walletLqtPlanAddUI.U, "translationY", (-walletLqtPlanAddUI.f167975x.getHeight()) + 10, 0.0f);
            objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(walletLqtPlanAddUI.A, "translationY", (-walletLqtPlanAddUI.f167975x.getHeight()) / 5, 0.0f);
        }
        objectAnimatorOfFloat.setDuration(300L);
        objectAnimatorOfFloat.setInterpolator(new LinearInterpolator());
        objectAnimatorOfFloat2.setDuration(300L);
        objectAnimatorOfFloat2.setInterpolator(new LinearInterpolator());
        objectAnimatorOfFloat.addListener(new o3(walletLqtPlanAddUI, bool));
        objectAnimatorOfFloat2.addListener(new p3(walletLqtPlanAddUI, bool));
        objectAnimatorOfFloat.start();
        objectAnimatorOfFloat2.start();
    }

    public final void S6(boolean z16) {
        kw4 kw4Var;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletLqtPlanAddUI", "do pre add plan: %s", Boolean.valueOf(z16));
        int i16 = 0;
        Dialog dialogE = null;
        if (this.D == 2 && (kw4Var = this.f167958J) != null) {
            int i17 = kw4Var.f403519p;
            dialogE = com.tencent.mm.wallet_core.ui.b2.e(getContext(), false, false, null);
            i16 = i17;
        }
        com.tencent.mm.plugin.wallet.balance.model.lqt.d0 d0Var = new com.tencent.mm.plugin.wallet.balance.model.lqt.d0();
        d0Var.f200528c = new com.tencent.mm.plugin.wallet.balance.model.lqt.v(this.D, i16);
        d0Var.c(new t2(this, z16, dialogE), true);
    }

    public final Bankcard T6(String str) {
        Iterator it = ((ArrayList) this.H).iterator();
        while (it.hasNext()) {
            Bankcard bankcard = (Bankcard) it.next();
            if (bankcard.field_bindSerial.equals(str)) {
                return bankcard;
            }
        }
        return ((pb0.a3) bv4.n0.c(pb0.a3.class)).Ma().e(str);
    }

    public final void U6(int i16) throws ClassNotFoundException {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletLqtPlanAddUI", "go to check pwd", null);
        Intent intent = new Intent(this, (Class<?>) WalletCheckPwdNewUI.class);
        intent.putExtra(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, 3);
        intent.putExtra(FFmpegMetadataRetriever.METADATA_KEY_TITLE, "");
        intent.putExtra("subtitle", com.tencent.mm.plugin.wallet.balance.model.lqt.d3.a(i16));
        startActivityForResult(intent, i16);
    }

    public final String V6(long j16) {
        String str = j16 + "";
        if (str.length() == 1) {
            return "0.0" + j16;
        }
        if (str.length() != 2) {
            return str.substring(0, str.length() - 2);
        }
        return "0." + j16;
    }

    public final void W6() throws Throwable {
        Bankcard bankcardT6 = T6(this.f167958J.f403514h);
        if (bankcardT6 == null) {
            this.f167963m.setVisibility(0);
            return;
        }
        this.f167963m.setVisibility(8);
        if (x8.K0(bankcardT6.field_bankcardTypeName)) {
            TextView textView = this.f167968q;
            kw4 kw4Var = this.f167958J;
            textView.setText(String.format("%s(%s)", kw4Var.f403521r, kw4Var.f403513g));
        } else {
            TextView textView2 = this.f167968q;
            kw4 kw4Var2 = this.f167958J;
            textView2.setText(String.format("%s %s(%s)", kw4Var2.f403521r, bankcardT6.field_bankcardTypeName, kw4Var2.f403513g));
        }
        this.f167966p.setTag(this.f167958J.f403514h);
        if (bankcardT6.E0()) {
            this.f167966p.setImageResource(R.drawable.ch9);
            return;
        }
        rf4.k kVarC = uf4.b.c(this, bankcardT6.field_bankcardType, bankcardT6.L0());
        String str = kVarC != null ? kVarC.f345049a : "";
        s20.f fVar = (s20.f) bv4.n0.c(s20.f.class);
        xf4.c1 c1Var = new xf4.c1(str);
        ((r20.e) fVar).getClass();
        Bitmap bitmapD = yy0.w0.d(c1Var);
        if (bitmapD != null) {
            this.f167966p.setImageBitmap(bitmapD);
        }
        ((r20.e) ((s20.f) bv4.n0.c(s20.f.class))).aa(new l3(this, bankcardT6));
    }

    public final void X6() {
        int i16 = this.f167958J.f403510d - 1;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletLqtPlanAddUI", "select day index: %s", Integer.valueOf(i16));
        if (i16 < 0 || i16 >= this.Q.length) {
            this.f167962i.setVisibility(0);
        } else {
            this.f167962i.setVisibility(8);
            this.f167970s.setText(this.Q[i16]);
        }
    }

    public final void Y6() {
        double dF = x8.F(this.f167964n.getText(), 0.0d);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletLqtPlanAddUI", "money: %s", Double.valueOf(dF));
        Bankcard bankcardT6 = T6(this.f167958J.f403514h);
        if (bankcardT6 == null || dF <= bankcardT6.field_dayQuotaKind) {
            this.f167965o.setText(this.G);
            this.f167965o.setTextColor(getResources().getColor(R.color.a09));
            this.K.setVisibility(0);
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletLqtPlanAddUI", "show over alert", null);
            this.f167965o.setText(this.P);
            this.f167965o.setTextColor(getResources().getColor(R.color.a31));
            this.K.setVisibility(0);
        }
    }

    public final void Z6() throws Throwable {
        if (this.D == 2) {
            BigDecimal bigDecimalI = com.tencent.mm.wallet_core.ui.r1.i("" + this.f167958J.f403511e, "100", 2, RoundingMode.HALF_UP);
            if (bigDecimalI.intValue() == bigDecimalI.doubleValue()) {
                this.f167964n.setText("" + bigDecimalI.intValue());
            } else {
                this.f167964n.setText(bigDecimalI.toString());
            }
        }
        W6();
        X6();
        this.f167974w.setVisibility(8);
        Y6();
        this.f167959f.post(new j3(this));
    }

    @Override // v95.v
    public void g4(float f16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletLqtPlanAddUI", "onUpdateWcPayKeyboardHeight", null);
        if (this.Y) {
            this.Y = false;
            int height = ((WindowManager) getSystemService("window")).getDefaultDisplay().getHeight();
            Rect rect = new Rect();
            this.f167969r.getGlobalVisibleRect(rect);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletLqtPlanAddUI", "screenHeight\uff1a%s\uff0cmWcKeyboard.getHeight():%s,pageBottomRect.bottom:%s", Integer.valueOf(height), Integer.valueOf(this.mWcKeyboard.getHeight()), Integer.valueOf(rect.bottom));
            this.X = (height - this.mWcKeyboard.getHeight()) - rect.bottom <= lk.a(this, 22);
        }
    }

    @Override // com.tencent.mm.plugin.wallet.balance.ui.lqt.WalletLqtBasePresenterUI, com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.bts;
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI
    public void hideWcKb() {
        if (this.mWcKeyboard != null) {
            com.tencent.mm.wallet_core.ui.m mVar = this.Z;
            if (mVar != null) {
                ((e4) mVar).onVisibleStateChange(false);
            }
            this.mWcKeyboard.i();
        }
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() {
        this.f167959f = (ScrollView) findViewById(R.id.itt);
        this.f167960g = (TextView) findViewById(R.id.itk);
        this.f167961h = (TextView) findViewById(R.id.itj);
        this.f167962i = (TextView) findViewById(R.id.ito);
        this.f167963m = (TextView) findViewById(R.id.itm);
        this.f167964n = (WalletFormView) findViewById(R.id.ite);
        this.f167965o = (TextView) findViewById(R.id.itd);
        this.f167966p = (CdnImageView) findViewById(R.id.it8);
        this.f167968q = (TextView) findViewById(R.id.it_);
        this.f167969r = (LinearLayout) findViewById(R.id.it9);
        this.f167970s = (TextView) findViewById(R.id.itp);
        this.f167971t = (LinearLayout) findViewById(R.id.itn);
        this.f167972u = (Button) findViewById(R.id.itb);
        this.f167973v = (CheckBox) findViewById(R.id.itq);
        this.f167974w = (LinearLayout) findViewById(R.id.itr);
        this.K = (LinearLayout) findViewById(R.id.itc);
        this.f167975x = (WcPayKeyboard) findViewById(R.id.pok);
        this.f167977y = findViewById(R.id.itu);
        this.f167979z = findViewById(R.id.itv);
        this.A = findViewById(R.id.ita);
        this.U = (RelativeLayout) findViewById(R.id.lnl);
        this.R = (Button) findViewById(R.id.lnm);
        this.S = (Button) findViewById(R.id.lnn);
        this.T = (Button) findViewById(R.id.lno);
        TenpaySecureEditText tenpaySecureEditText = this.f167964n.f200804h;
        if (tenpaySecureEditText != null) {
            tenpaySecureEditText.setPadding(0, 0, 0, 0);
        }
        this.f167964n.setTitleText(com.tencent.mm.wallet_core.model.c2.b());
        setWPKeyboard(this.f167964n.getContentEt(), false, false);
        if (eo.h.c(28)) {
            this.f167964n.post(new f3(this));
        }
        this.f167975x.setActionText(getString(R.string.yq));
        this.f167975x.e(false);
        ((RelativeLayout.LayoutParams) this.f167975x.getLayoutParams()).addRule(12);
        this.f167964n.getContentEt().setOnEditorActionListener(new q3(this));
        this.f167972u.setOnClickListener(new y3(this));
        this.f167973v.setOnCheckedChangeListener(new z3(this));
        this.f167969r.setOnClickListener(new a4(this));
        this.f167971t.setOnClickListener(new b4(this));
        this.f167964n.b(new c4(this));
        e4 e4Var = new e4(this);
        this.Z = e4Var;
        setTenpayKBStateListener(e4Var);
        this.f167959f.setOnTouchListener(new f4(this));
        setResult(0);
        this.U.setVisibility(8);
        Button button = this.R;
        button.setOnClickListener(new n3(this, button));
        Button button2 = this.S;
        button2.setOnClickListener(new n3(this, button2));
        Button button3 = this.T;
        button3.setOnClickListener(new n3(this, button3));
        setWcKbHeightListener(this);
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletLqtPlanAddUI", "activity result: %s, %s", Integer.valueOf(i16), Integer.valueOf(i17));
        com.tencent.mm.plugin.wallet.balance.model.lqt.t1 t1Var = this.B;
        if (i16 == 0) {
            if (i17 == -1) {
                String stringExtra = intent.getStringExtra("encrypt_pwd");
                int iK0 = com.tencent.mm.wallet_core.ui.r1.k0(this.f167964n.getText(), "100");
                kw4 kw4Var = this.f167958J;
                String str = kw4Var.f403512f;
                String str2 = kw4Var.f403513g;
                String str3 = kw4Var.f403514h;
                int i18 = kw4Var.f403510d;
                int i19 = kw4Var.f403519p;
                Dialog dialogE = com.tencent.mm.wallet_core.ui.b2.e(getContext(), false, false, null);
                com.tencent.mm.plugin.wallet.balance.model.lqt.q1 q1Var = t1Var.f167692b;
                q1Var.getClass();
                Integer numValueOf = Integer.valueOf(iK0);
                Integer numValueOf2 = Integer.valueOf(i18);
                Integer numValueOf3 = Integer.valueOf(i19);
                e65.q qVar = new e65.q();
                qVar.y(stringExtra, str, str2, str3, numValueOf, numValueOf2, numValueOf3);
                qVar.u(q1Var);
                ((e65.q) qVar.s(new v2(this, dialogE))).p(new u2(this, dialogE));
            }
        } else if (i16 == 4 && i17 == -1) {
            String stringExtra2 = intent.getStringExtra("encrypt_pwd");
            int iK02 = com.tencent.mm.wallet_core.ui.r1.k0(this.f167964n.getText(), "100");
            kw4 kw4Var2 = this.f167958J;
            int i26 = kw4Var2.f403519p;
            String str4 = kw4Var2.f403512f;
            String str5 = kw4Var2.f403513g;
            String str6 = kw4Var2.f403514h;
            int i27 = kw4Var2.f403510d;
            Dialog dialogE2 = com.tencent.mm.wallet_core.ui.b2.e(getContext(), false, false, null);
            com.tencent.mm.plugin.wallet.balance.model.lqt.r1 r1Var = t1Var.f167693c;
            r1Var.getClass();
            Integer numValueOf4 = Integer.valueOf(i26);
            Integer numValueOf5 = Integer.valueOf(iK02);
            Integer numValueOf6 = Integer.valueOf(i27);
            e65.q qVar2 = new e65.q();
            qVar2.y(numValueOf4, str4, str5, str6, numValueOf5, numValueOf6, stringExtra2);
            qVar2.u(r1Var);
            ((e65.q) qVar2.s(new x2(this, dialogE2))).p(new w2(this, dialogE2));
        }
        super.onActivityResult(i16, i17, intent);
    }

    @Override // com.tencent.mm.plugin.wallet.balance.ui.lqt.WalletLqtBasePresenterUI, com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) throws Throwable {
        fixStatusbar(true);
        super.onCreate(bundle);
        setMMTitle("");
        setActionbarColor(getResources().getColor(R.color.aaw));
        hideActionbarLine();
        int i16 = 0;
        int intExtra = getIntent().getIntExtra("key_mode", 0);
        this.D = intExtra;
        if (intExtra == 2) {
            try {
                kw4 kw4Var = new kw4();
                byte[] byteArrayExtra = getIntent().getByteArrayExtra("key_plan_item");
                if (byteArrayExtra != null) {
                    kw4 kw4Var2 = (kw4) kw4Var.parseFrom(byteArrayExtra);
                    this.f167958J = kw4Var2;
                    this.L = kw4Var2.f403511e;
                    this.M = kw4Var2.f403510d;
                    this.N = kw4Var2.f403514h;
                }
            } catch (IOException e16) {
                com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.WalletLqtPlanAddUI", e16, "", new Object[0]);
            }
        }
        this.Q = new String[28];
        while (i16 < 28) {
            int i17 = i16 + 1;
            this.Q[i16] = getString(R.string.kq5, String.valueOf(i17));
            i16 = i17;
        }
        initView();
        Z6();
        S6(true);
    }

    @Override // com.tencent.mm.plugin.wallet.balance.ui.lqt.WalletLqtBasePresenterUI, com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyUp(int i16, KeyEvent keyEvent) {
        if (!this.f167975x.isShown() || !x8.K0(this.f167964n.getText())) {
            return super.onKeyUp(i16, keyEvent);
        }
        hideWcKb();
        return true;
    }
}
