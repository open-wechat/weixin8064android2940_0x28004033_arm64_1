package com.tencent.mm.plugin.wallet_core.ui;

import android.app.Dialog;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.method.LinkMovementMethod;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ListAdapter;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.ScanBankCardResultEvent;
import com.tencent.mm.autogen.events.WalletEntryChangeAccountEvent;
import com.tencent.mm.plugin.wallet_core.id_verify.model.RealNameBundle;
import com.tencent.mm.plugin.wallet_core.model.Bankcard;
import com.tencent.mm.plugin.wallet_core.model.ElementQuery;
import com.tencent.mm.plugin.wallet_core.model.FavorPayInfo;
import com.tencent.mm.plugin.wallet_core.model.Orders;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.ui.ListViewInScrollView;
import com.tencent.mm.wallet_core.ui.WalletBaseUI;
import com.tencent.mm.wallet_core.ui.formview.WalletFormView;
import com.tenpay.ndk.Encrypt;
import java.io.UnsupportedEncodingException;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.Map;

@tw4.a(19)
/* loaded from: classes10.dex */
public class WalletBankcardIdUI extends WalletBaseUI implements z95.i0 {

    /* renamed from: s, reason: collision with root package name */
    public static final /* synthetic */ int f169828s = 0;

    /* renamed from: e, reason: collision with root package name */
    public Button f169829e;

    /* renamed from: f, reason: collision with root package name */
    public WalletFormView f169830f;

    /* renamed from: g, reason: collision with root package name */
    public WalletFormView f169831g;

    /* renamed from: h, reason: collision with root package name */
    public TextView f169832h;

    /* renamed from: i, reason: collision with root package name */
    public Bankcard f169833i;

    /* renamed from: m, reason: collision with root package name */
    public m1 f169834m;

    /* renamed from: n, reason: collision with root package name */
    public boolean f169835n = false;

    /* renamed from: o, reason: collision with root package name */
    public int f169836o = -1;

    /* renamed from: p, reason: collision with root package name */
    public boolean f169837p;

    /* renamed from: q, reason: collision with root package name */
    public final IListener f169838q;

    /* renamed from: r, reason: collision with root package name */
    public final IListener f169839r;

    public WalletBankcardIdUI() {
        com.tencent.mm.app.b0 b0Var = com.tencent.mm.app.b0.f50648d;
        this.f169838q = new IListener<WalletEntryChangeAccountEvent>(b0Var) { // from class: com.tencent.mm.plugin.wallet_core.ui.WalletBankcardIdUI.1
            {
                this.__eventId = 92672998;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                WalletBankcardIdUI.this.finish();
                return false;
            }
        };
        this.f169839r = new IListener<ScanBankCardResultEvent>(b0Var) { // from class: com.tencent.mm.plugin.wallet_core.ui.WalletBankcardIdUI.10
            {
                this.__eventId = 96068484;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) throws UnsupportedEncodingException {
                ScanBankCardResultEvent scanBankCardResultEvent = (ScanBankCardResultEvent) iEvent;
                if (!(scanBankCardResultEvent instanceof ScanBankCardResultEvent)) {
                    com.tencent.mm.sdk.platformtools.m2.f("Micromsg.WalletInputCardIDUI", "mismatched ScanBankCardResultEvent event", null);
                    return false;
                }
                Encrypt encrypt = new Encrypt();
                String randomKey = encrypt.getRandomKey();
                String strDesedeEncode = encrypt.desedeEncode(scanBankCardResultEvent.f52073g.f213947a, randomKey);
                Bitmap bitmap = scanBankCardResultEvent.f52073g.f213948b;
                int i16 = WalletBankcardIdUI.f169828s;
                WalletBankcardIdUI walletBankcardIdUI = WalletBankcardIdUI.this;
                walletBankcardIdUI.getClass();
                Bundle bundle = new Bundle();
                bundle.putString("key_bankcard_id", strDesedeEncode);
                bundle.putString("key_bankcard_des", randomKey);
                bundle.putParcelable("key_bankcard_cropimg", bitmap);
                com.tencent.mm.wallet_core.h hVarG = com.tencent.mm.wallet_core.a.g(walletBankcardIdUI);
                if (hVarG != null) {
                    hVarG.B(walletBankcardIdUI, WalletConfirmCardIDUI.class, bundle);
                }
                return true;
            }
        };
    }

