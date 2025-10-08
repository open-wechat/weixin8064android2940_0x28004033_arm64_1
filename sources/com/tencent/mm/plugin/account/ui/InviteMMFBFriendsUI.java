package com.tencent.mm.plugin.account.ui;

import android.app.ProgressDialog;
import android.os.Bundle;
import android.view.View;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.MMActivity;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes7.dex */
public class InviteMMFBFriendsUI extends MMActivity implements com.tencent.mm.modelbase.u0 {

    /* renamed from: n, reason: collision with root package name */
    public static final /* synthetic */ int f69040n = 0;

    /* renamed from: e, reason: collision with root package name */
    public ListView f69041e;

    /* renamed from: f, reason: collision with root package name */
    public p2 f69042f;

    /* renamed from: g, reason: collision with root package name */
    public View f69043g;

    /* renamed from: h, reason: collision with root package name */
    public ProgressDialog f69044h = null;

    /* renamed from: i, reason: collision with root package name */
    public String f69045i;

    /* renamed from: m, reason: collision with root package name */
    public com.tencent.mm.ui.mmfb.sdk.l f69046m;

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.ach;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() {
        this.f69041e = (ListView) findViewById(R.id.jmy);
        TextView textView = (TextView) findViewById(R.id.dfo);
        textView.setText(R.string.c8g);
        com.tencent.mm.ui.tools.k7 k7Var = new com.tencent.mm.ui.tools.k7(true, true);
        k7Var.f197216i = new c2(this);
        addSearchMenu(true, k7Var);
        p2 p2Var = new p2(this, new d2(this, textView));
        this.f69042f = p2Var;
        this.f69041e.setAdapter((ListAdapter) p2Var);
        this.f69043g = findViewById(R.id.jmz);
        this.f69041e.setOnItemClickListener(new e2(this));
        nt0.w1.v();
        if (nt0.w1.v()) {
            this.f69041e.setVisibility(0);
            View view = this.f69043g;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/account/ui/InviteMMFBFriendsUI", "initView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/account/ui/InviteMMFBFriendsUI", "initView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            long jR1 = com.tencent.mm.sdk.platformtools.x8.r1((Long) rg0.j1.u().d().l(65831, null));
            String str = (String) rg0.j1.u().d().l(65830, null);
            if (str == null) {
                str = "";
            }
            if (System.currentTimeMillis() - jR1 > 86400000 && str.length() > 0) {
                com.tencent.mm.ui.mmfb.sdk.l lVar = new com.tencent.mm.ui.mmfb.sdk.l();
                this.f69046m = lVar;
                lVar.g(str);
                new vz0.i0(this.f69046m, new f2(this)).c();
            }
            rz0.g1 g1Var = new rz0.g1();
            g1Var.M();
            com.tencent.mm.sdk.platformtools.e4 e4Var = new com.tencent.mm.sdk.platformtools.e4(new g2(this, g1Var), false);
            if (com.tencent.mm.sdk.platformtools.x8.q1((Integer) rg0.j1.u().d().l(65829, null)) > 0) {
                rg0.j1.u().d().w(65829, 1);
                rg0.j1.d().g(g1Var);
            } else {
                e4Var.c(5000L, 5000L);
            }
            this.f69044h = tw4.e1.P(getContext(), getString(R.string.f46545yv), getString(R.string.hoq), true, true, new h2(this, e4Var, g1Var));
        }
        setBackBtn(new i2(this));
        setToTop(new j2(this));
        addTextOptionMenu(0, getString(R.string.c8k), new n2(this));
        showOptionMenu(false);
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setMMTitle(R.string.c8n);
        rg0.j1.d().a(32, this);
        initView();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        rg0.j1.d().s(32, this);
        this.f69042f.c();
        com.tencent.mm.ui.mmfb.sdk.l lVar = this.f69046m;
        if (lVar != null) {
            lVar.c(this);
        }
        super.onDestroy();
    }

    @Override // com.tencent.mm.hellhoundlib.activities.HellActivity, com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.InviteFacebookFriendsUI", "onSceneEnd: errType = " + i16 + " errCode = " + i17 + " errMsg = " + str, null);
        if (n1Var.getType() != 32) {
            return;
        }
        ProgressDialog progressDialog = this.f69044h;
        if (progressDialog != null) {
            progressDialog.dismiss();
            this.f69044h = null;
        }
        if (i16 == 4 && i17 == -68) {
            if (com.tencent.mm.sdk.platformtools.x8.K0(str)) {
                str = "error";
            }
            tw4.e1.t(this, str, getString(R.string.f46545yv), new b2(this), null);
        } else if (i16 == 0 && i17 == 0) {
            this.f69042f.f();
        } else {
            co.a.makeText(this, R.string.gwd, 0).show();
        }
    }
}
