package com.tencent.mm.plugin.wallet_core.id_verify;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.wallet_core.id_verify.model.Profession;
import com.tencent.mm.plugin.wallet_core.model.ElementQuery;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.wallet_core.ui.WalletBaseUI;
import com.tencent.mm.wallet_core.ui.formview.WalletFormView;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public class WalletRealNameVerifyUI extends WalletBaseUI implements View.OnClickListener, z95.i0 {

    /* renamed from: x, reason: collision with root package name */
    public static final /* synthetic */ int f169210x = 0;

    /* renamed from: e, reason: collision with root package name */
    public WalletFormView f169211e;

    /* renamed from: f, reason: collision with root package name */
    public WalletFormView f169212f;

    /* renamed from: g, reason: collision with root package name */
    public WalletFormView f169213g;

    /* renamed from: h, reason: collision with root package name */
    public WalletFormView f169214h;

    /* renamed from: i, reason: collision with root package name */
    public Button f169215i;

    /* renamed from: m, reason: collision with root package name */
    public CheckBox f169216m;

    /* renamed from: n, reason: collision with root package name */
    public TextView f169217n;

    /* renamed from: o, reason: collision with root package name */
    public TextView f169218o;

    /* renamed from: p, reason: collision with root package name */
    public ElementQuery f169219p;

    /* renamed from: q, reason: collision with root package name */
    public Profession[] f169220q;

    /* renamed from: r, reason: collision with root package name */
    public Profession f169221r;

    /* renamed from: s, reason: collision with root package name */
    public boolean f169222s = false;

    /* renamed from: t, reason: collision with root package name */
    public boolean f169223t = false;

    /* renamed from: u, reason: collision with root package name */
    public String f169224u;

    /* renamed from: v, reason: collision with root package name */
    public String f169225v;

    /* renamed from: w, reason: collision with root package name */
    public String f169226w;

    public final void L6(com.tencent.mm.modelbase.n1 n1Var) {
        com.tencent.mm.wallet_core.h process = getProcess();
        Bundle bundle = process != null ? process.f200444c : null;
        String str = ((pf4.g) n1Var).f326930d;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletRealNameVerifyUI", "NetSceneRealNameVerify response succ", null);
        if (process != null) {
            bundle.putString("key_real_name_token", str);
            bundle.putString("key_country_code", this.f169224u);
            bundle.putString("key_province_code", this.f169225v);
            bundle.putString("key_city_code", this.f169226w);
            bundle.putParcelable("key_profession", this.f169221r);
            process.o(this, 0, bundle);
        }
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.f45615d81;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() {
        setMMTitle(R.string.kx9);
        this.f169215i = (Button) findViewById(R.id.kao);
        this.f169211e = (WalletFormView) findViewById(R.id.k3n);
        this.f169212f = (WalletFormView) findViewById(R.id.f40265bb3);
        this.f169213g = (WalletFormView) findViewById(R.id.l5u);
        this.f169214h = (WalletFormView) findViewById(R.id.l5m);
        this.f169218o = (TextView) findViewById(R.id.hdt);
        this.f169211e.setOnInputValidChangeListener(this);
        this.f169212f.setOnInputValidChangeListener(this);
        this.f169213g.setOnInputValidChangeListener(this);
        this.f169214h.setOnInputValidChangeListener(this);
        this.f169211e.setFocusable(true);
        this.f169211e.getInfoIv().setVisibility(8);
        z95.p.e(this.f169212f);
        aa5.b logicDelegate = this.f169212f.getLogicDelegate();
        if (logicDelegate instanceof z95.n) {
            ((z95.n) logicDelegate).f(1);
        }
        this.f169213g.setOnClickListener(new y0(this));
        this.f169214h.setOnClickListener(new z0(this));
        this.f169215i.setOnClickListener(new a1(this));
        setEditFocusListener(this.f169212f, 1, false);
        setBackBtn(new b1(this));
        this.f169216m = (CheckBox) findViewById(R.id.f39522nu);
        this.f169217n = (TextView) findViewById(R.id.f39521nt);
        this.f169216m.setChecked(true);
        this.f169216m.setOnCheckedChangeListener(new c1(this));
        this.f169217n.setOnClickListener(new e1(this));
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) {
        super.onActivityResult(i16, i17, intent);
        if (i16 == 1) {
            if (i17 != -1) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletRealNameVerifyUI", "no choose!", null);
                return;
            }
            Profession profession = (Profession) intent.getParcelableExtra("key_select_profession");
            this.f169221r = profession;
            this.f169213g.setText(profession.f169402d);
            return;
        }
        if (i16 == 2) {
            if (i17 != -1) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletRealNameVerifyUI", "no area choose!", null);
                return;
            }
            String stringExtra = intent.getStringExtra("CountryName");
            String stringExtra2 = intent.getStringExtra("ProviceName");
            String stringExtra3 = intent.getStringExtra("CityName");
            this.f169224u = intent.getStringExtra("Country");
            this.f169225v = intent.getStringExtra("Contact_Province");
            this.f169226w = intent.getStringExtra("Contact_City");
            StringBuilder sb6 = new StringBuilder();
            if (!x8.K0(stringExtra)) {
                sb6.append(stringExtra);
            }
            if (!x8.K0(stringExtra2)) {
                sb6.append(" ");
                sb6.append(stringExtra2);
            }
            if (!x8.K0(stringExtra3)) {
                sb6.append(" ");
                sb6.append(stringExtra3);
            }
            this.f169214h.setText(sb6.toString());
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/wallet_core/id_verify/WalletRealNameVerifyUI", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        ie0.a.h(this, "com/tencent/mm/plugin/wallet_core/id_verify/WalletRealNameVerifyUI", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.mNetSceneMgr.c(1616);
        this.f169219p = (ElementQuery) getInput().getParcelable("elemt_query");
        initView();
        doSceneForceProgress(new pf4.k(null));
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        this.mNetSceneMgr.i(1616);
        super.onDestroy();
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x003f  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0047  */
    @Override // z95.i0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onInputValidChange(boolean r4) {
        /*
            r3 = this;
            com.tencent.mm.wallet_core.ui.formview.WalletFormView r4 = r3.f169211e
            java.lang.String r4 = r4.getText()
            com.tencent.mm.wallet_core.ui.formview.WalletFormView r0 = r3.f169212f
            java.lang.String r0 = r0.getText()
            boolean r4 = com.tencent.mm.sdk.platformtools.x8.K0(r4)
            r1 = 0
            r2 = 1
            if (r4 == 0) goto L15
            goto L47
        L15:
            boolean r4 = com.tencent.mm.sdk.platformtools.x8.K0(r0)
            if (r4 == 0) goto L1c
            goto L47
        L1c:
            boolean r4 = r3.f169222s
            if (r4 == 0) goto L3f
            java.lang.String r4 = r3.f169224u
            boolean r4 = com.tencent.mm.sdk.platformtools.x8.K0(r4)
            if (r4 == 0) goto L3b
            java.lang.String r4 = r3.f169225v
            boolean r4 = com.tencent.mm.sdk.platformtools.x8.K0(r4)
            if (r4 == 0) goto L3b
            java.lang.String r4 = r3.f169226w
            boolean r4 = com.tencent.mm.sdk.platformtools.x8.K0(r4)
            if (r4 != 0) goto L39
            goto L3b
        L39:
            r4 = r1
            goto L3c
        L3b:
            r4 = r2
        L3c:
            if (r4 != 0) goto L3f
            goto L47
        L3f:
            boolean r4 = r3.f169223t
            if (r4 == 0) goto L49
            com.tencent.mm.plugin.wallet_core.id_verify.model.Profession r4 = r3.f169221r
            if (r4 != 0) goto L49
        L47:
            r4 = r1
            goto L4a
        L49:
            r4 = r2
        L4a:
            if (r4 != 0) goto L57
            android.widget.Button r4 = r3.f169215i
            r4.setEnabled(r1)
            android.widget.Button r4 = r3.f169215i
            r4.setClickable(r1)
            goto L61
        L57:
            android.widget.Button r4 = r3.f169215i
            r4.setEnabled(r2)
            android.widget.Button r4 = r3.f169215i
            r4.setClickable(r2)
        L61:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.wallet_core.id_verify.WalletRealNameVerifyUI.onInputValidChange(boolean):void");
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI
    public boolean onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        if (i16 != 0 || i17 != 0) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.WalletRealNameVerifyUI", "NetSceneRealNameVerify response fail", null);
        } else {
            if (n1Var instanceof pf4.g) {
                pf4.g gVar = (pf4.g) n1Var;
                if (gVar.f326937n == null) {
                    L6(n1Var);
                } else {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletRealNameVerifyUI", "NetSceneRealNameVerify show juveniles dialog", null);
                    rf4.y0 y0Var = gVar.f326937n;
                    tw4.e1.z(this, y0Var.f345184a, "", y0Var.f345186c, y0Var.f345185b, new f1(this, n1Var), new g1(this));
                }
                return true;
            }
            if (n1Var instanceof pf4.k) {
                pf4.k kVar = (pf4.k) n1Var;
                this.f169222s = kVar.f326947d == 1;
                boolean z16 = kVar.f326948e == 1;
                this.f169223t = z16;
                if (!z16) {
                    this.f169213g.setVisibility(8);
                }
                if (!this.f169222s) {
                    this.f169214h.setVisibility(8);
                }
                if (this.f169222s || this.f169223t) {
                    this.f169218o.setText(R.string.f49341kx4);
                }
                this.f169220q = kVar.f326949f;
                return true;
            }
        }
        return false;
    }
}
