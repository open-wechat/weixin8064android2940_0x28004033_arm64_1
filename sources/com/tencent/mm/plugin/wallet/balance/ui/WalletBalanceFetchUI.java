package com.tencent.mm.plugin.wallet.balance.ui;

import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.KindaBindCardEvent;
import com.tencent.mm.autogen.events.WalletGetBulletinEvent;
import com.tencent.mm.plugin.wallet_core.model.Bankcard;
import com.tencent.mm.plugin.wallet_core.ui.d7;
import com.tencent.mm.pluginsdk.ui.applet.CdnImageView;
import com.tencent.mm.pluginsdk.wallet.PayInfo;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.w9;
import com.tencent.mm.sdk.platformtools.x3;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.r2;
import com.tencent.mm.storage.y2;
import com.tencent.mm.ui.oj;
import com.tencent.mm.ui.widget.dialog.o3;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import com.tencent.mm.wallet_core.keyboard.WcPayKeyboard;
import com.tencent.mm.wallet_core.ui.WalletBaseUI;
import com.tencent.mm.wallet_core.ui.WcPayBannerView;
import com.tencent.mm.wallet_core.ui.formview.WalletFormView;
import dl.ei;
import java.math.RoundingMode;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import tw4.g4;
import tw4.t4;
import tw4.u7;

@tw4.a(2)
/* loaded from: classes10.dex */
public class WalletBalanceFetchUI extends WalletBaseUI implements z95.i0, v95.v {
    public static final /* synthetic */ int X = 0;
    public TextView A;
    public TextView B;
    public boolean C;
    public boolean D;
    public View E;
    public int F;
    public int G;
    public int H;
    public double I;

    /* renamed from: J */
    public int f167755J;
    public final DecimalFormat K;
    public boolean L;
    public String M;
    public ie4.b N;
    public int P;
    public ye4.d Q;
    public final Runnable R;
    public int S;
    public final Runnable T;
    public final Runnable U;
    public final HashMap V;
    public final IListener W;

    /* renamed from: e */
    public ArrayList f167756e;

    /* renamed from: f */
    public Bankcard f167757f;

    /* renamed from: g */
    public double f167758g;

    /* renamed from: h */
    public String f167759h;

    /* renamed from: i */
    public String f167760i;

    /* renamed from: m */
    public WalletFormView f167761m;

    /* renamed from: n */
    public LinearLayout f167762n;

    /* renamed from: o */
    public View f167763o;

    /* renamed from: p */
    public TextView f167764p;

    /* renamed from: q */
    public TextView f167765q;

    /* renamed from: r */
    public TextView f167766r;

    /* renamed from: s */
    public TextView f167767s;

    /* renamed from: t */
    public ViewGroup f167768t;

    /* renamed from: u */
    public ViewGroup f167769u;

    /* renamed from: v */
    public WcPayBannerView f167770v;

    /* renamed from: w */
    public LinearLayout f167771w;

    /* renamed from: x */
    public TextView f167772x;

    /* renamed from: y */
    public LinearLayout f167773y;

    /* renamed from: z */
    public CdnImageView f167774z;

    /* renamed from: com.tencent.mm.plugin.wallet.balance.ui.WalletBalanceFetchUI$34 */
    public class AnonymousClass34 extends IListener<KindaBindCardEvent> {
        public AnonymousClass34(androidx.lifecycle.y yVar) {
            super(yVar);
            this.__eventId = 572563856;
        }

        @Override // com.tencent.mm.sdk.event.IListener
        public boolean callback(IEvent iEvent) {
            KindaBindCardEvent kindaBindCardEvent = (KindaBindCardEvent) iEvent;
            m2.j("MicroMsg.WalletBalanceFetchUI", "KindaBindCardEvent callback", null);
            if (kindaBindCardEvent == null) {
                return false;
            }
            com.tencent.mm.wallet_core.model.i1.a();
            WalletBalanceFetchUI walletBalanceFetchUI = WalletBalanceFetchUI.this;
            ei eiVar = kindaBindCardEvent.f51801g;
            if (eiVar != null) {
                if (eiVar.f212703a) {
                    m2.j("MicroMsg.WalletBalanceFetchUI", "KindaBindCardEvent bindCard Succ", null);
                    int i16 = WalletBalanceFetchUI.X;
                    walletBalanceFetchUI.S6();
                    walletBalanceFetchUI.L = true;
                    PayInfo payInfo = (PayInfo) walletBalanceFetchUI.getInput().get("key_pay_info");
                    if (payInfo == null) {
                        payInfo = new PayInfo();
                        payInfo.f181654m = walletBalanceFetchUI.f167759h;
                        payInfo.f181649e = 21;
                    }
                    walletBalanceFetchUI.doSceneForceProgress(new jf4.b0(payInfo.f181654m, 4));
                } else {
                    m2.j("MicroMsg.WalletBalanceFetchUI", "KindaBindCardEvent bindCard Cancel", null);
                }
            }
            walletBalanceFetchUI.W.dead();
            return true;
        }
    }

