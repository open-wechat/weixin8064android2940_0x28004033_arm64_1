package com.tencent.mm.plugin.recharge.ui;

import android.app.Dialog;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.os.IBinder;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.WalletPayResultEvent;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.plugin.recharge.model.MallRechargeProduct;
import com.tencent.mm.plugin.wallet_core.model.mall.MallFunction;
import com.tencent.mm.plugin.wallet_core.model.mall.MallNews;
import com.tencent.mm.pluginsdk.wallet.PayInfo;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.ListViewInScrollView;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.wallet_core.ui.b2;
import dl.r10;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import org.json.JSONException;
import rg0.j1;
import tw4.u7;
import wq4.l83;
import wq4.su2;

/* loaded from: classes13.dex */
public class RechargeUI extends MMActivity implements l, com.tencent.mm.modelbase.u0, s20.e {
    public static final /* synthetic */ int H = 0;
    public String C;
    public String D;
    public String E;
    public String F;

    /* renamed from: r */
    public MallEditText f145915r;

    /* renamed from: s */
    public TextView f145916s;

    /* renamed from: v */
    public int f145919v;

    /* renamed from: e */
    public Button f145905e = null;

    /* renamed from: f */
    public TextView f145906f = null;

    /* renamed from: g */
    public TextView f145907g = null;

    /* renamed from: h */
    public TextView f145908h = null;

    /* renamed from: i */
    public TextView f145909i = null;

    /* renamed from: m */
    public FrameLayout f145910m = null;

    /* renamed from: n */
    public ImageView f145911n = null;

    /* renamed from: o */
    public LinearLayout f145912o = null;

    /* renamed from: p */
    public g1 f145913p = null;

    /* renamed from: q */
    public g1 f145914q = null;

    /* renamed from: t */
    public Dialog f145917t = null;

    /* renamed from: u */
    public MallFunction f145918u = null;

    /* renamed from: w */
    public MallRechargeProduct f145920w = null;

    /* renamed from: x */
    public String f145921x = null;

    /* renamed from: y */
    public MallNews f145922y = null;

    /* renamed from: z */
    public boolean f145923z = false;
    public boolean A = true;
    public final Map B = new HashMap();
    public final IListener G = new IListener<WalletPayResultEvent>(com.tencent.mm.app.b0.f50648d) { // from class: com.tencent.mm.plugin.recharge.ui.RechargeUI.18
        public AnonymousClass18(androidx.lifecycle.y yVar) {
            super(yVar);
            this.__eventId = 520089918;
        }

        @Override // com.tencent.mm.sdk.event.IListener
        public boolean callback(IEvent iEvent) throws JSONException {
            WalletPayResultEvent walletPayResultEvent = (WalletPayResultEvent) iEvent;
            boolean z16 = false;
            if (walletPayResultEvent instanceof WalletPayResultEvent) {
                r10 r10Var = walletPayResultEvent.f52306g;
                if (r10Var.f213973e) {
                    m2.f("MicroMsg.MallRechargeUI", "WalletPayResultEvent is from kinda, ScanQRCodePay", null);
                } else {
                    z16 = true;
                    if (r10Var.f213971c == -1) {
                        RechargeUI rechargeUI = RechargeUI.this;
                        if (!rechargeUI.f145923z) {
                            m2.j("MicroMsg.MallRechargeUI", "MallRecharge pay result : ok", null);
                            hh3.e.da().aa(rechargeUI.f145915r.getInputRecord());
                            rechargeUI.finish();
                            rechargeUI.f145923z = true;
                        }
                    } else {
                        m2.j("MicroMsg.MallRechargeUI", "MallRecharge pay result : cancel", null);
                    }
                }
            } else {
                m2.f("MicroMsg.MallRechargeUI", "mismatched event", null);
            }
            return z16;
        }
    };

    /* renamed from: com.tencent.mm.plugin.recharge.ui.RechargeUI$18 */
    public class AnonymousClass18 extends IListener<WalletPayResultEvent> {
        public AnonymousClass18(androidx.lifecycle.y yVar) {
            super(yVar);
            this.__eventId = 520089918;
        }

