package com.tencent.mm.plugin.account.ui;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import com.tencent.mm.R;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import wq4.nh5;

/* loaded from: classes9.dex */
public class RegByMobileSetPwdUI extends SetPwdUI {

    /* renamed from: z */
    public static final /* synthetic */ int f69295z = 0;

    /* renamed from: m */
    public TextView f69296m;

    /* renamed from: n */
    public TextView f69297n;

    /* renamed from: o */
    public View f69298o;

    /* renamed from: p */
    public View f69299p;

    /* renamed from: q */
    public TextView f69300q;

    /* renamed from: r */
    public View f69301r;

    /* renamed from: s */
    public EditText f69302s;

    /* renamed from: v */
    public boolean f69305v;

    /* renamed from: t */
    public String f69303t = null;

    /* renamed from: u */
    public boolean f69304u = false;

    /* renamed from: w */
    public String f69306w = null;

    /* renamed from: x */
    public int f69307x = 0;

    /* renamed from: y */
    public nh5 f69308y = null;

    @Override // com.tencent.mm.plugin.account.ui.SetPwdUI
    public com.tencent.mm.modelbase.n1 R6() {
        if (com.tencent.mm.sdk.platformtools.x8.K0(this.f69306w)) {
            this.f69306w = (String) rg0.j1.u().d().l(77830, null);
        }
        return new com.tencent.mm.modelsimple.g1(this.f69340f, this.f69306w, this.f69307x, this.f69308y);
    }

    @Override // com.tencent.mm.plugin.account.ui.SetPwdUI
    public void S6() {
        if (!com.tencent.mm.sdk.platformtools.x8.K0(this.f69306w)) {
            Z6();
        } else {
            if (!this.f69305v) {
                Z6();
                return;
            }
            rg0.j1.d().g(new com.tencent.mm.modelsimple.m1(1, this.f69302s.getText().toString(), "", "", "", false));
            this.f69342h = tw4.e1.P(this, getString(R.string.yv), getString(R.string.yb), true, false, null);
        }
    }

    @Override // com.tencent.mm.plugin.account.ui.SetPwdUI
    public String T6() {
        return ((EditText) findViewById(R.id.ls5)).getText().toString();
    }

    @Override // com.tencent.mm.plugin.account.ui.SetPwdUI
    public String U6() {
        return ((EditText) findViewById(R.id.ls4)).getText().toString();
    }

    @Override // com.tencent.mm.plugin.account.ui.SetPwdUI
    public boolean W6(int i16, int i17, String str) {
        if (i16 != 0 || i17 != 0) {
            return V6(i16, i17, str);
        }
        setResult(-1);
        finish();
        return true;
    }

