package com.tencent.mm.plugin.wallet_core.id_verify;

import android.content.Intent;
import android.content.res.Resources;
import android.os.Bundle;
import android.os.Parcelable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.WalletRealNameResultNotifyEvent;
import com.tencent.mm.plugin.wallet_core.id_verify.model.Profession;
import com.tencent.mm.plugin.wallet_core.id_verify.model.RealNameBundle;
import com.tencent.mm.pluginsdk.ui.wallet.WalletIconImageView;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.wallet_core.ui.WalletBaseUI;
import com.tencent.mm.wallet_core.ui.formview.WalletFormView;
import com.tenpay.android.wechat.TenpaySecureEncrypt;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import wq4.l75;
import wq4.qz5;
import wq4.uc3;

@tw4.a(3)
/* loaded from: classes10.dex */
public class WcPayRealnameVerifyIdInputUI extends WalletBaseUI {
    public static final /* synthetic */ int Y = 0;
    public boolean A;
    public p3 B;
    public Profession[] C;
    public String D;
    public String E;
    public String[] F;
    public qz5 H;

    /* renamed from: J */
    public int f169261J;
    public int K;
    public int L;
    public int M;
    public int N;
    public int P;
    public int Q;
    public int R;
    public int S;
    public String T;
    public final TenpaySecureEncrypt U;
    public int V;
    public int W;
    public final IListener X;

    /* renamed from: e */
    public WalletFormView f169262e;

    /* renamed from: f */
    public WalletFormView f169263f;

    /* renamed from: g */
    public WalletFormView f169264g;

    /* renamed from: h */
    public WalletFormView f169265h;

    /* renamed from: i */
    public WalletFormView f169266i;

    /* renamed from: m */
    public WalletFormView f169267m;

    /* renamed from: n */
    public WalletFormView f169268n;

    /* renamed from: o */
    public WalletFormView f169269o;

    /* renamed from: p */
    public WalletFormView f169270p;

    /* renamed from: q */
    public WalletFormView f169271q;

    /* renamed from: r */
    public WalletFormView f169272r;

    /* renamed from: s */
    public WalletFormView f169273s;

    /* renamed from: t */
    public Button f169274t;

    /* renamed from: u */
    public com.tencent.mm.ui.widget.picker.b0 f169275u;

    /* renamed from: v */
    public TextView f169276v;

    /* renamed from: w */
    public TextView f169277w;

    /* renamed from: x */
    public com.tencent.mm.ui.widget.picker.o f169278x;

    /* renamed from: y */
    public String f169279y;

    /* renamed from: z */
    public String f169280z;
    public final List G = new ArrayList();
    public final String[] I = new String[100];

    /* renamed from: com.tencent.mm.plugin.wallet_core.id_verify.WcPayRealnameVerifyIdInputUI$1 */
    public class AnonymousClass1 extends IListener<WalletRealNameResultNotifyEvent> {
        public AnonymousClass1(androidx.lifecycle.y yVar) {
            super(yVar);
            this.__eventId = 323604482;
        }

        @Override // com.tencent.mm.sdk.event.IListener
        public boolean callback(IEvent iEvent) {
            WcPayRealnameVerifyIdInputUI wcPayRealnameVerifyIdInputUI = WcPayRealnameVerifyIdInputUI.this;
            wcPayRealnameVerifyIdInputUI.X.dead();
            int i16 = ((WalletRealNameResultNotifyEvent) iEvent).f52314g.f214693a;
            if (i16 != -1 && i16 != 0) {
                return false;
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WcPayRealnameVerifyIdInputUI", "WcPayRealnameVerifyIdInputUI finish", null);
            wcPayRealnameVerifyIdInputUI.finish();
            return false;
        }
    }

    static {
        is4.a.b(com.tencent.mm.sdk.platformtools.a3.f181960a, 88);
    }

