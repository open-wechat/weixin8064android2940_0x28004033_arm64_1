package com.tencent.mm.plugin.account.ui;

import android.content.Context;
import android.content.Intent;
import com.tencent.mm.R;
import com.tencent.mm.autogen.mmdata.rpt.ThirdAppRegisterStruct;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes13.dex */
public class o9 implements hb, com.tencent.mm.modelbase.u0 {

    /* renamed from: d, reason: collision with root package name */
    public MobileInputUI f69737d;

    /* renamed from: e, reason: collision with root package name */
    public final ThirdAppRegisterStruct f69738e = new ThirdAppRegisterStruct();

    /* renamed from: f, reason: collision with root package name */
    public boolean f69739f = false;

    @Override // com.tencent.mm.plugin.account.ui.hb
    public void a(MobileInputUI mobileInputUI) {
        this.f69737d = mobileInputUI;
        mobileInputUI.f69184m.setVisibility(0);
        mobileInputUI.f69180f.setVisibility(0);
        mobileInputUI.f69181g.requestFocus();
        mobileInputUI.f69190s.setText(R.string.gh8);
        mobileInputUI.f69190s.setVisibility(0);
        mobileInputUI.f69191t.setVisibility(0);
        mobileInputUI.f69193v.setVisibility(0);
        ArrayList arrayList = new ArrayList();
        tw4.h4 h4Var = new tw4.h4(this.f69737d, 2001, 0);
        String str = com.tencent.mm.sdk.platformtools.d9.f182035a;
        com.tencent.mm.sdk.platformtools.c9 c9Var = ga5.a.f236988a;
        if (c9Var.a()) {
            h4Var.f367663s = R.string.ghl;
        } else {
            h4Var.f367663s = R.string.ghn;
        }
        arrayList.add(h4Var);
        tw4.h4 h4Var2 = new tw4.h4(this.f69737d, 2002, 0);
        if (cv0.c.c()) {
            h4Var2.f367663s = R.string.ghi;
            arrayList.add(h4Var2);
        }
        if (arrayList.size() > 1) {
            com.tencent.mm.ui.widget.dialog.i1 i1Var = new com.tencent.mm.ui.widget.dialog.i1((Context) this.f69737d, 1, false);
            i1Var.f198461i = new j9(this, arrayList);
            i1Var.f198469q = new k9(this);
            i1Var.f198453d = new l9(this);
            this.f69737d.f69194w.setText(R.string.ghm);
            this.f69737d.f69194w.setOnClickListener(new m9(this, i1Var, arrayList, h4Var2));
        } else {
            if (c9Var.a()) {
                this.f69737d.f69194w.setText(R.string.ghl);
            } else {
                this.f69737d.f69194w.setText(R.string.ghn);
            }
            this.f69737d.f69194w.setOnClickListener(new n9(this));
        }
        this.f69737d.f69194w.setVisibility(0);
    }