    @Override // com.tencent.mm.plugin.account.ui.SetPwdUI
    public void X6(c01.a aVar) {
        int iOrdinal = aVar.ordinal();
        if (iOrdinal == 0) {
            tw4.e1.i(this, R.string.hwv, R.string.hwx);
            return;
        }
        if (iOrdinal == 1) {
            tw4.e1.i(this, R.string.hww, R.string.hwx);
        } else if (iOrdinal == 2) {
            tw4.e1.i(this, R.string.k69, R.string.hwx);
        } else {
            if (iOrdinal != 3) {
                return;
            }
            tw4.e1.i(this, R.string.k66, R.string.hwx);
        }
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.cds;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() {
        String strC;
        if (!this.f69343i) {
            showMMLogo();
        }
        setMMTitle(R.string.hx_);
        this.f69297n = (TextView) findViewById(R.id.ovg);
        this.f69299p = findViewById(R.id.da);
        this.f69296m = (TextView) findViewById(R.id.ls0);
        this.f69300q = (TextView) findViewById(R.id.e4);
        String str = this.f69303t;
        if (str != null && str.length() > 0) {
            this.f69296m.setText(this.f69303t);
        }
        View viewFindViewById = findViewById(R.id.lry);
        this.f69301r = viewFindViewById;
        this.f69302s = (EditText) viewFindViewById.findViewById(R.id.ls3);
        View viewFindViewById2 = findViewById(R.id.gcx);
        this.f69298o = viewFindViewById2;
        viewFindViewById2.setOnClickListener(new Cif(this));
        if (this.f69304u || !rg0.j1.b().m()) {
            View view = this.f69299p;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/account/ui/RegByMobileSetPwdUI", "initView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/account/ui/RegByMobileSetPwdUI", "initView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        } else {
            View view2 = this.f69299p;
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(0);
            Collections.reverse(arrayList2);
            ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/account/ui/RegByMobileSetPwdUI", "initView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/plugin/account/ui/RegByMobileSetPwdUI", "initView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            String strD = nt0.w1.d();
            if (com.tencent.mm.sdk.platformtools.x8.K0(strD)) {
                strD = nt0.w1.s();
                if (com.tencent.mm.storage.d3.y3(strD)) {
                    strD = null;
                }
            }
            if (com.tencent.mm.sdk.platformtools.x8.K0(strD)) {
                String strReplace = (String) rg0.j1.u().d().l(6, null);
                String str2 = (String) rg0.j1.u().d().l(5, null);
                if (!com.tencent.mm.sdk.platformtools.x8.K0(strReplace)) {
                    if (com.tencent.mm.sdk.platformtools.x8.Q0(strReplace).booleanValue()) {
                        com.tencent.mm.sdk.platformtools.g5 g5Var = new com.tencent.mm.sdk.platformtools.g5();
                        if (strReplace.startsWith("+")) {
                            strReplace = strReplace.replace("+", "");
                            strC = com.tencent.mm.sdk.platformtools.g5.c(strReplace);
                            if (strC != null) {
                                strReplace = strReplace.substring(strC.length());
                            }
                        } else {
                            strC = "86";
                        }
                        String strF = g5Var.f(strC, strReplace);
                        this.f69300q.setText(R.string.isz);
                        this.f69297n.setText(strF);
                    }
                    this.f69296m.setText(R.string.hxb);
                } else if (com.tencent.mm.sdk.platformtools.x8.K0(str2)) {
                    View view3 = this.f69299p;
                    ArrayList arrayList3 = new ArrayList();
                    arrayList3.add(8);
                    Collections.reverse(arrayList3);
                    ie0.a.d(view3, arrayList3.toArray(), "com/tencent/mm/plugin/account/ui/RegByMobileSetPwdUI", "initView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    view3.setVisibility(((Integer) arrayList3.get(0)).intValue());
                    ie0.a.f(view3, "com/tencent/mm/plugin/account/ui/RegByMobileSetPwdUI", "initView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                } else {
                    this.f69297n.setText(str2);
                    this.f69300q.setText(R.string.iqi);
                    this.f69296m.setText(R.string.hxa);
                }
            } else {
                this.f69300q.setText(R.string.j0q);
                this.f69297n.setText(strD);
            }
        }
        TextView textView = (TextView) findViewById(R.id.khv);
        TextView textView2 = (TextView) findViewById(R.id.kpv);
        TextView textView3 = (TextView) findViewById(R.id.c_y);
        EditText editText = (EditText) findViewById(R.id.ls5);
        EditText editText2 = (EditText) findViewById(R.id.ls4);
        if (!com.tencent.mm.sdk.platformtools.k2.j()) {
            textView.setTextSize(1, 14.0f);
            textView2.setTextSize(1, 14.0f);
            textView3.setTextSize(1, 14.0f);
            editText.setTextSize(1, 14.0f);
            editText2.setTextSize(1, 14.0f);
        }
        float fMeasureText = this.f69300q.getPaint().measureText(this.f69300q.getText().toString());
        int iMax = (int) Math.max(Math.max(Math.max(fMeasureText, textView2.getPaint().measureText(textView2.getText().toString())), textView3.getPaint().measureText(textView3.getText().toString())), textView.getPaint().measureText(textView.getText().toString()));
        textView.setWidth(iMax);
        this.f69300q.setWidth(iMax);
        textView2.setWidth(iMax);
        textView2.setWidth(iMax);
    }

    @Override // com.tencent.mm.plugin.account.ui.SetPwdUI, com.tencent.mm.ui.MMWizardActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f69303t = getIntent().getStringExtra("kintent_hint");
        this.f69343i = getIntent().getBooleanExtra("kintent_cancelable", true);
        this.f69304u = getIntent().getBooleanExtra("from_unbind", false);
        rg0.j1.d().a(384, this);
        rg0.j1.d().a(255, this);
        initView();
        byte[] bArrH = com.tencent.mm.sdk.platformtools.x8.h(nt0.r8.a().getString("_auth_key", ""));
        wq4.qb qbVar = new wq4.qb();
        if (com.tencent.mm.sdk.platformtools.x8.M0(bArrH)) {
            nh5 nh5Var = new nh5();
            nh5Var.d(new byte[0]);
            this.f69308y = nh5Var;
        } else {
            nh5 nh5Var2 = new nh5();
            nh5Var2.d(bArrH);
            this.f69308y = nh5Var2;
            try {
                qbVar.parseFrom(bArrH);
            } catch (IOException e16) {
                com.tencent.mm.sdk.platformtools.m2.n("MicorMsg.RegByMobileSetPwdUI", e16, "summersetpwd Failed parse autoauthkey buf", new Object[0]);
            }
        }
        String stringExtra = getIntent().getStringExtra("setpwd_ticket");
        com.tencent.mm.sdk.platformtools.m2.j("MicorMsg.RegByMobileSetPwdUI", "get reset pwd ticket %s", stringExtra);
        if (com.tencent.mm.sdk.platformtools.x8.K0(stringExtra)) {
            rg0.j1.d().g(new com.tencent.mm.modelsimple.w0(1));
            this.f69342h = tw4.e1.P(this, getString(R.string.yv), getString(R.string.vx), true, false, null);
            return;
        }
        this.f69306w = stringExtra;
        this.f69307x = getIntent().getIntExtra("setpwd_ticket_type", 6);
        View view = this.f69301r;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/account/ui/RegByMobileSetPwdUI", "onCreate", "(Landroid/os/Bundle;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/account/ui/RegByMobileSetPwdUI", "onCreate", "(Landroid/os/Bundle;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View view2 = this.f69298o;
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(8);
        Collections.reverse(arrayList2);
        ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/account/ui/RegByMobileSetPwdUI", "onCreate", "(Landroid/os/Bundle;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(view2, "com/tencent/mm/plugin/account/ui/RegByMobileSetPwdUI", "onCreate", "(Landroid/os/Bundle;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    @Override // com.tencent.mm.plugin.account.ui.SetPwdUI, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        rg0.j1.d().s(384, this);
        rg0.j1.d().s(255, this);
    }

    @Override // com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        String stringExtra = intent.getStringExtra("setpwd_ticket");
        com.tencent.mm.sdk.platformtools.m2.j("MicorMsg.RegByMobileSetPwdUI", "onNewIntent get reset pwd ticket %s", stringExtra);
        if (com.tencent.mm.sdk.platformtools.x8.K0(stringExtra)) {
            return;
        }
        this.f69306w = stringExtra;
        this.f69307x = 4;
        View view = this.f69301r;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/account/ui/RegByMobileSetPwdUI", "onNewIntent", "(Landroid/content/Intent;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/account/ui/RegByMobileSetPwdUI", "onNewIntent", "(Landroid/content/Intent;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View view2 = this.f69298o;
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(8);
        Collections.reverse(arrayList2);
        ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/account/ui/RegByMobileSetPwdUI", "onNewIntent", "(Landroid/content/Intent;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(view2, "com/tencent/mm/plugin/account/ui/RegByMobileSetPwdUI", "onNewIntent", "(Landroid/content/Intent;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    @Override // com.tencent.mm.plugin.account.ui.SetPwdUI, com.tencent.mm.hellhoundlib.activities.HellActivity, com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        com.tencent.mm.sdk.platformtools.m2.j("MicorMsg.RegByMobileSetPwdUI", "errorCode %d, errorMsg %s, scene %s", Integer.valueOf(i17), str, n1Var);
        super.onSceneEnd(i16, i17, str, n1Var);
        if (n1Var.getType() != 255) {
            if (n1Var.getType() == 384) {
                if (i16 != 0 || i17 != 0) {
                    tw4.e1.i(this, R.string.hx6, R.string.yv);
                    return;
                } else {
                    rg0.j1.u().d().w(77830, ((com.tencent.mm.modelsimple.m1) n1Var).K());
                    Z6();
                    return;
                }
            }
            return;
        }
        if (((com.tencent.mm.modelsimple.w0) n1Var).f67299g == 1) {
            if (i16 == 0 && i17 == 0) {
                View view = this.f69301r;
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(0);
                Collections.reverse(arrayList);
                ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/account/ui/RegByMobileSetPwdUI", "onSceneEnd", "(IILjava/lang/String;Lcom/tencent/mm/modelbase/NetSceneBase;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(view, "com/tencent/mm/plugin/account/ui/RegByMobileSetPwdUI", "onSceneEnd", "(IILjava/lang/String;Lcom/tencent/mm/modelbase/NetSceneBase;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                View view2 = this.f69298o;
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(0);
                Collections.reverse(arrayList2);
                ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/account/ui/RegByMobileSetPwdUI", "onSceneEnd", "(IILjava/lang/String;Lcom/tencent/mm/modelbase/NetSceneBase;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
                ie0.a.f(view2, "com/tencent/mm/plugin/account/ui/RegByMobileSetPwdUI", "onSceneEnd", "(IILjava/lang/String;Lcom/tencent/mm/modelbase/NetSceneBase;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                this.f69305v = true;
                return;
            }
            if (i17 == -3 && i16 == 4) {
                this.f69305v = false;
                return;
            }
            View view3 = this.f69301r;
            ArrayList arrayList3 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList3.add(0);
            Collections.reverse(arrayList3);
            ie0.a.d(view3, arrayList3.toArray(), "com/tencent/mm/plugin/account/ui/RegByMobileSetPwdUI", "onSceneEnd", "(IILjava/lang/String;Lcom/tencent/mm/modelbase/NetSceneBase;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view3.setVisibility(((Integer) arrayList3.get(0)).intValue());
            ie0.a.f(view3, "com/tencent/mm/plugin/account/ui/RegByMobileSetPwdUI", "onSceneEnd", "(IILjava/lang/String;Lcom/tencent/mm/modelbase/NetSceneBase;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            View view4 = this.f69298o;
            ArrayList arrayList4 = new ArrayList();
            arrayList4.add(0);
            Collections.reverse(arrayList4);
            ie0.a.d(view4, arrayList4.toArray(), "com/tencent/mm/plugin/account/ui/RegByMobileSetPwdUI", "onSceneEnd", "(IILjava/lang/String;Lcom/tencent/mm/modelbase/NetSceneBase;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view4.setVisibility(((Integer) arrayList4.get(0)).intValue());
            ie0.a.f(view4, "com/tencent/mm/plugin/account/ui/RegByMobileSetPwdUI", "onSceneEnd", "(IILjava/lang/String;Lcom/tencent/mm/modelbase/NetSceneBase;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            tl.a aVarB = tl.a.b(str);
            if (aVarB != null) {
                com.tencent.mm.sdk.platformtools.m2.j("MicorMsg.RegByMobileSetPwdUI", "summertips errCode[%d], showType[%d], url[%s], desc[%s]", Integer.valueOf(i17), Integer.valueOf(aVarB.f365353c), aVarB.f365351a, aVarB.f365352b);
                tw4.e1.F(this, aVarB.f365352b, aVarB.f365354d, false, new jf(this));
            }
        }
    }
}
