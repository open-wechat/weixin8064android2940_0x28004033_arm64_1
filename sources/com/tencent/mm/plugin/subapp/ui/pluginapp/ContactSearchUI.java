package com.tencent.mm.plugin.subapp.ui.pluginapp;

import android.app.ProgressDialog;
import android.content.Intent;
import android.os.Bundle;
import android.widget.EditText;
import androidx.appcompat.app.AppCompatActivity;
import bv4.n0;
import co.a;
import com.google.android.gms.common.Scopes;
import com.tencent.mm.R;
import com.tencent.mm.app.f7;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.ic;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import nt0.n8;
import oq4.l;
import p53.q1;
import qo4.p1;
import tw4.e1;
import ur.d;
import vj.p;
import vr.v1;
import wq4.uj5;
import x24.s;
import x24.t;
import x24.u;
import x24.v;
import x24.w;
import yy0.j1;

/* loaded from: classes7.dex */
public class ContactSearchUI extends MMActivity implements u0 {

    /* renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ int f162523g = 0;

    /* renamed from: e, reason: collision with root package name */
    public EditText f162524e;

    /* renamed from: f, reason: collision with root package name */
    public ProgressDialog f162525f = null;

    public final void K6() {
        String strTrim = this.f162524e.getText().toString().trim();
        if (strTrim == null || strTrim.length() <= 0) {
            e1.i(getContext(), R.string.f49174k65, R.string.f46545yv);
            return;
        }
        q1 q1Var = new q1(strTrim, 1);
        n8.e().g(q1Var);
        this.f162525f = e1.P(getContext(), getString(R.string.f46545yv), getString(R.string.f45891fn), true, true, new w(this, q1Var));
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.a2q;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() {
        setMMTitle(R.string.bkg);
        EditText editText = (EditText) findViewById(R.id.cfn);
        this.f162524e = editText;
        editText.addTextChangedListener(new s(this));
        this.f162524e.setImeOptions(3);
        this.f162524e.setOnEditorActionListener(new t(this));
        addTextOptionMenu(0, getString(R.string.f46405uw), new u(this));
        setBackBtn(new v(this));
        if (getIntent().getBooleanExtra("from_webview", false)) {
            this.f162524e.setText(getIntent().getStringExtra("userName"));
            K6();
        }
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        initView();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() {
        n8.e().s(106, this);
        super.onPause();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        n8.e().a(106, this);
        super.onResume();
    }

    @Override // com.tencent.mm.hellhoundlib.activities.HellActivity, com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, n1 n1Var) {
        int i18;
        m2.j("MicroMsg.ContactSearchUI", "onSceneEnd: errType = " + i16 + " errCode = " + i17 + " errMsg = " + str, null);
        ProgressDialog progressDialog = this.f162525f;
        if (progressDialog != null) {
            progressDialog.dismiss();
            this.f162525f = null;
        }
        qo4.q1 q1VarAa = ((d) ((v1) n0.c(v1.class))).aa();
        AppCompatActivity context = getContext();
        ((f7) q1VarAa).getClass();
        if (ic.a(context, i16, i17, str, 7)) {
            return;
        }
        if (i16 == 4 && i17 == -4) {
            e1.i(getContext(), R.string.f45889fi, R.string.f46545yv);
            return;
        }
        if (i16 != 0 || i17 != 0) {
            String strG = x8.G(str);
            if (x8.K0(strG)) {
                strG = getString(R.string.fdr, Integer.valueOf(i16), Integer.valueOf(i17));
            }
            a.makeText(this, strG, 0).show();
            return;
        }
        uj5 uj5VarK = ((q1) n1Var).K();
        if (uj5VarK.D > 0) {
            Intent intent = new Intent();
            intent.setClass(this, ContactSearchResultUI.class);
            try {
                intent.putExtra("result", uj5VarK.toByteArray());
                ArrayList arrayList = new ArrayList();
                arrayList.add(intent);
                Collections.reverse(arrayList);
                ie0.a.d(this, arrayList.toArray(), "com/tencent/mm/plugin/subapp/ui/pluginapp/ContactSearchUI", "onSceneEnd", "(IILjava/lang/String;Lcom/tencent/mm/modelbase/NetSceneBase;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                startActivity((Intent) arrayList.get(0));
                ie0.a.f(this, "com/tencent/mm/plugin/subapp/ui/pluginapp/ContactSearchUI", "onSceneEnd", "(IILjava/lang/String;Lcom/tencent/mm/modelbase/NetSceneBase;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                return;
            } catch (IOException e16) {
                m2.n("MicroMsg.ContactSearchUI", e16, "", new Object[0]);
                return;
            }
        }
        String strG2 = j1.g(uj5VarK.f411670d);
        Intent intent2 = new Intent();
        p1 p1Var = (p1) n0.c(p1.class);
        String strTrim = this.f162524e.getText().toString().trim();
        int i19 = 2;
        if (x8.a1(strTrim)) {
            i18 = 1;
        } else if (x8.Y0(strTrim)) {
            i18 = 2;
        } else {
            x8.X0(strTrim);
            i18 = 3;
        }
        ((f7) p1Var).getClass();
        p.a(intent2, uj5VarK, i18);
        if ((strG2 != null ? strG2 : "").length() > 0) {
            if ((uj5VarK.f411680q & 8) > 0) {
                g0 g0Var = g0.INSTANCE;
                StringBuilder sb6 = new StringBuilder();
                sb6.append(strG2);
                sb6.append(",");
                String strTrim2 = this.f162524e.getText().toString().trim();
                if (x8.a1(strTrim2)) {
                    i19 = 1;
                } else if (!x8.Y0(strTrim2)) {
                    x8.X0(strTrim2);
                    i19 = 3;
                }
                sb6.append(i19);
                g0Var.kvStat(10298, sb6.toString());
            }
            l.j(this, Scopes.PROFILE, ".ui.ContactInfoUI", intent2, null);
        }
    }
}
