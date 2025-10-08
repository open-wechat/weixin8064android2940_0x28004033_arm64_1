package com.tencent.mm.plugin.wallet_core.ui;

import android.content.Intent;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.method.KeyListener;
import android.view.KeyEvent;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.ScrollView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.ScanBankCardResultEvent;
import com.tencent.mm.plugin.wallet_core.id_verify.model.Profession;
import com.tencent.mm.plugin.wallet_core.id_verify.model.RealNameBundle;
import com.tencent.mm.plugin.wallet_core.model.Authen;
import com.tencent.mm.plugin.wallet_core.model.Bankcard;
import com.tencent.mm.plugin.wallet_core.model.CreTypeRuleInfo;
import com.tencent.mm.plugin.wallet_core.model.ElementQuery;
import com.tencent.mm.plugin.wallet_core.model.FavorPayInfo;
import com.tencent.mm.plugin.wallet_core.model.Orders;
import com.tencent.mm.plugin.wallet_core.ui.view.WalletPhoneInputView;
import com.tencent.mm.pluginsdk.wallet.PayInfo;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.wallet_core.ui.WalletBaseUI;
import com.tencent.mm.wallet_core.ui.formview.WalletFormView;
import com.tenpay.android.wechat.TenpaySecureEditText;
import com.tenpay.android.wechat.TenpaySecureEncrypt;
import com.tenpay.ndk.Encrypt;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import wq4.l75;
import wq4.uc3;

/* loaded from: classes10.dex */
public class WalletCardElementUI extends WalletBaseUI implements z95.i0, TextView.OnEditorActionListener {

    /* renamed from: k2, reason: collision with root package name */
    public static final /* synthetic */ int f169862k2 = 0;
    public WalletFormView A;
    public WalletFormView B;
    public WalletFormView C;
    public WalletFormView D;
    public WalletFormView E;
    public WalletFormView F;
    public WalletFormView G;
    public String G1;
    public WalletFormView H;
    public String H1;
    public WalletFormView I;
    public String I1;

    /* renamed from: J, reason: collision with root package name */
    public WalletFormView f169863J;
    public String J1;
    public WalletFormView K;
    public Profession[] K1;
    public WalletFormView L;
    public Profession L1;
    public WalletFormView M;
    public String M1;
    public WalletFormView N;
    public String N1;
    public WalletFormView O1;
    public WalletFormView P;
    public WalletFormView Q;
    public int Q1;
    public WalletFormView R;
    public int R1;
    public WalletFormView S;
    public int S1;
    public WalletPhoneInputView T;
    public int T1;
    public ScrollView U;
    public int U1;
    public int V1;
    public WalletFormView W;
    public int W1;
    public int X1;
    public int Y1;
    public int Z1;

    /* renamed from: a2, reason: collision with root package name */
    public int f169864a2;

    /* renamed from: b2, reason: collision with root package name */
    public String f169865b2;

    /* renamed from: c2, reason: collision with root package name */
    public String[] f169866c2;

    /* renamed from: e, reason: collision with root package name */
    public Button f169868e;

    /* renamed from: e2, reason: collision with root package name */
    public boolean f169869e2;

    /* renamed from: f, reason: collision with root package name */
    public TextView f169870f;

    /* renamed from: f2, reason: collision with root package name */
    public int f169871f2;

    /* renamed from: g, reason: collision with root package name */
    public TextView f169872g;

    /* renamed from: g2, reason: collision with root package name */
    public int f169873g2;

    /* renamed from: h, reason: collision with root package name */
    public TextView f169874h;

    /* renamed from: h2, reason: collision with root package name */
    public int f169875h2;

    /* renamed from: i, reason: collision with root package name */
    public TextView f169876i;

    /* renamed from: m, reason: collision with root package name */
    public TextView f169880m;

    /* renamed from: n, reason: collision with root package name */
    public TextView f169881n;

    /* renamed from: o, reason: collision with root package name */
    public TextView f169882o;

    /* renamed from: p, reason: collision with root package name */
    public TextView f169883p;

    /* renamed from: q, reason: collision with root package name */
    public TextView f169886q;

    /* renamed from: q1, reason: collision with root package name */
    public CheckBox f169887q1;

    /* renamed from: r, reason: collision with root package name */
    public TextView f169888r;

    /* renamed from: r1, reason: collision with root package name */
    public CheckBox f169889r1;

    /* renamed from: s, reason: collision with root package name */
    public TextView f169890s;

    /* renamed from: s1, reason: collision with root package name */
    public String f169891s1;

    /* renamed from: t, reason: collision with root package name */
    public TextView f169892t;

    /* renamed from: t1, reason: collision with root package name */
    public String f169893t1;

    /* renamed from: u, reason: collision with root package name */
    public WalletFormView f169894u;

    /* renamed from: u1, reason: collision with root package name */
    public String f169895u1;

    /* renamed from: v, reason: collision with root package name */
    public WalletFormView f169896v;

    /* renamed from: w, reason: collision with root package name */
    public WalletFormView f169898w;

    /* renamed from: w1, reason: collision with root package name */
    public boolean f169899w1;

    /* renamed from: x, reason: collision with root package name */
    public WalletFormView f169900x;

    /* renamed from: x1, reason: collision with root package name */
    public boolean f169902x1;

    /* renamed from: y, reason: collision with root package name */
    public WalletFormView f169903y;

    /* renamed from: z, reason: collision with root package name */
    public WalletFormView f169906z;
    public WalletFormView V = null;
    public ElementQuery X = new ElementQuery();
    public Authen Y = new Authen();
    public Orders Z = null;

    /* renamed from: p0, reason: collision with root package name */
    public PayInfo f169884p0 = null;

    /* renamed from: x0, reason: collision with root package name */
    public Bankcard f169901x0 = null;

    /* renamed from: y0, reason: collision with root package name */
    public Map f169904y0 = null;

    /* renamed from: l1, reason: collision with root package name */
    public g0 f169879l1 = null;

    /* renamed from: p1, reason: collision with root package name */
    public boolean f169885p1 = false;

    /* renamed from: v1, reason: collision with root package name */
    public int f169897v1 = 1;

    /* renamed from: y1, reason: collision with root package name */
    public boolean f169905y1 = false;

    /* renamed from: z1, reason: collision with root package name */
    public boolean f169907z1 = false;
    public boolean A1 = false;
    public boolean B1 = false;
    public boolean C1 = false;
    public boolean D1 = false;
    public boolean E1 = false;
    public String[] F1 = null;
    public final List P1 = new ArrayList();

    /* renamed from: d2, reason: collision with root package name */
    public final List f169867d2 = new ArrayList();

    /* renamed from: i2, reason: collision with root package name */
    public final View.OnClickListener f169877i2 = new e2(this);

    /* renamed from: j2, reason: collision with root package name */
    public final IListener f169878j2 = new IListener<ScanBankCardResultEvent>(com.tencent.mm.app.b0.f50648d) { // from class: com.tencent.mm.plugin.wallet_core.ui.WalletCardElementUI.20
        {
            this.__eventId = 96068484;
        }

        @Override // com.tencent.mm.sdk.event.IListener
        public boolean callback(IEvent iEvent) throws UnsupportedEncodingException {
            ScanBankCardResultEvent scanBankCardResultEvent = (ScanBankCardResultEvent) iEvent;
            if (!(scanBankCardResultEvent instanceof ScanBankCardResultEvent)) {
                com.tencent.mm.sdk.platformtools.m2.f("MicroMsg.WalletCardElmentUI", "mismatched ScanBankCardResultEvent event", null);
                return false;
            }
            Encrypt encrypt = new Encrypt();
            String randomKey = encrypt.getRandomKey();
            String strDesedeEncode = encrypt.desedeEncode(scanBankCardResultEvent.f52073g.f213947a, randomKey);
            Bitmap bitmap = scanBankCardResultEvent.f52073g.f213948b;
            int i16 = WalletCardElementUI.f169862k2;
            WalletCardElementUI walletCardElementUI = WalletCardElementUI.this;
            walletCardElementUI.getClass();
            Bundle bundle = new Bundle();
            bundle.putParcelable("key_bankcard_cropimg", bitmap);
            bundle.putString("key_bankcard_des", randomKey);
            bundle.putString("key_bankcard_id", strDesedeEncode);
            com.tencent.mm.wallet_core.h hVarG = com.tencent.mm.wallet_core.a.g(walletCardElementUI);
            if (hVarG != null) {
                hVarG.E(walletCardElementUI, WalletConfirmCardIDUI.class, bundle, 3);
            }
            return true;
        }
    };

