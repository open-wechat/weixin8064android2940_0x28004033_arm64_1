package com.tencent.mm.plugin.account.ui;

import android.app.ProgressDialog;
import android.content.Intent;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.os.Looper;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.autogen.mmdata.rpt.ThirdAppRegisterStruct;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.applet.SecurityImage;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;

/* loaded from: classes13.dex */
public class RegSetInfoUI extends MMActivity implements com.tencent.mm.modelbase.u0 {
    public static final /* synthetic */ int W = 0;
    public ImageView B;
    public ProgressBar C;
    public ImageView E;
    public View F;
    public TextView G;

    /* renamed from: J */
    public tw4.d5 f69320J;
    public View K;
    public yy0.f M;
    public String N;
    public int P;
    public String Q;
    public String R;
    public String S;
    public int T;

    /* renamed from: e */
    public EditText f69321e;

    /* renamed from: f */
    public EditText f69322f;

    /* renamed from: g */
    public Button f69323g;

    /* renamed from: i */
    public String f69325i;

    /* renamed from: m */
    public String f69326m;

    /* renamed from: n */
    public int f69327n;

    /* renamed from: p */
    public String f69329p;

    /* renamed from: q */
    public String f69330q;

    /* renamed from: r */
    public String f69331r;

    /* renamed from: s */
    public TextView f69332s;

    /* renamed from: t */
    public View f69333t;

    /* renamed from: w */
    public ImageView f69336w;

    /* renamed from: z */
    public int f69339z;

    /* renamed from: h */
    public ProgressDialog f69324h = null;

    /* renamed from: o */
    public int f69328o = 0;

    /* renamed from: u */
    public SecurityImage f69334u = null;

    /* renamed from: v */
    public boolean f69335v = false;

    /* renamed from: x */
    public boolean f69337x = false;

    /* renamed from: y */
    public int f69338y = 3;
    public final LinkedList A = new LinkedList();
    public String D = "";
    public String H = null;
    public boolean I = false;
    public boolean L = false;
    public final ThirdAppRegisterStruct U = new ThirdAppRegisterStruct();
    public final com.tencent.mm.sdk.platformtools.e4 V = new com.tencent.mm.sdk.platformtools.e4(Looper.myLooper(), (com.tencent.mm.sdk.platformtools.d4) new bg(this), true);

    public static void K6(RegSetInfoUI regSetInfoUI) {
        com.tencent.mm.modelsimple.z0 z0Var;
        regSetInfoUI.Q = regSetInfoUI.f69321e.getText().toString().trim();
        regSetInfoUI.R = regSetInfoUI.f69322f.getText().toString().trim();
        if (com.tencent.mm.sdk.platformtools.x8.K0(regSetInfoUI.Q)) {
            tw4.e1.i(regSetInfoUI, R.string.k60, R.string.hwx);
            return;
        }
        if (regSetInfoUI.C.getVisibility() == 0) {
            regSetInfoUI.f69324h = tw4.e1.P(regSetInfoUI, regSetInfoUI.getString(R.string.yv), regSetInfoUI.getString(R.string.hxk), true, true, new uf(regSetInfoUI));
            return;
        }
        if (regSetInfoUI.O6() && regSetInfoUI.Q6() && !com.tencent.mm.sdk.platformtools.x8.K0(regSetInfoUI.R)) {
            String string = regSetInfoUI.f69332s.getText().toString();
            if (com.tencent.mm.sdk.platformtools.x8.K0(string) || string.equals(regSetInfoUI.getString(R.string.hxy))) {
                string = com.tencent.mm.sdk.platformtools.x8.K0(regSetInfoUI.H) ? regSetInfoUI.getString(R.string.hy1) : regSetInfoUI.H;
            }
            tw4.e1.r(regSetInfoUI, string, "");
            return;
        }
        regSetInfoUI.hideVKB();
        int iM6 = regSetInfoUI.M6();
        rg0.j1.d().a(126, regSetInfoUI);
        if (regSetInfoUI.Q6()) {
            LinkedList linkedList = regSetInfoUI.A;
            int i16 = (linkedList == null || linkedList.size() == 0) ? 0 : linkedList.contains(regSetInfoUI.R) ? 1 : 2;
            z0Var = new com.tencent.mm.modelsimple.z0("", regSetInfoUI.f69330q, regSetInfoUI.Q, regSetInfoUI.f69327n, regSetInfoUI.f69326m, regSetInfoUI.f69325i, "", "", regSetInfoUI.f69329p, iM6, regSetInfoUI.R, "", "", regSetInfoUI.f69335v, regSetInfoUI.f69337x);
            ((tq4.qh) z0Var.f67310e.getReqObj()).f366657a.f404177z = i16;
        } else {
            z0Var = new com.tencent.mm.modelsimple.z0("", regSetInfoUI.f69330q, regSetInfoUI.Q, regSetInfoUI.f69327n, regSetInfoUI.f69326m, regSetInfoUI.f69325i, "", "", regSetInfoUI.f69329p, iM6, "", "", "", regSetInfoUI.f69335v, regSetInfoUI.f69337x);
        }
        z0Var.O(regSetInfoUI.N);
        z0Var.P(regSetInfoUI.S);
        ((tq4.qh) z0Var.f67310e.getReqObj()).f366657a.N = regSetInfoUI.f69339z;
        rg0.j1.d().g(z0Var);
        regSetInfoUI.f69324h = tw4.e1.P(regSetInfoUI, regSetInfoUI.getString(R.string.yv), regSetInfoUI.getString(R.string.hxk), true, true, new vf(regSetInfoUI, z0Var));
    }

