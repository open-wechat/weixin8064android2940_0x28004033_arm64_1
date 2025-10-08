package com.tencent.mm.plugin.account.ui;

import android.app.ProgressDialog;
import android.os.Bundle;
import android.os.Looper;
import android.view.View;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.MMActivity;
import java.util.ArrayList;
import java.util.Collections;

@Deprecated
/* loaded from: classes7.dex */
public class MMFBFriendUI extends MMActivity implements com.tencent.mm.modelbase.u0, rt.e0 {

    /* renamed from: p */
    public static final /* synthetic */ int f69150p = 0;

    /* renamed from: e */
    public ListView f69151e;

    /* renamed from: f */
    public x7 f69152f;

    /* renamed from: g */
    public View f69153g;

    /* renamed from: h */
    public ProgressDialog f69154h = null;

    /* renamed from: i */
    public TextView f69155i = null;

    /* renamed from: m */
    public boolean f69156m = false;

    /* renamed from: n */
    public String f69157n;

    /* renamed from: o */
    public com.tencent.mm.ui.mmfb.sdk.l f69158o;

    @Override // rt.e0
    public void U(String str) {
        this.f69152f.notifyDataSetChanged();
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.ach;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() {
        this.f69151e = (ListView) findViewById(R.id.jmy);
        TextView textView = (TextView) findViewById(R.id.dfc);
        this.f69155i = textView;
        textView.setText(R.string.c8i);
        TextView textView2 = (TextView) findViewById(R.id.dfo);
        textView2.setText(R.string.c8g);
        com.tencent.mm.ui.tools.k7 k7Var = new com.tencent.mm.ui.tools.k7(true, true);
        k7Var.f197216i = new b8(this);
        addSearchMenu(true, k7Var);
        x7 x7Var = new x7(this, new c8(this, textView2));
        this.f69152f = x7Var;
        x7Var.f69948q = new d8(this);
        this.f69151e.setAdapter((ListAdapter) x7Var);
        this.f69153g = findViewById(R.id.jmz);
        this.f69151e.setOnItemClickListener(new e8(this));
        nt0.w1.v();
        if (nt0.w1.v()) {
            this.f69151e.setVisibility(0);
            View view = this.f69153g;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/account/ui/MMFBFriendUI", "initView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/account/ui/MMFBFriendUI", "initView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            long jR1 = com.tencent.mm.sdk.platformtools.x8.r1((Long) rg0.j1.u().d().l(65831, null));
            String str = (String) rg0.j1.u().d().l(65830, null);
            if (str == null) {
                str = "";
            }
            if (System.currentTimeMillis() - jR1 > 86400000 && str.length() > 0) {
                com.tencent.mm.ui.mmfb.sdk.l lVar = new com.tencent.mm.ui.mmfb.sdk.l();
                this.f69158o = lVar;
                lVar.g(str);
                new vz0.i0(this.f69158o, new f8(this)).c();
            }
            rz0.g1 g1Var = new rz0.g1();
            g1Var.M();
            com.tencent.mm.sdk.platformtools.e4 e4Var = new com.tencent.mm.sdk.platformtools.e4(new g8(this, g1Var), false);
            if (com.tencent.mm.sdk.platformtools.x8.q1((Integer) rg0.j1.u().d().l(65829, null)) > 0) {
                rg0.j1.u().d().w(65829, 1);
                rg0.j1.d().g(g1Var);
            } else {
                e4Var.c(5000L, 5000L);
            }
            this.f69154h = tw4.e1.P(getContext(), getString(R.string.yv), getString(R.string.hoq), true, true, new h8(this, e4Var, g1Var));
            addTextOptionMenu(0, getString(R.string.cfi), new i8(this));
        } else {
            this.f69151e.setVisibility(8);
            View view2 = this.f69153g;
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(0);
            Collections.reverse(arrayList2);
            ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/account/ui/MMFBFriendUI", "initView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/plugin/account/ui/MMFBFriendUI", "initView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            ((TextView) findViewById(R.id.jn0)).setText(R.string.ce7);
            this.f69153g.setOnClickListener(new j8(this));
        }
        setBackBtn(new y7(this));
        setToTop(new z7(this));
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setMMTitle(R.string.cfh);
        rg0.j1.d().a(32, this);
        initView();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        rg0.j1.d().s(32, this);
        this.f69152f.c();
        super.onDestroy();
        com.tencent.mm.ui.mmfb.sdk.l lVar = this.f69158o;
        if (lVar != null) {
            lVar.c(this);
        }
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        ((com.tencent.mm.feature.avatar.w) ((rt.a0) bv4.n0.c(rt.a0.class))).getClass();
        com.tencent.mm.modelavatar.b1.da().f66469a.j(this);
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        ((com.tencent.mm.feature.avatar.w) ((rt.a0) bv4.n0.c(rt.a0.class))).getClass();
        com.tencent.mm.modelavatar.b1.da().f66469a.a(this, Looper.getMainLooper());
        this.f69152f.notifyDataSetChanged();
    }

    @Override // com.tencent.mm.hellhoundlib.activities.HellActivity, com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FacebookFriendUI", "onSceneEnd: errType = " + i16 + " errCode = " + i17 + " errMsg = " + str, null);
        if (n1Var.getType() != 32) {
            return;
        }
        ProgressDialog progressDialog = this.f69154h;
        if (progressDialog != null) {
            progressDialog.dismiss();
            this.f69154h = null;
        }
        if (i16 == 4 && i17 == -68) {
            if (com.tencent.mm.sdk.platformtools.x8.K0(str)) {
                str = "error";
            }
            tw4.e1.t(this, str, getString(R.string.yv), new a8(this), null);
        } else if (i16 == 0 && i17 == 0) {
            this.f69152f.f();
        } else {
            co.a.makeText(this, R.string.gwd, 0).show();
        }
    }
}