    public final boolean L6() {
        boolean z16;
        boolean z17;
        boolean z18;
        WalletFormView walletFormView;
        WalletFormView walletFormView2;
        WalletFormView walletFormView3;
        WalletFormView walletFormView4;
        WalletFormView walletFormView5;
        WalletFormView walletFormView6;
        WalletFormView walletFormView7;
        WalletFormView walletFormView8;
        WalletFormView walletFormView9;
        WalletFormView walletFormView10;
        WalletFormView walletFormView11;
        WalletFormView walletFormView12;
        WalletFormView walletFormView13;
        WalletFormView walletFormView14;
        WalletFormView walletFormView15;
        WalletFormView walletFormView16;
        WalletFormView walletFormView17;
        WalletFormView walletFormView18;
        WalletFormView walletFormView19;
        WalletFormView walletFormView20;
        WalletFormView walletFormView21;
        WalletFormView walletFormView22 = this.V;
        this.V = null;
        if (this.f169894u.c(null)) {
            z16 = true;
        } else {
            if (this.V == null && walletFormView22 != (walletFormView21 = this.f169894u)) {
                this.V = walletFormView21;
            }
            this.f169876i.setText(R.string.kh9);
            this.f169876i.setTextColor(getResources().getColor(R.color.a2y));
            z16 = false;
        }
        if (!this.f169900x.c(null)) {
            if (this.V == null && walletFormView22 != (walletFormView20 = this.f169900x)) {
                this.V = walletFormView20;
            }
            z16 = false;
        }
        if (!this.W.c(this.f169872g)) {
            if (this.V == null && walletFormView22 != (walletFormView19 = this.W)) {
                this.V = walletFormView19;
            }
            z16 = false;
        }
        if (this.A.c(this.f169881n) || this.f169885p1) {
            z17 = false;
        } else {
            if (this.V == null && walletFormView22 != (walletFormView18 = this.A)) {
                this.V = walletFormView18;
            }
            this.f169881n.setText(R.string.kia);
            this.f169881n.setTextColor(getResources().getColor(R.color.a2y));
            z16 = false;
            z17 = true;
        }
        if (this.f169905y1 && !this.G.c(null)) {
            if (this.V == null && walletFormView22 != (walletFormView17 = this.G)) {
                this.V = walletFormView17;
            }
            z16 = false;
        }
        if (this.f169907z1 && !this.I.c(null)) {
            if (this.V == null && walletFormView22 != (walletFormView16 = this.I)) {
                this.V = walletFormView16;
            }
            z16 = false;
        }
        if (!this.B.c(this.f169881n)) {
            if (z17) {
                this.f169881n.setText(R.string.f49252ki4);
                this.f169881n.setTextColor(getResources().getColor(R.color.a2y));
            } else {
                this.f169881n.setText(R.string.f49253ki5);
                this.f169881n.setTextColor(getResources().getColor(R.color.a2y));
            }
            if (this.V == null && walletFormView22 != (walletFormView15 = this.B)) {
                this.V = walletFormView15;
            }
            z16 = false;
        } else if (z17) {
            this.f169881n.setVisibility(0);
        }
        if (this.f169881n.getVisibility() == 4) {
            if (this.X.f169618g) {
                this.f169881n.setText(getString(R.string.kib));
            } else {
                this.f169881n.setText(getString(R.string.kie));
            }
            this.f169881n.setTextColor(getResources().getColor(R.color.f36062tk));
            this.f169881n.setVisibility(0);
        }
        if (this.f169898w.c(this.f169883p)) {
            z18 = false;
        } else {
            if (this.V == null && walletFormView22 != (walletFormView14 = this.f169898w)) {
                this.V = walletFormView14;
            }
            z16 = false;
            z18 = true;
        }
        if (!this.f169896v.c(this.f169883p)) {
            if (this.V == null && walletFormView22 != (walletFormView13 = this.f169896v)) {
                this.V = walletFormView13;
            }
            z16 = false;
        } else if (z18) {
            this.f169883p.setVisibility(4);
        }
        if (!this.f169887q1.isChecked()) {
            z16 = false;
        }
        if (!this.L.c(this.f169886q)) {
            if (this.V == null && walletFormView22 != (walletFormView12 = this.L)) {
                this.V = walletFormView12;
            }
            z16 = false;
        }
        if (!this.M.c(this.f169886q)) {
            if (this.V == null && walletFormView22 != (walletFormView11 = this.M)) {
                this.V = walletFormView11;
            }
            z16 = false;
        }
        if (!this.N.c(this.f169886q)) {
            if (this.V == null && walletFormView22 != (walletFormView10 = this.N)) {
                this.V = walletFormView10;
            }
            z16 = false;
        }
        if (!this.P.c(this.f169886q)) {
            if (this.V == null && walletFormView22 != (walletFormView9 = this.P)) {
                this.V = walletFormView9;
            }
            z16 = false;
        }
        if (!this.Q.c(this.f169886q)) {
            if (this.V == null && walletFormView22 != (walletFormView8 = this.Q)) {
                this.V = walletFormView8;
            }
            z16 = false;
        }
        if (!this.R.c(this.f169886q)) {
            if (this.V == null && walletFormView22 != (walletFormView7 = this.R)) {
                this.V = walletFormView7;
            }
            z16 = false;
        }
        if (!this.S.c(this.f169886q)) {
            if (this.V == null && walletFormView22 != (walletFormView6 = this.S)) {
                this.V = walletFormView6;
            }
            z16 = false;
        }
        if (this.f169902x1 && !this.C.c(null)) {
            if (this.V == null && walletFormView22 != (walletFormView5 = this.C)) {
                this.V = walletFormView5;
            }
            z16 = false;
        }
        if (this.f169899w1 && !this.D.c(null)) {
            if (this.V == null && walletFormView22 != (walletFormView4 = this.D)) {
                this.V = walletFormView4;
            }
            z16 = false;
        }
        if (this.f169899w1 && !this.E.c(null)) {
            if (this.V == null && walletFormView22 != (walletFormView3 = this.E)) {
                this.V = walletFormView3;
            }
            z16 = false;
        }
        if (this.f169869e2 && !this.F.c(null)) {
            if (this.V == null && walletFormView22 != (walletFormView2 = this.F)) {
                this.V = walletFormView2;
            }
            z16 = false;
        }
        if (this.B1 && !this.f169863J.c(null)) {
            if (this.V == null && walletFormView22 != (walletFormView = this.f169863J)) {
                this.V = walletFormView;
            }
            z16 = false;
        }
        if (z16) {
            this.f169868e.setEnabled(true);
            this.f169868e.setClickable(true);
            if (walletFormView22 != null) {
                walletFormView22.setImeOptions(1073741824);
            }
        } else {
            this.f169868e.setEnabled(false);
            this.f169868e.setClickable(false);
        }
        return z16;
    }