    static {
        w9.a(R.string.fy2);
    }

    public WalletBalanceFetchUI() {
        is4.a.b(a3.f181960a, 270);
        this.f167759h = null;
        this.C = true;
        this.D = true;
        this.F = 0;
        this.G = 0;
        this.H = 0;
        this.I = 0.0d;
        this.f167755J = 0;
        this.K = new DecimalFormat("0.00");
        this.L = false;
        this.P = a3.f181960a.getResources().getColor(R.color.FG_1);
        this.R = new o(this);
        this.S = 0;
        this.T = new l0(this);
        this.U = new f(this);
        this.V = new HashMap();
        this.W = new IListener<KindaBindCardEvent>(com.tencent.mm.app.b0.f50648d) { // from class: com.tencent.mm.plugin.wallet.balance.ui.WalletBalanceFetchUI.34
            public AnonymousClass34(androidx.lifecycle.y yVar) {
                super(yVar);
                this.__eventId = 572563856;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                KindaBindCardEvent kindaBindCardEvent = (KindaBindCardEvent) iEvent;
                m2.j("MicroMsg.WalletBalanceFetchUI", "KindaBindCardEvent callback", null);
                if (kindaBindCardEvent == null) {
                    return false;
                }
                com.tencent.mm.wallet_core.model.i1.a();
                WalletBalanceFetchUI walletBalanceFetchUI = WalletBalanceFetchUI.this;
                ei eiVar = kindaBindCardEvent.f51801g;
                if (eiVar != null) {
                    if (eiVar.f212703a) {
                        m2.j("MicroMsg.WalletBalanceFetchUI", "KindaBindCardEvent bindCard Succ", null);
                        int i16 = WalletBalanceFetchUI.X;
                        walletBalanceFetchUI.S6();
                        walletBalanceFetchUI.L = true;
                        PayInfo payInfo = (PayInfo) walletBalanceFetchUI.getInput().get("key_pay_info");
                        if (payInfo == null) {
                            payInfo = new PayInfo();
                            payInfo.f181654m = walletBalanceFetchUI.f167759h;
                            payInfo.f181649e = 21;
                        }
                        walletBalanceFetchUI.doSceneForceProgress(new jf4.b0(payInfo.f181654m, 4));
                    } else {
                        m2.j("MicroMsg.WalletBalanceFetchUI", "KindaBindCardEvent bindCard Cancel", null);
                    }
                }
                walletBalanceFetchUI.W.dead();
                return true;
            }
        };
    }

    public static void L6(WalletBalanceFetchUI walletBalanceFetchUI) {
        String str;
        String str2;
        int i16;
        Bankcard bankcard = walletBalanceFetchUI.f167757f;
        double d16 = (bankcard == null || (i16 = walletBalanceFetchUI.F) == 0 || (i16 == 1 && bankcard.field_fetch_charge_rate <= 0.0d) || ((i16 == 1 && bankcard.field_fetch_charge_rate > 0.0d && walletBalanceFetchUI.G == 0) || walletBalanceFetchUI.I >= me4.f1.aa().da().f345170h.J2 || walletBalanceFetchUI.f167757f == null)) ? me4.f1.aa().da().f345170h.J2 : me4.f1.aa().da().f345170h.J2 - walletBalanceFetchUI.f167757f.field_full_fetch_charge_fee;
        if (walletBalanceFetchUI.H != 1) {
            walletBalanceFetchUI.f167761m.setText(walletBalanceFetchUI.K.format(d16));
            walletBalanceFetchUI.X6();
            walletBalanceFetchUI.f167755J = 1;
            m2.j("MicroMsg.WalletBalanceFetchUI", "is_full_fetch_direct is 0!", null);
            return;
        }
        m2.j("MicroMsg.WalletBalanceFetchUI", "do fetch direct to pay!", null);
        walletBalanceFetchUI.f167755J = 1;
        Bankcard bankcard2 = walletBalanceFetchUI.f167757f;
        if (bankcard2 != null && !x8.K0(bankcard2.field_forbidWord)) {
            u7.makeText(walletBalanceFetchUI.getContext(), walletBalanceFetchUI.f167757f.field_forbidWord, 0).show();
            return;
        }
        Bankcard bankcard3 = walletBalanceFetchUI.f167757f;
        if (bankcard3 != null) {
            String str3 = bankcard3.field_bankcardType;
            str2 = bankcard3.field_bindSerial;
            str = str3;
        } else {
            str = "";
            str2 = str;
        }
        com.tencent.mm.wallet_core.b.a().getClass();
        com.tencent.mm.wallet_core.b.a().getClass();
        walletBalanceFetchUI.V6(21, walletBalanceFetchUI.f167758g, "1", str, str2, walletBalanceFetchUI.f167755J);
    }

