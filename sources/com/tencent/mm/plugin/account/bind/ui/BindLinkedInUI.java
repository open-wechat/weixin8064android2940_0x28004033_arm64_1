package com.tencent.mm.plugin.account.bind.ui;

import android.app.ProgressDialog;
import android.content.Intent;
import android.os.Bundle;
import android.text.Spannable;
import android.view.KeyEvent;
import android.view.View;
import android.widget.TextView;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.app.f7;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.plugin.appbrand.jsapi.media.o4;
import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.widget.MMSwitchBtn;
import java.util.ArrayList;
import java.util.Collections;
import je0.c;
import lv0.b0;
import nt0.w1;
import oz0.a;
import qz0.c0;
import qz0.d0;
import qz0.e0;
import qz0.f0;
import qz0.g0;
import qz0.r;
import qz0.s;
import qz0.t;
import qz0.u;
import qz0.x;
import r53.i3;
import rg0.j1;
import s53.h0;
import tw4.e1;
import ur.d;
import vr.v1;
import wq4.pw2;

/* loaded from: classes9.dex */
public class BindLinkedInUI extends MMActivity implements u0 {
    public static final /* synthetic */ int F = 0;
    public String A;
    public String B;
    public String C;
    public String D;
    public ProgressDialog E;

    /* renamed from: f */
    public String f68716f;

    /* renamed from: g */
    public String f68717g;

    /* renamed from: n */
    public Bundle f68721n;

    /* renamed from: o */
    public int f68722o;

    /* renamed from: r */
    public TextView f68725r;

    /* renamed from: s */
    public TextView f68726s;

    /* renamed from: t */
    public View f68727t;

    /* renamed from: u */
    public MMSwitchBtn f68728u;

    /* renamed from: v */
    public TextView f68729v;

    /* renamed from: w */
    public TextView f68730w;

    /* renamed from: x */
    public TextView f68731x;

    /* renamed from: y */
    public String f68732y;

    /* renamed from: z */
    public String f68733z;

    /* renamed from: e */
    public boolean f68715e = false;

    /* renamed from: h */
    public boolean f68718h = false;

    /* renamed from: i */
    public boolean f68719i = false;

    /* renamed from: m */
    public boolean f68720m = false;

    /* renamed from: p */
    public boolean f68723p = false;

    /* renamed from: q */
    public boolean f68724q = false;

    public final void K6(boolean z16) {
        a aVar;
        if (this.f68721n == null) {
            m2.e("MicroMsg.BindLinkedInUI", "bindBundle is null !!", null);
            return;
        }
        a aVar2 = new a(1, this.f68728u.f197967x ? 1 : 2, this.f68732y, this.f68733z, "", this.A, this.B, this.C, this.D);
        if (z16) {
            aVar = aVar2;
        } else {
            aVar = aVar2;
            this.E = e1.P(this, null, getString(R.string.ggc), true, false, new e0(this, aVar2));
        }
        j1.d().g(aVar);
    }