    public final String L6() {
        int i16 = this.f69328o;
        if (!(i16 == 1)) {
            if (!(i16 == 4)) {
                return this.f69331r;
            }
        }
        return this.f69325i;
    }

    public final int M6() {
        int i16 = this.f69328o;
        if (i16 == 1) {
            return 4;
        }
        return i16 == 4 ? 1 : 2;
    }

    public final void N6() {
        hideVKB();
        int i16 = this.f69328o;
        if (i16 == 1) {
            tw4.e1.t(this, getString(R.string.hxs), "", new ig(this), new jg(this));
            return;
        }
        if (i16 == 0) {
            tw4.e1.t(this, getString(R.string.hxr), "", new kg(this), new lg(this));
            return;
        }
        l01.a.e("R200_100");
        Intent intent = new Intent(this, (Class<?>) MobileInputUI.class);
        intent.putExtra("mobile_input_purpose", 2);
        intent.addFlags(67108864);
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.d(this, arrayList.toArray(), "com/tencent/mm/plugin/account/ui/RegSetInfoUI", "goback", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        startActivity((Intent) arrayList.get(0));
        ie0.a.f(this, "com/tencent/mm/plugin/account/ui/RegSetInfoUI", "goback", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        finish();
    }

    public final boolean O6() {
        return this.B.getVisibility() == 8 || this.I;
    }

    public boolean P6(int i16, int i17, String str) {
        String strR;
        if (this.M.c(this, new yy0.r1(i16, i17, str))) {
            return true;
        }
        qo4.q1 q1VarAa = ((ur.d) ((vr.v1) bv4.n0.c(vr.v1.class))).aa();
        AppCompatActivity context = getContext();
        ((com.tencent.mm.app.f7) q1VarAa).getClass();
        if (com.tencent.mm.ui.ic.a(context, i16, i17, str, 4)) {
            return true;
        }
        if (i17 == -2023 || i17 == -100) {
            rg0.m.o();
            AppCompatActivity context2 = getContext();
            rg0.j1.b();
            if (TextUtils.isEmpty(rg0.m.f345540w)) {
                strR = is4.a.r(getContext(), R.string.gqn);
            } else {
                rg0.j1.b();
                strR = rg0.m.f345540w;
            }
            tw4.e1.L(context2, strR, getContext().getString(R.string.yv), new gg(this), new hg(this));
            return true;
        }
        if (i17 == -75) {
            tw4.e1.i(this, R.string.i0, R.string.hv6);
            return true;
        }
        if (i17 != -48) {
            if (i17 != -10 && i17 != -7) {
                return false;
            }
            tw4.e1.i(this, R.string.hv5, R.string.hv6);
            return true;
        }
        tl.a aVarB = tl.a.b(str);
        if (aVarB != null) {
            aVarB.c(this, null, null);
        } else {
            tw4.e1.r(this, getString(R.string.hxx), "");
        }
        return true;
    }

    public final boolean Q6() {
        return (this.f69338y & 2) > 0;
    }

    public final void R6(boolean z16, boolean z17) {
        boolean z18 = false;
        if (com.tencent.mm.sdk.platformtools.x8.K0(this.f69322f.getText().toString().trim())) {
            z16 = false;
        }
        this.B.setImageResource(z17 ? R.drawable.bne : R.drawable.bnb);
        this.B.setVisibility(z16 ? 0 : 8);
        if (z16 && z17) {
            z18 = true;
        }
        this.I = z18;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.cdt;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() {
        this.K = findViewById(R.id.kzb);
        this.F = findViewById(R.id.mnq);
        this.f69336w = (ImageView) findViewById(R.id.mnp);
        this.f69321e = (EditText) findViewById(R.id.lro);
        this.G = (TextView) findViewById(R.id.mns);
        this.f69322f = (EditText) findViewById(R.id.lrv);
        this.f69332s = (TextView) findViewById(R.id.s9);
        this.f69333t = findViewById(R.id.lsa);
        this.B = (ImageView) findViewById(R.id.pjf);
        this.C = (ProgressBar) findViewById(R.id.lbj);
        this.E = (ImageView) findViewById(R.id.mnr);
        this.f69323g = (Button) findViewById(R.id.kao);
        this.B.setVisibility(8);
        this.C.setVisibility(8);
        this.E.setVisibility(8);
        this.f69337x = false;
        this.I = false;
        View view = this.F;
        int i16 = (this.f69338y & 1) > 0 ? 0 : 8;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Integer.valueOf(i16));
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/account/ui/RegSetInfoUI", "initView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/account/ui/RegSetInfoUI", "initView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View view2 = this.f69333t;
        int i17 = Q6() ? 0 : 8;
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(Integer.valueOf(i17));
        Collections.reverse(arrayList2);
        ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/account/ui/RegSetInfoUI", "initView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(view2, "com/tencent/mm/plugin/account/ui/RegSetInfoUI", "initView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        this.f69332s.setVisibility(Q6() ? 0 : 8);
        if (((this.f69338y & 1) > 0) && Q6()) {
            this.G.setText(getString(R.string.hxw));
        } else {
            if (!((this.f69338y & 1) > 0) || Q6()) {
                if (((this.f69338y & 1) > 0) || !Q6()) {
                    this.G.setText(getString(R.string.hxt));
                } else {
                    this.G.setText(getString(R.string.hxv));
                }
            } else {
                this.G.setText(getString(R.string.hxu));
            }
        }
        rg0.j1.e().g(new ng(this));
        this.f69321e.addTextChangedListener(new og(this));
        this.f69323g.setOnClickListener(new pg(this));
        this.f69322f.setOnFocusChangeListener(new qg(this));
        this.f69322f.addTextChangedListener(new sg(this));
        setBackBtn(new tg(this));
        this.f69321e.setOnEditorActionListener(new ug(this));
        this.f69321e.setOnKeyListener(new qf(this));
        this.f69322f.setOnEditorActionListener(new rf(this));
        this.f69322f.setOnKeyListener(new sf(this));
        this.f69336w.setOnClickListener(new tf(this));
        com.tencent.mm.vfs.z7 z7VarA = com.tencent.mm.vfs.z7.a(vj0.b.j());
        String str = z7VarA.f199965f;
        if (str != null) {
            String strK = com.tencent.mm.vfs.e8.k(str, false, false);
            if (!str.equals(strK)) {
                z7VarA = new com.tencent.mm.vfs.z7(z7VarA.f199963d, z7VarA.f199964e, strK, z7VarA.f199966g, z7VarA.f199967h);
            }
        }
        com.tencent.mm.vfs.b3 b3Var = com.tencent.mm.vfs.a3.f199467a;
        com.tencent.mm.vfs.z2 z2VarO = b3Var.o(z7VarA, null);
        if (!(z2VarO.a() ? z2VarO.f199952a.B(z2VarO.f199953b) : false)) {
            com.tencent.mm.vfs.z2 z2VarO2 = b3Var.o(z7VarA, z2VarO);
            if (z2VarO2.a()) {
                z2VarO2.f199952a.t(z2VarO2.f199953b);
            }
        }
        this.f69323g.setEnabled(!com.tencent.mm.sdk.platformtools.x8.K0(this.f69321e.getText().toString().trim()));
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RegSetInfoUI", "onAcvityResult requestCode:%d, resultCode:%d", Integer.valueOf(i16), Integer.valueOf(i17));
        Bitmap bitmapBa = ((com.tencent.mm.app.f7) ((ur.d) ((vr.v1) bv4.n0.c(vr.v1.class))).aa()).Ba(this, i16, i17, intent);
        if (bitmapBa != null) {
            this.f69336w.setImageBitmap(bitmapBa);
            this.f69337x = true;
            this.E.setVisibility(0);
        }
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        String string = getString(R.string.hxz);
        if (tq4.lf.f366630k) {
            string = getString(R.string.wp) + js4.r.b(this);
        } else {
            String str = com.tencent.mm.sdk.platformtools.z.f182616a;
        }
        setMMTitle(string);
        ((com.tencent.mm.app.f7) ((ur.d) ((vr.v1) bv4.n0.c(vr.v1.class))).aa()).getClass();
        com.tencent.mm.ui.nb.e();
        this.f69325i = getIntent().getStringExtra("regsetinfo_user");
        this.f69326m = getIntent().getStringExtra("regsetinfo_bind_email");
        this.f69329p = getIntent().getStringExtra("regsetinfo_ticket");
        this.f69330q = getIntent().getStringExtra("regsetinfo_pwd");
        this.f69331r = getIntent().getStringExtra("regsetinfo_binduin");
        this.f69339z = getIntent().getIntExtra("mobile_check_type", 0);
        if (!com.tencent.mm.sdk.platformtools.x8.K0(this.f69331r)) {
            this.f69327n = rj.v.b(this.f69331r);
        }
        this.f69328o = getIntent().getExtras().getInt("regsetinfo_ismobile", 0);
        this.f69335v = getIntent().getExtras().getBoolean("regsetinfo_isForce", false);
        this.f69338y = getIntent().getIntExtra("regsetinfo_NextControl", 3);
        this.N = getIntent().getStringExtra("regsession_id");
        this.S = getIntent().getStringExtra("reg_3d_app_ticket");
        this.T = getIntent().getIntExtra("reg_3d_app_type", 0);
        this.P = getIntent().getIntExtra("key_reg_style", 1);
        initView();
        if (this.f69328o == 1) {
            StringBuilder sb6 = new StringBuilder();
            rg0.j1.b();
            sb6.append(rg0.m.e());
            sb6.append(",");
            sb6.append(getClass().getName());
            sb6.append(",R200_900_phone,");
            rg0.j1.b();
            sb6.append(rg0.m.f("R200_900_phone"));
            sb6.append(",1");
            l01.a.c(10645, true, sb6.toString());
            l01.a.d("R200_900_phone");
        }
        this.L = false;
        this.M = new yy0.f();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        if (this.f69328o == 1) {
            StringBuilder sb6 = new StringBuilder();
            rg0.j1.b();
            sb6.append(rg0.m.e());
            sb6.append(",");
            sb6.append(getClass().getName());
            sb6.append(",R200_900_phone,");
            rg0.j1.b();
            sb6.append(rg0.m.f("R200_900_phone"));
            sb6.append(",2");
            l01.a.c(10645, false, sb6.toString());
        }
        yy0.f fVar = this.M;
        if (fVar != null) {
            fVar.a();
        }
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i16, KeyEvent keyEvent) {
        if (i16 != 4 || keyEvent.getRepeatCount() != 0) {
            return super.onKeyDown(i16, keyEvent);
        }
        N6();
        return true;
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        this.f69321e.postDelayed(new mg(this), 500L);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:143:0x01e3  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x01e7  */
    /* JADX WARN: Type inference failed for: r15v1 */
    /* JADX WARN: Type inference failed for: r15v6 */
    @Override // com.tencent.mm.hellhoundlib.activities.HellActivity, com.tencent.mm.modelbase.u0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onSceneEnd(int r27, int r28, java.lang.String r29, com.tencent.mm.modelbase.n1 r30) {
        /*
            Method dump skipped, instructions count: 1002
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.account.ui.RegSetInfoUI.onSceneEnd(int, int, java.lang.String, com.tencent.mm.modelbase.n1):void");
    }
}