    public WcPayRealnameVerifyIdInputUI() {
        int i16 = 0;
        while (true) {
            String[] strArr = this.I;
            if (i16 >= strArr.length) {
                this.f169261J = 0;
                this.K = 0;
                this.L = 0;
                this.M = 0;
                this.N = 0;
                this.P = 0;
                this.Q = 0;
                this.R = 0;
                this.S = 0;
                this.T = "";
                this.U = new TenpaySecureEncrypt();
                this.X = new IListener<WalletRealNameResultNotifyEvent>(com.tencent.mm.app.b0.f50648d) { // from class: com.tencent.mm.plugin.wallet_core.id_verify.WcPayRealnameVerifyIdInputUI.1
                    public AnonymousClass1(androidx.lifecycle.y yVar) {
                        super(yVar);
                        this.__eventId = 323604482;
                    }

                    @Override // com.tencent.mm.sdk.event.IListener
                    public boolean callback(IEvent iEvent) {
                        WcPayRealnameVerifyIdInputUI wcPayRealnameVerifyIdInputUI = WcPayRealnameVerifyIdInputUI.this;
                        wcPayRealnameVerifyIdInputUI.X.dead();
                        int i162 = ((WalletRealNameResultNotifyEvent) iEvent).f52314g.f214693a;
                        if (i162 != -1 && i162 != 0) {
                            return false;
                        }
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WcPayRealnameVerifyIdInputUI", "WcPayRealnameVerifyIdInputUI finish", null);
                        wcPayRealnameVerifyIdInputUI.finish();
                        return false;
                    }
                };
                return;
            }
            strArr[i16] = com.tencent.mm.sdk.platformtools.a3.f181960a.getString(R.string.kkh, Integer.valueOf(i16));
            i16++;
        }
    }

    public static void L6(WcPayRealnameVerifyIdInputUI wcPayRealnameVerifyIdInputUI) {
        if (wcPayRealnameVerifyIdInputUI.f169262e.getContentEt().hasFocus()) {
            wcPayRealnameVerifyIdInputUI.f169262e.getContentEt().clearFocus();
        }
        if (wcPayRealnameVerifyIdInputUI.f169264g.getContentEt().hasFocus()) {
            wcPayRealnameVerifyIdInputUI.f169264g.getContentEt().clearFocus();
        }
    }

