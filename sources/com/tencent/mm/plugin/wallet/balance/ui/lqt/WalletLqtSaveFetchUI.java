package com.tencent.mm.plugin.wallet.balance.ui.lqt;

import android.app.Dialog;
import android.content.Intent;
import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.util.Base64;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.kinda.gen.ITransmitKvData;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.KindaBindCardEvent;
import com.tencent.mm.autogen.events.WCPayLqtSaveFetchUIShowDialogEvent;
import com.tencent.mm.autogen.events.WCPayUpdateSaveFetchUIEvent;
import com.tencent.mm.plugin.wallet_core.model.Bankcard;
import com.tencent.mm.plugin.wallet_core.model.Orders;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.oj;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import com.tencent.mm.wallet_core.keyboard.WcPayKeyboard;
import com.tencent.mm.wallet_core.ui.WalletBaseUI;
import com.tencent.mm.wallet_core.ui.formview.WalletFormView;
import dl.a10;
import dl.ei;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;
import wq4.d34;
import wq4.e34;
import wq4.fo;
import wq4.g35;
import wq4.gy4;
import wq4.rc;
import wq4.vm4;
import wq4.x30;
import wq4.zm4;

/* loaded from: classes10.dex */
public class WalletLqtSaveFetchUI extends WalletLqtBasePresenterUI implements v95.v {
    public static final /* synthetic */ int L1 = 0;
    public LinearLayout A;
    public com.tencent.mm.ui.widget.dialog.o3 A1;
    public LinearLayout B;
    public boolean B1;
    public LinearLayout C;
    public boolean C1;
    public LinearLayout D;
    public final com.tencent.mm.plugin.wallet.balance.model.lqt.k0 D1;
    public TextView E;
    public final HashMap E1;
    public TextView F;
    public final View.OnClickListener F1;
    public boolean G;
    public final IListener G1;
    public WalletLqtArriveTimeLayout H;
    public int H1;
    public ScrollView I;
    public final Runnable I1;

    /* renamed from: J */
    public TextView f168028J;
    public final Runnable J1;
    public TextView K;
    public final IListener K1;
    public LinearLayout L;
    public TextView M;
    public TextView N;
    public TextView P;
    public LqtSaveKeyboardToolBarLayout Q;
    public CharSequence R;
    public Bankcard S;
    public int T;
    public long U;
    public Bankcard V;
    public boolean W;
    public String X;
    public Bankcard Y;
    public String Z;

    /* renamed from: f */
    public com.tencent.mm.plugin.wallet.balance.model.lqt.v2 f168029f;

    /* renamed from: g */
    public com.tencent.mm.plugin.wallet.balance.model.lqt.a3 f168030g;

    /* renamed from: h */
    public ViewGroup f168031h;

    /* renamed from: i */
    public WalletFormView f168032i;

    /* renamed from: l1 */
    public boolean f168033l1;

    /* renamed from: m */
    public TextView f168034m;

    /* renamed from: n */
    public TextView f168035n;

    /* renamed from: o */
    public TextView f168036o;

    /* renamed from: p */
    public ImageView f168037p;

    /* renamed from: p0 */
    public int f168038p0;

    /* renamed from: p1 */
    public boolean f168039p1;

    /* renamed from: q */
    public TextView f168040q;

    /* renamed from: q1 */
    public boolean f168041q1;

    /* renamed from: r */
    public TextView f168042r;

    /* renamed from: r1 */
    public boolean f168043r1;

    /* renamed from: s */
    public ViewGroup f168044s;

    /* renamed from: s1 */
    public String f168045s1;

    /* renamed from: t */
    public TextView f168046t;

    /* renamed from: t1 */
    public boolean f168047t1;

    /* renamed from: u */
    public CheckBox f168048u;

    /* renamed from: u1 */
    public int f168049u1;

    /* renamed from: v */
    public TextView f168050v;

    /* renamed from: v1 */
    public String f168051v1;

    /* renamed from: w */
    public LinearLayout f168052w;

    /* renamed from: w1 */
    public d f168053w1;

    /* renamed from: x */
    public LinearLayout f168054x;

    /* renamed from: x0 */
    public boolean f168055x0;

    /* renamed from: x1 */
    public boolean f168056x1;

    /* renamed from: y */
    public LinearLayout f168057y;

    /* renamed from: y0 */
    public List f168058y0;

    /* renamed from: y1 */
    public long f168059y1;

    /* renamed from: z */
    public TextView f168060z;

    /* renamed from: z1 */
    public int f168061z1;

    /* renamed from: com.tencent.mm.plugin.wallet.balance.ui.lqt.WalletLqtSaveFetchUI$42 */
    public class AnonymousClass42 extends IListener<WCPayLqtSaveFetchUIShowDialogEvent> {
        public AnonymousClass42(androidx.lifecycle.y yVar) {
            super(yVar);
            this.__eventId = -2140026809;
        }

        @Override // com.tencent.mm.sdk.event.IListener
        public boolean callback(IEvent iEvent) {
            WCPayLqtSaveFetchUIShowDialogEvent wCPayLqtSaveFetchUIShowDialogEvent = (WCPayLqtSaveFetchUIShowDialogEvent) iEvent;
            a10 a10Var = wCPayLqtSaveFetchUIShowDialogEvent.f52289g;
            e34 e34Var = a10Var.f212269a;
            WalletLqtSaveFetchUI walletLqtSaveFetchUI = WalletLqtSaveFetchUI.this;
            if (e34Var != null) {
                walletLqtSaveFetchUI.f168053w1.a(e34Var, new g7(this));
            } else {
                Long lValueOf = null;
                if (a10Var.f212270b != null) {
                    if (walletLqtSaveFetchUI.f168059y1 != 0) {
                        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.WalletLqtSaveFetchUI", "last compliance usecase wast not stopped as expected!", null);
                    }
                    byte[] data = wCPayLqtSaveFetchUIShowDialogEvent.f52289g.f212270b;
                    h7 h7Var = new h7(this);
                    kotlin.jvm.internal.o.g(data, "data");
                    if (!(data.length == 0)) {
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        ITransmitKvData iTransmitKvDataCreate = ITransmitKvData.create();
                        iTransmitKvDataCreate.putBinary("half_page_view_data", data);
                        iTransmitKvDataCreate.putLong("usecase_platform_session", jCurrentTimeMillis);
                        mq4.p pVar = (mq4.p) bv4.n0.c(mq4.p.class);
                        if (pVar != null) {
                            pVar.startUseCase("complianceHalfPage", iTransmitKvDataCreate, new com.tencent.mm.plugin.wallet_core.utils.y(h7Var));
                        }
                        lValueOf = Long.valueOf(jCurrentTimeMillis);
                    }
                    walletLqtSaveFetchUI.f168059y1 = lValueOf != null ? lValueOf.longValue() : 0L;
                } else {
                    gy4 gy4Var = a10Var.f212271c;
                    if (gy4Var != null) {
                        com.tencent.mm.plugin.wallet.balance.model.lqt.f0 f0Var = new com.tencent.mm.plugin.wallet.balance.model.lqt.f0();
                        f0Var.f167606a = gy4Var;
                        com.tencent.mm.plugin.wallet.balance.model.lqt.g0 g0Var = new com.tencent.mm.plugin.wallet.balance.model.lqt.g0(f0Var);
                        int i16 = WalletLqtSaveFetchUI.L1;
                        com.tencent.mm.ui.widget.dialog.o3 o3VarF7 = walletLqtSaveFetchUI.f7(null, g0Var, null);
                        walletLqtSaveFetchUI.S6(o3VarF7, g0Var);
                        o3VarF7.A();
                    }
                }
            }
            return false;
        }
    }

    /* renamed from: com.tencent.mm.plugin.wallet.balance.ui.lqt.WalletLqtSaveFetchUI$46 */
    public class AnonymousClass46 extends IListener<KindaBindCardEvent> {
        public AnonymousClass46(androidx.lifecycle.y yVar) {
            super(yVar);
            this.__eventId = 572563856;
        }

