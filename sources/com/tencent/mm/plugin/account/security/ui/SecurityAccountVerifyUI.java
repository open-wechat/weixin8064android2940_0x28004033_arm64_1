package com.tencent.mm.plugin.account.security.ui;

import android.app.ProgressDialog;
import android.content.Intent;
import android.os.Bundle;
import android.view.KeyEvent;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import bv4.n0;
import co.a;
import com.tencent.mm.R;
import com.tencent.mm.app.f7;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.sdk.platformtools.e4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.w9;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.MMWizardActivity;
import com.tencent.mm.ui.ic;
import d01.j;
import g01.g0;
import g01.h0;
import g01.j0;
import g01.k0;
import g01.l0;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import org.chromium.net.NetError;
import qo4.q1;
import qu0.f;
import qu0.g;
import rg0.j1;
import rg0.m;
import tw4.e1;
import ur.d;
import vr.v1;

/* loaded from: classes7.dex */
public class SecurityAccountVerifyUI extends MMWizardActivity implements u0 {

    /* renamed from: t, reason: collision with root package name */
    public static final String f68989t = "https://" + w9.a(R.string.fyn) + "/cgi-bin/mmsupport-bin/readtemplate?lang=%s&t=w_unprotect&step=1&f=Android";

    /* renamed from: f, reason: collision with root package name */
    public EditText f68990f;

    /* renamed from: g, reason: collision with root package name */
    public TextView f68991g;

    /* renamed from: h, reason: collision with root package name */
    public TextView f68992h;

    /* renamed from: i, reason: collision with root package name */
    public Button f68993i;

    /* renamed from: m, reason: collision with root package name */
    public Button f68994m;

    /* renamed from: n, reason: collision with root package name */
    public String f68995n;

    /* renamed from: o, reason: collision with root package name */
    public String f68996o;

    /* renamed from: p, reason: collision with root package name */
    public String f68997p;

    /* renamed from: q, reason: collision with root package name */
    public e4 f68998q;

    /* renamed from: r, reason: collision with root package name */
    public ProgressDialog f68999r = null;

    /* renamed from: s, reason: collision with root package name */
    public boolean f69000s = false;

