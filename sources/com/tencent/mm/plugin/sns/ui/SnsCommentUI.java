package com.tencent.mm.plugin.sns.ui;

import android.os.Bundle;
import android.view.KeyEvent;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.ui.MMActivity;

@tw4.a(17)
/* loaded from: classes4.dex */
public class SnsCommentUI extends MMActivity implements com.tencent.mm.modelbase.u0 {

    /* renamed from: p, reason: collision with root package name */
    public static final /* synthetic */ int f157382p = 0;

    /* renamed from: e, reason: collision with root package name */
    public d55.g f157383e;

    /* renamed from: g, reason: collision with root package name */
    public int f157385g;

    /* renamed from: i, reason: collision with root package name */
    public int f157387i;

    /* renamed from: o, reason: collision with root package name */
    public SnsInfo f157390o;

    /* renamed from: f, reason: collision with root package name */
    public com.tencent.mm.ui.widget.dialog.r3 f157384f = null;

    /* renamed from: h, reason: collision with root package name */
    public int f157386h = 0;

    /* renamed from: m, reason: collision with root package name */
    public boolean f157388m = false;

    /* renamed from: n, reason: collision with root package name */
    public boolean f157389n = false;

    public static /* synthetic */ d55.g K6(SnsCommentUI snsCommentUI) {
        SnsMethodCalculate.markStartTimeMs("access$100", "com.tencent.mm.plugin.sns.ui.SnsCommentUI");
        d55.g gVar = snsCommentUI.f157383e;
        SnsMethodCalculate.markEndTimeMs("access$100", "com.tencent.mm.plugin.sns.ui.SnsCommentUI");
        return gVar;
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void finish() {
        SnsMethodCalculate.markStartTimeMs("finish", "com.tencent.mm.plugin.sns.ui.SnsCommentUI");
        super.finish();
        if (this.f157389n || this.f157386h != 2) {
            SnsMethodCalculate.markEndTimeMs("finish", "com.tencent.mm.plugin.sns.ui.SnsCommentUI");
            return;
        }
        getIntent().getLongExtra("sns_id", 0L);
        getIntent().getLongExtra("action_st_time", 0L);
        getIntent().getStringExtra("sns_uxinfo");
        boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        String stringExtra = getIntent().getStringExtra("sns_actionresult");
        if (stringExtra == null) {
            stringExtra = "";
        }
        stringExtra.concat("|4:0:");
        System.currentTimeMillis();
        com.tencent.mm.plugin.sns.model.l4.vb().getClass();
        SnsMethodCalculate.markStartTimeMs("getInfo", "com.tencent.mm.plugin.sns.newabtest.SnsAdABTestMgr");
        SnsMethodCalculate.markEndTimeMs("getInfo", "com.tencent.mm.plugin.sns.newabtest.SnsAdABTestMgr");
        SnsMethodCalculate.markEndTimeMs("finish", "com.tencent.mm.plugin.sns.ui.SnsCommentUI");
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        SnsMethodCalculate.markStartTimeMs("getLayoutId", "com.tencent.mm.plugin.sns.ui.SnsCommentUI");
        SnsMethodCalculate.markEndTimeMs("getLayoutId", "com.tencent.mm.plugin.sns.ui.SnsCommentUI");
        return R.layout.cr6;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() {
        SnsMethodCalculate.markStartTimeMs("initView", "com.tencent.mm.plugin.sns.ui.SnsCommentUI");
        d55.g gVar = (d55.g) findViewById(R.id.cgi);
        this.f157383e = gVar;
        gVar.b(((com.tencent.mm.plugin.websearch.t0) ((mh4.t0) bv4.n0.c(mh4.t0.class))).Ka());
        this.f157383e.j();
        SnsMethodCalculate.markStartTimeMs("initSelectHelper", "com.tencent.mm.plugin.sns.ui.SnsCommentUI");
        this.f157383e.a(((com.tencent.mm.plugin.websearch.t0) ((mh4.t0) bv4.n0.c(mh4.t0.class))).Ia(), com.tencent.mm.sdk.platformtools.k2.f(getContext()), new fg(this), null);
        this.f157383e.addTextChangedListener(new gg(this));
        SnsMethodCalculate.markEndTimeMs("initSelectHelper", "com.tencent.mm.plugin.sns.ui.SnsCommentUI");
        addTextOptionMenu(0, getString(R.string.f46523ya), new cg(this), null, com.tencent.mm.ui.xa.GREEN);
        int i16 = this.f157386h;
        if (i16 == 0) {
            setMMTitle(R.string.j9t);
        } else if (i16 == 1) {
            setMMTitle(R.string.jhe);
            rg0.j1.i();
            String str = (String) rg0.j1.u().d().l(68408, "");
            String str2 = str != null ? str : "";
            rg0.j1.i();
            this.f157383e.setPasterLen(com.tencent.mm.sdk.platformtools.x8.j1((Integer) rg0.j1.u().d().l(7489, 0), 0));
            this.f157383e.append(str2);
            if (str2.length() > 0) {
                enableOptionMenu(true);
            } else {
                enableOptionMenu(false);
            }
        } else if (i16 == 2) {
            setMMTitle(R.string.j5s);
            enableOptionMenu(false);
        }
        setBackBtn(new dg(this));
        this.f157383e.addTextChangedListener(new eg(this));
        SnsMethodCalculate.markEndTimeMs("initView", "com.tencent.mm.plugin.sns.ui.SnsCommentUI");
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        SnsMethodCalculate.markStartTimeMs("onCreate", "com.tencent.mm.plugin.sns.ui.SnsCommentUI");
        com.tencent.mm.ui.oj.r0(this);
        super.onCreate(bundle);
        this.f157385g = getIntent().getIntExtra("sns_comment_localId", 0);
        getIntent().getStringExtra("sns_id");
        this.f157386h = getIntent().getIntExtra("sns_comment_type", 0);
        this.f157387i = getIntent().getIntExtra("sns_source", 0);
        rg0.j1.i();
        rg0.j1.n().f345592b.a(213, this);
        initView();
        SnsMethodCalculate.markEndTimeMs("onCreate", "com.tencent.mm.plugin.sns.ui.SnsCommentUI");
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        SnsMethodCalculate.markStartTimeMs("onDestroy", "com.tencent.mm.plugin.sns.ui.SnsCommentUI");
        super.onDestroy();
        rg0.j1.i();
        rg0.j1.n().f345592b.s(213, this);
        this.f157383e.destroy();
        SnsMethodCalculate.markEndTimeMs("onDestroy", "com.tencent.mm.plugin.sns.ui.SnsCommentUI");
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i16, KeyEvent keyEvent) {
        SnsMethodCalculate.markStartTimeMs("onKeyDown", "com.tencent.mm.plugin.sns.ui.SnsCommentUI");
        if (i16 != 4) {
            boolean zOnKeyDown = super.onKeyDown(i16, keyEvent);
            SnsMethodCalculate.markEndTimeMs("onKeyDown", "com.tencent.mm.plugin.sns.ui.SnsCommentUI");
            return zOnKeyDown;
        }
        hideVKB();
        finish();
        SnsMethodCalculate.markEndTimeMs("onKeyDown", "com.tencent.mm.plugin.sns.ui.SnsCommentUI");
        return true;
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() {
        SnsMethodCalculate.markStartTimeMs("onPause", "com.tencent.mm.plugin.sns.ui.SnsCommentUI");
        super.onPause();
        d55.g gVar = this.f157383e;
        if (gVar != null) {
            String strTrim = gVar.getText().toString().trim();
            rg0.j1.i();
            rg0.j1.u().d().w(68408, strTrim);
            if (com.tencent.mm.sdk.platformtools.x8.K0(strTrim)) {
                rg0.j1.i();
                rg0.j1.u().d().w(7489, 0);
            } else {
                rg0.j1.i();
                rg0.j1.u().d().w(7489, Integer.valueOf(this.f157383e.getPasterLen()));
            }
        }
        this.f157383e.onPause();
        SnsMethodCalculate.markEndTimeMs("onPause", "com.tencent.mm.plugin.sns.ui.SnsCommentUI");
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        SnsMethodCalculate.markStartTimeMs("onResume", "com.tencent.mm.plugin.sns.ui.SnsCommentUI");
        super.onResume();
        showVKB();
        this.f157383e.b(((com.tencent.mm.plugin.websearch.t0) ((mh4.t0) bv4.n0.c(mh4.t0.class))).Ka());
        SnsMethodCalculate.markEndTimeMs("onResume", "com.tencent.mm.plugin.sns.ui.SnsCommentUI");
    }

    @Override // com.tencent.mm.hellhoundlib.activities.HellActivity, com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        SnsMethodCalculate.markStartTimeMs("onSceneEnd", "com.tencent.mm.plugin.sns.ui.SnsCommentUI");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsCommentUI", "onSceneEnd: errType = " + i16 + " errCode = " + i17 + " errMsg = " + str + " type = " + n1Var.getType() + " @" + hashCode(), null);
        com.tencent.mm.ui.widget.dialog.r3 r3Var = this.f157384f;
        if (r3Var != null) {
            r3Var.dismiss();
        }
        if (n1Var.getType() == 213 && this.f157388m) {
            finish();
        }
        SnsMethodCalculate.markEndTimeMs("onSceneEnd", "com.tencent.mm.plugin.sns.ui.SnsCommentUI");
    }
}
