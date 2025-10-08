package com.tencent.mm.plugin.setting.ui.setting;

import android.app.ProgressDialog;
import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.autogen.mmdata.rpt.ModifyAliasLogStruct;
import com.tencent.mm.plugin.account.ui.VerifyPwdUI;
import com.tencent.mm.ui.MMWizardActivity;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import wq4.kx;
import wq4.lx;

/* loaded from: classes10.dex */
public class SettingsAliasUI extends MMWizardActivity implements com.tencent.mm.modelbase.u0 {

    /* renamed from: r */
    public static String f150921r;

    /* renamed from: f */
    public TextView f150922f;

    /* renamed from: h */
    public ProgressDialog f150924h;

    /* renamed from: i */
    public boolean f150925i;

    /* renamed from: m */
    public boolean f150926m;

    /* renamed from: n */
    public int f150927n;

    /* renamed from: o */
    public String f150928o;

    /* renamed from: p */
    public String f150929p;

    /* renamed from: g */
    public List f150923g = null;

    /* renamed from: q */
    public final ModifyAliasLogStruct f150930q = new ModifyAliasLogStruct();

    public final void Q6(boolean z16) {
        rg0.j1.d().g(new vz0.c0());
        if (z16) {
            this.f150924h = tw4.e1.P(this, "", getString(R.string.vx), false, false, null);
        }
    }

    public final void R6() throws ClassNotFoundException {
        int i16 = this.f150927n;
        if (i16 == 1) {
            Intent intent = new Intent(this, (Class<?>) VerifyPwdUI.class);
            intent.putExtra("key_scenen", 2);
            startActivityForResult(intent, 10001);
        } else if (i16 != 2) {
            if (com.tencent.mm.sdk.platformtools.x8.K0(this.f150929p)) {
                return;
            }
            c01.b.c(this, this.f150929p, 0, true);
        } else {
            if (com.tencent.mm.sdk.platformtools.x8.K0(this.f150929p)) {
                return;
            }
            c01.b.c(this, this.f150929p, 10002, true);
        }
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getForceOrientation() {
        return 1;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.cl3;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() {
        setMMTitle("");
        hideActionbarLine();
        setActionbarColor(getResources().getColor(R.color.aaw));
        this.f150922f = (TextView) findViewById(R.id.mop);
        String strD = nt0.w1.d();
        if (com.tencent.mm.sdk.platformtools.x8.K0(strD)) {
            strD = nt0.w1.s();
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SettingsAliasUI", "curAlias %s", strD);
        this.f150922f.setText(getString(R.string.uh) + strD);
        this.f150922f.setOnLongClickListener(new k7(this));
        ((Button) findViewById(R.id.mpw)).setOnClickListener(new l7(this));
        setBackBtn(new m7(this));
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) {
        super.onActivityResult(i16, i17, intent);
        Object[] objArr = new Object[3];
        objArr[0] = Integer.valueOf(i16);
        objArr[1] = Boolean.valueOf(i17 == -1);
        objArr[2] = Boolean.valueOf(intent == null);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SettingsAliasUI", "requestCode %d, resultCode OK %s, data == null %s", objArr);
        if (intent == null) {
            return;
        }
        if (i16 == 10001) {
            if (i17 == -1) {
                Intent intent2 = new Intent(this, (Class<?>) SettingsModifyAliasUI.class);
                ArrayList<Integer> arrayList = new ArrayList<>();
                arrayList.add(1);
                arrayList.add(2);
                ArrayList<String> arrayList2 = new ArrayList<>();
                arrayList2.add(this.f150928o);
                arrayList2.add(intent.getStringExtra("key_ticket"));
                intent2.putIntegerArrayListExtra("key_ticket_type", arrayList);
                intent2.putStringArrayListExtra("key_ticket", arrayList2);
                MMWizardActivity.O6(this, intent2);
                return;
            }
            return;
        }
        if (i16 == 10002 && i17 == -1) {
            Bundle bundleExtra = intent.getBundleExtra("result_data");
            String string = bundleExtra == null ? "" : bundleExtra.getString("result_json");
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SettingsAliasUI", "face recog, result: %s", string);
            if (com.tencent.mm.sdk.platformtools.x8.K0(string)) {
                return;
            }
            try {
                String string2 = new lf0.g(string).getString("ticket");
                Intent intent3 = new Intent(this, (Class<?>) SettingsModifyAliasUI.class);
                ArrayList<Integer> arrayList3 = new ArrayList<>();
                arrayList3.add(1);
                arrayList3.add(3);
                ArrayList<String> arrayList4 = new ArrayList<>();
                arrayList4.add(this.f150928o);
                arrayList4.add(string2);
                intent3.putIntegerArrayListExtra("key_ticket_type", arrayList3);
                intent3.putStringArrayListExtra("key_ticket", arrayList4);
                MMWizardActivity.O6(this, intent3);
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SettingsAliasUI", "jump face recog error, %s", e16.getMessage());
            }
        }
    }

    @Override // com.tencent.mm.ui.MMWizardActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        hp3.j.f264300e = null;
        String str = "set_alias_" + System.currentTimeMillis();
        f150921r = str;
        this.f150930q.p(str);
        initView();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SettingsAliasUI", "root class %s", getIntent().getStringExtra("WizardRootClass"));
        rg0.j1.d().a(926, this);
        Q6(false);
        if (((com.tencent.mm.plugin.zero.a) ((eo4.e) rg0.j1.s(eo4.e.class))).b().b("EnableModAlias", 0) == 0) {
            finish();
        }
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        rg0.j1.d().s(926, this);
    }

    @Override // com.tencent.mm.hellhoundlib.activities.HellActivity, com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) throws ClassNotFoundException {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SettingsAliasUI", "errType %d, errCode %d, errMsg %s, doubleCheck %s", Integer.valueOf(i16), Integer.valueOf(i17), str, Boolean.valueOf(this.f150926m));
        ProgressDialog progressDialog = this.f150924h;
        if (progressDialog != null) {
            progressDialog.dismiss();
        }
        if (i16 != 0 || i17 != 0) {
            co.a.makeText(this, getString(R.string.to), 0).show();
            return;
        }
        vz0.c0 c0Var = (vz0.c0) n1Var;
        LinkedList linkedList = ((kx) c0Var.f387228d.f66621b.f66604a).f403526d;
        this.f150923g = linkedList;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SettingsAliasUI", "conditions %d", Integer.valueOf(linkedList.size()));
        kx kxVar = (kx) c0Var.f387228d.f66621b.f66604a;
        this.f150927n = kxVar.f403528f;
        this.f150929p = kxVar.f403529g;
        this.f150928o = kxVar.f403527e;
        List list = this.f150923g;
        if (list == null || list.isEmpty()) {
            co.a.makeText(this, getString(R.string.tn), 0).show();
            return;
        }
        this.f150925i = true;
        List list2 = this.f150923g;
        hp3.j.f264300e = list2;
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            this.f150925i = this.f150925i && ((lx) it.next()).f404490g;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SettingsAliasUI", "onSceneEnd, allPass %s", Boolean.valueOf(this.f150925i));
        if (this.f150926m) {
            if (this.f150925i) {
                R6();
            } else {
                MMWizardActivity.O6(this, new Intent(this, (Class<?>) SettingsModifyAliasCheckUI.class));
            }
        }
    }
}