    @Override // com.tencent.mm.plugin.account.ui.hb
    public void b(gb gbVar) {
        int iOrdinal = gbVar.ordinal();
        if (iOrdinal != 1) {
            if (iOrdinal == 2 && this.f69739f) {
                this.f69739f = false;
                c();
                return;
            }
            return;
        }
        MobileInputUI mobileInputUI = this.f69737d;
        mobileInputUI.A = com.tencent.mm.sdk.platformtools.g5.a(mobileInputUI.E);
        MobileInputUI mobileInputUI2 = this.f69737d;
        mobileInputUI2.B = mobileInputUI2.f69181g.getText().toString();
        com.tencent.mm.sdk.platformtools.g5.h(this.f69737d.A + this.f69737d.B);
        Intent intent = new Intent(this.f69737d, (Class<?>) MobileInputUI.class);
        intent.putExtra("mobile_input_purpose", -1);
        intent.putExtra("mobile_auth_type", 7);
        intent.putExtra("from_switch_account", this.f69737d.M);
        intent.putExtra("couttry_code", this.f69737d.E);
        intent.putExtra("input_mobile_number", this.f69737d.B);
        MobileInputUI mobileInputUI3 = this.f69737d;
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.d(mobileInputUI3, arrayList.toArray(), "com/tencent/mm/plugin/account/ui/MobileInputLoginLogic", "checkMobileState", "(Ljava/lang/String;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        mobileInputUI3.startActivity((Intent) arrayList.get(0));
        ie0.a.f(mobileInputUI3, "com/tencent/mm/plugin/account/ui/MobileInputLoginLogic", "checkMobileState", "(Ljava/lang/String;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
    }

    public final void c() {
        this.f69737d.K[0] = 1;
        Intent intent = new Intent();
        intent.putExtra("from_switch_account", this.f69737d.M);
        intent.setClass(this.f69737d, LoginUI.class);
        MobileInputUI mobileInputUI = this.f69737d;
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.d(mobileInputUI, arrayList.toArray(), "com/tencent/mm/plugin/account/ui/MobileInputLoginLogic", "jumpToLoginWeXinQQMail", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        mobileInputUI.startActivity((Intent) arrayList.get(0));
        ie0.a.f(mobileInputUI, "com/tencent/mm/plugin/account/ui/MobileInputLoginLogic", "jumpToLoginWeXinQQMail", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        this.f69737d.finish();
    }

    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MobileInputLoginLogic", "onSceneEnd: errType = " + i16 + " errCode = " + i17 + " errMsg = " + str, null);
        com.tencent.mm.ui.widget.dialog.r3 r3Var = this.f69737d.f69186o;
        if (r3Var != null) {
            r3Var.dismiss();
            this.f69737d.f69186o = null;
        }
        if (n1Var.getType() != 252) {
            n1Var.getType();
        }
        if (n1Var.getType() == 145 && ((qu0.g) n1Var).P() == 13) {
            if (i17 == -106) {
                if (tl.a.b(str) != null) {
                    yy0.i1.c(this.f69737d, str, 32045);
                    return;
                } else {
                    MobileInputUI mobileInputUI = this.f69737d;
                    co.a.makeText(mobileInputUI, mobileInputUI.getString(R.string.fbu, Integer.valueOf(i16), Integer.valueOf(i17)), 0).show();
                    return;
                }
            }
            if (i17 == -41) {
                tl.a aVarB = tl.a.b(str);
                if (aVarB != null) {
                    aVarB.c(this.f69737d, null, null);
                    return;
                } else {
                    tw4.e1.i(this.f69737d, R.string.hwi, R.string.hwj);
                    return;
                }
            }
            if (i17 == -1) {
                MobileInputUI mobileInputUI2 = this.f69737d;
                co.a.makeText(mobileInputUI2, mobileInputUI2.getString(R.string.fbu, Integer.valueOf(i16), Integer.valueOf(i17)), 0).show();
                return;
            }
            if (i17 == -34) {
                MobileInputUI mobileInputUI3 = this.f69737d;
                tw4.e1.r(mobileInputUI3, mobileInputUI3.getString(R.string.ag7), "");
                return;
            }
            this.f69737d.hideVKB();
            Intent intent = new Intent(this.f69737d, (Class<?>) MobileInputUI.class);
            intent.putExtra("mobile_input_purpose", -1);
            intent.putExtra("mobile_auth_type", 7);
            intent.putExtra("from_switch_account", this.f69737d.M);
            intent.putExtra("couttry_code", this.f69737d.E);
            intent.putExtra("input_mobile_number", this.f69737d.B);
            MobileInputUI mobileInputUI4 = this.f69737d;
            ArrayList arrayList = new ArrayList();
            arrayList.add(intent);
            Collections.reverse(arrayList);
            ie0.a.d(mobileInputUI4, arrayList.toArray(), "com/tencent/mm/plugin/account/ui/MobileInputLoginLogic", "onSceneEnd", "(IILjava/lang/String;Lcom/tencent/mm/modelbase/NetSceneBase;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            mobileInputUI4.startActivity((Intent) arrayList.get(0));
            ie0.a.f(mobileInputUI4, "com/tencent/mm/plugin/account/ui/MobileInputLoginLogic", "onSceneEnd", "(IILjava/lang/String;Lcom/tencent/mm/modelbase/NetSceneBase;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        }
    }

    @Override // com.tencent.mm.plugin.account.ui.hb
    public void start() {
        rg0.j1.d().a(145, this);
        StringBuilder sb6 = new StringBuilder();
        rg0.j1.b();
        sb6.append(rg0.m.e());
        sb6.append(",");
        sb6.append(o9.class.getName());
        sb6.append(",L200_100,");
        rg0.j1.b();
        sb6.append(rg0.m.f("L200_100"));
        sb6.append(",1");
        l01.a.c(10645, true, sb6.toString());
        l01.a.d("L200_100");
    }

    @Override // com.tencent.mm.plugin.account.ui.hb
    public void stop() {
        rg0.j1.d().s(145, this);
        StringBuilder sb6 = new StringBuilder();
        rg0.j1.b();
        sb6.append(rg0.m.e());
        sb6.append(",");
        sb6.append(o9.class.getName());
        sb6.append(",L200_100,");
        rg0.j1.b();
        sb6.append(rg0.m.f("L200_100"));
        sb6.append(",2");
        l01.a.c(10645, false, sb6.toString());
    }
}