    public static void N6(WalletBalanceFetchUI walletBalanceFetchUI) {
        walletBalanceFetchUI.getClass();
        com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
        Object[] objArr = new Object[4];
        objArr[0] = walletBalanceFetchUI.M;
        objArr[1] = 15;
        Bankcard bankcard = walletBalanceFetchUI.f167757f;
        objArr[2] = bankcard != null ? bankcard.field_bankcardType : "";
        objArr[3] = bankcard != null ? bankcard.field_bindSerial : "";
        g0Var.c(16398, objArr);
        walletBalanceFetchUI.mWcKeyboard.v();
        if (x8.K0(walletBalanceFetchUI.f167757f.f169555l3)) {
            return;
        }
        o3 o3Var = new o3(walletBalanceFetchUI.getContext(), 2, 3);
        o3Var.w(walletBalanceFetchUI.getString(R.string.ke6));
        o3Var.F = new d0(walletBalanceFetchUI, o3Var);
        View viewInflate = View.inflate(walletBalanceFetchUI.getContext(), R.layout.bte, null);
        TextView textView = (TextView) viewInflate.findViewById(R.id.gwd);
        textView.setText(walletBalanceFetchUI.f167757f.f169555l3);
        textView.setTextSize(1, is4.a.q(walletBalanceFetchUI) * 17.0f);
        viewInflate.setPadding(0, is4.a.b(walletBalanceFetchUI, 40), 0, is4.a.b(walletBalanceFetchUI, 16));
        o3Var.s(viewInflate);
        LinearLayout linearLayout = new LinearLayout(walletBalanceFetchUI);
        linearLayout.setOrientation(1);
        LinearLayout linearLayout2 = (LinearLayout) View.inflate(walletBalanceFetchUI, R.layout.btc, null);
        ((TextView) linearLayout2.findViewById(R.id.gw9)).setVisibility(8);
        ((TextView) linearLayout2.findViewById(R.id.gw8)).setText(walletBalanceFetchUI.f167757f.f169556m3);
        linearLayout.addView(linearLayout2);
        ArrayList arrayList = walletBalanceFetchUI.f167757f.f169557n3;
        if (arrayList != null && arrayList.size() > 0) {
            for (int i16 = 0; i16 < walletBalanceFetchUI.f167757f.f169557n3.size(); i16++) {
                LinearLayout linearLayout3 = (LinearLayout) View.inflate(walletBalanceFetchUI, R.layout.btc, null);
                ((TextView) linearLayout3.findViewById(R.id.gw8)).setText((CharSequence) walletBalanceFetchUI.f167757f.f169557n3.get(i16));
                linearLayout.addView(linearLayout3);
            }
        }
        o3Var.j(linearLayout);
        o3Var.A();
    }

    public static void O6(WalletBalanceFetchUI walletBalanceFetchUI) throws Throwable {
        String str;
        String str2;
        int i16 = walletBalanceFetchUI.f167757f.f169560q3;
        com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
        Object[] objArr = new Object[4];
        objArr[0] = walletBalanceFetchUI.M;
        objArr[1] = 13;
        Bankcard bankcard = walletBalanceFetchUI.f167757f;
        objArr[2] = bankcard != null ? bankcard.field_bankcardType : "";
        objArr[3] = bankcard != null ? bankcard.field_bindSerial : "";
        g0Var.c(16398, objArr);
        walletBalanceFetchUI.mWcKeyboard.v();
        Bankcard bankcard2 = walletBalanceFetchUI.f167757f;
        int i17 = bankcard2.f169560q3;
        if (i17 == 1) {
            ArrayList arrayList = bankcard2.f169562s3;
            if (arrayList == null || arrayList.size() <= 0) {
                m2.j("MicroMsg.WalletBalanceFetchUI", "fetch_limit_recommend_bind_serial is null or 0", null);
                return;
            }
            Bankcard bankcardE = me4.f1.aa().da().e((String) arrayList.get(0));
            if (bankcardE == null) {
                m2.e("MicroMsg.WalletBalanceFetchUI", "find bankcard of %s is null", arrayList.get(0));
                return;
            }
            walletBalanceFetchUI.f167757f = bankcardE;
            walletBalanceFetchUI.Y6();
            walletBalanceFetchUI.Z6();
            u7.i(walletBalanceFetchUI, is4.a.r(walletBalanceFetchUI.getContext(), R.string.kfq), R.raw.icons_filled_done);
            return;
        }
        if (i17 == 2) {
            ArrayList arrayListJ = me4.f1.aa().da().j();
            rf4.f fVar = me4.f1.aa().da().f345173k;
            if (fVar != null) {
                String str3 = fVar.f345012i;
                str = fVar.f345011h;
                str2 = str3;
            } else {
                str = "";
                str2 = str;
            }
            ArrayList arrayList2 = new ArrayList();
            if (arrayListJ == null) {
                m2.j("MicroMsg.WalletBalanceFetchUI", "debit is null", null);
            } else {
                Iterator it = arrayListJ.iterator();
                while (it.hasNext()) {
                    Bankcard bankcard3 = (Bankcard) it.next();
                    Iterator it5 = walletBalanceFetchUI.f167757f.f169562s3.iterator();
                    while (it5.hasNext()) {
                        String str4 = (String) it5.next();
                        if (!x8.K0(str4) && str4.equals(bankcard3.field_bindSerial)) {
                            arrayList2.add(bankcard3);
                        }
                    }
                }
            }
            walletBalanceFetchUI.T6(walletBalanceFetchUI.getContext(), arrayList2, walletBalanceFetchUI.f167757f, str, str2, new e0(walletBalanceFetchUI, arrayList2), false);
        }
    }