    public final boolean Q6(int i16, int i17, String str) {
        q1 q1VarAa = ((d) ((v1) n0.c(v1.class))).aa();
        AppCompatActivity context = getContext();
        ((f7) q1VarAa).getClass();
        if (ic.a(context, i16, i17, str, 4)) {
            return true;
        }
        if (i17 == -74) {
            e1.m(getContext(), R.string.f46698ag3, R.string.f46545yv, null);
            return true;
        }
        if (i17 != -57) {
            if (i17 == -41) {
                a.makeText(getContext(), R.string.ag6, 0).show();
                return true;
            }
            if (i17 != -1) {
                switch (i17) {
                    case -34:
                        a.makeText(this, R.string.ag7, 0).show();
                        break;
                    case -33:
                        e1.m(getContext(), R.string.ahi, R.string.aho, null);
                        break;
                    case NetError.ERR_BLOCKED_BY_ORB /* -32 */:
                        e1.m(getContext(), R.string.ahj, R.string.aho, null);
                        break;
                }
                return true;
            }
        }
        a.makeText(getContext(), R.string.f46362to, 0).show();
        return true;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.cj6;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() {
        this.f68995n = getIntent().getStringExtra("binded_mobile");
        this.f68996o = getIntent().getStringExtra("auth_ticket");
        this.f69000s = getIntent().getBooleanExtra("re_open_verify", false);
        this.f68990f = (EditText) findViewById(R.id.aid);
        this.f68991g = (TextView) findViewById(R.id.jn_);
        this.f68992h = (TextView) findViewById(R.id.f42929m03);
        this.f68994m = (Button) findViewById(R.id.f42928m02);
        this.f68990f.addTextChangedListener(new g0(this));
        TextView textView = this.f68991g;
        String string = this.f68995n;
        if (x8.K0(string) || string.startsWith("+")) {
            string = "";
        } else if (string.length() > 5) {
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append(string.subSequence(0, 3));
            for (int i16 = 0; i16 < string.length() - 5; i16++) {
                char cCharAt = string.charAt(i16 + 3);
                if (cCharAt < '0' || cCharAt > '9') {
                    stringBuffer.append(cCharAt);
                } else {
                    stringBuffer.append('*');
                }
            }
            stringBuffer.append(string.charAt(string.length() - 2));
            stringBuffer.append(string.charAt(string.length() - 1));
            string = stringBuffer.toString();
        }
        textView.setText(string);
        this.f68992h.setTag(60);
        this.f68998q = new e4(new h0(this), true);
        this.f68994m.setOnClickListener(new j0(this));
        if (!this.f69000s) {
            Button button = (Button) findViewById(R.id.byy);
            this.f68993i = button;
            button.setVisibility(0);
            this.f68993i.setOnClickListener(new k0(this));
        }
        setBackBtn(new l0(this));
        addTextOptionMenu(0, getString(R.string.f46473ww), new g01.n0(this));
        enableOptionMenu(false);
        setMMTitle(R.string.i7t);
        this.f68998q.c(1000L, 1000L);
    }

    @Override // com.tencent.mm.ui.MMWizardActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        l01.a.a();
        initView();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        this.f68998q.d();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i16, KeyEvent keyEvent) {
        if (keyEvent.getKeyCode() != 4 || keyEvent.getRepeatCount() != 0) {
            return super.onKeyDown(i16, keyEvent);
        }
        K6();
        N6(1);
        return true;
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() {
        j1.d().s(145, this);
        j1.d().s(132, this);
        super.onPause();
        if (this.f69000s) {
            return;
        }
        StringBuilder sb6 = new StringBuilder();
        j1.b();
        sb6.append(m.e());
        sb6.append(",");
        sb6.append(getClass().getName());
        sb6.append(",L600_200,");
        j1.b();
        sb6.append(m.f("L600_200"));
        sb6.append(",2");
        l01.a.c(10645, false, sb6.toString());
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        j1.d().a(145, this);
        j1.d().a(132, this);
        super.onResume();
        if (this.f69000s) {
            return;
        }
        StringBuilder sb6 = new StringBuilder();
        j1.b();
        sb6.append(m.e());
        sb6.append(",");
        sb6.append(getClass().getName());
        sb6.append(",L600_200,");
        j1.b();
        sb6.append(m.f("L600_200"));
        sb6.append(",1");
        l01.a.c(10645, true, sb6.toString());
        l01.a.d("L600_200");
    }

    @Override // com.tencent.mm.hellhoundlib.activities.HellActivity, com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, n1 n1Var) {
        ProgressDialog progressDialog = this.f68999r;
        if (progressDialog != null && progressDialog.isShowing()) {
            this.f68999r.dismiss();
            this.f68999r = null;
        }
        int type = n1Var.getType();
        if (type == 132) {
            if (i16 != 0 || i17 != 0) {
                if (Q6(i16, i17, str)) {
                    return;
                }
                q1 q1VarAa = ((d) ((v1) n0.c(v1.class))).aa();
                AppCompatActivity context = getContext();
                ((f7) q1VarAa).getClass();
                if (ic.a(context, i16, i17, str, 4)) {
                    return;
                }
                a.makeText(this, getString(R.string.f48706i85, Integer.valueOf(i16), Integer.valueOf(i17)), 0).show();
                return;
            }
            j.b(true, true);
            Intent intent = new Intent(this, (Class<?>) MySafeDeviceListUI.class);
            intent.addFlags(67108864);
            ArrayList arrayList = new ArrayList();
            arrayList.add(intent);
            Collections.reverse(arrayList);
            ie0.a.d(this, arrayList.toArray(), "com/tencent/mm/plugin/account/security/ui/SecurityAccountVerifyUI", "onSceneEnd", "(IILjava/lang/String;Lcom/tencent/mm/modelbase/NetSceneBase;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            startActivity((Intent) arrayList.get(0));
            ie0.a.f(this, "com/tencent/mm/plugin/account/security/ui/SecurityAccountVerifyUI", "onSceneEnd", "(IILjava/lang/String;Lcom/tencent/mm/modelbase/NetSceneBase;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            finish();
            return;
        }
        if (type != 145) {
            return;
        }
        g gVar = (g) n1Var;
        if (gVar.P() == 10) {
            if (i16 == 0 && i17 == 0) {
                m2.j("MicroMsg.SecurityAccountVerifyUI", "resend verify code successfully", null);
                return;
            }
            m2.s("MicroMsg.SecurityAccountVerifyUI", "resend verify code fail, errType %d, errCode %d", Integer.valueOf(i16), Integer.valueOf(i17));
            if (Q6(i16, i17, str)) {
                return;
            }
            a.makeText(getContext(), getString(R.string.f48702i81, Integer.valueOf(i16), Integer.valueOf(i17)), 0).show();
            return;
        }
        if (gVar.P() != 11) {
            m2.s("MicroMsg.SecurityAccountVerifyUI", "unknow bind mobile for reg op code %d, errType %d, errCode %d", Integer.valueOf(gVar.P()), Integer.valueOf(i16), Integer.valueOf(i17));
            return;
        }
        if (i16 != 0 || i17 != 0) {
            m2.s("MicroMsg.SecurityAccountVerifyUI", "verify verify-code fail, errType %d, errCode %d", Integer.valueOf(i16), Integer.valueOf(i17));
            if (Q6(i16, i17, str)) {
                return;
            }
            a.makeText(getContext(), getString(R.string.f48706i85, Integer.valueOf(i16), Integer.valueOf(i17)), 0).show();
            return;
        }
        this.f68996o = ((f) gVar.f340166d).f340164b.f366672a.f413345o;
        int intExtra = getIntent().getIntExtra("from_source", 1);
        Intent intent2 = new Intent();
        intent2.putExtra("from_source", intExtra);
        intent2.putExtra("binded_mobile", this.f68995n);
        if (intExtra != 1 && intExtra != 2) {
            if (intExtra == 3) {
                intent2.addFlags(67108864);
                intent2.putExtra("auth_ticket", this.f68996o);
                String stringExtra = getIntent().getStringExtra("WizardTransactionId");
                if (stringExtra == null) {
                    stringExtra = "";
                }
                HashMap map = (HashMap) MMWizardActivity.f185346e;
                Intent intent3 = (Intent) map.get(stringExtra);
                map.clear();
                if (intent3 != null) {
                    ((d) ((v1) n0.c(v1.class))).f375172d.p(this, intent2, intent3);
                } else {
                    ((d) ((v1) n0.c(v1.class))).f375172d.p(this, intent2, null);
                }
                finish();
                return;
            }
            if (intExtra != 5 && intExtra != 6) {
                N6(1);
                return;
            }
        }
        intent2.addFlags(67108864);
        intent2.putExtra("auth_ticket", this.f68996o);
        ((d) ((v1) n0.c(v1.class))).f375172d.p(this, intent2, null);
        finish();
    }
}