    public final void L6() {
        if (!this.f68719i) {
            setResult(-1);
            finish();
            return;
        }
        if (!this.f68724q) {
            setResult(-1);
            finish();
            return;
        }
        Intent intentB = ((d) ((v1) n0.c(v1.class))).f375172d.b(this);
        intentB.addFlags(603979776);
        intentB.putExtra("preferred_tab", 2);
        ArrayList arrayList = new ArrayList();
        arrayList.add(intentB);
        Collections.reverse(arrayList);
        ie0.a.d(this, arrayList.toArray(), "com/tencent/mm/plugin/account/bind/ui/BindLinkedInUI", "goBack", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        startActivity((Intent) arrayList.get(0));
        ie0.a.f(this, "com/tencent/mm/plugin/account/bind/ui/BindLinkedInUI", "goBack", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
    }

    public final void M6() {
        this.f68716f = (String) j1.u().d().l(286721, null);
        this.f68715e = !x8.K0(r0);
        this.f68717g = (String) j1.u().d().l(286722, null);
        int iQ = w1.q();
        this.f68722o = iQ;
        this.f68718h = (iQ & 4194304) != 0;
    }

    public final void N6(String str) {
        int iIndexOf = getString(R.string.bec).indexOf("%s");
        Spannable spannableNewSpannable = Spannable.Factory.getInstance().newSpannable(getString(R.string.bec, str));
        spannableNewSpannable.setSpan(new f0(this), iIndexOf, str.length() + iIndexOf, 33);
        this.f68725r.setText(spannableNewSpannable);
    }

    public final void O6(boolean z16, boolean z17, String str, boolean z18) {
        this.f68731x.setVisibility(8);
        if (!z16) {
            this.f68725r.setVisibility(8);
            this.f68725r.setText(getString(R.string.bed));
            this.f68726s.setVisibility(0);
            View view = this.f68727t;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/account/bind/ui/BindLinkedInUI", "showNormalBindView", "(ZZLjava/lang/String;Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/account/bind/ui/BindLinkedInUI", "showNormalBindView", "(ZZLjava/lang/String;Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            this.f68729v.setVisibility(0);
            this.f68730w.setVisibility(8);
            return;
        }
        this.f68726s.setVisibility(8);
        this.f68725r.setVisibility(0);
        N6(str);
        View view2 = this.f68727t;
        ArrayList arrayList2 = new ArrayList();
        ThreadLocal threadLocal2 = c.f279565a;
        arrayList2.add(0);
        Collections.reverse(arrayList2);
        ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/account/bind/ui/BindLinkedInUI", "showNormalBindView", "(ZZLjava/lang/String;Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(view2, "com/tencent/mm/plugin/account/bind/ui/BindLinkedInUI", "showNormalBindView", "(ZZLjava/lang/String;Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        this.f68729v.setVisibility(8);
        if (z17) {
            this.f68730w.setVisibility(0);
        }
        this.f68728u.setCheck(z18);
        this.f68728u.setSwitchListener(new s(this));
    }

    public final void P6(boolean z16, boolean z17) {
        if (z16) {
            this.f68722o |= 4194304;
        } else {
            this.f68722o &= -4194305;
        }
        int i16 = z16 ? 1 : 2;
        j1.u().d().w(7, Integer.valueOf(this.f68722o));
        if (z17) {
            pw2 pw2Var = new pw2();
            pw2Var.f407714d = 33;
            pw2Var.f407715e = i16;
            ((b0) ((u1) ((i3) j1.s(i3.class))).Ma()).f(new h0(23, pw2Var));
            ((f7) ((d) ((v1) n0.c(v1.class))).aa()).Ca();
        }
    }

    public final void Q6() {
        boolean z16 = this.f68719i;
        if (z16 && this.f68721n == null) {
            m2.e("MicroMsg.BindLinkedInUI", "bindBundle is null", null);
            return;
        }
        if (this.f68720m) {
            O6(this.f68715e, false, this.f68717g, this.f68718h);
            return;
        }
        if (!z16) {
            O6(this.f68715e, true, this.f68717g, this.f68718h);
            return;
        }
        boolean z17 = this.f68715e && this.f68716f.equals(this.f68732y);
        String str = this.f68733z;
        boolean z18 = this.f68718h;
        this.f68725r.setVisibility(0);
        N6(str);
        View view = this.f68727t;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/account/bind/ui/BindLinkedInUI", "showQrBindView", "(ZLjava/lang/String;Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/account/bind/ui/BindLinkedInUI", "showQrBindView", "(ZLjava/lang/String;Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        this.f68730w.setVisibility(8);
        if (z17) {
            this.f68726s.setVisibility(8);
            this.f68729v.setVisibility(8);
            this.f68731x.setVisibility(8);
            this.f68728u.setCheck(z18);
            this.f68728u.setSwitchListener(new g0(this));
            return;
        }
        this.f68726s.setVisibility(0);
        this.f68729v.setVisibility(0);
        this.f68731x.setVisibility(0);
        this.f68728u.setCheck(z18);
        this.f68728u.setSwitchListener(new r(this));
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.ka;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() {
        if (this.f68719i) {
            setMMTitle(R.string.bep);
        } else if (this.f68720m) {
            setMMTitle(R.string.bes);
        } else {
            setMMTitle(R.string.bei);
        }
        this.f68725r = (TextView) findViewById(R.id.mo2);
        this.f68726s = (TextView) findViewById(R.id.mo3);
        this.f68727t = findViewById(R.id.mvm);
        this.f68728u = (MMSwitchBtn) findViewById(R.id.mvl);
        this.f68729v = (TextView) findViewById(R.id.aht);
        this.f68730w = (TextView) findViewById(R.id.ory);
        this.f68731x = (TextView) findViewById(R.id.b5h);
        this.f68725r.setOnClickListener(new u(this));
        this.f68729v.setOnClickListener(new x(this));
        this.f68730w.setOnClickListener(new qz0.b0(this));
        this.f68731x.setOnClickListener(new c0(this));
        setBackBtn(new d0(this));
        Q6();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) {
        if (intent == null) {
            return;
        }
        if (i16 != 100) {
            m2.e("MicroMsg.BindLinkedInUI", "onActivityResult unknow request", null);
            return;
        }
        Bundle bundleExtra = intent.getBundleExtra("result_data");
        String string = bundleExtra.getString("ret");
        String string2 = bundleExtra.getString("limid");
        String string3 = bundleExtra.getString("liname");
        String string4 = bundleExtra.getString("liurl");
        String string5 = bundleExtra.getString("liswitch");
        if (x8.K0(string)) {
            m2.e("MicroMsg.BindLinkedInUI", "linkedin oauth ret is null, maybe canceled", null);
            return;
        }
        int iD1 = x8.D1(string, 0);
        if (iD1 != 0) {
            m2.e("MicroMsg.BindLinkedInUI", "linkedin oauth bind failed ret %s ", Integer.valueOf(iD1));
            e1.r(this, getString(iD1 == 1 ? R.string.ben : R.string.bem), null);
            return;
        }
        if (x8.K0(string2)) {
            m2.e("MicroMsg.BindLinkedInUI", "linkedin member id is null", null);
            return;
        }
        j1.u().d().w(286722, string3);
        j1.u().d().w(286721, string2);
        j1.u().d().w(286723, string4);
        if (!x8.K0(string5)) {
            P6(x8.D1(string5, 0) == 1, false);
        }
        M6();
        Q6();
        String string6 = getString(R.string.bej);
        if (isFinishing()) {
            return;
        }
        co.a.makeText(this, string6, 0).show();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        j1.d().a(o4.CTRL_INDEX, this);
        j1.d().a(com.tencent.mm.plugin.appbrand.jsapi.contact.n0.CTRL_INDEX, this);
        Bundle bundleExtra = getIntent().getBundleExtra("qrcode_bundle");
        this.f68721n = bundleExtra;
        this.f68719i = bundleExtra != null;
        if (bundleExtra != null) {
            this.f68732y = bundleExtra.getString("i");
            this.f68733z = this.f68721n.getString("n");
            this.A = this.f68721n.getString("t");
            this.B = this.f68721n.getString("o");
            this.C = this.f68721n.getString("s");
            String string = this.f68721n.getString("r");
            this.D = string;
            if (this.f68732y == null || this.f68733z == null || this.A == null || this.C == null || string == null) {
                e1.F(this, getString(R.string.bef), null, false, new t(this));
            }
        }
        this.f68720m = getIntent().getBooleanExtra("oversea_entry", false);
        M6();
        if (this.f68719i) {
            this.f68718h = true;
        }
        initView();
        if (this.f68721n != null && this.f68715e && this.f68716f.equals(this.f68732y)) {
            this.f68723p = true;
            K6(true);
        }
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        j1.d().s(com.tencent.mm.plugin.appbrand.jsapi.contact.n0.CTRL_INDEX, this);
        j1.d().s(o4.CTRL_INDEX, this);
        super.onDestroy();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i16, KeyEvent keyEvent) {
        if (i16 != 4) {
            return super.onKeyDown(i16, keyEvent);
        }
        L6();
        return true;
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() {
        super.onPause();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        super.onResume();
    }

    @Override // com.tencent.mm.hellhoundlib.activities.HellActivity, com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, n1 n1Var) {
        int i18;
        int i19;
        ProgressDialog progressDialog = this.E;
        if (progressDialog != null) {
            progressDialog.dismiss();
            this.E = null;
        }
        if (i16 != 0 || i17 != 0) {
            if (n1Var.getType() == 549) {
                i18 = i17 == 1 ? R.string.ben : R.string.bem;
            } else if (n1Var.getType() != 550) {
                return;
            } else {
                i18 = R.string.beo;
            }
            e1.r(this, getString(i18), null);
            return;
        }
        if (n1Var.getType() == 549) {
            this.f68724q = true;
            i19 = !this.f68723p ? R.string.bej : R.string.bek;
        } else if (n1Var.getType() != 550) {
            return;
        } else {
            i19 = R.string.beu;
        }
        String string = getString(i19);
        if (!isFinishing()) {
            co.a.makeText(this, string, 0).show();
        }
        M6();
        this.f68718h = this.f68728u.f197967x;
        Q6();
    }
}
