package com.tencent.mm.ui.chatting.gallery;

import android.app.ProgressDialog;
import android.os.Bundle;
import android.transition.Transition;
import android.transition.TransitionInflater;
import android.view.KeyEvent;
import android.view.Menu;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.ui.MMActivity;

@tw4.a(3)
/* loaded from: classes7.dex */
public class MediaHistoryListUI extends MMActivity implements ox4.f {

    /* renamed from: e, reason: collision with root package name */
    public ox4.e f188777e;

    /* renamed from: f, reason: collision with root package name */
    public String f188778f;

    /* renamed from: g, reason: collision with root package name */
    public TextView f188779g;

    /* renamed from: h, reason: collision with root package name */
    public RecyclerView f188780h;

    /* renamed from: i, reason: collision with root package name */
    public ProgressDialog f188781i;

    /* renamed from: m, reason: collision with root package name */
    public iw0.r f188782m;

    /* renamed from: n, reason: collision with root package name */
    public boolean f188783n = false;

    @Override // ox4.f
    public void A(boolean z16, int i16) {
        K6(false);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MediaHistoryListUI", "[onDataLoaded] isFirst:%s addCount:%s", Boolean.valueOf(z16), Integer.valueOf(i16));
        if (i16 <= 0) {
            this.f188779g.setVisibility(0);
            this.f188780h.setVisibility(8);
            this.f188779g.setText(getString(R.string.b5e));
        } else {
            this.f188779g.setVisibility(8);
            this.f188780h.setVisibility(0);
            this.f188780h.getAdapter().notifyDataSetChanged();
        }
    }

    public final void K6(boolean z16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MediaHistoryListUI", "[setProgress] isVisible:%s", Boolean.valueOf(z16));
        if (z16) {
            this.f188781i = com.tencent.mm.ui.widget.dialog.r3.g(this, getString(R.string.ggc), true, 0, null);
            return;
        }
        ProgressDialog progressDialog = this.f188781i;
        if (progressDialog == null || !progressDialog.isShowing()) {
            return;
        }
        this.f188781i.dismiss();
        this.f188781i = null;
    }

    @Override // ox4.f
    public void O(boolean z16) {
        K6(true);
    }