        @Override // com.tencent.mm.sdk.event.IListener
        public boolean callback(IEvent iEvent) throws JSONException {
            WalletPayResultEvent walletPayResultEvent = (WalletPayResultEvent) iEvent;
            boolean z16 = false;
            if (walletPayResultEvent instanceof WalletPayResultEvent) {
                r10 r10Var = walletPayResultEvent.f52306g;
                if (r10Var.f213973e) {
                    m2.f("MicroMsg.MallRechargeUI", "WalletPayResultEvent is from kinda, ScanQRCodePay", null);
                } else {
                    z16 = true;
                    if (r10Var.f213971c == -1) {
                        RechargeUI rechargeUI = RechargeUI.this;
                        if (!rechargeUI.f145923z) {
                            m2.j("MicroMsg.MallRechargeUI", "MallRecharge pay result : ok", null);
                            hh3.e.da().aa(rechargeUI.f145915r.getInputRecord());
                            rechargeUI.finish();
                            rechargeUI.f145923z = true;
                        }
                    } else {
                        m2.j("MicroMsg.MallRechargeUI", "MallRecharge pay result : cancel", null);
                    }
                }
            } else {
                m2.f("MicroMsg.MallRechargeUI", "mismatched event", null);
            }
            return z16;
        }
    }

    @Override // s20.e
    public void K4(String str, Bitmap bitmap) {
        String str2 = this.f145921x;
        if (str2 != null && str.equals(str2)) {
            this.f145911n.post(new w0(this, bitmap));
        }
    }

    public final boolean K6() {
        MallRechargeProduct mallRechargeProduct;
        MallRechargeProduct mallRechargeProduct2;
        MallEditText mallEditText = this.f145915r;
        boolean z16 = mallEditText.getVisibility() != 0 || (!x8.K0(mallEditText.getText()) && mallEditText.f145879s);
        if (!z16 || (mallRechargeProduct2 = this.f145920w) == null || !mallRechargeProduct2.a()) {
            if (!z16 && (mallRechargeProduct = this.f145920w) != null) {
                mallRechargeProduct.getClass();
            }
            this.f145905e.setEnabled(false);
            this.f145905e.setClickable(false);
            return false;
        }
        if (Q6()) {
            MallRechargeProduct mallRechargeProduct3 = this.f145920w;
            if (mallRechargeProduct3.f145866s) {
                L6(new ih3.e(mallRechargeProduct3.f145865r, this.f145918u.f169789d, mallRechargeProduct3.f145856f, mallRechargeProduct3.f145855e, O6(), N6()));
            }
        }
        hideVKB();
        this.f145905e.setEnabled(true);
        this.f145905e.setClickable(true);
        return true;
    }

    public final void L6(n1 n1Var) {
        if (n1Var.getType() == 497 || n1Var.getType() == 1555) {
            j1.i();
            j1.n().f345592b.g(n1Var);
            return;
        }
        if (!this.A) {
            j1.i();
            j1.n().f345592b.g(n1Var);
            return;
        }
        Dialog dialog = this.f145917t;
        if (dialog == null || (dialog != null && !dialog.isShowing())) {
            this.f145917t = b2.h(getContext(), true, new q0(this, n1Var));
        }
        j1.i();
        j1.n().f345592b.g(n1Var);
    }

    public final String M6(int i16, String str, String str2) {
        return i16 + "-" + str + "-" + str2;
    }

    public final String N6() {
        return ih3.b.a(this.f145915r.getText());
    }

    public final String O6() {
        return "mobile=" + ih3.b.a(this.f145915r.getText());
    }