    public final boolean L6() {
        if (this.f169830f.c(null)) {
            this.f169829e.setEnabled(true);
            this.f169829e.setClickable(true);
            return true;
        }
        this.f169829e.setEnabled(false);
        this.f169829e.setClickable(false);
        return false;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getForceOrientation() {
        return 1;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.d5j;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() {
        this.f169829e = (Button) findViewById(R.id.kao);
        WalletFormView walletFormView = (WalletFormView) findViewById(R.id.f40265bb3);
        this.f169830f = walletFormView;
        z95.p.a(walletFormView);
        this.f169831g = (WalletFormView) findViewById(R.id.k3n);
        if (getInput().getBoolean("key_bind_show_change_card", false)) {
            z95.p.i(this, this.f169831g);
        } else {
            z95.p.h(this, this.f169831g);
        }
        this.f169830f.setOnInputValidChangeListener(this);
        this.f169829e.setOnClickListener(new d1(this));
        com.tencent.mm.wallet_core.h process = getProcess();
        if (process != null) {
            this.f169837p = process.f200444c.getBoolean("key_is_realname_verify_process", false);
        } else {
            this.f169837p = false;
        }
        if (this.f169837p) {
            setMMTitle(R.string.kx9);
        } else {
            setMMTitle(R.string.knd);
        }
        this.f169832h = (TextView) findViewById(R.id.hdt);
        if (((pb0.a3) bv4.n0.c(pb0.a3.class)).Ma().y() || ((pb0.a3) bv4.n0.c(pb0.a3.class)).Ma().x()) {
            b4 b4Var = new b4(this);
            b4Var.f170114d = new e1(this);
            String string = getString(R.string.kn7);
            SpannableString spannableString = new SpannableString(string);
            spannableString.setSpan(b4Var, string.length() - 6, string.length(), 33);
            this.f169832h.setText(spannableString);
            this.f169832h.setMovementMethod(LinkMovementMethod.getInstance());
        } else {
            this.f169832h.setVisibility(0);
            String string2 = getInput().getString("key_custom_bind_tips");
            if (!com.tencent.mm.sdk.platformtools.x8.K0(string2)) {
                this.f169832h.setText(string2);
            }
        }
        FavorPayInfo favorPayInfo = (FavorPayInfo) getInput().getParcelable("key_favor_pay_info");
        Orders orders = (Orders) getInput().getParcelable("key_orders");
        if (favorPayInfo != null && orders != null) {
            g0 g0VarA = h0.INSTANCE.a(orders);
            TextView textView = (TextView) findViewById(R.id.pba);
            if (g0VarA != null) {
                String strC = g0VarA.c(favorPayInfo.f169635d, false);
                LinkedList linkedList = new LinkedList();
                me4.j0 j0Var = g0VarA.f170247a;
                if (j0Var.f304553h != null) {
                    Map mapB = g0VarA.b(strC, false);
                    int i16 = 0;
                    while (true) {
                        LinkedList linkedList2 = j0Var.f304553h;
                        if (i16 >= linkedList2.size()) {
                            break;
                        }
                        me4.i1 i1Var = (me4.i1) linkedList2.get(i16);
                        if (i1Var != null) {
                            if (i1Var.f304541r != 0) {
                                if (((HashMap) mapB).containsKey(i1Var.f304542s)) {
                                    linkedList.add(i1Var);
                                }
                            }
                        }
                        i16++;
                    }
                } else {
                    com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.FavorLogicHelper", "fucn[getBankFavorListWithSelectedCompId] mFavorInfo.tradeFavList null", null);
                }
                if (linkedList.size() > 0) {
                    this.f169834m = new m1(getContext(), linkedList);
                    textView.setText(R.string.f49285kn5);
                    textView.setOnClickListener(new f1(this));
                    textView.setVisibility(0);
                } else {
                    textView.setVisibility(8);
                }
            } else {
                com.tencent.mm.sdk.platformtools.m2.s("Micromsg.WalletInputCardIDUI", "favorlogichelper null", null);
                textView.setVisibility(8);
            }
        }
        RealNameBundle realNameBundle = (RealNameBundle) getInput().getParcelable("realname_verify_process_bundle");
        rf4.x1 x1VarMa = ((pb0.a3) bv4.n0.c(pb0.a3.class)).Ma();
        if (this.f169837p && realNameBundle != null && !com.tencent.mm.sdk.platformtools.x8.K0(realNameBundle.f169404d)) {
            this.f169831g.setVisibility(0);
            this.f169831g.setText(realNameBundle.f169404d);
            this.f169830f.setHint(getString(R.string.kit));
            this.f169831g.setClickable(false);
            this.f169831g.setEnabled(false);
            this.f169832h.setText(R.string.knc);
        } else if (!x1VarMa.w() || x1VarMa.q() == null || com.tencent.mm.sdk.platformtools.x8.K0(x1VarMa.q().trim()) || !x1VarMa.t()) {
            this.f169831g.setVisibility(8);
            this.f169830f.setHint(getString(R.string.kn9));
        } else {
            this.f169831g.setVisibility(0);
            this.f169831g.setText(x1VarMa.q());
            this.f169830f.setHint(getString(R.string.kit));
            this.f169831g.setClickable(false);
            this.f169831g.setEnabled(false);
        }
        if (getInput().getInt("key_bind_scene") == 18 || getInput().getInt("key_bind_scene") == 19) {
            this.f169830f.setHint(getString(R.string.kna));
        }
        rg0.j1.i();
        String str = (String) rg0.j1.u().d().m(com.tencent.mm.storage.y2.USERINFO_WALLET_SUPPORT_BANK_WORD_STRING, null);
        if (!com.tencent.mm.sdk.platformtools.x8.K0(str)) {
            this.f169830f.setHint(str);
        }
        Bankcard bankcard = (Bankcard) getInput().getParcelable("key_history_bankcard");
        this.f169833i = bankcard;
        if (bankcard != null) {
            this.f169830f.setText(bankcard.C2);
            this.f169830f.b(new g1(this));
        }
        L6();
        com.tencent.mm.plugin.wallet_core.utils.a1.d(this, getInput(), 2);
        setEditFocusListener(this.f169830f, 0, false);
        this.f169830f.setOnInfoIvClickListener(new h1(this, realNameBundle));
        if (((pb0.a3) bv4.n0.c(pb0.a3.class)).Ma().p().g()) {
            this.f169830f.getInfoIv().setVisibility(0);
            this.f169830f.getInfoIv().setImageResource(R.raw.wallet_scan_camera);
        }
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI
    public boolean needConfirmFinish() {
        return true;
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setMMTitle(R.string.knd);
        initView();
        this.f169838q.alive();
        this.f169839r.alive();
        this.f169836o = getInput().getInt("key_bind_scene");
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, android.app.Activity
    public Dialog onCreateDialog(int i16) {
        if (i16 != 1) {
            if (!this.f169837p || i16 != 1000) {
                return super.onCreateDialog(i16);
            }
            String string = getString(R.string.kn6);
            com.tencent.mm.wallet_core.h hVarG = com.tencent.mm.wallet_core.a.g(this);
            int iQ = hVarG != null ? hVarG.q(this, 1) : -1;
            if (iQ != -1) {
                string = getString(iQ);
            }
            return tw4.e1.J(this, true, string, "", getString(R.string.f46580zu), getString(R.string.f46474wx), new i1(this), new j1(this));
        }
        View viewInflate = getLayoutInflater().inflate(R.layout.d6z, (ViewGroup) null);
        ((ListViewInScrollView) viewInflate.findViewById(R.id.f39476mf)).setAdapter((ListAdapter) this.f169834m);
        com.tencent.mm.ui.widget.dialog.a aVar = new com.tencent.mm.ui.widget.dialog.a();
        aVar.f198315a = c05.b.a(this).getString(R.string.f49284kn4);
        aVar.L = viewInflate;
        aVar.G = null;
        aVar.f198338v = c05.b.a(this).getString(R.string.kmf);
        com.tencent.mm.ui.widget.dialog.g0 g0Var = new com.tencent.mm.ui.widget.dialog.g0(this, R.style.f50314wd);
        g0Var.e(aVar);
        com.tencent.mm.ui.widget.dialog.a0 a0Var = aVar.f198329m;
        if (a0Var != null) {
            a0Var.a(g0Var.f198412r);
        }
        return g0Var;
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        this.f169838q.dead();
        this.f169839r.dead();
        super.onDestroy();
    }

    @Override // z95.i0
    public void onInputValidChange(boolean z16) {
        if (!z16) {
            this.f169833i = null;
            getInput().putParcelable("key_history_bankcard", null);
        }
        L6();
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI
    public boolean onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        Bundle bundle = new Bundle();
        if (i16 == 0 && i17 == 0) {
            if (n1Var instanceof jf4.z) {
                jf4.z zVar = (jf4.z) n1Var;
                bundle.putBoolean("key_need_area", zVar.f279767i == 1);
                bundle.putBoolean("key_need_profession", zVar.f279768m == 1);
                bundle.putParcelableArray("key_profession_list", zVar.f279769n);
                bundle.putBoolean("key_need_country", zVar.f279770o == 1);
                bundle.putStringArray("key_country_excludes", zVar.f279771p);
                ElementQuery elementQuery = zVar.f279763e;
                if (elementQuery != null) {
                    if (elementQuery.f169624p && elementQuery.c()) {
                        tw4.e1.i(this, R.string.kfs, R.string.f46545yv);
                        return true;
                    }
                    bundle.putString("bank_name", zVar.f279763e.f169616e);
                    bundle.putParcelable("elemt_query", zVar.f279763e);
                    bundle.putString("key_card_id", this.f169830f.getText());
                    com.tencent.mm.wallet_core.a.d(this, bundle);
                    return true;
                }
                bundle.putString("bank_name", "");
                bundle.putParcelable("elemt_query", new ElementQuery());
                bundle.putString("key_card_id", this.f169830f.getText());
                com.tencent.mm.wallet_core.a.d(this, bundle);
            }
        } else if (i17 == 1 && (n1Var instanceof jf4.z)) {
            bundle.putString("bank_name", "");
            bundle.putParcelable("elemt_query", new ElementQuery());
            bundle.putString("key_card_id", this.f169830f.getText());
            com.tencent.mm.wallet_core.a.d(this, bundle);
            return true;
        }
        return false;
    }
}