    public final void M6(pf4.g gVar) {
        com.tencent.mm.wallet_core.h process = getProcess();
        Bundle input = getInput();
        String str = gVar.f326930d;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WcPayRealnameVerifyIdInputUI", "NetSceneRealNameVerify response succ", null);
        if (process != null) {
            input.putString("key_real_name_token", str);
            input.putString("key_country_code", (String) this.B.f169445i.getValue());
            input.putString("key_province_code", (String) this.B.f169446m.getValue());
            input.putString("key_city_code", (String) this.B.f169447n.getValue());
            input.putParcelable("key_profession", (Parcelable) this.B.f169450q.getValue());
            input.putBoolean("realname_verify_process_need_bind_card", gVar.f326931e);
            input.putBoolean("realname_verify_process_need_face", gVar.f326932f);
            input.putLong("realname_verify_process_face_scene", gVar.f326933g);
            input.putString("realname_verify_process_face_package", gVar.f326934h);
            input.putString("realname_verify_process_face_package_sign", gVar.f326935i);
            input.putString("realname_verify_process_add_bank_word", gVar.f326936m);
            input.putString("realname_verify_process_req_key", gVar.f326941r);
            RealNameBundle realNameBundle = new RealNameBundle();
            realNameBundle.f169404d = (String) this.B.f169440d.getValue();
            realNameBundle.f169405e = this.D;
            realNameBundle.f169406f = this.E;
            realNameBundle.f169407g = ((l75) this.B.f169442f.getValue()).f403820d.f413185d;
            realNameBundle.f169408h = this.f169263f.getText();
            realNameBundle.f169409i = (Profession) this.B.f169450q.getValue();
            realNameBundle.f169410m = (String) this.B.f169445i.getValue();
            realNameBundle.f169411n = (String) this.B.f169446m.getValue();
            realNameBundle.f169412o = (String) this.B.f169447n.getValue();
            realNameBundle.f169413p = (String) this.B.f169448o.getValue();
            realNameBundle.f169414q = ((Integer) this.B.f169454u.getValue()).intValue();
            realNameBundle.D = (String) this.B.f169452s.getValue();
            realNameBundle.E = this.f169261J;
            realNameBundle.F = this.K;
            realNameBundle.G = this.L;
            realNameBundle.f169415r = (String) this.B.f169453t.getValue();
            realNameBundle.f169416s = this.M;
            realNameBundle.f169417t = this.N;
            realNameBundle.f169418u = this.P;
            realNameBundle.f169419v = this.f169271q.getText();
            realNameBundle.f169420w = this.Q;
            realNameBundle.f169421x = this.R;
            realNameBundle.f169422y = this.S;
            realNameBundle.f169423z = (String) this.B.f169456w.getValue();
            realNameBundle.A = (String) this.B.f169457x.getValue();
            realNameBundle.B = this.T;
            realNameBundle.C = (String) this.B.f169449p.getValue();
            realNameBundle.H = (String) this.B.f169458y.getValue();
            realNameBundle.I = getString(R.string.j1n).equals(this.B.f169441e.getValue()) ? 1 : 2;
            input.putParcelable("realname_verify_process_bundle", realNameBundle);
            process.o(this, 0, input);
        }
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.d9d;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() throws Resources.NotFoundException {
        this.f169262e = (WalletFormView) findViewById(R.id.pq9);
        this.f169273s = (WalletFormView) findViewById(R.id.pqc);
        this.f169263f = (WalletFormView) findViewById(R.id.pq7);
        this.f169264g = (WalletFormView) findViewById(R.id.pq6);
        this.f169267m = (WalletFormView) findViewById(R.id.pq5);
        this.f169268n = (WalletFormView) findViewById(R.id.pq4);
        this.f169269o = (WalletFormView) findViewById(R.id.pq3);
        this.f169270p = (WalletFormView) findViewById(R.id.pq_);
        this.f169271q = (WalletFormView) findViewById(R.id.pq2);
        this.f169265h = (WalletFormView) findViewById(R.id.pqb);
        this.f169266i = (WalletFormView) findViewById(R.id.pq1);
        this.f169272r = (WalletFormView) findViewById(R.id.pq8);
        this.f169274t = (Button) findViewById(R.id.pqa);
        this.f169276v = (TextView) findViewById(R.id.pqe);
        this.f169277w = (TextView) findViewById(R.id.pqd);
        if (!x8.K0(this.f169279y)) {
            this.f169276v.setText(this.f169279y);
        }
        if (!x8.K0(this.f169280z)) {
            this.f169277w.setText(this.f169280z);
            this.f169277w.setVisibility(0);
        }
        this.f169262e.setFilterChar("\\x20\\t\\r\\n".toCharArray());
        int dimensionPixelSize = getResources().getDimensionPixelSize(R.dimen.hf);
        int dimensionPixelSize2 = getResources().getDimensionPixelSize(R.dimen.bl);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(dimensionPixelSize, dimensionPixelSize);
        layoutParams.gravity = 17;
        layoutParams.rightMargin = dimensionPixelSize2;
        qz5 qz5Var = this.H;
        if (qz5Var == null || x8.K0(qz5Var.f408599d)) {
            this.f169262e.getInfoIv().setLayoutParams(layoutParams);
            this.f169262e.getInfoIv().setScaleType(ImageView.ScaleType.FIT_CENTER);
            WalletIconImageView infoIv = this.f169262e.getInfoIv();
            int color = getResources().getColor(R.color.FG_2);
            infoIv.f181579u = R.raw.icons_filled_close2;
            infoIv.f181580v = color;
            this.f169262e.b(new e3(this));
        } else {
            this.f169262e.setText(this.H.f408599d);
            p3 p3Var = this.B;
            p3Var.f169440d.setValue(this.H.f408599d);
            this.f169262e.setContentTextColor(getResources().getColor(R.color.FG_2));
            this.f169262e.setInputEnable(false);
            this.f169262e.getInfoIv().setImageResource(R.raw.icons_outlined_info);
            this.f169262e.getInfoIv().setmUserSetImageIconColor(getResources().getColor(R.color.FG_2));
            this.f169262e.getInfoIv().setVisibility(0);
            this.f169262e.getInfoIv().setClickable(true);
            this.f169262e.setOnInfoIvClickListener(new a3(this));
        }
        this.f169263f.setOnClickListener(new f3(this));
        this.f169263f.getInfoIv().setClickable(false);
        this.f169263f.getContentEt().setInputType(131073);
        this.f169264g.getInfoIv().setLayoutParams(layoutParams);
        this.f169264g.getInfoIv().setScaleType(ImageView.ScaleType.FIT_CENTER);
        WalletIconImageView infoIv2 = this.f169264g.getInfoIv();
        int color2 = getResources().getColor(R.color.FG_2);
        infoIv2.f181579u = R.raw.icons_filled_close2;
        infoIv2.f181580v = color2;
        z95.p.e(this.f169264g);
        this.f169264g.b(new g3(this));
        this.f169273s.setOnClickListener(new i3(this));
        this.f169267m.setOnClickListener(new k3(this));
        this.f169267m.getInfoIv().setClickable(false);
        this.f169267m.getContentEt().setClickable(false);
        this.f169267m.getContentEt().setFocusable(false);
        this.f169268n.getContentEt().setClickable(false);
        this.f169268n.getContentEt().setFocusable(false);
        this.f169267m.getContentEt().setInputType(131073);
        this.f169268n.getContentEt().setInputType(131073);
        this.f169268n.setOnClickListener(new m3(this));
        this.f169268n.getInfoIv().setClickable(false);
        this.f169272r.setInputType(3);
        this.f169272r.b(new n3(this));
        this.f169269o.setOnClickListener(new c2(this));
        this.f169269o.getInfoIv().setClickable(false);
        this.f169271q.setOnClickListener(new e2(this));
        this.f169271q.getInfoIv().setClickable(false);
        this.f169270p.getContentEt().setFocusable(true);
        this.f169270p.getContentEt().setClickable(true);
        this.f169270p.getContentEt().setEnabled(true);
        this.f169270p.getContentEt().setOnClickListener(new f2(this));
        this.f169270p.setOnClickListener(new g2(this));
        this.f169270p.getInfoIv().setClickable(false);
        this.f169265h.getContentEt().setInputType(131073);
        this.f169265h.setOnClickListener(new h2(this));
        this.f169265h.getInfoIv().setClickable(false);
        this.f169266i.getContentEt().setInputType(131073);
        this.f169266i.setOnClickListener(new i2(this));
        this.f169266i.getInfoIv().setClickable(false);
        this.f169274t.setOnClickListener(new j2(this));
        this.f169262e.p();
        this.B.f169444h.observe(this, new l2(this));
        this.B.f169442f.observe(this, new m2(this));
        this.B.f169452s.observe(this, new n2(this));
        this.B.f169453t.observe(this, new q2(this));
        this.B.f169441e.observe(this, new r2(this));
        this.B.f169454u.observe(this, new s2(this));
        this.B.f169455v.observe(this, new t2(this));
        this.B.f169448o.observe(this, new u2(this));
        this.B.f169449p.observe(this, new v2(this));
        this.B.f169457x.observe(this, new w2(this));
        this.B.f169450q.observe(this, new x2(this));
        this.B.f169451r.observe(this, new y2(this));
        ArrayList arrayList = (ArrayList) this.G;
        if (arrayList.size() > 0) {
            p3 p3Var2 = this.B;
            p3Var2.f169442f.setValue((l75) arrayList.get(0));
        } else {
            aa5.b logicDelegate = this.f169264g.getLogicDelegate();
            if (logicDelegate instanceof z95.n) {
                ((z95.n) logicDelegate).f(-1);
            }
        }
        com.tencent.mm.wallet_core.ui.r1.b(new WalletFormView[]{this.f169262e, this.f169263f, this.f169264g, this.f169265h, this.f169266i, this.f169267m, this.f169268n, this.f169269o, this.f169270p, this.f169271q, this.f169272r, this.f169273s}, 10);
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI
    public boolean needConfirmFinish() {
        return true;
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WcPayRealnameVerifyIdInputUI", "[onActivityResult] requestCode\uff1a%s, resultCode\uff1a%s", Integer.valueOf(i16), Integer.valueOf(i17));
        if (i16 == 1) {
            if (i17 != -1) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WcPayRealnameVerifyIdInputUI", "no area choose!", null);
                return;
            }
            String stringExtra = intent.getStringExtra("CountryName");
            String stringExtra2 = intent.getStringExtra("ProviceName");
            String stringExtra3 = intent.getStringExtra("CityName");
            String stringExtra4 = intent.getStringExtra("Country");
            String stringExtra5 = intent.getStringExtra("Contact_Province");
            String stringExtra6 = intent.getStringExtra("Contact_City");
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WcPayRealnameVerifyIdInputUI", "[onActivityResult] country: %s , province\uff1a%s , city\uff1a%s\uff0c countryCode\uff1a%s\uff0c provinceCode\uff1a%s \uff0c cityCode\uff1a%s", stringExtra, stringExtra2, stringExtra3, stringExtra4, stringExtra5, stringExtra6);
            StringBuilder sb6 = new StringBuilder();
            if (!x8.K0(stringExtra)) {
                sb6.append(stringExtra);
                sb6.append(" ");
            }
            if (!x8.K0(stringExtra2)) {
                sb6.append(stringExtra2);
                sb6.append(" ");
            }
            if (!x8.K0(stringExtra3)) {
                sb6.append(stringExtra3);
            }
            p3 p3Var = this.B;
            String string = sb6.toString();
            p3Var.f169445i.setValue(stringExtra4);
            p3Var.f169446m.setValue(stringExtra5);
            p3Var.f169447n.setValue(stringExtra6);
            p3Var.f169448o.setValue(string);
            return;
        }
        if (i16 == 2) {
            if (i17 != -1) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WcPayRealnameVerifyIdInputUI", "no choose!", null);
                return;
            } else {
                this.B.f169450q.setValue((Profession) intent.getParcelableExtra("key_select_profession"));
                return;
            }
        }
        if (i16 == 3 && i17 == 100) {
            if (x8.K0(intent.getStringExtra("country_name"))) {
                return;
            }
            String stringExtra7 = intent.getStringExtra("iso_code");
            String stringExtra8 = intent.getStringExtra("country_name");
            this.T = intent.getStringExtra("couttry_code");
            p3 p3Var2 = this.B;
            p3Var2.f169456w.setValue(stringExtra7);
            p3Var2.f169457x.setValue(stringExtra8);
            return;
        }
        if (i16 != 4 || i17 != -1 || intent == null) {
            if (i16 != 5) {
                super.onActivityResult(i16, i17, intent);
                return;
            } else {
                if (i17 == -1) {
                    getProcess().f(this, getInput());
                    return;
                }
                return;
            }
        }
        String stringExtra9 = intent.getStringExtra("key_countrycode");
        String stringExtra10 = intent.getStringExtra("key_provincecode");
        String stringExtra11 = intent.getStringExtra("key_citycode");
        String stringExtra12 = intent.getStringExtra("key_zone");
        String stringExtra13 = intent.getStringExtra("key_address");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WcPayRealnameVerifyIdInputUI", "[onActivityResult] countryCode:%s , provinceCode\uff1a%s , cityCode\uff1a%s\uff0c zone\uff1a%s\uff0c detailAddress\uff1a%s ", stringExtra9, stringExtra10, stringExtra11, stringExtra12, stringExtra13);
        p3 p3Var3 = this.B;
        p3Var3.f169445i.setValue(stringExtra9);
        p3Var3.f169446m.setValue(stringExtra10);
        p3Var3.f169447n.setValue(stringExtra11);
        p3Var3.f169448o.setValue(stringExtra12);
        this.B.f169449p.setValue(stringExtra13);
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) throws Resources.NotFoundException {
        super.onCreate(bundle);
        setActionbarColor(getResources().getColor(R.color.f));
        hideActionbarLine();
        setMMTitle("");
        this.V = getInput().getInt("entry_scene", -1);
        this.W = getInput().getInt("realname_entry_scene", 0);
        this.mNetSceneMgr.c(1616);
        this.X.alive();
        this.B = (p3) androidx.lifecycle.k1.a(this, null).a(p3.class);
        String string = getInput().getString("realname_verify_process_get_wording_cache");
        try {
            if (!x8.K0(string)) {
                uc3 uc3Var = (uc3) new uc3().parseFrom(string.getBytes(wm5.a.f393986a));
                ((ArrayList) this.G).addAll(uc3Var.E);
                this.f169279y = uc3Var.F;
                this.f169280z = uc3Var.G;
                this.H = uc3Var.I;
            }
        } catch (IOException e16) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.WcPayRealnameVerifyIdInputUI", e16, "", new Object[0]);
        }
        initView();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WcPayRealnameVerifyIdInputUI", "do get user ext info", null);
        doSceneForceProgress(new pf4.k(null));
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        this.mNetSceneMgr.i(1616);
        this.X.dead();
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onNewIntent(Intent intent) {
        getInput().getInt("key_err_code");
        super.onNewIntent(intent);
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI
    public boolean onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        if (n1Var instanceof pf4.k) {
            pf4.k kVar = (pf4.k) n1Var;
            this.C = kVar.f326949f;
            this.F = kVar.f326950g;
        } else if ((n1Var instanceof pf4.g) && i16 == 0 && i17 == 0) {
            pf4.g gVar = (pf4.g) n1Var;
            rf4.y0 y0Var = gVar.f326937n;
            if (!((y0Var == null && gVar.f326938o == null) ? false : true)) {
                M6(gVar);
            } else if (gVar.f326938o != null) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WcPayRealnameVerifyIdInputUI", "NetSceneRealNameVerify show underAgeMidDialog", null);
                rf4.h0 h0Var = gVar.f326938o;
                com.tencent.mm.ui.widget.dialog.o3 o3Var = new com.tencent.mm.ui.widget.dialog.o3(getContext(), 1, 0);
                o3Var.m(h0Var.f345038c, h0Var.f345039d);
                c3 c3Var = new c3(this, o3Var);
                d3 d3Var = new d3(this, o3Var, gVar);
                o3Var.D = c3Var;
                o3Var.E = d3Var;
                View viewInflate = LayoutInflater.from(getContext()).inflate(R.layout.d95, (ViewGroup) null);
                ((TextView) viewInflate.findViewById(R.id.gwd)).setText(h0Var.f345036a);
                ((TextView) viewInflate.findViewById(R.id.gw8)).setText(h0Var.f345037b);
                o3Var.j(viewInflate);
                o3Var.A();
                com.tencent.mm.wallet_core.ui.r1.t0(20, 1, x8.i1(), this.V);
            } else if (y0Var != null) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WcPayRealnameVerifyIdInputUI", "NetSceneRealNameVerify show juveniles dialog", null);
                rf4.y0 y0Var2 = gVar.f326937n;
                tw4.e1.z(this, y0Var2.f345184a, "", y0Var2.f345186c, y0Var2.f345185b, new z2(this, gVar), new b3(this));
            }
            return true;
        }
        return false;
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.plugin.secdata.ui.MMSecDataActivity, com.tencent.mm.plugin.mvvmbase.BaseMvvmActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity
    public void superImportUIComponents(HashSet hashSet) {
        super.superImportUIComponents(hashSet);
        hashSet.add(com.tencent.mm.plugin.wallet_core.utils.t.class);
    }
}