    @Override // com.tencent.mm.ui.chatting.view.a
    public void f2(com.tencent.mm.ui.chatting.presenter.t tVar) {
        this.f188777e = (ox4.e) tVar;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.bxc;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() {
        this.f188783n = getIntent().getBooleanExtra("detail_user_dismiss", false);
        iw0.r rVar = new iw0.r();
        this.f188782m = rVar;
        rVar.c(false);
        iw0.r rVar2 = this.f188782m;
        com.tencent.mm.ui.chatting.presenter.s sVar = (com.tencent.mm.ui.chatting.presenter.s) this.f188777e;
        sVar.getClass();
        com.tencent.mm.ui.chatting.presenter.n nVar = new com.tencent.mm.ui.chatting.presenter.n(sVar);
        rVar2.f273177u = nVar;
        rVar2.f197216i = nVar;
        this.f188782m.f273174r = false;
        this.f188779g = (TextView) findViewById(R.id.mf6);
        this.f188780h = (RecyclerView) findViewById(R.id.h0u);
        findViewById(R.id.ch8).setBackgroundColor(getResources().getColor(R.color.f35332c));
        this.f188780h.setBackgroundColor(getResources().getColor(R.color.f35332c));
        RecyclerView recyclerView = this.f188780h;
        com.tencent.mm.ui.chatting.presenter.s sVar2 = (com.tencent.mm.ui.chatting.presenter.s) this.f188777e;
        if (sVar2.f189999h == null) {
            sVar2.f189999h = new LinearLayoutManager(this);
        }
        recyclerView.setLayoutManager(sVar2.f189999h);
        RecyclerView recyclerView2 = this.f188780h;
        com.tencent.mm.ui.chatting.presenter.s sVar3 = (com.tencent.mm.ui.chatting.presenter.s) this.f188777e;
        sVar3.getClass();
        recyclerView2.N(new com.tencent.mm.ui.chatting.presenter.j(sVar3));
        RecyclerView recyclerView3 = this.f188780h;
        com.tencent.mm.ui.chatting.presenter.s sVar4 = (com.tencent.mm.ui.chatting.presenter.s) this.f188777e;
        sVar4.f189996e = this.f188778f;
        sVar4.f189998g = new com.tencent.mm.ui.chatting.adapter.l0(sVar4.f189995d, sVar4);
        com.tencent.mm.ui.chatting.adapter.l0.f186795f = sVar4.h();
        recyclerView3.setAdapter(sVar4.f189998g);
        this.f188780h.setHasFixedSize(true);
        setMMTitle(this.f188777e.g());
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        super.onBackPressed();
        finish();
        overridePendingTransition(0, 0);
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Transition transitionInflateTransition = TransitionInflater.from(this).inflateTransition(android.R.transition.fade);
        transitionInflateTransition.excludeTarget(getWindow().getDecorView().findViewById(R.id.f39176ei), true);
        transitionInflateTransition.excludeTarget(android.R.id.statusBarBackground, true);
        getWindow().setEnterTransition(transitionInflateTransition);
        this.f188778f = getIntent().getStringExtra("kintent_talker");
        int intExtra = getIntent().getIntExtra("key_media_type", -1);
        com.tencent.mm.ui.chatting.presenter.s s0Var = intExtra != 2 ? intExtra != 3 ? intExtra != 4 ? intExtra != 5 ? intExtra != 6 ? intExtra != 102 ? intExtra != 103 ? null : new com.tencent.mm.ui.chatting.presenter.s0(this) : new com.tencent.mm.ui.chatting.presenter.t2(this) : new com.tencent.mm.ui.chatting.presenter.i(this) : new com.tencent.mm.ui.chatting.presenter.k2(this) : new com.tencent.mm.ui.chatting.presenter.c2(this) : new com.tencent.mm.ui.chatting.presenter.e3(this) : new com.tencent.mm.ui.chatting.presenter.c0(this);
        if (s0Var == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MediaHistoryListUI", "[onCreate] presenter is null!", null);
            return;
        }
        s0Var.f189997f = this;
        f2(s0Var);
        AppCompatActivity context = getContext();
        Object obj = u3.j.f369215a;
        setActionbarColor(u3.f.a(context, R.color.a07));
        hideActionbarLine();
        initView();
        this.f188777e.a(true);
        boolean zE4 = com.tencent.mm.storage.d3.E4(this.f188778f);
        com.tencent.mm.storage.e2 e2VarG1 = ((com.tencent.mm.storage.f2) nt0.n8.b().m()).g1(this.f188778f);
        if (zE4) {
            if (this.f188777e.getType() == 6) {
                com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
                Object[] objArr = new Object[9];
                objArr[0] = 0;
                objArr[1] = 0;
                objArr[2] = 0;
                objArr[3] = 0;
                objArr[4] = 1;
                objArr[5] = 0;
                objArr[6] = 0;
                objArr[7] = Integer.valueOf(e2VarG1.J0().size());
                objArr[8] = Integer.valueOf(this.f188783n ? 2 : 1);
                g0Var.c(14569, objArr);
                return;
            }
            if (this.f188777e.getType() == -1) {
                com.tencent.mm.plugin.report.service.g0 g0Var2 = com.tencent.mm.plugin.report.service.g0.INSTANCE;
                Object[] objArr2 = new Object[9];
                objArr2[0] = 0;
                objArr2[1] = 0;
                objArr2[2] = 0;
                objArr2[3] = 0;
                objArr2[4] = 0;
                objArr2[5] = 1;
                objArr2[6] = 0;
                objArr2[7] = Integer.valueOf(e2VarG1.J0().size());
                objArr2[8] = Integer.valueOf(this.f188783n ? 2 : 1);
                g0Var2.c(14569, objArr2);
                return;
            }
            if (this.f188777e.getType() == 3) {
                com.tencent.mm.plugin.report.service.g0 g0Var3 = com.tencent.mm.plugin.report.service.g0.INSTANCE;
                Object[] objArr3 = new Object[9];
                objArr3[0] = 0;
                objArr3[1] = 0;
                objArr3[2] = 0;
                objArr3[3] = 0;
                objArr3[4] = 0;
                objArr3[5] = 0;
                objArr3[6] = 1;
                objArr3[7] = Integer.valueOf(e2VarG1.J0().size());
                objArr3[8] = Integer.valueOf(this.f188783n ? 2 : 1);
                g0Var3.c(14569, objArr3);
                return;
            }
            if (this.f188777e.getType() == 5) {
                com.tencent.mm.plugin.report.service.g0 g0Var4 = com.tencent.mm.plugin.report.service.g0.INSTANCE;
                Object[] objArr4 = new Object[10];
                objArr4[0] = 0;
                objArr4[1] = 0;
                objArr4[2] = 0;
                objArr4[3] = 0;
                objArr4[4] = 0;
                objArr4[5] = 0;
                objArr4[6] = 0;
                objArr4[7] = Integer.valueOf(e2VarG1.J0().size());
                objArr4[8] = Integer.valueOf(this.f188783n ? 2 : 1);
                objArr4[9] = 1;
                g0Var4.c(14569, objArr4);
                return;
            }
            if (this.f188777e.getType() == 33) {
                com.tencent.mm.plugin.report.service.g0 g0Var5 = com.tencent.mm.plugin.report.service.g0.INSTANCE;
                Object[] objArr5 = new Object[11];
                objArr5[0] = 0;
                objArr5[1] = 0;
                objArr5[2] = 0;
                objArr5[3] = 0;
                objArr5[4] = 0;
                objArr5[5] = 0;
                objArr5[6] = 0;
                objArr5[7] = Integer.valueOf(e2VarG1.J0().size());
                objArr5[8] = Integer.valueOf(this.f188783n ? 2 : 1);
                objArr5[9] = 0;
                objArr5[10] = 8;
                g0Var5.c(14569, objArr5);
                return;
            }
            return;
        }
        if (this.f188777e.getType() == 6) {
            com.tencent.mm.plugin.report.service.g0 g0Var6 = com.tencent.mm.plugin.report.service.g0.INSTANCE;
            Object[] objArr6 = new Object[9];
            objArr6[0] = 0;
            objArr6[1] = 0;
            objArr6[2] = 0;
            objArr6[3] = 0;
            objArr6[4] = 1;
            objArr6[5] = 0;
            objArr6[6] = 0;
            objArr6[7] = 0;
            objArr6[8] = Integer.valueOf(this.f188783n ? 2 : 0);
            g0Var6.c(14569, objArr6);
            return;
        }
        if (this.f188777e.getType() == -1) {
            com.tencent.mm.plugin.report.service.g0 g0Var7 = com.tencent.mm.plugin.report.service.g0.INSTANCE;
            Object[] objArr7 = new Object[9];
            objArr7[0] = 0;
            objArr7[1] = 0;
            objArr7[2] = 0;
            objArr7[3] = 0;
            objArr7[4] = 0;
            objArr7[5] = 1;
            objArr7[6] = 0;
            objArr7[7] = 0;
            objArr7[8] = Integer.valueOf(this.f188783n ? 2 : 0);
            g0Var7.c(14569, objArr7);
            return;
        }
        if (this.f188777e.getType() == 3) {
            com.tencent.mm.plugin.report.service.g0 g0Var8 = com.tencent.mm.plugin.report.service.g0.INSTANCE;
            Object[] objArr8 = new Object[9];
            objArr8[0] = 0;
            objArr8[1] = 0;
            objArr8[2] = 0;
            objArr8[3] = 0;
            objArr8[4] = 0;
            objArr8[5] = 0;
            objArr8[6] = 1;
            objArr8[7] = 0;
            objArr8[8] = Integer.valueOf(this.f188783n ? 2 : 0);
            g0Var8.c(14569, objArr8);
            return;
        }
        if (this.f188777e.getType() == 5) {
            com.tencent.mm.plugin.report.service.g0 g0Var9 = com.tencent.mm.plugin.report.service.g0.INSTANCE;
            Object[] objArr9 = new Object[10];
            objArr9[0] = 0;
            objArr9[1] = 0;
            objArr9[2] = 0;
            objArr9[3] = 0;
            objArr9[4] = 0;
            objArr9[5] = 0;
            objArr9[6] = 0;
            objArr9[7] = 0;
            objArr9[8] = Integer.valueOf(this.f188783n ? 2 : 0);
            objArr9[9] = 1;
            g0Var9.c(14569, objArr9);
            return;
        }
        if (this.f188777e.getType() == 33) {
            com.tencent.mm.plugin.report.service.g0 g0Var10 = com.tencent.mm.plugin.report.service.g0.INSTANCE;
            Object[] objArr10 = new Object[11];
            objArr10[0] = 0;
            objArr10[1] = 0;
            objArr10[2] = 0;
            objArr10[3] = 0;
            objArr10[4] = 0;
            objArr10[5] = 0;
            objArr10[6] = 0;
            objArr10[7] = 0;
            objArr10[8] = Integer.valueOf(this.f188783n ? 2 : 0);
            objArr10[9] = 0;
            objArr10[10] = 8;
            g0Var10.c(14569, objArr10);
        }
    }

    @Override // com.tencent.mm.ui.MMActivity, androidx.activity.ComponentActivity, android.app.Activity
    public boolean onCreateOptionsMenu(Menu menu) {
        iw0.r rVar = this.f188782m;
        if (rVar == null) {
            return false;
        }
        rVar.j(this, menu);
        iw0.r rVar2 = this.f188782m;
        String strB = this.f188777e.b();
        if (rVar2.f197215h != null && !com.tencent.mm.sdk.platformtools.x8.K0(strB)) {
            rVar2.f197215h.setSelectedTag(strB);
        }
        getContentView().postDelayed(new oa(this), 200L);
        return true;
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        com.tencent.mm.ui.chatting.presenter.s sVar = (com.tencent.mm.ui.chatting.presenter.s) this.f188777e;
        sVar.f189997f.f2(null);
        sVar.f189997f = null;
        if (sVar.f189998g != null) {
            com.tencent.mm.ui.chatting.adapter.l0.f186795f = null;
            com.tencent.mm.ui.chatting.adapter.l0.f186796g = null;
        }
    }

    @Override // ox4.f
    public void onFinish() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MediaHistoryListUI", "[onRefreshed]", null);
        finish();
        overridePendingTransition(0, 0);
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i16, KeyEvent keyEvent) {
        if (keyEvent.getAction() != 4) {
            return super.onKeyDown(i16, keyEvent);
        }
        finish();
        overridePendingTransition(0, 0);
        return true;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void onKeyboardStateChanged() {
        super.onKeyboardStateChanged();
        if (keyboardState() == 2) {
            this.f188782m.a();
        }
    }

    @Override // com.tencent.mm.ui.MMActivity, android.app.Activity
    public boolean onPrepareOptionsMenu(Menu menu) {
        this.f188782m.m(this, menu);
        return true;
    }

    @Override // ox4.f
    public void v3(String str, boolean z16) {
        if (!z16) {
            this.f188779g.setVisibility(8);
            this.f188780h.setVisibility(0);
            return;
        }
        String string = getString(R.string.b5g, str);
        this.f188779g.setVisibility(0);
        this.f188780h.setVisibility(8);
        TextView textView = this.f188779g;
        textView.setText(es2.q.c(textView.getContext(), string, str));
    }
}