    public final List P6(int i16, List list) {
        ArrayList arrayList = new ArrayList();
        if (list != null) {
            boolean z16 = false;
            for (int i17 = 0; i17 < list.size(); i17++) {
                MallRechargeProduct mallRechargeProduct = (MallRechargeProduct) list.get(i17);
                if (mallRechargeProduct.f145865r == i16) {
                    arrayList.add(mallRechargeProduct);
                    if (mallRechargeProduct.f145864q) {
                        if (z16) {
                            mallRechargeProduct.f145864q = false;
                        }
                        z16 = true;
                    }
                }
            }
            if (!z16 && arrayList.size() > 0) {
                ((MallRechargeProduct) arrayList.get(0)).f145864q = true;
            }
        }
        return arrayList;
    }

    public final boolean Q6() {
        MallRechargeProduct mallRechargeProduct = this.f145920w;
        return !((HashMap) this.B).containsKey(M6(mallRechargeProduct.f145865r, mallRechargeProduct.f145856f, N6()));
    }

    public void R6() {
        if (x8.K0(this.f145915r.getText()) || this.f145915r.a()) {
            this.f145915r.setInfoTvImageResource(R.drawable.awi);
        } else {
            this.f145915r.setInfoTvImageResource(R.drawable.aj3);
        }
    }

    public final void S6(List list) {
        if (list == null) {
            this.f145914q.c(new ArrayList());
            return;
        }
        ArrayList arrayList = new ArrayList();
        boolean z16 = false;
        for (int i16 = 0; i16 < list.size(); i16++) {
            MallRechargeProduct mallRechargeProduct = (MallRechargeProduct) list.get(i16);
            if (mallRechargeProduct.f145865r == 2) {
                MallRechargeProduct mallRechargeProduct2 = this.f145920w;
                if (mallRechargeProduct2 != null && mallRechargeProduct.f145856f.equals(mallRechargeProduct2.f145856f)) {
                    mallRechargeProduct.f145864q = true;
                    z16 = true;
                }
                arrayList.add(mallRechargeProduct);
            }
        }
        if (!z16 && arrayList.size() > 0) {
            ((MallRechargeProduct) arrayList.get(0)).f145864q = true;
        }
        this.f145914q.c(arrayList);
    }