    public final double P6(double d16) {
        return Math.max(com.tencent.mm.wallet_core.ui.r1.j0("" + (d16 - me4.f1.aa().da().f345173k.f345009f), this.f167757f.field_fetch_charge_rate + "", 2, RoundingMode.HALF_UP).doubleValue(), this.I);
    }

    public final void Q6(jf4.e0 e0Var) throws Throwable {
        fetchData();
        Z6();
        if (this.F != 0) {
            m2.j("MicroMsg.WalletBalanceFetchUI", "showRemainFeeTip is_show_charge =" + this.F, null);
            return;
        }
        rg0.j1.i();
        r2 r2VarD = rg0.j1.u().d();
        y2 y2Var = y2.USERINFO_WALLET_FETCH_CHARGE_TIP_DIALOG_BOOLEAN_SYNC;
        boolean zBooleanValue = ((Boolean) r2VarD.m(y2Var, Boolean.FALSE)).booleanValue();
        rf4.f fVar = me4.f1.aa().da().f345173k;
        if (fVar == null || zBooleanValue) {
            return;
        }
        tw4.e1.A(this, getString(R.string.kvl, com.tencent.mm.wallet_core.ui.r1.m(fVar.f345009f)), getString(R.string.kvm), getString(R.string.kmf), getString(R.string.kvn), new r(this), new s(this), R.color.aaq);
        rg0.j1.i();
        rg0.j1.u().d().x(y2Var, Boolean.TRUE);
    }

    public final void R6(Intent intent) {
        boolean z16 = false;
        if (intent != null && intent.getBooleanExtra("intent_bind_end", false)) {
            z16 = true;
        }
        this.L = z16;
        if (z16) {
            m2.j("MicroMsg.WalletBalanceFetchUI", "onNewIntent() bind card success", null);
            PayInfo payInfo = (PayInfo) getInput().get("key_pay_info");
            if (payInfo == null) {
                payInfo = new PayInfo();
                payInfo.f181654m = this.f167759h;
                payInfo.f181649e = 21;
            }
            doSceneForceProgress(new jf4.b0(payInfo.f181654m, 4));
        }
    }

    public final void S6() {
    }