        @Override // com.tencent.mm.sdk.event.IListener
        public boolean callback(IEvent iEvent) {
            KindaBindCardEvent kindaBindCardEvent = (KindaBindCardEvent) iEvent;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletLqtSaveFetchUI", "KindaBindCardEvent callback", null);
            if (kindaBindCardEvent == null) {
                return false;
            }
            com.tencent.mm.wallet_core.model.i1.a();
            WalletLqtSaveFetchUI walletLqtSaveFetchUI = WalletLqtSaveFetchUI.this;
            ei eiVar = kindaBindCardEvent.f51801g;
            if (eiVar != null) {
                if (eiVar.f212703a) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletLqtSaveFetchUI", "KindaBindCardEvent bindCard Succ", null);
                    int i16 = WalletLqtSaveFetchUI.L1;
                    walletLqtSaveFetchUI.f168030g.f167593d.b(walletLqtSaveFetchUI.T, walletLqtSaveFetchUI.f168038p0, 1).s(new l7(this, walletLqtSaveFetchUI.V6()));
                } else {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletLqtSaveFetchUI", "KindaBindCardEvent bindCard Cancel", null);
                }
            }
            walletLqtSaveFetchUI.K1.dead();
            return true;
        }
    }

    public WalletLqtSaveFetchUI() {
        com.tencent.mm.plugin.wallet.balance.model.lqt.v2 v2Var = new com.tencent.mm.plugin.wallet.balance.model.lqt.v2((com.tencent.mm.plugin.wallet.balance.model.lqt.c2) this.f167917e.b(this, com.tencent.mm.plugin.wallet.balance.model.lqt.c2.class), (com.tencent.mm.plugin.wallet.balance.model.lqt.h2) this.f167917e.a(this, com.tencent.mm.plugin.wallet.balance.model.lqt.h2.class), this, 1, 0);
        this.f168029f = v2Var;
        this.f168030g = new com.tencent.mm.plugin.wallet.balance.model.lqt.a3(v2Var);
        this.U = -1L;
        this.W = false;
        this.f168055x0 = false;
        this.f168033l1 = false;
        this.f168039p1 = false;
        this.f168041q1 = false;
        this.f168043r1 = false;
        this.f168045s1 = "";
        this.f168047t1 = false;
        this.f168049u1 = com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getColor(R.color.FG_1);
        this.f168051v1 = "";
        this.f168056x1 = false;
        this.f168059y1 = 0L;
        this.B1 = true;
        this.C1 = false;
        this.D1 = new d7(this);
        this.E1 = new HashMap();
        this.F1 = new u6(this);
        com.tencent.mm.app.b0 b0Var = com.tencent.mm.app.b0.f50648d;
        this.G1 = new AnonymousClass42(b0Var);
        this.H1 = 0;
        this.I1 = new i7(this);
        this.J1 = new j7(this);
        this.K1 = new AnonymousClass46(b0Var);
    }

    public static void L6(WalletLqtSaveFetchUI walletLqtSaveFetchUI, int i16) {
        walletLqtSaveFetchUI.getClass();
        if (i16 == 0) {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(20287, 15);
        } else if (i16 == 1) {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(17084, 27);
        } else {
            if (i16 != 2) {
                return;
            }
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(17084, 29);
        }
    }

    public static void M6(WalletLqtSaveFetchUI walletLqtSaveFetchUI) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletLqtSaveFetchUI", "reportSelectCardClicked, has show tips: %s", Boolean.valueOf(walletLqtSaveFetchUI.G));
        if (walletLqtSaveFetchUI.G) {
            walletLqtSaveFetchUI.G = false;
            walletLqtSaveFetchUI.f168052w.setVisibility(8);
            com.tencent.mm.plugin.wallet.balance.model.lqt.l0 l0Var = com.tencent.mm.plugin.wallet.balance.model.lqt.l0.f167643q;
            boolean z16 = walletLqtSaveFetchUI.T == 1;
            l0Var.a(z16);
            d34 d34Var = z16 ? l0Var.f167646a : l0Var.f167647b;
            if (d34Var != null) {
                d34Var.f397044q = null;
            }
        }
    }

    public static void N6(WalletLqtSaveFetchUI walletLqtSaveFetchUI, com.tencent.mm.ui.widget.dialog.o3 o3Var, fo foVar) {
        walletLqtSaveFetchUI.getClass();
        if (o3Var == null || foVar == null) {
            return;
        }
        o3Var.z();
        boolean z16 = true;
        walletLqtSaveFetchUI.f168041q1 = true;
        int i16 = foVar.f399230d;
        if (i16 == 1) {
            walletLqtSaveFetchUI.finish();
            return;
        }
        if (i16 == 2) {
            com.tencent.mm.wallet_core.ui.r1.Y(walletLqtSaveFetchUI.getContext(), foVar.f399231e, true);
            return;
        }
        if (i16 == 3) {
            com.tencent.mm.wallet_core.ui.r1.d0(foVar.f399232f, foVar.f399231e, 0, 1000);
            return;
        }
        if (i16 != 4) {
            walletLqtSaveFetchUI.f168041q1 = false;
            o3Var.z();
            return;
        }
        if ("weixin://weui/selectbackcarddialog".equals(foVar.f399231e)) {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(20287, 14);
            walletLqtSaveFetchUI.d7(walletLqtSaveFetchUI.f168051v1, 0);
            return;
        }
        boolean zEquals = "weixin://mmpaylqt/lqtfetchui".equals(foVar.f399231e);
        View.OnClickListener onClickListener = walletLqtSaveFetchUI.F1;
        if (zEquals) {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(20287, 13);
            if (onClickListener != null) {
                onClickListener.onClick(null);
                return;
            }
            return;
        }
        if ("weixin://mmpaylqt/lqtsaveui".equals(foVar.f399231e)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletLqtSaveFetchUI", "bottom dialog click continue to save", null);
            if (onClickListener != null) {
                onClickListener.onClick(null);
                return;
            }
            return;
        }
        if (!"weixin://mmpaylqt/continuesave".equals(foVar.f399231e)) {
            if ("weixin://mmpaylqt/continuefetch".equals(foVar.f399231e)) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletLqtSaveFetchUI", "bottom dialog click continue fetch lqt, show cashier", null);
                com.tencent.mm.plugin.wallet.balance.model.lqt.v2 v2Var = walletLqtSaveFetchUI.f168029f;
                v2Var.getClass();
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LqtSaveFetchLogic", "continue fetch from halfpage", null);
                if (x8.K0(v2Var.f167708g)) {
                    z16 = false;
                } else {
                    v2Var.a();
                }
                if (z16) {
                    return;
                }
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletLqtSaveFetchUI", "continue show fetch cashier fail, request fetch", null);
                if (onClickListener != null) {
                    onClickListener.onClick(null);
                    return;
                }
                return;
            }
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletLqtSaveFetchUI", "bottom dialog click continue save lqt, show cashier", null);
        com.tencent.mm.plugin.wallet.balance.model.lqt.v2 v2Var2 = walletLqtSaveFetchUI.f168029f;
        v2Var2.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LqtSaveFetchLogic", "continue save from halfpage", null);
        g35 g35Var = v2Var2.f167716o;
        if (g35Var != null) {
            v2Var2.f167715n = true;
            ((HashMap) v2Var2.f167714m).put(g35Var.f399594f, v2Var2.f167704c);
            v2Var2.c(v2Var2.f167716o, v2Var2.f167717p);
        } else {
            v2Var2.f167715n = false;
            z16 = false;
        }
        if (z16) {
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletLqtSaveFetchUI", "continue show save cashier fail, request save", null);
        if (onClickListener != null) {
            onClickListener.onClick(null);
        }
    }

    public static void O6(WalletLqtSaveFetchUI walletLqtSaveFetchUI, gy4 gy4Var, int i16, fo foVar) {
        walletLqtSaveFetchUI.getClass();
        String str = gy4Var.f400385p;
        if (x8.K0(str)) {
            str = "";
        }
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(29133, str, Integer.valueOf(i16), Integer.valueOf(foVar.f399230d), foVar.f399231e);
    }

    public static void P6(WalletLqtSaveFetchUI walletLqtSaveFetchUI) {
        if (walletLqtSaveFetchUI.f168056x1) {
            return;
        }
        walletLqtSaveFetchUI.f168056x1 = true;
        if (walletLqtSaveFetchUI.X6().f412645r) {
            walletLqtSaveFetchUI.mWcKeyboard.u();
        }
    }

    public final void Q6(boolean z16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletLqtSaveFetchUI", "check enable: %s, %s", Boolean.valueOf(z16), Boolean.valueOf(this.f168033l1));
        if (!z16 || this.f168033l1) {
            U6(false);
            return;
        }
        if (this.T != 1) {
            if (!this.f168055x0 || (this.H.getSelectRedeemType() == null && this.H.getRedeemTypeList() != null && !this.H.getRedeemTypeList().isEmpty())) {
                U6(false);
                return;
            }
            if (this.H.getSelectRedeemType() != null) {
                int i16 = this.H.getSelectRedeemType().f415896d;
            }
            U6(true);
            return;
        }
        if (this.f168044s.getVisibility() != 0) {
            if (this.f168055x0) {
                U6(true);
            }
        } else if (this.f168048u.isChecked() && this.f168055x0) {
            U6(true);
        } else {
            U6(false);
        }
    }

    public final void R6() {
        WalletLqtArriveTimeLayout walletLqtArriveTimeLayout = this.H;
        walletLqtArriveTimeLayout.f167901h = false;
        List list = walletLqtArriveTimeLayout.f167897d;
        if (list != null) {
            list.clear();
        }
        walletLqtArriveTimeLayout.f167899f = null;
        walletLqtArriveTimeLayout.f167898e.clear();
        walletLqtArriveTimeLayout.setVisibility(4);
    }

    public final void S6(com.tencent.mm.ui.widget.dialog.o3 o3Var, com.tencent.mm.plugin.wallet.balance.model.lqt.g0 g0Var) {
        gy4 gy4Var;
        fo foVar;
        if (o3Var == null) {
            return;
        }
        long jL0 = com.tencent.mm.wallet_core.ui.r1.l0(this.f168032i.getText() + "", "100");
        char c16 = (g0Var == null || (gy4Var = g0Var.f167609a) == null || ((foVar = gy4Var.f400380h) == null && gy4Var.f400381i == null)) ? (char) 0 : (foVar == null || gy4Var.f400381i == null) ? (char) 2 : (char) 1;
        gy4 gy4Var2 = g0Var.f167609a;
        if (c16 == 2) {
            o3Var.F = new w6(this, gy4Var2, o3Var);
            return;
        }
        if (c16 == 1) {
            x6 x6Var = new x6(this, o3Var, gy4Var2, g0Var, jL0);
            y6 y6Var = new y6(this, o3Var, gy4Var2, g0Var, jL0);
            o3Var.D = x6Var;
            o3Var.E = y6Var;
        }
        o3Var.l(new z6(this));
    }

    public final double T6(String str, String str2, int i16) {
        try {
            return new BigDecimal(x8.F(str.trim(), 0.0d) == 0.0d ? "0" : str.trim()).divide(new BigDecimal(str2.trim()), 5, i16).doubleValue();
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.WalletLqtSaveFetchUI", e16, "", new Object[0]);
            return 0.0d;
        }
    }

    public final void U6(boolean z16) {
        this.mWcKeyboard.e(z16);
    }

    public final List V6() {
        List<Bankcard> listC = com.tencent.mm.plugin.wallet.balance.model.lqt.l0.f167643q.c(this.T == 1);
        if (listC == null || listC.size() == 0) {
            listC = me4.f1.aa().da().n(true);
        }
        LinkedList linkedList = new LinkedList();
        for (Bankcard bankcard : listC) {
            if (!bankcard.E0() || me4.f1.aa().da().y()) {
                if (this.T == 1 && (bankcard.field_support_lqt_turn_in == 1 || bankcard.E0())) {
                    linkedList.add(bankcard);
                }
                if (this.T == 2 && (bankcard.field_support_lqt_turn_out == 1 || bankcard.E0())) {
                    linkedList.add(bankcard);
                }
            } else {
                linkedList.add(bankcard);
            }
        }
        return linkedList;
    }

    public final int W6() {
        com.tencent.mm.plugin.wallet.balance.model.lqt.l1 l1VarB = com.tencent.mm.plugin.wallet.balance.model.lqt.l1.b();
        return l1VarB.a() == null ? getIntent().getIntExtra("lqt_balance", 0) : l1VarB.a().f416205f;
    }

    public final vm4 X6() {
        int intExtra = getIntent().getIntExtra("entrance_type", 0);
        com.tencent.mm.plugin.wallet.balance.model.lqt.l0.f167643q.getClass();
        byte[] bArrDecode = Base64.decode(com.tencent.mm.sdk.platformtools.r4.H("WCPay.OnClickPurchaseRes").getString(((String) rg0.j1.u().d().l(2, "")) + intExtra, ""), 0);
        vm4 vm4Var = new vm4();
        if (bArrDecode.length > 0) {
            try {
                vm4Var.parseFrom(bArrDecode);
            } catch (Exception unused) {
            }
        }
        return vm4Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:623:0x059c  */
    /* JADX WARN: Removed duplicated region for block: B:626:0x05a1  */
    /* JADX WARN: Removed duplicated region for block: B:627:0x05a5  */
    /* JADX WARN: Removed duplicated region for block: B:647:0x05e9  */
    /* JADX WARN: Removed duplicated region for block: B:649:0x05ec  */
    /* JADX WARN: Removed duplicated region for block: B:650:0x0664  */
    /* JADX WARN: Removed duplicated region for block: B:688:0x080e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void Y6(boolean r30) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 2581
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.wallet.balance.ui.lqt.WalletLqtSaveFetchUI.Y6(boolean):void");
    }

    public final int Z6(String str, String str2) {
        try {
            double dF = x8.F(str, 0.0d);
            double dF2 = x8.F(str2, 0.0d);
            if (dF == 0.0d) {
                str = "0";
            }
            BigDecimal bigDecimal = new BigDecimal(str);
            if (dF2 == 0.0d) {
                str2 = "0";
            }
            return bigDecimal.multiply(new BigDecimal(str2)).intValue();
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.WalletLqtSaveFetchUI", e16, "", new Object[0]);
            return 0;
        }
    }

    public void a7() {
        com.tencent.mm.sdk.platformtools.x3.l(this.I1);
        com.tencent.mm.sdk.platformtools.x3.l(this.J1);
    }

    public final void b7(CharSequence charSequence) {
        this.f168040q.setText(charSequence);
        if (x8.J0(charSequence)) {
            this.f168040q.setVisibility(8);
        } else {
            this.f168040q.setVisibility(0);
        }
    }

    public final void c7(String str, String str2, String str3, TextView textView, com.tencent.mm.wallet_core.ui.z zVar) {
        if (str == null) {
            return;
        }
        StringBuilder sb6 = new StringBuilder(str);
        if (x8.K0(str2)) {
            textView.setText(sb6.toString());
            return;
        }
        int length = sb6.length();
        sb6.append(str2);
        textView.setText(sb6.toString());
        com.tencent.mm.wallet_core.ui.r1.y0(textView, sb6.toString(), length, sb6.length(), new com.tencent.mm.wallet_core.ui.a0((com.tencent.mm.wallet_core.ui.z) new m7(this, str, str2, str3, zVar), true), this);
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI
    public void cleanUiData(int i16) {
        View.OnClickListener onClickListener;
        if (i16 != 1 || (onClickListener = this.F1) == null) {
            return;
        }
        onClickListener.onClick(null);
    }

    public final void d7(String str, int i16) {
        this.E1.clear();
        ye4.d dVar = new ye4.d(this);
        boolean zNa = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Na(iw1.d0.clicfg_payment_select_remove_confirm_button_android, false);
        com.tencent.mm.plugin.wallet.balance.model.lqt.l0 l0Var = com.tencent.mm.plugin.wallet.balance.model.lqt.l0.f167643q;
        int i17 = this.T;
        l0Var.getClass();
        List<Bankcard> listC = l0Var.c(i17 == 1);
        if (listC == null || listC.size() == 0) {
            listC = me4.f1.aa().da().n(true);
        }
        LinkedList linkedList = new LinkedList();
        for (Bankcard bankcard : listC) {
            if (!bankcard.E0() || me4.f1.aa().da().y()) {
                if (i17 == 1 && (bankcard.field_support_lqt_turn_in == 1 || bankcard.E0())) {
                    linkedList.add(bankcard);
                }
                if (i17 == 2 && (bankcard.field_support_lqt_turn_out == 1 || bankcard.E0())) {
                    linkedList.add(bankcard);
                }
            } else {
                linkedList.add(bankcard);
            }
        }
        this.f168058y0 = linkedList;
        com.tencent.mm.plugin.wallet.balance.model.lqt.l0 l0Var2 = com.tencent.mm.plugin.wallet.balance.model.lqt.l0.f167643q;
        boolean z16 = this.T == 1;
        l0Var2.a(z16);
        d34 d34Var = z16 ? l0Var2.f167646a : l0Var2.f167647b;
        Bankcard bankcard2 = this.V;
        String str2 = bankcard2 != null ? bankcard2.field_bindSerial : null;
        if (x8.K0(str2)) {
            str2 = this.X;
            if (x8.K0(str2)) {
                rg0.j1.i();
                str2 = (String) rg0.j1.u().d().m(com.tencent.mm.storage.y2.USERINFO_LQT_DEFAULTCARD_STRING_SYNC, "");
            }
        }
        int i18 = 0;
        while (true) {
            if (i18 >= ((LinkedList) this.f168058y0).size()) {
                i18 = 0;
                break;
            }
            Bankcard bankcard3 = (Bankcard) ((LinkedList) this.f168058y0).get(i18);
            if (!x8.K0(bankcard3.field_bindSerial) && str2.equals(bankcard3.field_bindSerial)) {
                break;
            } else {
                i18++;
            }
        }
        dVar.f435242c = new s5(this, dVar);
        com.tencent.mm.ui.widget.dialog.o3 o3Var = dVar.f435240a;
        if (zNa) {
            dVar.f435243d = new t5(this, dVar, i16, str);
        } else {
            o3Var.F = new u5(this, dVar, i16, str);
        }
        View viewInflate = View.inflate(this, R.layout.btw, null);
        TextView textView = (TextView) viewInflate.findViewById(R.id.ixu);
        TextView textView2 = (TextView) viewInflate.findViewById(R.id.ixt);
        if (d34Var != null && !TextUtils.isEmpty(d34Var.f397045r)) {
            textView.setText(d34Var.f397045r);
            if (TextUtils.isEmpty(d34Var.f397046s)) {
                textView2.setVisibility(8);
            } else {
                textView2.setText(d34Var.f397046s);
                textView2.setVisibility(0);
            }
        } else if (this.T == 1) {
            textView.setText(R.string.kqt);
            textView2.setText(R.string.kqs);
        } else {
            textView.setText(R.string.kp5);
            textView2.setText(R.string.kp4);
        }
        oj.o0(textView.getPaint(), 0.8f);
        View viewFindViewById = viewInflate.findViewById(R.id.cx_);
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/wallet/balance/ui/lqt/WalletLqtSaveFetchUI", "showBankCardDialog", "(Ljava/lang/String;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/wallet/balance/ui/lqt/WalletLqtSaveFetchUI", "showBankCardDialog", "(Ljava/lang/String;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewInflate.findViewById(R.id.iwt).setOnClickListener(new v5(this, dVar));
        viewInflate.findViewById(R.id.iwt).setContentDescription(getString(R.string.kdv));
        com.tencent.mm.plugin.wallet.balance.model.lqt.l0 l0Var3 = com.tencent.mm.plugin.wallet.balance.model.lqt.l0.f167643q;
        boolean z17 = this.T == 1;
        l0Var3.a(z17);
        d34 d34Var2 = z17 ? l0Var3.f167646a : l0Var3.f167647b;
        if (d34Var2 != null ? d34Var2.f397036f : false) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletLqtSaveFetchUI", "isNoSupportLqtBank", null);
        } else {
            tw4.g4 g4Var = new tw4.g4(this);
            int i19 = this.T;
            if (i19 == 1) {
                g4Var.r(0, getString(R.string.kqy), null, getResources().getDrawable(R.raw.icons_outlined_pay_cards), getResources().getColor(R.color.FG_2), false);
            } else if (i19 == 2) {
                g4Var.r(0, getString(R.string.kpd), null, getResources().getDrawable(R.raw.icons_outlined_pay_cards), getResources().getColor(R.color.FG_2), false);
            }
            if (zNa) {
                g4Var.t(1, "", true);
            }
            w5 w5Var = new w5(this, dVar);
            dVar.f435246g = g4Var;
            dVar.f435244e = w5Var;
        }
        if (zNa) {
            dVar.f435250k = false;
        } else {
            dVar.f435250k = true;
        }
        o3Var.w(getResources().getString(R.string.kl_));
        dVar.f435252m = i18;
        dVar.f435251l = true;
        o3Var.s(viewInflate);
        dVar.f435249j = viewInflate;
        dVar.d();
        LinearLayout linearLayout = (LinearLayout) viewInflate.findViewById(R.id.iuk);
        linearLayout.setFocusable(true);
        linearLayout.setContentDescription(textView.getText().toString() + textView2.getText().toString());
        com.tencent.mm.sdk.platformtools.x3.i(new x5(this, linearLayout), 500L);
    }

    public final void e7(TextView textView, boolean z16, x30 x30Var, com.tencent.mm.ui.widget.dialog.o3 o3Var, com.tencent.mm.plugin.wallet.balance.model.lqt.g0 g0Var, com.tencent.mm.plugin.wallet.balance.model.lqt.g0 g0Var2, int i16) {
        if (x30Var != null) {
            String str = (!z16 || TextUtils.isEmpty(x30Var.f413967d)) ? "" : x30Var.f413967d;
            if (TextUtils.isEmpty(x30Var.f413968e)) {
                if (TextUtils.isEmpty(str)) {
                    return;
                }
                textView.setVisibility(0);
                textView.setText(str);
                return;
            }
            int length = str.length();
            String str2 = str + x30Var.f413968e;
            com.tencent.mm.wallet_core.ui.r1.y0(textView, str2, length, str2.length(), new com.tencent.mm.wallet_core.ui.a0((com.tencent.mm.wallet_core.ui.z) new e7(this, i16, x30Var, g0Var, g0Var2, o3Var), true), getContext());
            textView.setVisibility(0);
        }
    }

    public final com.tencent.mm.ui.widget.dialog.o3 f7(com.tencent.mm.plugin.wallet.balance.model.lqt.g0 g0Var, com.tencent.mm.plugin.wallet.balance.model.lqt.g0 g0Var2, com.tencent.mm.plugin.wallet.balance.model.lqt.g0 g0Var3) {
        gy4 gy4Var;
        int i16;
        int i17;
        int i18;
        int i19;
        View view;
        fo foVar;
        if (g0Var2 == null || (gy4Var = g0Var2.f167609a) == null) {
            return null;
        }
        int i26 = (gy4Var.f400378f == 0 && TextUtils.isEmpty(gy4Var.f400376d)) ? 0 : 3;
        int i27 = (gy4Var == null || ((foVar = gy4Var.f400380h) == null && gy4Var.f400381i == null)) ? 0 : (foVar == null || gy4Var.f400381i == null) ? 2 : 1;
        com.tencent.mm.ui.widget.dialog.o3 o3Var = new com.tencent.mm.ui.widget.dialog.o3(getContext(), i27, i26);
        if (i26 == 3) {
            if (gy4Var.f400378f == 0) {
                LinearLayout linearLayout = new LinearLayout(this);
                linearLayout.setPadding(is4.a.f(this, R.dimen.cz), is4.a.f(this, R.dimen.db), is4.a.f(this, R.dimen.cz), is4.a.f(this, R.dimen.dv));
                linearLayout.setOrientation(1);
                if (!TextUtils.isEmpty(gy4Var.f400376d)) {
                    TextView textView = new TextView(this);
                    linearLayout.addView(textView);
                    textView.setGravity(3);
                    LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(textView.getLayoutParams());
                    layoutParams.width = -1;
                    layoutParams.height = -2;
                    layoutParams.gravity = 3;
                    textView.setTextSize(1, 17.0f);
                    textView.setTextColor(getResources().getColor(R.color.fa));
                    oj.o0(textView.getPaint(), 0.8f);
                    textView.setText(gy4Var.f400376d);
                    textView.setLayoutParams(layoutParams);
                }
                i16 = -2;
                view = linearLayout;
            } else {
                View viewInflate = View.inflate(this, R.layout.btw, null);
                WeImageView weImageView = (WeImageView) viewInflate.findViewById(R.id.iwt);
                weImageView.setContentDescription(getString(R.string.b9a));
                TextView textView2 = (TextView) viewInflate.findViewById(R.id.ixu);
                oj.o0(textView2.getPaint(), 0.8f);
                TextView textView3 = (TextView) viewInflate.findViewById(R.id.ixt);
                if (gy4Var.f400378f == 2) {
                    weImageView.setImageResource(R.raw.icons_outlined_back);
                    weImageView.setIconColor(getResources().getColor(R.color.FG_0));
                    weImageView.setContentDescription(getString(R.string.ig));
                }
                i16 = -2;
                weImageView.setOnClickListener(new c7(this, o3Var, gy4Var, g0Var, g0Var2));
                if (TextUtils.isEmpty(gy4Var.f400376d)) {
                    textView2.setVisibility(8);
                    i19 = 0;
                } else {
                    i19 = 0;
                    textView2.setVisibility(0);
                    textView2.setText(gy4Var.f400376d);
                }
                if (TextUtils.isEmpty(gy4Var.f400377e)) {
                    textView3.setVisibility(8);
                } else {
                    textView3.setVisibility(i19);
                    textView3.setText(gy4Var.f400377e);
                }
                view = viewInflate;
            }
            o3Var.s(view);
        } else {
            i16 = -2;
        }
        x30 x30Var = gy4Var.f400379g;
        if (x30Var != null) {
            LinearLayout linearLayout2 = new LinearLayout(this);
            linearLayout2.setOrientation(1);
            if (TextUtils.isEmpty(x30Var.f413967d)) {
                i18 = R.dimen.dv;
            } else {
                TextView textView4 = new TextView(this);
                linearLayout2.addView(textView4);
                LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(textView4.getLayoutParams());
                layoutParams2.width = -1;
                layoutParams2.height = i16;
                if (TextUtils.isEmpty(gy4Var.f400376d)) {
                    layoutParams2.topMargin = is4.a.f(this, R.dimen.db);
                    i18 = R.dimen.dv;
                } else {
                    i18 = R.dimen.dv;
                    layoutParams2.topMargin = is4.a.f(this, R.dimen.dv);
                }
                textView4.setTextColor(getResources().getColor(R.color.fa));
                if (gy4Var.f400378f != 0 || TextUtils.isEmpty(gy4Var.f400376d)) {
                    textView4.setTextSize(1, 17.0f);
                    oj.o0(textView4.getPaint(), 0.8f);
                } else {
                    textView4.setTextSize(1, 15.0f);
                }
                textView4.setText(x30Var.f413967d);
                textView4.setLayoutParams(layoutParams2);
            }
            if (!TextUtils.isEmpty(x30Var.f413968e)) {
                TextView textView5 = new TextView(this);
                linearLayout2.addView(textView5);
                LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(textView5.getLayoutParams());
                layoutParams3.width = -1;
                layoutParams3.height = i16;
                layoutParams3.topMargin = is4.a.f(this, i18);
                textView5.setTextSize(1, 14.0f);
                oj.o0(textView5.getPaint(), 0.8f);
                textView5.setLayoutParams(layoutParams3);
                textView5.setText(x30Var.f413968e);
                e7(textView5, false, x30Var, o3Var, g0Var2, g0Var3, g0Var2.f167610b);
                textView5.setClickable(true);
                textView5.setOnTouchListener(new com.tencent.mm.pluginsdk.ui.span.w0(this));
            }
            o3Var.j(linearLayout2);
            if (i27 == 0) {
                LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(linearLayout2.getLayoutParams());
                layoutParams4.bottomMargin = is4.a.f(this, R.dimen.dn);
                linearLayout2.setLayoutParams(layoutParams4);
            }
        }
        if (i27 == 2) {
            fo foVar2 = gy4Var.f400380h;
            if (foVar2 != null) {
                o3Var.w(foVar2.f399233g);
            }
            fo foVar3 = gy4Var.f400381i;
            if (foVar3 != null) {
                o3Var.w(foVar3.f399233g);
            }
            i17 = 1;
            o3Var.v(1);
        } else {
            i17 = 1;
        }
        if (i27 == i17) {
            o3Var.m(gy4Var.f400380h.f399233g, gy4Var.f400381i.f399233g);
        }
        return o3Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:82:0x003b  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x003f  */
    @Override // v95.v
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void g4(float r7) {
        /*
            r6 = this;
            android.widget.ScrollView r0 = r6.I
            if (r0 == 0) goto Lc7
            com.tencent.mm.plugin.wallet.balance.ui.lqt.LqtSaveKeyboardToolBarLayout r0 = r6.Q
            if (r0 == 0) goto Lc7
            wq4.wm3 r0 = r0.G
            r1 = 2
            r2 = 1
            r3 = 0
            if (r0 != 0) goto L11
            goto L65
        L11:
            com.tencent.mm.plugin.wallet.balance.ui.lqt.g r4 = com.tencent.mm.plugin.wallet.balance.ui.lqt.h.f168170d
            int r5 = r0.f413536e
            java.lang.Integer r5 = java.lang.Integer.valueOf(r5)
            r4.getClass()
            if (r5 != 0) goto L1f
            goto L27
        L1f:
            int r4 = r5.intValue()
            if (r4 != r2) goto L27
            r4 = r2
            goto L28
        L27:
            r4 = r3
        L28:
            if (r4 == 0) goto L3f
            java.lang.String r4 = r0.f413537f
            if (r4 == 0) goto L3b
            int r4 = r4.length()
            if (r4 <= 0) goto L36
            r4 = r2
            goto L37
        L36:
            r4 = r3
        L37:
            if (r4 != r2) goto L3b
            r4 = r2
            goto L3c
        L3b:
            r4 = r3
        L3c:
            if (r4 == 0) goto L3f
            goto L63
        L3f:
            int r4 = r0.f413536e
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)
            if (r4 != 0) goto L48
            goto L50
        L48:
            int r4 = r4.intValue()
            if (r4 != r1) goto L50
            r4 = r2
            goto L51
        L50:
            r4 = r3
        L51:
            if (r4 == 0) goto L65
            java.util.LinkedList r0 = r0.f413538g
            if (r0 == 0) goto L60
            boolean r0 = r0.isEmpty()
            r0 = r0 ^ r2
            if (r0 != r2) goto L60
            r0 = r2
            goto L61
        L60:
            r0 = r3
        L61:
            if (r0 == 0) goto L65
        L63:
            r0 = r2
            goto L66
        L65:
            r0 = r3
        L66:
            if (r0 == 0) goto Lc7
            int[] r0 = new int[r1]
            android.widget.ScrollView r4 = r6.I
            r4.getLocationOnScreen(r0)
            r0 = r0[r2]
            android.widget.ScrollView r4 = r6.I
            int r4 = r4.getHeight()
            int r0 = r0 + r4
            int r7 = (int) r7
            int r0 = r0 - r7
            int[] r1 = new int[r1]
            com.tencent.mm.wallet_core.ui.formview.WalletFormView r4 = r6.f168032i
            r4.getLocationOnScreen(r1)
            r1 = r1[r2]
            com.tencent.mm.wallet_core.ui.formview.WalletFormView r2 = r6.f168032i
            int r2 = r2.getHeight()
            int r1 = r1 + r2
            java.lang.String r2 = "MicroMsg.WalletLqtSaveFetchUI"
            if (r7 == 0) goto Lb2
            if (r0 < r1) goto L91
            goto Lb2
        L91:
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            java.lang.Object[] r0 = new java.lang.Object[]{r0, r1}
            java.lang.String r1 = "keyboard covered saveForm, %d < %d"
            com.tencent.mm.sdk.platformtools.m2.j(r2, r1, r0)
            android.widget.ScrollView r0 = r6.I
            android.view.ViewGroup$LayoutParams r0 = r0.getLayoutParams()
            android.widget.RelativeLayout$LayoutParams r0 = (android.widget.RelativeLayout.LayoutParams) r0
            r0.bottomMargin = r7
            android.widget.ScrollView r7 = r6.I
            r7.setLayoutParams(r0)
            goto Lc7
        Lb2:
            r7 = 0
            java.lang.String r0 = "keyboard not covering saveForm, reset"
            com.tencent.mm.sdk.platformtools.m2.j(r2, r0, r7)
            android.widget.ScrollView r7 = r6.I
            android.view.ViewGroup$LayoutParams r7 = r7.getLayoutParams()
            android.widget.RelativeLayout$LayoutParams r7 = (android.widget.RelativeLayout.LayoutParams) r7
            r7.bottomMargin = r3
            android.widget.ScrollView r0 = r6.I
            r0.setLayoutParams(r7)
        Lc7:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.wallet.balance.ui.lqt.WalletLqtSaveFetchUI.g4(float):void");
    }

    public final void g7(String str) {
        tw4.e1.D(getContext(), !x8.K0(str) ? str : getString(R.string.kp8), "", getString(R.string.kmf), false, new p7(this));
    }

    @Override // com.tencent.mm.plugin.wallet.balance.ui.lqt.WalletLqtBasePresenterUI, com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.d76;
    }

    public final boolean h7(String str) {
        if (!x8.K0(str)) {
            try {
                JSONObject jSONObject = new JSONObject(str);
                String strOptString = jSONObject.optString("guide_flag");
                String strOptString2 = jSONObject.optString("guide_wording");
                String strOptString3 = jSONObject.optString("left_button_wording");
                String strOptString4 = jSONObject.optString("right_button_wording");
                String strOptString5 = jSONObject.optString("upload_credit_url");
                if ("2".equals(strOptString)) {
                    AppCompatActivity context = getContext();
                    com.tencent.mm.ui.widget.dialog.a aVar = new com.tencent.mm.ui.widget.dialog.a();
                    aVar.A = false;
                    aVar.f198335s = strOptString2;
                    aVar.f198339w = strOptString3;
                    aVar.f198338v = strOptString4;
                    aVar.E = new v7(this, strOptString5);
                    aVar.Z = true;
                    com.tencent.mm.ui.widget.dialog.g0 g0Var = new com.tencent.mm.ui.widget.dialog.g0(context, R.style.wd);
                    g0Var.e(aVar);
                    com.tencent.mm.ui.widget.dialog.a0 a0Var = aVar.f198329m;
                    if (a0Var != null) {
                        a0Var.a(g0Var.f198412r);
                    }
                    g0Var.show();
                    return true;
                }
            } catch (JSONException e16) {
                com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.WalletLqtSaveFetchUI", e16, "", new Object[0]);
            }
        }
        return false;
    }

    public final void i7(boolean z16, String str) {
        if (this.T == 2) {
            zm4 zm4VarA = com.tencent.mm.plugin.wallet.balance.model.lqt.l1.b().a();
            if (this.H.f167901h) {
                if (z16) {
                    if (this.V.E0()) {
                        this.H.b(zm4VarA.f416210n, true);
                    } else {
                        LinkedList linkedList = zm4VarA.f416211o;
                        if (linkedList != null) {
                            Iterator it = linkedList.iterator();
                            while (it.hasNext()) {
                                rc rcVar = (rc) it.next();
                                if (rcVar.f408948d.equals(this.V.field_bindSerial)) {
                                    this.H.b(rcVar.f408949e, true);
                                }
                            }
                        }
                    }
                }
                this.H.setVisibility(4);
                this.H.c(str);
                return;
            }
            if (zm4VarA == null) {
                com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.WalletLqtSaveFetchUI", "no cache!", null);
                return;
            }
            Bankcard bankcard = this.V;
            if (bankcard == null) {
                com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.WalletLqtSaveFetchUI", "no mDefaultBankcard!", null);
                return;
            }
            if (bankcard.E0()) {
                this.H.b(zm4VarA.f416210n, false);
                this.H.c(str);
            } else {
                LinkedList linkedList2 = zm4VarA.f416211o;
                if (linkedList2 != null) {
                    Iterator it5 = linkedList2.iterator();
                    while (it5.hasNext()) {
                        rc rcVar2 = (rc) it5.next();
                        if (rcVar2.f408948d.equals(this.V.field_bindSerial)) {
                            this.H.b(rcVar2.f408949e, false);
                            this.H.c(str);
                        }
                    }
                }
            }
            this.H.setVisibility(4);
            this.I.postDelayed(new v6(this), 100L);
        }
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI
    public boolean isHandleAutoShowNormalStWcKb() {
        this.mWcKeyboard.o();
        return !this.f168043r1 && this.mWcKeyboard.o();
    }

    public final void j7(String str, boolean z16) {
        boolean z17;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletLqtSaveFetchUI", "update tips: %s", str);
        long jL0 = com.tencent.mm.wallet_core.ui.r1.l0(str + "", "100");
        if (jL0 <= 0) {
            if (this.T == 1) {
                Bankcard bankcard = this.V;
                if (bankcard == null || !bankcard.E0()) {
                    b7("");
                } else {
                    b7(this.R);
                }
            } else {
                b7(this.R);
                R6();
            }
            this.f168040q.setTextColor(this.f168049u1);
            this.f168055x0 = false;
            Q6(false);
            return;
        }
        int i16 = this.T;
        if (i16 == 1) {
            Bankcard bankcard2 = this.V;
            if (bankcard2 == null) {
                this.f168055x0 = true;
                Q6(true);
                return;
            }
            if (!bankcard2.E0()) {
                if (this.V.field_dayQuotaKind > 0.0d) {
                    if (jL0 > Z6("" + this.V.field_dayQuotaKind, "100")) {
                        b7(getString(R.string.kqw));
                        this.f168040q.setTextColor(getResources().getColor(R.color.Red_100));
                        this.f168040q.announceForAccessibility(getContext().getString(R.string.kqw));
                        this.f168055x0 = false;
                        Q6(false);
                        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(21467, this.V.field_bankcardType, Long.valueOf(jL0), 1, Double.valueOf(this.V.field_dayQuotaKind));
                        return;
                    }
                }
                b7("");
                this.f168055x0 = true;
                Q6(true);
                return;
            }
            if (this.S != null) {
                if (jL0 > Z6(this.S.H2 + "", "100")) {
                    b7(getString(R.string.kqv));
                    this.f168040q.setTextColor(getResources().getColor(R.color.Red_100));
                    this.f168040q.announceForAccessibility(getContext().getString(R.string.kqv));
                    this.f168055x0 = false;
                    Q6(false);
                    return;
                }
            }
            com.tencent.mm.plugin.wallet.balance.model.lqt.l0 l0Var = com.tencent.mm.plugin.wallet.balance.model.lqt.l0.f167643q;
            int i17 = l0Var.f167656k;
            if (i17 < 0 || jL0 <= i17 || x8.K0(l0Var.f167653h) || x8.K0(l0Var.f167654i) || x8.K0(l0Var.f167655j)) {
                b7(this.R);
                this.f168040q.setTextColor(this.f168049u1);
                this.f168055x0 = true;
                Q6(true);
                return;
            }
            com.tencent.mm.plugin.wallet_core.ui.d7 d7Var = new com.tencent.mm.plugin.wallet_core.ui.d7(2, new a7(this));
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            spannableStringBuilder.append((CharSequence) l0Var.f167653h);
            spannableStringBuilder.append((CharSequence) l0Var.f167654i);
            spannableStringBuilder.setSpan(d7Var, l0Var.f167653h.length(), spannableStringBuilder.length(), 18);
            if (this.f168040q.getText() == null || !this.f168040q.getText().equals(spannableStringBuilder.toString())) {
                com.tencent.mm.plugin.report.service.g0.INSTANCE.c(17084, 9);
            }
            this.f168040q.setOnTouchListener(new com.tencent.mm.pluginsdk.ui.span.w0(getContext()));
            this.f168040q.setClickable(true);
            b7(spannableStringBuilder);
            this.f168040q.setTextColor(this.f168049u1);
            this.f168055x0 = false;
            Q6(false);
            return;
        }
        if (i16 == 2) {
            zm4 zm4VarA = com.tencent.mm.plugin.wallet.balance.model.lqt.l1.b().a();
            int i18 = zm4VarA == null ? 0 : zm4VarA.f416205f;
            int iW6 = zm4VarA == null ? 0 : zm4VarA.f416207h;
            Bankcard bankcard3 = this.V;
            if (bankcard3 == null || !bankcard3.E0()) {
                z17 = false;
            } else {
                iW6 = W6();
                z17 = true;
            }
            if (z17) {
                if (jL0 <= iW6) {
                    b7(this.R);
                    this.f168040q.setTextColor(this.f168049u1);
                    this.f168055x0 = true;
                    i7(z16, str);
                    Q6(true);
                    this.L.setVisibility(8);
                    return;
                }
                b7(getString(R.string.kp9));
                this.f168040q.setTextColor(getResources().getColor(R.color.Red_100));
                this.f168040q.announceForAccessibility(getContext().getString(R.string.kp9));
                this.f168055x0 = false;
                R6();
                Q6(false);
                this.L.setVisibility(8);
                return;
            }
            if (jL0 > i18) {
                b7(getString(R.string.kp9));
                this.f168040q.setTextColor(getResources().getColor(R.color.Red_100));
                this.f168040q.announceForAccessibility(getContext().getString(R.string.kp9));
                this.L.setVisibility(8);
                this.f168055x0 = false;
                R6();
                Q6(false);
                this.L.setVisibility(8);
                return;
            }
            long j16 = iW6;
            if (jL0 <= j16) {
                Bankcard bankcard4 = this.V;
                if (bankcard4 != null && !bankcard4.E0() && this.V.field_dayQuotaKind > 0.0d) {
                    if (jL0 > Z6("" + this.V.field_dayQuotaKind, "100")) {
                        this.L.setVisibility(0);
                        this.M.setText(getString(R.string.kpa, Double.valueOf(this.V.field_dayQuotaKind)));
                        this.N.setVisibility(8);
                        this.L.announceForAccessibility(this.M.getText().toString());
                        this.f168055x0 = false;
                        R6();
                        Q6(false);
                        return;
                    }
                }
                b7(this.R);
                this.f168040q.setTextColor(this.f168049u1);
                this.f168055x0 = true;
                i7(z16, str);
                Q6(true);
                this.L.setVisibility(8);
                return;
            }
            long jL02 = com.tencent.mm.wallet_core.ui.r1.l0(this.f168045s1 + "", "100");
            if (jL0 >= jL02) {
                com.tencent.mm.plugin.report.service.g0.INSTANCE.c(20287, 9);
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletLqtSaveFetchUI", "balance > lqtBalance, balance: %s, previousBalance: %s", Long.valueOf(jL0), Long.valueOf(jL02));
            String string = getString(R.string.kov, Double.valueOf(T6(i18 + "", "100", 2)));
            this.f168040q.setTextColor(this.f168049u1);
            b7(string);
            if (zm4VarA == null || (TextUtils.isEmpty(zm4VarA.f416220x) && zm4VarA.f416221y == null)) {
                this.L.setVisibility(0);
                String string2 = getString(R.string.kpi, Double.valueOf(T6(iW6 + "", "100", 2)));
                int length = string2.length();
                String str2 = string2 + getString(R.string.kpk);
                com.tencent.mm.wallet_core.ui.r1.y0(this.M, str2, length, str2.length(), new com.tencent.mm.wallet_core.ui.a0((com.tencent.mm.wallet_core.ui.z) new b7(this, zm4VarA), true), getContext());
                this.N.setVisibility(8);
                this.L.announceForAccessibility(this.M.getText().toString());
            } else {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletLqtSaveFetchUI", "balance > lqtBalance, go to new redeem to bank exceed tips", null);
                StringBuffer stringBuffer = new StringBuffer();
                if (!TextUtils.isEmpty(zm4VarA.f416220x)) {
                    this.L.setVisibility(0);
                    String str3 = zm4VarA.f416220x;
                    try {
                        str3 = String.format(str3, com.tencent.mm.wallet_core.ui.r1.o(T6(iW6 + "", "100", 2)));
                    } catch (Exception unused) {
                    }
                    this.N.setText(str3);
                    this.N.setVisibility(0);
                    stringBuffer.append(this.N.getText().toString());
                }
                x30 x30Var = zm4VarA.f416221y;
                if (x30Var != null && !TextUtils.isEmpty(x30Var.f413967d)) {
                    String str4 = x30Var.f413967d;
                    try {
                        str4 = String.format(str4, com.tencent.mm.wallet_core.ui.r1.o(T6((jL0 - j16) + "", "100", 2)));
                    } catch (Exception unused2) {
                    }
                    x30 x30Var2 = new x30();
                    x30Var2.f413967d = str4;
                    x30Var2.f413969f = x30Var.f413969f;
                    x30Var2.f413968e = x30Var.f413968e;
                    x30Var2.f413970g = x30Var.f413970g;
                    x30Var2.f413971h = x30Var.f413971h;
                    gy4 gy4Var = zm4VarA.f416222z;
                    com.tencent.mm.plugin.wallet.balance.model.lqt.f0 f0Var = new com.tencent.mm.plugin.wallet.balance.model.lqt.f0();
                    f0Var.f167606a = gy4Var;
                    e7(this.M, true, x30Var2, null, null, new com.tencent.mm.plugin.wallet.balance.model.lqt.g0(f0Var), 10);
                    stringBuffer.append(this.M.getText().toString());
                }
                if (!x8.K0(stringBuffer.toString())) {
                    this.L.announceForAccessibility(stringBuffer.toString());
                }
            }
            this.f168055x0 = false;
            R6();
            Q6(false);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:208:0x02a2  */
    /* JADX WARN: Removed duplicated region for block: B:213:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void k7() throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 680
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.wallet.balance.ui.lqt.WalletLqtSaveFetchUI.k7():void");
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) {
        List list;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletLqtSaveFetchUI", "onActivityResult() requestCode:%s", Integer.valueOf(i16));
        super.onActivityResult(i16, i17, intent);
        if (i16 == 1) {
            this.f168030g.f167593d.b(this.T, this.f168038p0, 1).s(new k7(this));
            return;
        }
        if (i16 == 4097) {
            setResult(i17);
            finish();
            return;
        }
        if (intent != null) {
            intent.putExtra("key_bind_serial", this.X);
        }
        com.tencent.mm.plugin.wallet.balance.model.lqt.v2 v2Var = this.f168029f;
        WalletBaseUI walletBaseUI = v2Var.f167703b;
        if (i16 == 123 && i17 == -1) {
            String stringExtra = intent.getStringExtra("key_bind_serial");
            Orders orders = (Orders) intent.getParcelableExtra("key_orders");
            if (orders == null || (list = orders.M) == null || ((ArrayList) list).size() <= 0) {
                return;
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LqtSaveFetchLogic", "%s onActivityResult, doQueryPurchaseResult, accountType: %s, reqkey: %s", Integer.valueOf(v2Var.hashCode()), Integer.valueOf(v2Var.f167709h), orders.f169643e);
            v2Var.f167705d = ((Orders.Commodity) ((ArrayList) orders.M).get(0)).f169684r;
            String str = (String) ((HashMap) v2Var.f167714m).get(orders.f169643e);
            if (!x8.K0(str)) {
                v2Var.f167704c = str;
            }
            if (walletBaseUI instanceof WalletLqtSaveFetchUI) {
                WalletLqtSaveFetchUI walletLqtSaveFetchUI = (WalletLqtSaveFetchUI) walletBaseUI;
                walletLqtSaveFetchUI.f168043r1 = true;
                walletLqtSaveFetchUI.a7();
            }
            v2Var.b(stringExtra, 0);
            return;
        }
        if (i16 == 456 && i17 == -1) {
            String stringExtra2 = intent.getStringExtra("key_bind_serial");
            String stringExtra3 = intent.getStringExtra("lqt_fetch_enc_pwd");
            String stringExtra4 = intent.getStringExtra("lqt_redeem_listid");
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LqtSaveFetchLogic", "%s onActivityResult, doRedeemFund, accountType: %s, redeemListId: %s", Integer.valueOf(v2Var.hashCode()), Integer.valueOf(v2Var.f167709h), stringExtra4);
            if (walletBaseUI instanceof WalletLqtSaveFetchUI) {
                WalletLqtSaveFetchUI walletLqtSaveFetchUI2 = (WalletLqtSaveFetchUI) walletBaseUI;
                walletLqtSaveFetchUI2.f168043r1 = true;
                walletLqtSaveFetchUI2.a7();
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LqtSaveFetchLogic", "%s doRedeemFund, redeemListId: %s", Integer.valueOf(v2Var.hashCode()), stringExtra4);
            if (x8.K0(v2Var.f167708g)) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LqtSaveFetchLogic", "%s redeemListId is null!!, update from activity result: %s", Integer.valueOf(v2Var.hashCode()), stringExtra4);
                v2Var.f167708g = stringExtra4;
            }
            String stringExtra5 = walletBaseUI.getIntent().getStringExtra("operate_id");
            walletBaseUI.showLoading(true);
            com.tencent.mm.plugin.wallet.balance.model.lqt.f2 f2Var = v2Var.f167702a.f167622d;
            int i18 = v2Var.f167707f;
            String str2 = v2Var.f167708g;
            int i19 = v2Var.f167709h;
            f2Var.getClass();
            ((e65.q) ((e65.q) e65.u.i(Integer.valueOf(i18), stringExtra3, str2, Integer.valueOf(i19), stringExtra5)).u(f2Var).s(new com.tencent.mm.plugin.wallet.balance.model.lqt.i2(v2Var, stringExtra2))).p(new com.tencent.mm.plugin.wallet.balance.model.lqt.u2(v2Var));
        }
    }

    @Override // com.tencent.mm.plugin.wallet.balance.ui.lqt.WalletLqtBasePresenterUI, com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) throws Throwable {
        fixStatusbar(true);
        super.onCreate(bundle);
        setActionbarColor(getResources().getColor(R.color.a07));
        hideActionbarLine();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletLqtSaveFetchUI", "WalletLqtSaveFetchUI onCreate", null);
        this.f168053w1 = new d(this);
        this.f168032i = (WalletFormView) findViewById(R.id.ixn);
        this.f168037p = (ImageView) findViewById(R.id.ael);
        this.f168040q = (TextView) findViewById(R.id.ixk);
        this.f168042r = (TextView) findViewById(R.id.ixl);
        this.f168034m = (TextView) findViewById(R.id.ixo);
        TextView textView = (TextView) findViewById(R.id.iu9);
        this.f168035n = textView;
        oj.o0(textView.getPaint(), 0.8f);
        this.F = (TextView) findViewById(R.id.pf5);
        this.f168028J = (TextView) findViewById(R.id.ixs);
        this.K = (TextView) findViewById(R.id.iul);
        this.P = (TextView) findViewById(R.id.ixm);
        this.f168044s = (ViewGroup) findViewById(R.id.ixp);
        this.f168046t = (TextView) findViewById(R.id.ixr);
        this.f168048u = (CheckBox) findViewById(R.id.ixq);
        this.f168031h = (ViewGroup) findViewById(R.id.j8i);
        this.f168050v = (TextView) findViewById(R.id.h0a);
        this.f168052w = (LinearLayout) findViewById(R.id.lcz);
        this.f168054x = (LinearLayout) findViewById(R.id.iui);
        this.f168057y = (LinearLayout) findViewById(R.id.iug);
        this.f168060z = (TextView) findViewById(R.id.iuh);
        this.A = (LinearLayout) findViewById(R.id.iud);
        this.B = (LinearLayout) findViewById(R.id.iuf);
        this.C = (LinearLayout) findViewById(R.id.iwu);
        this.E = (TextView) findViewById(R.id.iuc);
        this.f168036o = (TextView) findViewById(R.id.acv);
        this.H = (WalletLqtArriveTimeLayout) findViewById(R.id.ixi);
        this.I = (ScrollView) findViewById(R.id.ixe);
        this.L = (LinearLayout) findViewById(R.id.iwg);
        this.M = (TextView) findViewById(R.id.iwh);
        this.N = (TextView) findViewById(R.id.iwi);
        this.D = (LinearLayout) findViewById(R.id.h0e);
        oj.o0(this.N.getPaint(), 0.8f);
        this.T = getIntent().getIntExtra("lqt_save_fetch_mode", 1);
        int intExtra = getIntent().getIntExtra("entrance_type", 0);
        this.f168061z1 = intExtra;
        com.tencent.mm.plugin.wallet.balance.model.lqt.v2 v2Var = this.f168029f;
        v2Var.f167711j = this.T;
        v2Var.f167712k = intExtra;
        getIntent().getIntExtra("lqt_max_redeem_amount", -1);
        getIntent().getStringExtra("lqt_redeem_invalid_amount_hint");
        this.f168038p0 = getIntent().getIntExtra("lqt_account_type", 0);
        if (oj.C()) {
            this.f168052w.setBackground(getResources().getDrawable(R.drawable.ale));
        }
        if (this.T == 1) {
            rg0.j1.i();
            String str = (String) rg0.j1.u().d().m(com.tencent.mm.storage.y2.USERINFO_LQT_DEFAULTCARD_SAVE_STRING_SYNC, "");
            this.X = str;
            if (x8.K0(str)) {
                rg0.j1.i();
                this.X = (String) rg0.j1.u().d().m(com.tencent.mm.storage.y2.USERINFO_LQT_DEFAULTCARD_STRING_SYNC, "");
            }
            this.Z = getIntent().getStringExtra("card_serial");
            this.f168054x.setVisibility(8);
            this.f168057y.setVisibility(0);
            this.A.setVisibility(8);
            this.B.setVisibility(0);
        }
        this.C1 = getIntent().getBooleanExtra("need_pull_keyboard", false);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletLqtSaveFetchUI", "onCreate, accountType: %s, mode: %s, mCurrentSerial: %s", Integer.valueOf(this.f168038p0), Integer.valueOf(this.T), this.X);
        this.f168032i.getTitleTv().setText(com.tencent.mm.wallet_core.model.c2.b());
        WcPayKeyboard wcPayKeyboard = (WcPayKeyboard) findViewById(R.id.pok);
        this.mWcKeyboard = wcPayKeyboard;
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) wcPayKeyboard.getLayoutParams();
        layoutParams.addRule(12);
        this.mWcKeyboard.setLayoutParams(layoutParams);
        if (this.T == 1) {
            setWPKeyboard(this.f168032i.getContentEt(), false, false);
            this.mWcKeyboard.setActionText(getString(R.string.kr2));
            AppCompatActivity activity = getContext();
            kotlin.jvm.internal.o.g(activity, "activity");
            ((fe4.e) d05.z.f207384a.a(activity).a(fe4.e.class)).setValue("keyboard_title_key", getString(R.string.kr2));
        } else {
            this.isVKBFirstTimeShown = false;
            setWPKeyboard(this.f168032i.getContentEt(), false, false);
            this.mWcKeyboard.setActionText(getString(R.string.kpn));
            AppCompatActivity activity2 = getContext();
            kotlin.jvm.internal.o.g(activity2, "activity");
            ((fe4.e) d05.z.f207384a.a(activity2).a(fe4.e.class)).setValue("keyboard_title_key", getString(R.string.kpn));
        }
        if (eo.h.b(27)) {
            this.f168032i.p();
        }
        setWcKbHeightListener(this);
        int i16 = this.T;
        if (i16 == 1) {
            this.f168034m.setText(getString(R.string.kqu));
            this.F.setText(getString(R.string.kqx));
            LqtSaveKeyboardToolBarLayout lqtSaveKeyboardToolBarLayout = new LqtSaveKeyboardToolBarLayout(getContext());
            this.Q = lqtSaveKeyboardToolBarLayout;
            lqtSaveKeyboardToolBarLayout.setOnSelectAmount(new WalletLqtSaveFetchUI$$a(this));
        } else if (i16 == 2) {
            this.f168034m.setText(getString(R.string.kp6));
            this.F.setText(getString(R.string.kpc));
        }
        if (this.f168061z1 == 14) {
            this.f168032i.getContentEt().setOnTouchListener(new g6(this));
        }
        this.f168032i.b(new h6(this));
        setTenpayKBStateListener(new i6(this));
        this.f168032i.getContentEt().setOnEditorActionListener(new j6(this));
        if (this.T == 2) {
            this.H.setCallback(new k6(this));
        }
        int width = this.F.getWidth();
        if (width <= 0) {
            this.F.post(new n6(this));
        } else {
            LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) this.D.getLayoutParams();
            if (layoutParams2 != null) {
                layoutParams2.leftMargin = width;
            }
            this.D.setLayoutParams(layoutParams2);
        }
        b7("");
        this.f168040q.setClickable(true);
        this.f168040q.setOnTouchListener(new com.tencent.mm.pluginsdk.ui.span.w0(this));
        Q6(false);
        this.M.setClickable(true);
        this.M.setOnTouchListener(new com.tencent.mm.pluginsdk.ui.span.w0(this));
        this.N.setClickable(true);
        this.N.setOnTouchListener(new com.tencent.mm.pluginsdk.ui.span.w0(this));
        if (this.T == 1) {
            this.f168031h.setVisibility(4);
            int i17 = this.f168061z1;
            if (i17 == 8 || i17 == 14) {
                setMMTitle(R.string.kr1);
            } else {
                setMMTitle(R.string.kr2);
            }
        } else {
            setMMTitle(R.string.kpn);
        }
        if (this.f168035n.findViewById(R.id.pf4) != null) {
            View viewFindViewById = this.f168035n.findViewById(R.id.pf4);
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/wallet/balance/ui/lqt/WalletLqtSaveFetchUI", "onCreate", "(Landroid/os/Bundle;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/wallet/balance/ui/lqt/WalletLqtSaveFetchUI", "onCreate", "(Landroid/os/Bundle;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        y5 y5Var = new y5(this);
        this.f168035n.setOnClickListener(y5Var);
        if (findViewById(R.id.iu_) != null) {
            findViewById(R.id.iu_).setOnClickListener(y5Var);
        }
        com.tencent.mm.plugin.wallet.balance.model.lqt.l0.f167643q.f167661p.add(this.D1);
        k7();
        this.f168031h.setOnTouchListener(new l6(this));
        this.H1 = 1;
        String stringExtra = getIntent().getStringExtra("fill_money");
        if (x8.F(stringExtra, 0.0d) > 0.0d) {
            this.f168032i.setText(stringExtra);
            j7(stringExtra, false);
        }
        EditText contentEt = this.f168032i.getContentEt();
        TextView titleTv = this.f168032i.getTitleTv();
        float fQ = is4.a.q(this);
        float f16 = js4.e.f284028g;
        if (fQ == 1.0f && f16 == 1.0f) {
            return;
        }
        if (fQ > 1.4f) {
            fQ = 1.4f;
        }
        float textSize = (contentEt.getTextSize() / fQ) / f16;
        contentEt.setTextSize(0, textSize);
        float textSize2 = (titleTv.getTextSize() / fQ) / f16;
        titleTv.setTextSize(0, textSize2);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletLqtSaveFetchUI", "et:" + textSize + " tv:" + textSize2 + " fontScale:" + fQ + " viewScale:" + f16, null);
    }

    @Override // com.tencent.mm.plugin.wallet.balance.ui.lqt.WalletLqtBasePresenterUI, com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        a7();
        com.tencent.mm.plugin.wallet.balance.model.lqt.l0 l0Var = com.tencent.mm.plugin.wallet.balance.model.lqt.l0.f167643q;
        l0Var.f167661p.remove(this.D1);
        l0Var.f167647b = null;
        this.f168029f = null;
        this.f168030g = null;
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.widget.dialog.i
    public void onDialogDismiss(Dialog dialog) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletLqtSaveFetchUI", "onDialogDismiss()", null);
        com.tencent.mm.sdk.platformtools.x3.i(this.I1, 300L);
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyUp(int i16, KeyEvent keyEvent) {
        WcPayKeyboard wcPayKeyboard = this.mWcKeyboard;
        if (wcPayKeyboard == null || !wcPayKeyboard.onKeyUp(i16, keyEvent)) {
            return super.onKeyUp(i16, keyEvent);
        }
        return true;
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onNewIntent(Intent intent) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletLqtSaveFetchUI", "onNewIntent", null);
        super.onNewIntent(intent);
        this.f168030g.f167593d.b(this.T, this.f168038p0, 1).s(new z5(this, V6()));
    }

    @Override // com.tencent.mm.plugin.wallet.balance.ui.lqt.WalletLqtBasePresenterUI, com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletLqtSaveFetchUI", "onPause()", null);
        this.G1.dead();
        if (this.mWcKeyboard.p()) {
            return;
        }
        this.H1 = 3;
    }

    @Override // com.tencent.mm.plugin.wallet.balance.ui.lqt.WalletLqtBasePresenterUI, com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletLqtSaveFetchUI", "onResume() ", null);
        this.G1.alive();
        if (this.H1 == 3 && isHandleAutoShowNormalStWcKb()) {
            com.tencent.mm.sdk.platformtools.x3.i(this.J1, 300L);
        }
        this.H1 = 2;
        if (this.f168039p1) {
            showLoading(false);
            this.f168039p1 = false;
            WCPayUpdateSaveFetchUIEvent wCPayUpdateSaveFetchUIEvent = new WCPayUpdateSaveFetchUIEvent();
            wCPayUpdateSaveFetchUIEvent.f52291g.f212457a = this.T;
            wCPayUpdateSaveFetchUIEvent.e();
            return;
        }
        if (this.f168041q1) {
            this.f168041q1 = false;
            WCPayUpdateSaveFetchUIEvent wCPayUpdateSaveFetchUIEvent2 = new WCPayUpdateSaveFetchUIEvent();
            wCPayUpdateSaveFetchUIEvent2.f52291g.f212457a = this.T;
            wCPayUpdateSaveFetchUIEvent2.e();
        }
    }

    @Override // com.tencent.mm.plugin.wallet.balance.ui.lqt.WalletLqtBasePresenterUI, com.tencent.mm.wallet_core.ui.WalletBaseUI
    public boolean onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) throws Throwable {
        com.tencent.mm.plugin.wallet.balance.model.lqt.v2 v2Var = this.f168029f;
        v2Var.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LqtSaveFetchLogic", "onSceneEnd, errType: %s, errCode: %s, errMsg: %s, scene: %s", Integer.valueOf(i16), Integer.valueOf(i17), str, n1Var);
        if (n1Var instanceof jf4.e0) {
            v2Var.f167710i = me4.f1.aa().da().f345170h;
            e65.b bVar = v2Var.f167713l;
            if (bVar != null) {
                bVar.c(n1Var);
                v2Var.f167713l.resume();
            }
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletLqtSaveFetchUI", "onSceneEnd", null);
        k7();
        return false;
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.plugin.secdata.ui.MMSecDataActivity, com.tencent.mm.plugin.mvvmbase.BaseMvvmActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity
    public void superImportUIComponents(HashSet hashSet) {
        super.superImportUIComponents(hashSet);
        hashSet.add(fe4.e.class);
    }
}