    public final void T6() {
        MallNews mallNews;
        Objects.toString(this.f145920w);
        MallRechargeProduct mallRechargeProduct = this.f145920w;
        if (mallRechargeProduct != null) {
            this.f145916s.setText(mallRechargeProduct.f145857g);
            TextView textView = this.f145908h;
            MallRechargeProduct mallRechargeProduct2 = this.f145920w;
            textView.setText(!mallRechargeProduct2.a() ? getString(R.string.gss) : (mallRechargeProduct2.f145859i != mallRechargeProduct2.f145860m || (Q6() && this.f145920w.f145866s)) ? "" : String.format(getString(R.string.gsv), Float.valueOf(mallRechargeProduct2.f145859i)));
        }
        MallNews mallNews2 = this.f145922y;
        if (mallNews2 == null || (mallNews = this.f145918u.f169797o) == null || !mallNews2.equals(mallNews) || "1".equals(this.f145922y.f169801d)) {
            MallNews mallNews3 = this.f145918u.f169797o;
            if (mallNews3 == null || x8.K0(mallNews3.f169808n)) {
                this.f145910m.setVisibility(8);
            } else {
                this.f145921x = this.f145918u.f169797o.f169808n;
                s20.f fVar = (s20.f) bv4.n0.c(s20.f.class);
                kh3.a aVar = new kh3.a(this.f145921x);
                ((r20.e) fVar).getClass();
                this.f145911n.setImageBitmap(yy0.w0.d(aVar));
                this.f145910m.setVisibility(0);
            }
        } else {
            this.f145910m.setVisibility(8);
            this.f145922y.toString();
        }
        this.f145907g.setVisibility(4);
        if (!K6()) {
            this.f145906f.setText("");
        } else if (this.f145920w != null && !Q6()) {
            this.f145906f.setText(this.f145920w.f145858h);
            this.f145906f.setTextColor(getResources().getColor(R.color.tk));
        }
        String string = getString(R.string.gsk);
        if (!TextUtils.isEmpty(this.D)) {
            string = this.D;
        }
        if (!x8.K0(this.C)) {
            addTextOptionMenu(0, string, new f1(this));
        }
        if (x8.K0(this.E)) {
            this.f145909i.setVisibility(8);
        } else {
            this.f145909i.setVisibility(0);
        }
        if (TextUtils.isEmpty(this.F)) {
            return;
        }
        this.f145909i.setText(this.F);
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.cct;
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.plugin.appbrand.widget.input.w4
    public void hideVKB() {
        View currentFocus;
        IBinder windowToken;
        InputMethodManager inputMethodManager = (InputMethodManager) getSystemService("input_method");
        if (inputMethodManager == null || (currentFocus = getCurrentFocus()) == null || (windowToken = currentFocus.getWindowToken()) == null) {
            return;
        }
        inputMethodManager.hideSoftInputFromWindow(windowToken, 0);
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() {
        setMMTitle(this.f145918u.f169790e);
        setBackBtn(new x0(this));
        this.f145906f = (TextView) findViewById(R.id.j_j);
        this.f145907g = (TextView) findViewById(R.id.jau);
        this.f145908h = (TextView) findViewById(R.id.jaw);
        this.f145905e = (Button) findViewById(R.id.kao);
        this.f145912o = (LinearLayout) findViewById(R.id.j9x);
        TextView textView = (TextView) findViewById(R.id.jav);
        this.f145909i = textView;
        textView.setOnClickListener(new y0(this));
        this.f145905e.setOnClickListener(new z0(this));
        MallEditText mallEditText = (MallEditText) findViewById(R.id.j_0);
        this.f145915r = mallEditText;
        mallEditText.setInfoTvOnClickListener(new a1(this));
        this.f145916s = (TextView) findViewById(R.id.j_o);
        ArrayList parcelableArrayListExtra = getIntent().getParcelableArrayListExtra("key_product_list");
        List listP6 = P6(0, parcelableArrayListExtra);
        List listP62 = P6(2, parcelableArrayListExtra);
        ArrayList arrayList = (ArrayList) listP6;
        ArrayList arrayList2 = (ArrayList) listP62;
        this.f145919v = arrayList.size() > arrayList2.size() ? arrayList.size() : arrayList2.size();
        g1 g1Var = new g1(this, null);
        this.f145913p = g1Var;
        g1Var.c(listP6);
        g1 g1Var2 = new g1(this, null);
        this.f145914q = g1Var2;
        g1Var2.c(listP62);
        this.f145912o.setOnClickListener(new b1(this));
        this.f145910m = (FrameLayout) findViewById(R.id.jar);
        this.f145911n = (ImageView) findViewById(R.id.jat);
        ((ImageView) findViewById(R.id.jas)).setOnClickListener(new c1(this));
        this.f145910m.setOnClickListener(new d1(this));
        this.f145915r.setOnInputValidChangeListener(this);
        this.f145915r.setOnClickListener(new e1(this));
        R6();
        ((r20.e) ((s20.f) bv4.n0.c(s20.f.class))).aa(this);
        T6();
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x00e4  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x00f6  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0118  */
    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onActivityResult(int r12, int r13, android.content.Intent r14) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 287
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.recharge.ui.RechargeUI.onActivityResult(int, int, android.content.Intent):void");
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Intent intent = getIntent();
        this.f145918u = (MallFunction) intent.getParcelableExtra("key_func_info");
        ArrayList parcelableArrayListExtra = intent.getParcelableArrayListExtra("key_product_list");
        this.A = !intent.getBooleanExtra("key_is_hide_progress", false);
        MallFunction mallFunction = this.f145918u;
        if (mallFunction == null) {
            m2.e("MicroMsg.MallRechargeUI", "function info is null", null);
            u7.makeText(this, "function info is null", 1).show();
            return;
        }
        if (parcelableArrayListExtra == null) {
            String str = mallFunction.f169790e;
            L6(new ih3.f(mallFunction.f169789d));
        } else {
            this.f145920w = n.a(parcelableArrayListExtra);
        }
        m2.j("MicroMsg.MallRechargeUI", "onCreate()", null);
        this.f145922y = sf4.f.b().f(this.f145918u.f169789d);
        initView();
    }

    @Override // android.app.Activity
    public Dialog onCreateDialog(int i16) throws Resources.NotFoundException {
        if (i16 != 1) {
            return tw4.e1.E(this, getString(R.string.gsu), "", true);
        }
        int color = getResources().getColor(R.color.aa7);
        int color2 = getResources().getColor(R.color.aaq);
        View viewInflate = getLayoutInflater().inflate(R.layout.ccp, (ViewGroup) null);
        TextView textView = (TextView) viewInflate.findViewById(R.id.lmk);
        ListViewInScrollView listViewInScrollView = (ListViewInScrollView) viewInflate.findViewById(R.id.lmo);
        ListViewInScrollView listViewInScrollView2 = (ListViewInScrollView) viewInflate.findViewById(R.id.lms);
        TextView textView2 = (TextView) viewInflate.findViewById(R.id.lml);
        View viewFindViewById = viewInflate.findViewById(R.id.lmn);
        TextView textView3 = (TextView) viewInflate.findViewById(R.id.lmp);
        View viewFindViewById2 = viewInflate.findViewById(R.id.lmr);
        RelativeLayout relativeLayout = (RelativeLayout) viewInflate.findViewById(R.id.ln4);
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) relativeLayout.getLayoutParams();
        layoutParams.height = (getResources().getDimensionPixelSize(R.dimen.ik) * this.f145919v) + 4;
        relativeLayout.setLayoutParams(layoutParams);
        listViewInScrollView.setAdapter((ListAdapter) this.f145913p);
        listViewInScrollView.setOnItemClickListener(new s0(this));
        listViewInScrollView2.setAdapter((ListAdapter) this.f145914q);
        listViewInScrollView2.setOnItemClickListener(new t0(this));
        viewInflate.findViewById(R.id.lmm).setOnClickListener(new u0(this, viewFindViewById, textView2, color2, listViewInScrollView, viewFindViewById2, textView3, color, listViewInScrollView2, textView));
        viewInflate.findViewById(R.id.lmq).setOnClickListener(new v0(this, viewFindViewById2, textView3, color2, listViewInScrollView2, viewFindViewById, textView2, color, listViewInScrollView, textView));
        if (this.f145913p.getCount() == 0) {
            textView.setVisibility(0);
        } else {
            textView.setVisibility(8);
        }
        com.tencent.mm.ui.widget.dialog.a aVar = new com.tencent.mm.ui.widget.dialog.a();
        aVar.f198315a = null;
        aVar.L = viewInflate;
        aVar.G = null;
        com.tencent.mm.ui.widget.dialog.g0 g0Var = new com.tencent.mm.ui.widget.dialog.g0(this, R.style.wd);
        g0Var.e(aVar);
        com.tencent.mm.ui.widget.dialog.a0 a0Var = aVar.f198329m;
        if (a0Var == null) {
            return g0Var;
        }
        a0Var.a(g0Var.f198412r);
        return g0Var;
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        this.G.dead();
        super.onDestroy();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        j1.i();
        j1.n().f345592b.s(com.tencent.mm.plugin.appbrand.jsapi.storage.e0.CTRL_INDEX, this);
        j1.i();
        j1.n().f345592b.s(com.tencent.mm.plugin.appbrand.jsapi.storage.l.CTRL_INDEX, this);
        j1.i();
        j1.n().f345592b.s(com.tencent.mm.plugin.appbrand.jsapi.storage.m.CTRL_INDEX, this);
        j1.i();
        j1.n().f345592b.s(1555, this);
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        j1.i();
        j1.n().f345592b.a(com.tencent.mm.plugin.appbrand.jsapi.storage.e0.CTRL_INDEX, this);
        j1.i();
        j1.n().f345592b.a(com.tencent.mm.plugin.appbrand.jsapi.storage.l.CTRL_INDEX, this);
        j1.i();
        j1.n().f345592b.a(com.tencent.mm.plugin.appbrand.jsapi.storage.m.CTRL_INDEX, this);
        j1.i();
        j1.n().f345592b.a(1555, this);
    }

    @Override // com.tencent.mm.hellhoundlib.activities.HellActivity, com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, n1 n1Var) {
        String str2;
        MallRechargeProduct mallRechargeProduct;
        Dialog dialog = this.f145917t;
        if (dialog != null && dialog.isShowing() && n1Var.getType() != 497) {
            this.f145917t.dismiss();
            this.f145917t = null;
        }
        if (i16 != 0 || i17 != 0) {
            if (n1Var instanceof ih3.d) {
                return;
            }
            if (!(n1Var instanceof ih3.e)) {
                if (x8.K0(str)) {
                    str = getString(R.string.l0g);
                }
                tw4.e1.F(this, str, null, false, new r0(this));
                return;
            }
            if (i17 == 100) {
                this.f145905e.setEnabled(true);
                this.f145905e.setClickable(true);
            } else {
                this.f145905e.setEnabled(false);
                this.f145905e.setClickable(false);
            }
            ih3.e eVar = (ih3.e) n1Var;
            S6(eVar.f270061g);
            this.f145907g.setText(str);
            this.f145907g.setVisibility(0);
            this.f145907g.setTextColor(getResources().getColor(R.color.a2y));
            this.f145906f.setText(eVar.f270063i);
            this.f145906f.setTextColor(getResources().getColor(R.color.a2y));
            return;
        }
        if (n1Var instanceof ih3.f) {
            ih3.f fVar = (ih3.f) n1Var;
            ArrayList arrayList = fVar.f270069f;
            if (arrayList != null) {
                MallRechargeProduct mallRechargeProductA = n.a(arrayList);
                this.f145920w = mallRechargeProductA;
                Objects.toString(mallRechargeProductA);
            }
            this.C = fVar.f270071h;
            this.D = fVar.f270072i;
            this.E = fVar.f270073m;
            this.F = fVar.f270074n;
            Objects.toString(arrayList);
            T6();
            List listP6 = P6(0, arrayList);
            List listP62 = P6(2, arrayList);
            ArrayList arrayList2 = (ArrayList) listP6;
            ArrayList arrayList3 = (ArrayList) listP62;
            this.f145919v = arrayList2.size() > arrayList3.size() ? arrayList2.size() : arrayList3.size();
            this.f145913p.c(listP6);
            this.f145914q.c(listP62);
            return;
        }
        if (!(n1Var instanceof ih3.e)) {
            if (n1Var instanceof ih3.h) {
                PayInfo payInfo = ((ih3.h) n1Var).f270096f;
                payInfo.f181649e = 6;
                payInfo.f181650f = 100;
                mq4.z.e(this, payInfo, 2);
                this.G.alive();
                return;
            }
            if (n1Var instanceof ih3.d) {
                ih3.d dVar = (ih3.d) n1Var;
                MallRechargeProduct mallRechargeProduct2 = this.f145920w;
                if (mallRechargeProduct2 == null || !mallRechargeProduct2.f145857g.equals(dVar.f270057g) || !N6().equals(dVar.f270056f)) {
                    this.f145905e.setEnabled(true);
                    this.f145905e.setClickable(true);
                    this.f145907g.setText((CharSequence) null);
                    return;
                }
                com.tencent.mm.modelbase.o oVar = dVar.f270055e;
                if (((su2) oVar.f66621b.f66604a).f410175d != 0) {
                    this.f145905e.setEnabled(false);
                    this.f145905e.setClickable(false);
                    this.f145907g.setText(((su2) oVar.f66621b.f66604a).f410176e);
                    this.f145907g.setVisibility(0);
                    this.f145907g.setTextColor(getResources().getColor(R.color.a2y));
                    return;
                }
                return;
            }
            return;
        }
        Objects.toString(this.f145920w);
        ih3.e eVar2 = (ih3.e) n1Var;
        MallRechargeProduct mallRechargeProduct3 = this.f145920w;
        if (mallRechargeProduct3 != null && (str2 = mallRechargeProduct3.f145856f) != null && (mallRechargeProduct = eVar2.f270060f) != null) {
            boolean zEquals = str2.equals(mallRechargeProduct.f145856f);
            String str3 = eVar2.f270065n;
            int i18 = eVar2.f270064m;
            if ((zEquals && N6().equals(str3)) || i18 != 2) {
                MallRechargeProduct mallRechargeProduct4 = eVar2.f270060f;
                MallRechargeProduct mallRechargeProduct5 = this.f145920w;
                mallRechargeProduct5.f145855e = mallRechargeProduct4.f145855e;
                mallRechargeProduct5.f145854d = mallRechargeProduct4.f145854d;
                mallRechargeProduct5.f145856f = mallRechargeProduct4.f145856f;
                mallRechargeProduct5.f145857g = mallRechargeProduct4.f145857g;
                mallRechargeProduct5.f145858h = mallRechargeProduct4.f145858h;
                mallRechargeProduct5.f145859i = mallRechargeProduct4.f145859i;
                mallRechargeProduct5.f145860m = mallRechargeProduct4.f145860m;
                mallRechargeProduct5.f145861n = mallRechargeProduct4.f145861n;
                mallRechargeProduct5.f145862o = mallRechargeProduct4.f145862o;
                mallRechargeProduct5.f145863p = mallRechargeProduct4.f145863p;
                mallRechargeProduct5.f145865r = mallRechargeProduct4.f145865r;
                mallRechargeProduct5.f145864q = true;
                ((HashMap) this.B).put(M6(i18, mallRechargeProduct4.f145856f, str3), 1);
                T6();
                this.f145907g.setText(str);
                this.f145907g.setVisibility(0);
                this.f145907g.setTextColor(getResources().getColor(R.color.sy));
            }
        }
        if (eVar2.f270064m == 2) {
            MallRechargeProduct mallRechargeProduct6 = this.f145920w;
            if (mallRechargeProduct6 != null && mallRechargeProduct6.f145856f.equals(eVar2.f270066o) && N6().equals(eVar2.f270065n)) {
                com.tencent.mm.modelbase.o oVar2 = eVar2.f270059e;
                if (((l83) oVar2.f66621b.f66604a).f403840e == 0 && this.f145920w.f145856f.equals(eVar2.f270060f.f145856f)) {
                    String str4 = this.f145920w.f145854d;
                    String strN6 = N6();
                    MallRechargeProduct mallRechargeProduct7 = this.f145920w;
                    L6(new ih3.d(str4, strN6, mallRechargeProduct7.f145857g, mallRechargeProduct7.f145855e, O6()));
                } else {
                    this.f145905e.setEnabled(false);
                    this.f145905e.setClickable(false);
                    this.f145907g.setText(((l83) oVar2.f66621b.f66604a).f403841f);
                    this.f145907g.setVisibility(0);
                    this.f145907g.setTextColor(getResources().getColor(R.color.a2y));
                }
            } else {
                this.f145905e.setEnabled(true);
                this.f145905e.setClickable(true);
                this.f145907g.setText((CharSequence) null);
            }
        }
        S6(eVar2.f270061g);
        Objects.toString(this.f145920w);
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.plugin.appbrand.widget.input.w4
    public void showVKB() {
        View currentFocus;
        this.f145915r.setInfoTvImageResource(R.drawable.aj3);
        InputMethodManager inputMethodManager = (InputMethodManager) getSystemService("input_method");
        if (inputMethodManager == null || (currentFocus = getCurrentFocus()) == null || currentFocus.getWindowToken() == null) {
            return;
        }
        inputMethodManager.showSoftInput(currentFocus, 2);
    }
}