    public final void M6() {
        Map map;
        if (L6()) {
            com.tencent.mm.plugin.wallet_core.utils.a1.e();
            if (!com.tencent.mm.sdk.platformtools.x8.K0(this.X.f169631w)) {
                getInput().putBoolean("key_is_follow_bank_username", this.f169889r1.getVisibility() == 0 && this.f169889r1.isChecked());
                getInput().putString("key_bank_username", this.X.f169631w);
            }
            FavorPayInfo favorPayInfo = (FavorPayInfo) getInput().getParcelable("key_favor_pay_info");
            ElementQuery elementQuery = this.X;
            if (elementQuery != null && favorPayInfo != null && this.f169879l1 != null && (map = this.f169904y0) != null) {
                if (map.containsKey(elementQuery.f169627s)) {
                    favorPayInfo.f169635d = ((f0) this.f169904y0.get(this.X.f169627s)).f170227a.f304569d;
                } else {
                    favorPayInfo.f169635d = this.f169879l1.c(favorPayInfo.f169635d, false);
                }
                getInput().putParcelable("key_favor_pay_info", favorPayInfo);
            }
            Authen authen = new Authen();
            this.Y = authen;
            Bankcard bankcard = this.f169901x0;
            if (bankcard != null) {
                authen.f169527h = bankcard.F2;
                authen.f169536t = bankcard.field_bankcardTail;
            }
            String string = getInput().getString("key_card_id");
            if (this.W.getVisibility() == 0) {
                string = this.W.getText();
            }
            this.Y.f169538v = (PayInfo) getInput().getParcelable("key_pay_info");
            Authen authen2 = this.Y;
            authen2.f169532p = string;
            authen2.f169526g = this.X.f169627s;
            authen2.f169530n = this.f169897v1;
            authen2.f169525f = getInput().getString("key_pwd1");
            if (!com.tencent.mm.sdk.platformtools.x8.K0(this.f169898w.getText())) {
                this.Y.f169533q = this.f169898w.getText();
            }
            this.Y.f169531o = this.B.getText();
            this.Y.f169539w = this.L.getText();
            this.Y.f169540x = this.M.getText();
            Authen authen3 = this.Y;
            authen3.f169541y = this.f169891s1;
            authen3.f169542z = this.f169893t1;
            authen3.A = this.f169895u1;
            authen3.B = this.P.getText();
            this.Y.C = this.Q.getText();
            this.Y.D = this.R.getText();
            this.Y.E = this.S.getText();
            String strG0 = com.tencent.mm.wallet_core.ui.r1.g0(this.Y.f169531o);
            getInput().putString("key_mobile", strG0);
            getInput().putBoolean("key_is_oversea", this.X.I == 2);
            this.Y.f169529m = this.A.getText();
            this.Y.f169528i = this.f169900x.getText();
            this.Y.f169534r = this.f169896v.getText();
            FavorPayInfo favorPayInfo2 = (FavorPayInfo) getInput().getParcelable("key_favor_pay_info");
            if (favorPayInfo2 != null) {
                Authen authen4 = this.Y;
                authen4.G = favorPayInfo2.f169638g;
                authen4.H = favorPayInfo2.f169635d;
            }
            this.Y.M = "+" + this.T.getCountryCode();
            Authen authen5 = this.Y;
            authen5.N = this.R1;
            if (this.S1 == 9999) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletCardElmentUI", "is long term", null);
                this.Y.Q = new TenpaySecureEncrypt().desedeEncode(String.format("%04d%02d%02d", Integer.valueOf(this.S1), Integer.valueOf(this.T1), Integer.valueOf(this.U1)), com.tencent.mm.wallet_core.ui.r1.D());
            } else {
                authen5.Q = this.I.getText();
            }
            this.I.getText();
            this.Y.P = this.f169863J.getText();
            this.f169863J.getText();
            RealNameBundle realNameBundle = (RealNameBundle) getInput().getParcelable("realname_verify_process_bundle");
            if (realNameBundle == null) {
                realNameBundle = new RealNameBundle();
            }
            realNameBundle.f169404d = this.f169900x.getText();
            realNameBundle.I = this.f169871f2 + 1;
            realNameBundle.f169410m = this.G1;
            realNameBundle.f169411n = this.H1;
            realNameBundle.f169412o = this.I1;
            realNameBundle.C = this.E.getText();
            realNameBundle.f169409i = this.L1;
            realNameBundle.f169423z = this.J1;
            realNameBundle.f169419v = this.f169863J.getText();
            realNameBundle.f169407g = this.f169897v1;
            realNameBundle.f169408h = this.f169906z.getText();
            realNameBundle.f169405e = "";
            realNameBundle.f169406f = this.A.getText();
            realNameBundle.D = this.H.getText();
            realNameBundle.f169415r = this.I.getText();
            realNameBundle.f169414q = this.R1;
            getInput().putParcelable("realname_verify_process_bundle", realNameBundle);
            int i16 = this.Y.N;
            Authen authen6 = this.Y;
            String str = authen6.Q;
            String str2 = authen6.P;
            if (O6() && !com.tencent.mm.sdk.platformtools.x8.K0(getInput().getString("key_identity")) && getInput().getInt("key_id_type", -1) != -1 && !com.tencent.mm.sdk.platformtools.x8.K0(getInput().getString("key_true_name"))) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletCardElmentUI", "isForgot process, get identity info from input", null);
                this.Y.f169529m = getInput().getString("key_identity");
                this.Y.f169530n = getInput().getInt("key_id_type", -1);
                this.Y.f169528i = this.M1;
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletCardElmentUI", "authen.true_name\uff1a" + this.Y.f169528i, null);
            }
            Objects.toString(this.Y.f169538v);
            int i17 = this.X.I;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletCardElmentUI", " elemt.bankcardTag : " + this.X.I, null);
            Bundle input = getInput();
            input.putString("key_mobile", strG0);
            input.putParcelable("key_authen", this.Y);
            input.putString("key_bank_phone", this.X.f169630v);
            input.putString("key_country_code", this.G1);
            input.putString("key_province_code", this.H1);
            input.putString("key_city_code", this.I1);
            input.putParcelable("key_profession", this.L1);
            input.putString("key_country_iso", this.J1);
            input.putString("key_bind_card_type", this.Y.f169526g);
            input.putString("key_bind_card_show1", this.X.f169616e);
            input.putString("key_bind_card_show2", getString(2 == this.X.f169626r ? R.string.kki : R.string.kl8));
            String string2 = input.getString("key_bind_card_user_token", null);
            if (!com.tencent.mm.sdk.platformtools.x8.K0(string2)) {
                Authen authen7 = this.Y;
                authen7.R = 1;
                authen7.S = string2;
            }
            this.Y.T = input.getString("kreq_token");
            if (getNetController().d(this.Y, this.Z)) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletCardElmentUI", "process controller deal with!!!", null);
            } else {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.WalletCardElmentUI", "error process in the tenpay!!", null);
            }
        }
    }

    public final void N6(String str) {
        List<ElementQuery> list = ((pb0.a3) bv4.n0.c(pb0.a3.class)).f326223d.f344982b;
        ((ArrayList) this.P1).clear();
        if (list != null) {
            for (ElementQuery elementQuery : list) {
                if (elementQuery.f169616e.equals(str)) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletCardElmentUI", "add element: %s, %s", elementQuery.f169616e, elementQuery.f169627s);
                    ((ArrayList) this.P1).add(elementQuery);
                    if (getInput().getInt("key_bind_scene", -1) == 5 && !elementQuery.R) {
                        elementQuery.f169633y = getString(R.string.l1t);
                    }
                    if (((ArrayList) this.P1).size() >= 2) {
                        return;
                    }
                }
            }
        }
    }

    public final boolean O6() {
        return getInput().getBoolean("key_is_forgot_process", false);
    }

    public final boolean P6() {
        com.tencent.mm.wallet_core.h process = getProcess();
        return process != null && "realname_verify_process".equals(process.e()) && process.f200444c.getInt("real_name_verify_mode", 0) == 4;
    }

    public final void Q6(WalletFormView walletFormView, int i16) {
        aa5.b logicDelegate = walletFormView.getLogicDelegate();
        if (logicDelegate instanceof z95.n) {
            ((z95.n) logicDelegate).f(i16);
            if (i16 == 1) {
                setEditFocusListener(this.A, 1, false, false, false);
            } else {
                setEditFocusListener(this.A, 1, true, false, false);
            }
        }
    }

    public final void R6(WalletFormView walletFormView, String str) {
        if (com.tencent.mm.sdk.platformtools.x8.K0(str)) {
            walletFormView.setVisibility(8);
            return;
        }
        KeyListener keyListener = walletFormView.getKeyListener();
        walletFormView.setKeyListener(null);
        walletFormView.setEnabled(false);
        walletFormView.setClickable(false);
        walletFormView.setText(str);
        walletFormView.setKeyListener(keyListener);
        walletFormView.setVisibility(0);
    }

    public final void S6(boolean z16) {
        if (z16) {
            this.f169888r.setVisibility(this.X.f169634z ? 0 : 8);
            this.L.setVisibility(this.X.f169634z ? 0 : 8);
            this.M.setVisibility(this.X.A ? 0 : 8);
            this.N.setVisibility(this.X.B ? 0 : 8);
            this.P.setVisibility(this.X.E ? 0 : 8);
            this.Q.setVisibility(this.X.G ? 0 : 8);
            this.R.setVisibility(this.X.F ? 0 : 8);
            this.S.setVisibility(this.X.H ? 0 : 8);
            this.f169886q.setVisibility(4);
            return;
        }
        this.f169888r.setVisibility(8);
        this.L.setVisibility(8);
        this.M.setVisibility(8);
        this.N.setVisibility(8);
        this.P.setVisibility(8);
        this.Q.setVisibility(8);
        this.R.setVisibility(8);
        this.S.setVisibility(8);
        this.f169886q.setVisibility(8);
    }

    public final void T6(boolean z16) {
        Map map;
        if (this.X == null) {
            this.X = new ElementQuery();
        }
        ElementQuery elementQuery = this.X;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletCardElmentUI", "element: %s, %s", elementQuery.f169616e, elementQuery.f169627s);
        if (this.X.P == 0) {
            WalletPhoneInputView walletPhoneInputView = this.T;
            walletPhoneInputView.f170687h = 0;
            cv0.a aVar = (cv0.a) ((HashMap) walletPhoneInputView.f170688i).get("86");
            walletPhoneInputView.f170690n = aVar.f206379b;
            String str = aVar.f206380c;
            walletPhoneInputView.f170689m = str;
            walletPhoneInputView.f170683d.setText(str);
            walletPhoneInputView.f170685f.setText(walletPhoneInputView.f170690n);
            walletPhoneInputView.f170683d.setVisibility(8);
            walletPhoneInputView.f170685f.setVisibility(8);
            walletPhoneInputView.f170686g.setVisibility(8);
        } else {
            this.T.c();
            setEditFocusListener(this.T.getPhoneNumberEt(), (EditText) this.T.findViewById(R.id.f42698l30), 0, false, false, true);
        }
        List<pf4.a> list = ((pb0.a3) bv4.n0.c(pb0.a3.class)).f326223d.f344983c;
        if (list != null) {
            for (pf4.a aVar2 : list) {
                if (aVar2.f326917a.equals(this.X.f169627s)) {
                    break;
                }
            }
            aVar2 = null;
        } else {
            aVar2 = null;
        }
        WalletPhoneInputView walletPhoneInputView2 = this.T;
        walletPhoneInputView2.getClass();
        if (aVar2 != null) {
            if (com.tencent.mm.sdk.platformtools.x8.K0(aVar2.f326918b)) {
                walletPhoneInputView2.f170684e.setHint(walletPhoneInputView2.getContext().getString(R.string.kim));
            } else {
                walletPhoneInputView2.f170684e.setHint(aVar2.f326918b);
            }
            if (!com.tencent.mm.sdk.platformtools.x8.K0(aVar2.f326919c)) {
                walletPhoneInputView2.f170692p = aVar2.f326919c;
            }
        }
        ElementQuery elementQuery2 = this.X;
        if (elementQuery2 == null || (map = this.f169904y0) == null || !((HashMap) map).containsKey(elementQuery2.f169627s)) {
            this.f169890s.setVisibility(8);
        } else {
            f0 f0Var = (f0) ((HashMap) this.f169904y0).get(this.X.f169627s);
            this.f169890s.setText(getString(R.string.kh8, com.tencent.mm.wallet_core.ui.r1.m((f0Var == null || f0Var.f170227a == null) ? 0.0d : f0Var.f170229c)));
            this.f169890s.setVisibility(0);
        }
        com.tencent.mm.wallet_core.a.g(this);
        Bankcard bankcard = (Bankcard) getInput().getParcelable("key_bankcard");
        if (!O6() || bankcard == null) {
            if (!com.tencent.mm.sdk.platformtools.x8.K0(this.X.f169616e)) {
                this.f169894u.setText(this.X.f169616e);
                ElementQuery elementQuery3 = this.X;
                if (2 == elementQuery3.f169626r) {
                    this.O1.setVisibility(0);
                    this.O1.setText(getString(R.string.kki));
                } else if (elementQuery3.b()) {
                    this.O1.setVisibility(0);
                    this.O1.setText(getString(R.string.kl8));
                }
            }
            V6(new boolean[]{false}, new WalletFormView[]{this.W}, this.f169870f, this.f169872g, true);
            V6(new boolean[]{true}, new WalletFormView[]{this.f169894u}, this.f169874h, this.f169876i, true);
            this.W.setOnInfoIvClickListener(this.f169877i2);
            if (((pb0.a3) bv4.n0.c(pb0.a3.class)).Ma().p().g()) {
                this.W.getInfoIv().setImageResource(R.raw.wallet_scan_camera);
                this.W.getInfoIv().setVisibility(0);
            } else {
                this.W.getInfoIv().setVisibility(4);
            }
        } else {
            this.W.setHint(getString(R.string.ki9, bankcard.field_bankcardTail));
            U6(new boolean[]{true}, new WalletFormView[]{this.W}, this.f169870f, this.f169872g);
            U6(new boolean[]{false}, new WalletFormView[]{this.f169894u}, this.f169874h, this.f169876i);
        }
        if (z16 && P6()) {
            String string = getInput().getString("realname_verify_process_get_wording_cache");
            try {
                if (!com.tencent.mm.sdk.platformtools.x8.K0(string)) {
                    ((ArrayList) this.f169867d2).addAll(((uc3) new uc3().parseFrom(string.getBytes(wm5.a.f393986a))).E);
                }
            } catch (IOException e16) {
                com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.WalletCardElmentUI", e16, "", new Object[0]);
            }
            RealNameBundle realNameBundle = (RealNameBundle) getInput().getParcelable("realname_verify_process_bundle");
            if (realNameBundle != null) {
                this.M1 = realNameBundle.f169404d;
                ElementQuery elementQuery4 = this.X;
                if (elementQuery4 != null && elementQuery4.a() != null && this.X.a().contains(Integer.valueOf(realNameBundle.f169407g))) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletCardElmentUI", "set cretype: %s", Integer.valueOf(realNameBundle.f169407g), this.X.a());
                    this.f169897v1 = realNameBundle.f169407g;
                    this.f169906z.setText(realNameBundle.f169408h);
                    this.A.setText(realNameBundle.f169405e);
                    Q6(this.A, this.f169897v1);
                    int i16 = realNameBundle.f169416s;
                    if (i16 == 9999) {
                        this.I.setText(getString(R.string.l48));
                        this.S1 = 9999;
                        this.T1 = 12;
                        this.U1 = 31;
                    } else {
                        this.I.setText(String.format("%04d%02d%02d", Integer.valueOf(i16), Integer.valueOf(realNameBundle.f169417t), Integer.valueOf(realNameBundle.f169418u)));
                    }
                    this.H.setText(String.format("%04d%02d%02d", Integer.valueOf(realNameBundle.E), Integer.valueOf(realNameBundle.F), Integer.valueOf(realNameBundle.G)));
                    int i17 = realNameBundle.f169414q;
                    this.R1 = i17;
                    this.G.setText(this.f169866c2[i17]);
                }
                this.f169900x.setText(realNameBundle.f169404d);
                this.G1 = realNameBundle.f169410m;
                this.H1 = realNameBundle.f169411n;
                this.I1 = realNameBundle.f169412o;
                this.D.setText(realNameBundle.f169413p);
                this.E.setText(realNameBundle.C);
                this.J1 = realNameBundle.f169423z;
                this.K.setText(realNameBundle.A);
                Profession profession = realNameBundle.f169409i;
                this.L1 = profession;
                if (profession != null) {
                    this.C.setText(profession.f169402d);
                }
                int i18 = realNameBundle.I;
                int i19 = i18 - 1;
                this.f169871f2 = i19;
                if (i19 < 0) {
                    this.f169871f2 = 0;
                }
                this.F.setText(getString(i18 == 1 ? R.string.j1n : R.string.j1m));
                int i26 = realNameBundle.f169420w;
                this.Y1 = i26;
                int i27 = realNameBundle.f169421x;
                this.Z1 = i27;
                int i28 = realNameBundle.f169422y;
                this.f169864a2 = i28;
                if (i26 > 0 && i27 > 0 && i28 > 0) {
                    this.f169863J.setText(String.format("%04d%02d%02d", Integer.valueOf(i26), Integer.valueOf(this.Z1), Integer.valueOf(this.f169864a2)));
                }
            }
        }
        this.f169905y1 = false;
        this.f169907z1 = false;
        this.B1 = false;
        this.C1 = false;
        if (P6()) {
            Iterator it = ((ArrayList) this.f169867d2).iterator();
            while (it.hasNext()) {
                l75 l75Var = (l75) it.next();
                if (l75Var.f403820d.f413185d == this.f169897v1) {
                    this.f169905y1 = l75Var.f403824h;
                    this.f169907z1 = l75Var.f403823g;
                    this.A1 = l75Var.f403827n;
                    this.B1 = l75Var.f403825i;
                    this.f169869e2 = l75Var.f403829p;
                    this.f169902x1 = l75Var.f403821e;
                    this.f169899w1 = l75Var.f403822f;
                    this.D1 = l75Var.f403826m;
                    this.C1 = true;
                }
            }
        } else {
            ArrayList arrayList = this.X.Q;
            if (arrayList != null && !arrayList.isEmpty()) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletCardElmentUI", "identity type\uff1a %s", Integer.valueOf(this.f169897v1));
                Iterator it5 = this.X.Q.iterator();
                while (it5.hasNext()) {
                    CreTypeRuleInfo creTypeRuleInfo = (CreTypeRuleInfo) it5.next();
                    if (creTypeRuleInfo.f169595d == this.f169897v1) {
                        if (creTypeRuleInfo.f169596e.f169591d == 1) {
                            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletCardElmentUI", "need show cre count", null);
                            this.f169905y1 = true;
                        }
                        if (creTypeRuleInfo.f169596e.f169593f == 1) {
                            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletCardElmentUI", "need show cre expire", null);
                            this.f169907z1 = true;
                        }
                        if (creTypeRuleInfo.f169596e.f169592e == 1) {
                            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletCardElmentUI", "need show birthday", null);
                            this.B1 = true;
                        }
                        if (creTypeRuleInfo.f169596e.f169594g == 1) {
                            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletCardElmentUI", "need show cre type", null);
                            if (((pb0.a3) bv4.n0.c(pb0.a3.class)).Ma().o() > 0) {
                                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletCardElmentUI", "realnamed, show cre type", null);
                                this.C1 = true;
                            }
                        }
                    }
                }
                if (this.f169897v1 == 2 && this.E1) {
                    this.D1 = true;
                } else {
                    this.D1 = false;
                }
            } else if (this.f169897v1 == 2 && this.E1) {
                this.D1 = true;
            } else {
                this.D1 = false;
            }
        }
        if (!this.f169907z1) {
            this.S1 = 0;
            this.T1 = 0;
            this.U1 = 0;
        }
        if (!this.B1) {
            this.Y1 = 0;
            this.Z1 = 0;
            this.f169864a2 = 0;
        }
        if (!this.f169905y1) {
            this.R1 = 0;
        }
        this.f169903y.setVisibility(8);
        ElementQuery elementQuery5 = this.X;
        int i29 = elementQuery5.I;
        ht4.e0 e0Var = Bankcard.f169543t3;
        if ((i29 & 2) > 0) {
            U6(new boolean[]{false, false, false, false, false, false}, new WalletFormView[]{this.f169900x, this.f169906z, this.A, this.G, this.H, this.I}, this.f169880m, this.f169881n);
            this.B.setVisibility(8);
            S6(true);
            U6(new boolean[]{false, false, false, this.B1, this.D1, this.f169869e2}, new WalletFormView[]{this.D, this.E, this.C, this.f169863J, this.K, this.F}, this.f169892t, null);
        } else {
            boolean z17 = elementQuery5.a() != null && this.X.a().size() > 0;
            if (O6() || ((pb0.a3) bv4.n0.c(pb0.a3.class)).Ma().y()) {
                String strQ = ((pb0.a3) bv4.n0.c(pb0.a3.class)).Ma().q();
                if (com.tencent.mm.sdk.platformtools.x8.K0(strQ) && getProcess() != null) {
                    strQ = getProcess().f200444c.getString("key_true_name");
                }
                if (com.tencent.mm.sdk.platformtools.x8.K0(strQ)) {
                    String string2 = getString(R.string.kjk);
                    this.f169900x.setHint(string2);
                    this.f169903y.setHint(string2);
                } else {
                    String string3 = getString(R.string.kjl, com.tencent.mm.wallet_core.ui.r1.A(strQ));
                    this.f169900x.setHint(string3);
                    this.f169903y.setHint(string3);
                }
                if (!O6() || com.tencent.mm.sdk.platformtools.x8.K0(getInput().getString("key_identity")) || getInput().getInt("key_id_type", -1) == -1 || com.tencent.mm.sdk.platformtools.x8.K0(getInput().getString("key_true_name"))) {
                    boolean[] zArr = new boolean[6];
                    zArr[0] = true;
                    zArr[1] = this.C1 || z17;
                    zArr[2] = true;
                    zArr[3] = this.f169905y1;
                    zArr[4] = this.A1;
                    zArr[5] = this.f169907z1;
                    U6(zArr, new WalletFormView[]{this.f169900x, this.f169906z, this.A, this.G, this.H, this.I}, this.f169880m, this.f169881n);
                } else {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletCardElmentUI", "is forgot process, hide id info form", null);
                    U6(new boolean[]{false, false, false, this.f169905y1, this.A1, this.f169907z1}, new WalletFormView[]{this.f169900x, this.f169906z, this.A, this.G, this.H, this.I}, this.f169880m, this.f169881n);
                    this.M1 = getInput().getString("key_true_name");
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletCardElmentUI", "name is " + this.M1, null);
                }
                this.B.setVisibility(0);
            } else {
                boolean[] zArr2 = new boolean[6];
                ElementQuery elementQuery6 = this.X;
                zArr2[0] = elementQuery6.f169618g;
                zArr2[1] = this.C1 || (z17 && elementQuery6.f169619h);
                zArr2[2] = elementQuery6.f169619h;
                zArr2[3] = this.f169905y1;
                zArr2[4] = this.A1;
                zArr2[5] = this.f169907z1;
                U6(zArr2, new WalletFormView[]{this.f169900x, this.f169906z, this.A, this.G, this.H, this.I}, this.f169880m, this.f169881n);
                this.B.setVisibility(0);
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletCardElmentUI", "elemt canModifyName:" + this.X.f169618g + " canModifyIdentity:" + this.X.f169619h, null);
            }
            Bankcard bankcard2 = this.f169901x0;
            if (bankcard2 != null) {
                if (!com.tencent.mm.sdk.platformtools.x8.K0(bankcard2.field_mobile)) {
                    R6(this.B, this.f169901x0.field_mobile);
                }
                if (!com.tencent.mm.sdk.platformtools.x8.K0(this.f169901x0.D2)) {
                    R6(this.f169898w, this.f169901x0.D2);
                }
                if (!com.tencent.mm.sdk.platformtools.x8.K0(this.f169901x0.E2)) {
                    R6(this.f169896v, this.f169901x0.E2);
                }
            }
            if (this.X.f169618g) {
                this.f169881n.setText("");
            } else {
                this.f169881n.setText(getString(R.string.kie));
            }
            if (!com.tencent.mm.sdk.platformtools.x8.K0(this.X.f169622n)) {
                this.A.setText(this.X.f169622n);
            }
            if (((pb0.a3) bv4.n0.c(pb0.a3.class)).Ma().o() > 0) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletCardElmentUI", "has cre_type: %s", Integer.valueOf(((pb0.a3) bv4.n0.c(pb0.a3.class)).Ma().o()));
                this.f169906z.setClickable(false);
                WalletFormView walletFormView = this.f169906z;
                rf4.b1 b1Var = ((pb0.a3) bv4.n0.c(pb0.a3.class)).f326223d;
                b1Var.getClass();
                walletFormView.setText(b1Var.b(this, ((pb0.a3) bv4.n0.c(pb0.a3.class)).Ma().o()));
                this.f169906z.setInputEnable(false);
                Q6(this.A, this.f169897v1);
            } else {
                int size = this.X.a() != null ? this.X.a().size() : 0;
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletCardElmentUI", "cre_type count: %s", Integer.valueOf(size));
                if (size <= 1) {
                    this.f169906z.setClickable(false);
                    this.f169906z.setInputEnable(false);
                    this.A.setInputEnable(true);
                } else {
                    this.f169906z.setClickable(true);
                    this.f169906z.setInputEnable(true);
                    this.A.setInputEnable(true);
                }
                List listA = this.X.a();
                if (listA == null || !listA.contains(Integer.valueOf(this.f169897v1))) {
                    this.f169897v1 = 1;
                }
                if (!((pb0.a3) bv4.n0.c(pb0.a3.class)).f326223d.b(this, this.f169897v1).equals(this.f169865b2)) {
                    com.tencent.mm.plugin.report.service.g0.INSTANCE.c(16816, Integer.valueOf(this.f169897v1));
                }
                this.f169906z.setText(((pb0.a3) bv4.n0.c(pb0.a3.class)).f326223d.b(this, this.f169897v1));
            }
            S6(false);
            boolean z18 = this.f169899w1;
            U6(new boolean[]{this.f169869e2, z18, z18, this.f169902x1, this.B1, this.D1}, new WalletFormView[]{this.F, this.D, this.E, this.C, this.f169863J, this.K}, this.f169892t, null);
        }
        ElementQuery elementQuery7 = this.X;
        U6(new boolean[]{elementQuery7.f169620i, elementQuery7.f169621m}, new WalletFormView[]{this.f169898w, this.f169896v}, this.f169882o, this.f169883p);
        if (this.f169894u.getVisibility() == 0) {
            int i36 = this.X.f169625q;
            if (i36 == 1 || i36 == 2) {
                this.f169876i.setVisibility(8);
            } else if (i36 == 3) {
                this.f169876i.setText(R.string.khd);
                this.f169876i.setVisibility(0);
            } else if (i36 != 4) {
                this.f169876i.setVisibility(8);
            } else {
                this.f169876i.setVisibility(8);
            }
            this.f169876i.setTextColor(getResources().getColor(R.color.a09));
        } else {
            this.f169876i.setVisibility(8);
        }
        if (!com.tencent.mm.sdk.platformtools.x8.K0(this.X.N) && this.f169876i.getVisibility() != 0) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletCardElmentUI", "show pre auth word", null);
            this.f169876i.setText(this.X.N);
            this.f169876i.setVisibility(0);
        }
        if (com.tencent.mm.sdk.platformtools.x8.K0(this.X.f169631w) || !nt0.b2.H(this.X.f169631w) || O6()) {
            this.f169889r1.setVisibility(8);
        } else {
            this.f169889r1.setText(this.X.f169632x);
            this.f169889r1.setVisibility(0);
        }
    }

    public final void U6(boolean[] zArr, WalletFormView[] walletFormViewArr, TextView textView, TextView textView2) {
        V6(zArr, walletFormViewArr, textView, textView2, false);
    }

    public final void V6(boolean[] zArr, WalletFormView[] walletFormViewArr, TextView textView, TextView textView2, boolean z16) {
        int length = zArr.length;
        boolean z17 = false;
        for (int i16 = 0; i16 < length; i16++) {
            if (zArr[i16]) {
                walletFormViewArr[i16].setVisibility(0);
                z17 = true;
            } else {
                walletFormViewArr[i16].setVisibility(8);
                walletFormViewArr[i16].d();
            }
        }
        if (!z17) {
            textView.setVisibility(8);
            if (textView2 != null) {
                textView2.setVisibility(8);
                return;
            }
            return;
        }
        textView.setVisibility(0);
        if (textView2 != null) {
            if (z16) {
                textView2.setVisibility(8);
            } else {
                textView2.setVisibility(4);
            }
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
        return R.layout.d5s;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() {
        this.f169870f = (TextView) findViewById(R.id.pbd);
        WalletFormView walletFormView = (WalletFormView) findViewById(R.id.pbb);
        this.W = walletFormView;
        z95.p.a(walletFormView);
        this.f169872g = (TextView) findViewById(R.id.pbc);
        this.f169880m = (TextView) findViewById(R.id.pbf);
        this.f169900x = (WalletFormView) findViewById(R.id.k3n);
        this.f169903y = (WalletFormView) findViewById(R.id.gcw);
        z95.p.h(this, this.f169900x);
        z95.p.h(this, this.f169903y);
        this.f169906z = (WalletFormView) findViewById(R.id.pby);
        WalletFormView walletFormView2 = (WalletFormView) findViewById(R.id.f41760h83);
        this.A = walletFormView2;
        z95.p.e(walletFormView2);
        this.f169881n = (TextView) findViewById(R.id.pbe);
        this.f169874h = (TextView) findViewById(R.id.f43776pb5);
        this.f169894u = (WalletFormView) findViewById(R.id.pbg);
        this.O1 = (WalletFormView) findViewById(R.id.pbk);
        this.f169876i = (TextView) findViewById(R.id.pb6);
        this.f169890s = (TextView) findViewById(R.id.pb_);
        this.f169882o = (TextView) findViewById(R.id.pb8);
        WalletFormView walletFormView3 = (WalletFormView) findViewById(R.id.cpz);
        this.f169898w = walletFormView3;
        z95.p.c(this, walletFormView3);
        WalletFormView walletFormView4 = (WalletFormView) findViewById(R.id.cqm);
        this.f169896v = walletFormView4;
        z95.p.d(this, walletFormView4);
        this.f169883p = (TextView) findViewById(R.id.pb7);
        this.f169888r = (TextView) findViewById(R.id.f43774pb3);
        this.L = (WalletFormView) findViewById(R.id.g6v);
        this.M = (WalletFormView) findViewById(R.id.ht8);
        this.N = (WalletFormView) findViewById(R.id.a4d);
        this.P = (WalletFormView) findViewById(R.id.f39482mo);
        this.Q = (WalletFormView) findViewById(R.id.f42630ku3);
        this.R = (WalletFormView) findViewById(R.id.l0a);
        WalletFormView walletFormView5 = (WalletFormView) findViewById(R.id.d_j);
        this.S = walletFormView5;
        if (walletFormView5 == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.CommonHintViewConfig", "hy: param error", null);
        } else {
            walletFormView5.setLogicDelegate(new z95.f());
        }
        this.f169886q = (TextView) findViewById(R.id.f43773pb2);
        this.f169887q1 = (CheckBox) findViewById(R.id.f39522nu);
        this.f169889r1 = (CheckBox) findViewById(R.id.f39517np);
        this.f169868e = (Button) findViewById(R.id.kao);
        this.U = (ScrollView) findViewById(R.id.f43808pf3);
        this.C = (WalletFormView) findViewById(R.id.l5u);
        this.D = (WalletFormView) findViewById(R.id.l5m);
        this.E = (WalletFormView) findViewById(R.id.l5l);
        this.F = (WalletFormView) findViewById(R.id.l5v);
        this.G = (WalletFormView) findViewById(R.id.pbv);
        this.H = (WalletFormView) findViewById(R.id.pbw);
        this.I = (WalletFormView) findViewById(R.id.pbx);
        this.f169863J = (WalletFormView) findViewById(R.id.l5n);
        this.K = (WalletFormView) findViewById(R.id.l5o);
        this.f169892t = (TextView) findViewById(R.id.pbi);
        WalletPhoneInputView walletPhoneInputView = (WalletPhoneInputView) findViewById(R.id.jn7);
        this.T = walletPhoneInputView;
        this.B = walletPhoneInputView.getPhoneNumberEt();
        this.f169900x.setOnInputValidChangeListener(this);
        this.f169903y.setOnInputValidChangeListener(this);
        this.W.setOnInputValidChangeListener(this);
        this.f169906z.setOnInputValidChangeListener(this);
        this.A.setOnInputValidChangeListener(this);
        this.B.setOnInputValidChangeListener(new f2(this));
        this.f169898w.setOnInputValidChangeListener(this);
        this.f169896v.setOnInputValidChangeListener(this);
        this.L.setOnInputValidChangeListener(this);
        this.M.setOnInputValidChangeListener(this);
        this.N.setOnInputValidChangeListener(this);
        this.P.setOnInputValidChangeListener(this);
        this.Q.setOnInputValidChangeListener(this);
        this.R.setOnInputValidChangeListener(this);
        this.S.setOnInputValidChangeListener(this);
        this.C.setOnInputValidChangeListener(this);
        this.D.setOnInputValidChangeListener(this);
        this.f169900x.setOnEditorActionListener(this);
        this.f169903y.setOnEditorActionListener(this);
        this.W.setOnEditorActionListener(this);
        this.f169906z.setOnEditorActionListener(this);
        this.A.setOnEditorActionListener(this);
        this.B.setOnEditorActionListener(this);
        this.f169898w.setOnEditorActionListener(this);
        this.f169896v.setOnEditorActionListener(this);
        this.L.setOnEditorActionListener(this);
        this.M.setOnEditorActionListener(this);
        this.N.setOnEditorActionListener(this);
        this.P.setOnEditorActionListener(this);
        this.Q.setOnEditorActionListener(this);
        this.R.setOnEditorActionListener(this);
        this.S.setOnEditorActionListener(this);
        this.D.setOnEditorActionListener(this);
        this.C.setOnEditorActionListener(this);
        this.f169894u.setOnClickListener(new g2(this));
        this.O1.setOnClickListener(new i2(this));
        this.f169906z.setOnClickListener(new j2(this));
        this.G.setOnClickListener(new l2(this));
        this.H.setOnClickListener(new n2(this));
        this.I.setOnClickListener(new p2(this));
        this.F.setOnClickListener(new r2(this));
        this.D.setOnClickListener(new s2(this));
        this.C.setOnClickListener(new u1(this));
        this.f169863J.setOnClickListener(new w1(this));
        this.K.setOnClickListener(new x1(this));
        this.f169887q1.setChecked(true);
        this.f169887q1.setOnCheckedChangeListener(new y1(this));
        findViewById(R.id.f39515nn).setOnClickListener(new z1(this));
        this.N.setOnClickListener(new a2(this));
        this.E.setOnInputValidChangeListener(this);
        this.f169868e.setOnClickListener(new b2(this));
        setEditFocusListener(this.W, 0, false, false, true);
        setEditFocusListener(this.A, 1, false, false, true);
        setEditFocusListener(this.B, 0, false, false, true);
        ElementQuery elementQuery = this.X;
        if (elementQuery != null && !com.tencent.mm.sdk.platformtools.x8.K0(elementQuery.f169633y)) {
            tw4.e1.F(this, this.X.f169633y, null, true, null);
            this.X = null;
        } else if (getInput().getInt("key_bind_scene", -1) == 5 && !this.X.R) {
            tw4.e1.F(this, getString(R.string.l1u), null, true, null);
            this.X.f169616e = null;
        }
        T6(true);
        L6();
        com.tencent.mm.wallet_core.h hVarG = com.tencent.mm.wallet_core.a.g(this);
        if (hVarG == null || !hVarG.s()) {
            return;
        }
        Orders orders = (Orders) getInput().getParcelable("key_orders");
        if (orders == null || orders.f169652p != 1) {
            this.f169885p1 = false;
            return;
        }
        this.f169885p1 = true;
        this.f169900x.setText(com.tencent.mm.wallet_core.ui.r1.A(orders.f169655q));
        this.f169900x.setEnabled(false);
        this.f169900x.setFocusable(false);
        this.f169897v1 = orders.f169659s;
        this.f169906z.setText(((pb0.a3) bv4.n0.c(pb0.a3.class)).f326223d.b(this, this.f169897v1));
        this.f169906z.setEnabled(false);
        this.A.setText(orders.f169657r);
        this.A.setInputEnable(false);
        this.A.setFocusable(false);
        this.f169880m.setText(R.string.kh7);
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletCardElmentUI", "onAcvityResult requestCode:" + i16, null);
        if (this.T.d(i16, i17, intent)) {
            return;
        }
        if (i16 == 6 && i17 == 100) {
            if (com.tencent.mm.sdk.platformtools.x8.K0(intent.getStringExtra("country_name"))) {
                return;
            }
            this.J1 = intent.getStringExtra("iso_code");
            this.K.setText(intent.getStringExtra("country_name"));
            return;
        }
        if (i17 != -1) {
            return;
        }
        if (i16 == 1) {
            this.X = null;
            this.Q1 = 0;
            String stringExtra = intent.getStringExtra("bank_name");
            this.N1 = stringExtra;
            this.f169894u.setText(stringExtra);
            this.O1.setVisibility(0);
            this.O1.setText("");
            N6(this.N1);
            List list = this.P1;
            if (((ArrayList) list).size() == 1) {
                this.X = (ElementQuery) ((ArrayList) list).get(0);
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletCardElmentUI", "select bank: %s, %s", this.N1, Integer.valueOf(((ArrayList) list).size()));
            this.f169901x0 = null;
            T6(false);
        } else if (i16 == 2) {
            String stringExtra2 = intent.getStringExtra("CountryName");
            String stringExtra3 = intent.getStringExtra("Country");
            this.f169891s1 = stringExtra2 + "|" + stringExtra3;
            String stringExtra4 = intent.getStringExtra("ProviceName");
            String stringExtra5 = intent.getStringExtra("CityName");
            if (!com.tencent.mm.sdk.platformtools.x8.K0(intent.getStringExtra("Contact_City"))) {
                this.f169893t1 = stringExtra4 + "|" + intent.getStringExtra("Contact_Province");
                this.f169895u1 = stringExtra5 + "|" + intent.getStringExtra("Contact_City");
                if (com.tencent.mm.sdk.platformtools.x8.K0(stringExtra2)) {
                    this.N.setText(stringExtra4 + " " + stringExtra5);
                } else {
                    this.N.setText(stringExtra2 + " " + stringExtra5);
                }
            } else if (com.tencent.mm.sdk.platformtools.x8.K0(intent.getStringExtra("Contact_Province"))) {
                this.f169895u1 = this.f169891s1;
                this.N.setText(stringExtra2);
            } else {
                this.f169895u1 = stringExtra4 + "|" + intent.getStringExtra("Contact_Province");
                this.N.setText(stringExtra2 + " " + stringExtra4);
            }
            if ("US".equals(stringExtra3) || "CA".equals(stringExtra3) || this.X.F) {
                this.R.setVisibility(0);
            } else {
                this.R.setVisibility(8);
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletCardElmentUI", "onActivityResult for address countryName %s,countryCode %s, provinceName %s, cityName %s, mCity %s", stringExtra2, stringExtra3, stringExtra4, stringExtra5, this.f169895u1);
        } else if (i16 == 3) {
            this.W.set3DesValStr(intent.getStringExtra("key_bankcard_id"));
        } else if (i16 == 4) {
            String stringExtra6 = intent.getStringExtra("CountryName");
            String stringExtra7 = intent.getStringExtra("ProviceName");
            String stringExtra8 = intent.getStringExtra("CityName");
            this.G1 = intent.getStringExtra("Country");
            this.H1 = intent.getStringExtra("Contact_Province");
            this.I1 = intent.getStringExtra("Contact_City");
            StringBuilder sb6 = new StringBuilder();
            if (!com.tencent.mm.sdk.platformtools.x8.K0(stringExtra6)) {
                sb6.append(stringExtra6);
            }
            if (!com.tencent.mm.sdk.platformtools.x8.K0(stringExtra7)) {
                sb6.append(" ");
                sb6.append(stringExtra7);
            }
            if (!com.tencent.mm.sdk.platformtools.x8.K0(stringExtra8)) {
                sb6.append(" ");
                sb6.append(stringExtra8);
            }
            this.D.setText(sb6.toString());
        } else if (i16 == 5) {
            Profession profession = (Profession) intent.getParcelableExtra("key_select_profession");
            this.L1 = profession;
            this.C.setText(profession.f169402d);
        }
        L6();
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        customfixStatusbar(true);
        super.onCreate(bundle);
        this.X = (ElementQuery) getInput().getParcelable("elemt_query");
        this.Z = (Orders) getInput().getParcelable("key_orders");
        this.f169884p0 = (PayInfo) getInput().getParcelable("key_pay_info");
        this.f169897v1 = ((pb0.a3) bv4.n0.c(pb0.a3.class)).Ma().o();
        this.f169901x0 = (Bankcard) getInput().getParcelable("key_history_bankcard");
        this.f169899w1 = getInput().getBoolean("key_need_area", false);
        this.f169902x1 = getInput().getBoolean("key_need_profession", false);
        this.E1 = getInput().getBoolean("key_need_country", false);
        this.F1 = getInput().getStringArray("key_country_excludes");
        ElementQuery elementQuery = this.X;
        if (elementQuery != null) {
            N6(elementQuery.f169616e);
        }
        if (this.f169899w1 || this.f169902x1) {
            setMMTitle(R.string.klg);
        } else {
            setMMTitle(R.string.klf);
        }
        Parcelable[] parcelableArray = getInput().getParcelableArray("key_profession_list");
        if (parcelableArray != null) {
            this.K1 = new Profession[parcelableArray.length];
            for (int i16 = 0; i16 < parcelableArray.length; i16++) {
                this.K1[i16] = (Profession) parcelableArray[i16];
            }
        }
        if (this.f169884p0 == null) {
            this.f169884p0 = new PayInfo();
        }
        Objects.toString(this.f169884p0);
        this.f169866c2 = new String[100];
        int i17 = 0;
        while (true) {
            String[] strArr = this.f169866c2;
            if (i17 >= strArr.length) {
                break;
            }
            strArr[i17] = getString(R.string.kkh, Integer.valueOf(i17));
            i17++;
        }
        FavorPayInfo favorPayInfo = (FavorPayInfo) getInput().getParcelable("key_favor_pay_info");
        Orders orders = this.Z;
        if (orders != null && favorPayInfo != null) {
            g0 g0VarA = h0.INSTANCE.a(orders);
            this.f169879l1 = g0VarA;
            if (g0VarA != null) {
                this.f169904y0 = this.f169879l1.b(g0VarA.c(favorPayInfo.f169635d, false), false);
            } else {
                com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.WalletCardElmentUI", " get favorLogicHelper null", null);
            }
        }
        initView();
        this.U.pageScroll(33);
        com.tencent.mm.plugin.wallet_core.utils.a1.d(this, getInput(), 3);
        this.f169878j2.alive();
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        this.f169878j2.dead();
        super.onDestroy();
    }

    @Override // android.widget.TextView.OnEditorActionListener
    public boolean onEditorAction(TextView textView, int i16, KeyEvent keyEvent) {
        if (i16 != 5) {
            if (this.V == null) {
                M6();
            }
            return false;
        }
        WalletFormView walletFormView = this.V;
        if (walletFormView == null) {
            M6();
            return true;
        }
        TenpaySecureEditText tenpaySecureEditText = walletFormView.f200804h;
        if (tenpaySecureEditText != null ? tenpaySecureEditText.isFocusable() : false) {
            TenpaySecureEditText tenpaySecureEditText2 = this.V.f200804h;
            if (tenpaySecureEditText2 != null ? tenpaySecureEditText2.isClickable() : false) {
                TenpaySecureEditText tenpaySecureEditText3 = this.V.f200804h;
                if (tenpaySecureEditText3 != null ? tenpaySecureEditText3.isFocusable() : false) {
                    this.V.p();
                    return true;
                }
            }
        }
        this.V.performClick();
        return true;
    }

    @Override // z95.i0
    public void onInputValidChange(boolean z16) {
        L6();
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI
    public boolean onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletCardElmentUI", " errCode: " + i17 + " errMsg :" + str, null);
        if (i16 == 0 && i17 == 0) {
            Bundle input = getInput();
            Objects.toString(this.f169884p0);
            if (n1Var instanceof jf4.e0) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletCardElmentUI", "query bound bank card resp, forwardProcess", null);
                com.tencent.mm.wallet_core.a.d(this, input);
                return true;
            }
        }
        return false;
    }
}