    public void T6(Context context, List list, Bankcard bankcard, String str, String str2, t4 t4Var, boolean z16) throws Resources.NotFoundException {
        int size;
        ye4.d dVar = this.Q;
        if (dVar != null && dVar.a()) {
            m2.j("MicroMsg.WalletBalanceFetchUI", "mmBottomSheet != null && mmBottomSheet.isShowing(),dont show bottomSheet", null);
            return;
        }
        this.V.clear();
        ye4.d dVar2 = new ye4.d(context);
        this.Q = dVar2;
        dVar2.f435242c = new w(this, list, context);
        g4 g4Var = new g4(this);
        if (z16) {
            g4Var.r(0, getString(R.string.keu), null, getResources().getDrawable(R.raw.icons_outlined_pay_cards), getResources().getColor(R.color.FG_2), false);
        }
        boolean zNa = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Na(iw1.d0.clicfg_payment_select_remove_confirm_button_android, false);
        if (zNa) {
            g4Var.t(1, "", true);
        }
        ye4.d dVar3 = this.Q;
        x xVar = new x(this);
        dVar3.f435246g = g4Var;
        dVar3.f435244e = xVar;
        if (zNa) {
            dVar3.f435243d = new y(this, t4Var);
        } else {
            dVar3.f435240a.F = new z(this, list);
        }
        View viewInflate = View.inflate(this, R.layout.btw, null);
        TextView textView = (TextView) viewInflate.findViewById(R.id.ixu);
        if (!x8.K0(str)) {
            textView.setText(str);
        }
        if (!x8.K0(str2)) {
            ((TextView) viewInflate.findViewById(R.id.ixt)).setText(str2);
        }
        oj.o0(textView.getPaint(), 0.8f);
        View viewFindViewById = viewInflate.findViewById(R.id.cx_);
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/wallet/balance/ui/WalletBalanceFetchUI", "showBankcardBottomSheet", "(Landroid/content/Context;Ljava/util/List;Lcom/tencent/mm/plugin/wallet_core/model/Bankcard;Ljava/lang/String;Ljava/lang/String;Lcom/tencent/mm/ui/base/MMMenuListener$OnMMMenuItemSelectedListener;Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/wallet/balance/ui/WalletBalanceFetchUI", "showBankcardBottomSheet", "(Landroid/content/Context;Ljava/util/List;Lcom/tencent/mm/plugin/wallet_core/model/Bankcard;Ljava/lang/String;Ljava/lang/String;Lcom/tencent/mm/ui/base/MMMenuListener$OnMMMenuItemSelectedListener;Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewInflate.findViewById(R.id.iwt).setOnClickListener(new a0(this));
        viewInflate.findViewById(R.id.iwt).setContentDescription(getString(R.string.kdv));
        ye4.d dVar4 = this.Q;
        dVar4.f435240a.s(viewInflate);
        dVar4.f435249j = viewInflate;
        if (list != null) {
            size = list.size();
            if (bankcard != null) {
                for (int i16 = 0; i16 < list.size(); i16++) {
                    if (((Bankcard) list.get(i16)).field_bindSerial.equals(bankcard.field_bindSerial)) {
                        size = i16;
                    }
                }
            }
        } else {
            size = 0;
        }
        ye4.d dVar5 = this.Q;
        dVar5.f435251l = true;
        dVar5.f435252m = size;
        if (zNa) {
            dVar5.f435250k = false;
        } else {
            dVar5.f435250k = true;
        }
        dVar5.f435240a.w(getResources().getString(R.string.kl_));
        this.Q.d();
        LinearLayout linearLayout = (LinearLayout) viewInflate.findViewById(R.id.iuk);
        linearLayout.setFocusable(true);
        linearLayout.setContentDescription(str + str2);
        x3.i(new b0(this, linearLayout), 500L);
    }

    public final void U6() {
        rf4.n nVarA = rf4.n.a();
        if (nVarA.b()) {
            tw4.e1.r(this, nVarA.f345073b, getString(R.string.yv));
            return;
        }
        Bundle bundle = new Bundle();
        PayInfo payInfo = (PayInfo) getInput().get("key_pay_info");
        if (payInfo == null) {
            payInfo = new PayInfo();
            payInfo.f181654m = this.f167759h;
            payInfo.f181649e = 21;
        }
        bundle.putParcelable("key_pay_info", payInfo);
        bundle.putInt("key_scene", 21);
        boolean z16 = false;
        bundle.putInt("key_bind_scene", 0);
        bundle.putBoolean("key_need_bind_response", true);
        bundle.putInt("key_req_bind_scene", 0);
        bundle.putBoolean("key_is_bind_bankcard", true);
        bundle.putInt("from_bind_ui", 2);
        bundle.putBoolean("key_bind_show_change_card", true);
        if (com.tencent.mm.wallet_core.b.a().b()) {
            this.W.alive();
            com.tencent.mm.wallet_core.model.n1.d(6, bundle.getInt("key_bind_scene"));
            com.tencent.mm.wallet_core.model.i1.b(bundle.getInt("key_bind_scene"));
            ((mq4.p) bv4.n0.c(mq4.p.class)).startBindCardUseCase(this, bundle);
            z16 = true;
        }
        if (z16) {
            return;
        }
        com.tencent.mm.wallet_core.a.j(this, he4.a.class, bundle, null);
    }

    public final void V6(int i16, double d16, String str, String str2, String str3, int i17) {
        Bundle bundle = new Bundle();
        bundle.putInt("payScene", i16);
        bundle.putString("totalFee", com.tencent.mm.wallet_core.ui.r1.j0("" + d16, "100", 0, RoundingMode.HALF_UP).toString());
        bundle.putString("feeType", str);
        bundle.putString("bankType", str2);
        bundle.putString("bindSerial", str3);
        bundle.putString("operation", String.valueOf(i17));
        bundle.putString("reportSessionId", this.M);
        m2.j("MicroMsg.WalletBalanceFetchUI", "startWalletBalanceFetchUseCase totalFee\uff1a%s reportSessionId %s", com.tencent.mm.wallet_core.ui.r1.j0("" + d16, "100", 0, RoundingMode.HALF_UP).toString(), this.M);
        ((mq4.p) bv4.n0.c(mq4.p.class)).startWalletBalanceFetchUseCase(this, bundle);
    }

    public final void W6() {
        if (x8.F(this.f167761m.getText(), 0.0d) <= 0.0d || !this.f167761m.n()) {
            this.mWcKeyboard.e(false);
        } else {
            this.mWcKeyboard.e(true);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:140:0x0243  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x0258  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void X6() {
        /*
            Method dump skipped, instructions count: 628
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.wallet.balance.ui.WalletBalanceFetchUI.X6():void");
    }

    public final void Y6() {
        if (this.f167757f != null) {
            double dJ = com.tencent.mm.wallet_core.ui.r1.j(this.f167757f.f169548e3 + "", "100", 2, RoundingMode.HALF_UP);
            this.I = dJ;
            m2.j("MicroMsg.WalletBalanceFetchUI", "min charge fee: %s", Double.valueOf(dJ));
        }
    }

    public final void Z6() throws Throwable {
        rf4.c cVar;
        rf4.e[] eVarArr;
        if (this.f167761m.getTitleTv() != null) {
            this.f167761m.getTitleTv().setText(String.format(getString(R.string.i09), com.tencent.mm.wallet_core.model.c2.b()));
        } else {
            m2.j("MicroMsg.WalletBalanceFetchUI", "mTotalFeeEHV.getTitleTv() is null", null);
        }
        ImageView imageView = (ImageView) this.f167762n.findViewById(R.id.ael);
        Bankcard bankcard = this.f167757f;
        if (bankcard != null) {
            rf4.k kVarC = uf4.b.c(this, bankcard.field_bankcardType, bankcard.L0());
            String str = kVarC != null ? kVarC.f345049a : "";
            imageView.setImageBitmap(null);
            if (this.f167757f.E0()) {
                imageView.setBackgroundResource(R.drawable.ch9);
            } else {
                s20.f fVar = (s20.f) bv4.n0.c(s20.f.class);
                xf4.c1 c1Var = new xf4.c1(str);
                ((r20.e) fVar).getClass();
                Bitmap bitmapD = yy0.w0.d(c1Var);
                ((r20.e) ((s20.f) bv4.n0.c(s20.f.class))).aa(new h(this, imageView));
                if (bitmapD != null) {
                    imageView.setImageBitmap(com.tencent.mm.sdk.platformtools.x.N(bitmapD, getResources().getDimensionPixelOffset(R.dimen.ae9), getResources().getDimensionPixelOffset(R.dimen.ae9), true, false));
                }
            }
            TextView textView = (TextView) this.f167762n.findViewById(R.id.acd);
            Bankcard bankcard2 = this.f167757f;
            textView.setText(getString(R.string.kfi, bankcard2.field_bankName, bankcard2.field_bankcardTail));
            ((TextView) this.f167762n.findViewById(R.id.acd)).setVisibility(0);
            if (!x8.K0(this.f167757f.field_fetchArriveTimeWording)) {
                ((TextView) this.f167762n.findViewById(R.id.h0a)).setText(this.f167757f.field_fetchArriveTimeWording);
                ((TextView) this.f167762n.findViewById(R.id.h0a)).setVisibility(0);
                if (this.f167757f.field_is_hightlight_pre_arrive_time_wording == 1) {
                    ((TextView) this.f167762n.findViewById(R.id.h0a)).setTextColor(getResources().getColor(R.color.a7));
                } else {
                    ((TextView) this.f167762n.findViewById(R.id.h0a)).setTextColor(getResources().getColor(R.color.tk));
                }
            }
        } else {
            imageView.setImageBitmap(null);
            ((TextView) this.f167762n.findViewById(R.id.acd)).setText(this.f167760i);
            ((TextView) this.f167762n.findViewById(R.id.h0a)).setText("");
            ((TextView) this.f167762n.findViewById(R.id.h0a)).setVisibility(8);
            ((ImageView) this.f167762n.findViewById(R.id.ael)).setImageBitmap(null);
        }
        String str2 = me4.f1.aa().da().f345170h.N2;
        boolean z16 = x8.f182599a;
        this.f167768t.setVisibility(0);
        this.f167769u.setVisibility(8);
        X6();
        Bankcard bankcard3 = me4.f1.aa().da().f345170h;
        if (this.f167757f == null || x8.K0(bankcard3.field_prompt_info_prompt_text)) {
            this.f167767s.setText("");
            this.f167767s.setVisibility(8);
            int color = getContext().getResources().getColor(R.color.FG_1);
            this.P = color;
            this.f167765q.setTextColor(color);
        } else {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(bankcard3.field_prompt_info_prompt_text);
            if (!x8.K0(bankcard3.field_prompt_info_jump_text)) {
                spannableStringBuilder.append((CharSequence) bankcard3.field_prompt_info_jump_text);
            }
            spannableStringBuilder.setSpan(new d7(2, new m(this, bankcard3)), bankcard3.field_prompt_info_prompt_text.length(), spannableStringBuilder.length(), 18);
            this.f167767s.setText(spannableStringBuilder);
            this.f167767s.setOnTouchListener(new com.tencent.mm.pluginsdk.ui.span.w0(getContext()));
            this.f167767s.setVisibility(0);
            int color2 = getContext().getResources().getColor(R.color.FG_0);
            this.P = color2;
            this.f167765q.setTextColor(color2);
        }
        rf4.f fVar2 = me4.f1.aa().da().f345173k;
        removeAllOptionMenu();
        if (fVar2 != null && (cVar = fVar2.f345013j) != null && (eVarArr = cVar.f344986a) != null && eVarArr.length > 0) {
            addIconOptionMenu(0, R.raw.actionbar_icon_dark_more, new k(this, fVar2));
        }
        Bankcard bankcard4 = this.f167757f;
        if (bankcard4 == null) {
            m2.e("MicroMsg.WalletBalanceFetchUI", "updateFetchLimitView mDefaultBankcard is null", null);
            return;
        }
        if (x8.K0(bankcard4.f169554k3)) {
            this.f167771w.setVisibility(8);
        } else {
            this.f167771w.setVisibility(0);
            this.f167772x.setText(this.f167757f.f169554k3);
            if (this.C) {
                this.C = false;
                com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
                Object[] objArr = new Object[4];
                objArr[0] = this.M;
                objArr[1] = 14;
                Bankcard bankcard5 = this.f167757f;
                objArr[2] = bankcard5 != null ? bankcard5.field_bankcardType : "";
                objArr[3] = bankcard5 != null ? bankcard5.field_bindSerial : "";
                g0Var.c(16398, objArr);
            }
        }
        if (x8.K0(this.f167757f.f169558o3)) {
            this.f167773y.setVisibility(8);
            return;
        }
        this.f167773y.setVisibility(0);
        this.A.setText(this.f167757f.f169558o3);
        this.B.setText(this.f167757f.f169561r3);
        this.f167774z.setUrl(this.f167757f.f169559p3);
        if (this.D) {
            this.D = false;
            com.tencent.mm.plugin.report.service.g0 g0Var2 = com.tencent.mm.plugin.report.service.g0.INSTANCE;
            Object[] objArr2 = new Object[4];
            objArr2[0] = this.M;
            objArr2[1] = 12;
            Bankcard bankcard6 = this.f167757f;
            objArr2[2] = bankcard6 != null ? bankcard6.field_bankcardType : "";
            objArr2[3] = bankcard6 != null ? bankcard6.field_bindSerial : "";
            g0Var2.c(16398, objArr2);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:118:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x009d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void fetchData() {
        /*
            Method dump skipped, instructions count: 334
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.wallet.balance.ui.WalletBalanceFetchUI.fetchData():void");
    }

    @Override // v95.v
    public void g4(float f16) {
        View view = this.E;
        if (view != null) {
            RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) view.getLayoutParams();
            layoutParams.bottomMargin = (int) f16;
            this.E.setLayoutParams(layoutParams);
        }
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getForceOrientation() {
        return 1;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.d58;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() {
        setMMTitle(R.string.ket);
        this.E = findViewById(R.id.e17);
        LinearLayout linearLayout = (LinearLayout) findViewById(R.id.acc);
        this.f167762n = linearLayout;
        oj.o0(((TextView) linearLayout.findViewById(R.id.acd)).getPaint(), 0.8f);
        c0 c0Var = new c0(this);
        View viewFindViewById = findViewById(R.id.acc);
        this.f167763o = viewFindViewById;
        viewFindViewById.setOnClickListener(c0Var);
        this.f167762n.setOnClickListener(c0Var);
        WalletFormView walletFormView = (WalletFormView) findViewById(R.id.ach);
        this.f167761m = walletFormView;
        z95.p.g(walletFormView);
        this.f167761m.setOnInputValidChangeListener(this);
        WcPayKeyboard wcPayKeyboard = new WcPayKeyboard(this);
        this.mWcKeyboard = wcPayKeyboard;
        wcPayKeyboard.d(this, -1);
        setWPKeyboard(this.f167761m.getContentEt(), true, false);
        this.mWcKeyboard.setActionText(getString(R.string.kf5));
        AppCompatActivity activity = getContext();
        kotlin.jvm.internal.o.g(activity, "activity");
        ((fe4.c) d05.z.f207384a.a(activity).a(fe4.c.class)).setValue("keyboard_title_key", getString(R.string.kf5));
        this.f167761m.getContentEt().setOnEditorActionListener(new f0(this));
        WcPayBannerView wcPayBannerView = (WcPayBannerView) findViewById(R.id.pga);
        this.f167770v = wcPayBannerView;
        wcPayBannerView.a();
        this.f167771w = (LinearLayout) findViewById(R.id.iu2);
        this.f167772x = (TextView) findViewById(R.id.iu3);
        ((WeImageView) findViewById(R.id.iu1)).setEnableHighlight(true);
        this.f167771w.setOnClickListener(new g0(this));
        this.f167773y = (LinearLayout) findViewById(R.id.itz);
        this.f167774z = (CdnImageView) findViewById(R.id.iu0);
        this.A = (TextView) findViewById(R.id.ity);
        TextView textView = (TextView) findViewById(R.id.itx);
        this.B = textView;
        com.tencent.mm.wallet_core.ui.r1.d(textView);
        this.B.setOnClickListener(new h0(this));
        this.f167764p = (TextView) findViewById(R.id.p_z);
        this.f167765q = (TextView) findViewById(R.id.e15);
        this.f167766r = (TextView) findViewById(R.id.e12);
        this.f167767s = (TextView) findViewById(R.id.e13);
        this.f167768t = (ViewGroup) findViewById(R.id.e14);
        this.f167769u = (ViewGroup) findViewById(R.id.e16);
        oj.o0(this.f167766r.getPaint(), 0.8f);
        this.f167766r.setOnClickListener(new i0(this));
        this.f167761m.b(new j0(this));
        WalletGetBulletinEvent walletGetBulletinEvent = new WalletGetBulletinEvent();
        walletGetBulletinEvent.f52296g.f212979a = "3";
        walletGetBulletinEvent.f181874d = new k0(this, walletGetBulletinEvent);
        walletGetBulletinEvent.e();
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI
    public boolean isHandleAutoShowNormalStWcKb() {
        this.mWcKeyboard.o();
        return this.mWcKeyboard.o();
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI
    public boolean isTransparent() {
        return false;
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) throws Throwable {
        if (i16 != 1) {
            super.onActivityResult(i16, i17, intent);
            return;
        }
        if (i17 != -1 || intent == null) {
            m2.j("MicroMsg.WalletBalanceFetchUI", "onActivityResult cancel select", null);
            return;
        }
        int intExtra = intent.getIntExtra("key_select_index", -1);
        m2.j("MicroMsg.WalletBalanceFetchUI", "onActivityResult select bankcard index is " + intExtra, null);
        ArrayList arrayList = this.f167756e;
        if (arrayList == null || intExtra < 0 || intExtra >= arrayList.size()) {
            ArrayList arrayList2 = this.f167756e;
            if (arrayList2 == null || intExtra < 0 || intExtra > arrayList2.size()) {
                this.f167757f = null;
            }
            U6();
        } else {
            this.f167757f = (Bankcard) this.f167756e.get(intExtra);
        }
        Z6();
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) throws Throwable {
        this.M = UUID.randomUUID().toString();
        super.onCreate(bundle);
        getWindow().setSoftInputMode(2);
        hideActionbarLine();
        R6(getIntent());
        fetchData();
        this.f167760i = getString(R.string.kfj);
        initView();
        Z6();
        com.tencent.mm.wallet_core.model.n1.d(4, 0);
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        x3.l(this.R);
        x3.l(this.T);
        x3.l(this.U);
        super.onDestroy();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.widget.dialog.i
    public void onDialogDismiss(Dialog dialog) {
        m2.j("MicroMsg.WalletBalanceFetchUI", "onDialogDismiss()", null);
        x3.i(this.T, 300L);
    }

    @Override // z95.i0
    public void onInputValidChange(boolean z16) {
        this.f167761m.c(null);
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onNewIntent(Intent intent) {
        S6();
        R6(intent);
        super.onNewIntent(intent);
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        if (this.mWcKeyboard.p()) {
            return;
        }
        this.S = 3;
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        S6();
        super.onResume();
        if (this.S == 3 && isHandleAutoShowNormalStWcKb()) {
            x3.i(this.U, 300L);
        }
        this.S = 2;
        W6();
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI
    public boolean onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) throws Throwable {
        if (i16 != 0 || i17 != 0 || !(n1Var instanceof jf4.e0)) {
            return false;
        }
        jf4.e0 e0Var = (jf4.e0) n1Var;
        Q6(e0Var);
        if (!e0Var.isJumpRemind()) {
            return false;
        }
        com.tencent.mm.wallet_core.model.p0 jumpRemind = e0Var.getJumpRemind();
        jumpRemind.i(this, new n(this, jumpRemind, e0Var));
        return true;
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.plugin.secdata.ui.MMSecDataActivity, com.tencent.mm.plugin.mvvmbase.BaseMvvmActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity
    public void superImportUIComponents(HashSet hashSet) {
        super.superImportUIComponents(hashSet);
        hashSet.add(fe4.c.class);
    }
}
