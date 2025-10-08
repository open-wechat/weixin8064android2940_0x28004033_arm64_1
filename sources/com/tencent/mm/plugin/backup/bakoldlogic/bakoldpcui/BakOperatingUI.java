package com.tencent.mm.plugin.backup.bakoldlogic.bakoldpcui;

import android.os.Bundle;
import android.os.Looper;
import android.view.KeyEvent;
import android.widget.ProgressBar;
import android.widget.TextView;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.ui.MMWizardActivity;
import com.tencent.mm.ui.nb;
import com.tencent.mm.ui.widget.dialog.g0;
import tw4.e1;
import vr.v1;

/* loaded from: classes14.dex */
public class BakOperatingUI extends MMWizardActivity implements ng1.s {

    /* renamed from: s */
    public static final /* synthetic */ int f87067s = 0;

    /* renamed from: f */
    public int f87068f = -1;

    /* renamed from: g */
    public boolean f87069g = false;

    /* renamed from: h */
    public ProgressBar f87070h = null;

    /* renamed from: i */
    public TextView f87071i = null;

    /* renamed from: m */
    public TextView f87072m = null;

    /* renamed from: n */
    public TextView f87073n = null;

    /* renamed from: o */
    public final q3 f87074o = new q3(Looper.getMainLooper());

    /* renamed from: p */
    public boolean f87075p = false;

    /* renamed from: q */
    public int f87076q = 0;

    /* renamed from: r */
    public boolean f87077r = false;

    @Override // ng1.s
    public synchronized void D1(int i16) {
        if (this.f87077r) {
            return;
        }
        this.f87074o.post(new q(this, i16));
    }

    @Override // ng1.s
    public synchronized void H() {
        if (this.f87077r) {
            return;
        }
        this.f87069g = false;
        this.f87074o.post(new u(this));
    }

    @Override // ng1.s
    public void K2() {
        this.f87074o.post(new k(this));
    }

    public final void Q6() {
        ng1.u uVarK = ng1.a.h().k();
        int i16 = uVarK.f311125n;
        if (i16 == 1) {
            ng1.j jVar = uVarK.f311122h;
            jVar.getClass();
            m2.j("MicroMsg.BakPCServer", "pause", null);
            jVar.f311102f = true;
        } else if (i16 == 6) {
            ng1.d0 d0Var = uVarK.f311123i;
            d0Var.getClass();
            m2.j("MicroMsg.RecoverPCServer", "pause", null);
            d0Var.f311065g = true;
        }
        g0 g0VarJ = e1.j(this, R.string.ad2, 0, R.string.zu, R.string.wx, new o(this), new p(this));
        g0VarJ.setCanceledOnTouchOutside(false);
        g0VarJ.setCancelable(false);
    }

    @Override // ng1.q
    public void b(int i16) {
        this.f87074o.post(new j(this, i16));
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.ji;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() {
        setMMTitle(R.string.adf);
        if (!this.f87069g) {
            int i16 = this.f87068f;
            if (6 == i16) {
                addTextOptionMenu(0, getString(R.string.ad1), new l(this));
            } else if (1 == i16) {
                addTextOptionMenu(0, getString(R.string.acn), new m(this));
            } else {
                m2.e("MicroMsg.BakOperatingUI", "BakOperatingUI operate type is invalid", null);
            }
        }
        setBackBtn(new n(this));
        ProgressBar progressBar = (ProgressBar) findViewById(R.id.abt);
        this.f87070h = progressBar;
        progressBar.setProgress(this.f87076q);
        this.f87072m = (TextView) findViewById(R.id.abz);
        this.f87073n = (TextView) findViewById(R.id.ac0);
        this.f87071i = (TextView) findViewById(R.id.abu);
    }

    @Override // ng1.s
    public synchronized void j0(int i16) {
        if (this.f87077r) {
            return;
        }
        this.f87074o.post(new r(this, i16));
    }

    @Override // com.tencent.mm.ui.MMWizardActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        m2.j("MicroMsg.BakOperatingUI", "onCreate", null);
        super.onCreate(bundle);
        if (getIntent().getExtras().getBoolean("MMWizardActivity.WIZARD_ROOT_KILLSELF", false)) {
            m2.j("MicroMsg.BakOperatingUI", "onCreate WizardRootKillSelf cmd:%d", Integer.valueOf(this.f87068f));
            return;
        }
        ng1.a.h().k().j(this);
        ng1.u uVarK = ng1.a.h().k();
        synchronized (uVarK) {
            uVarK.f311130s = true;
        }
        boolean booleanExtra = getIntent().getBooleanExtra("from_bak_banner", false);
        this.f87075p = booleanExtra;
        if (booleanExtra) {
            int i16 = ng1.a.h().k().f311129r;
            if (2 == i16 || ng1.a.h().k().f311128q == 2) {
                this.f87068f = 1;
                this.f87076q = ng1.a.h().k().d();
            } else if (4 == i16) {
                this.f87068f = 6;
                this.f87076q = ng1.a.h().k().d();
            } else if (5 == i16) {
                this.f87068f = 6;
                this.f87069g = true;
                ((ur.d) ((v1) n0.c(v1.class))).f375172d.getClass();
                nb.e();
                ng1.a.h().k().m();
            }
        } else {
            this.f87068f = getIntent().getIntExtra("cmd", 6);
        }
        if (this.f87068f == 6 && ng1.a.h().k().f311123i.f311072q) {
            this.f87069g = true;
            ((ur.d) ((v1) n0.c(v1.class))).f375172d.getClass();
            nb.e();
            ng1.a.h().k().m();
        }
        m2.j("MicroMsg.BakOperatingUI", "before initView onCreate BakOperatingUI  nowCmd:%d fromBanner:%b status:%d opePercent:%d", Integer.valueOf(this.f87068f), Boolean.valueOf(this.f87075p), Integer.valueOf(ng1.a.h().k().f311129r), Integer.valueOf(this.f87076q));
        initView();
        if (ng1.a.h().k().f311128q == 2) {
            this.f87072m.setText(getString(R.string.ad_));
            this.f87071i.setText(getString(R.string.acz) + this.f87076q + "%");
            this.f87073n.setText(getString(R.string.ad9));
            return;
        }
        int i17 = this.f87068f;
        if (6 != i17) {
            if (1 == i17) {
                this.f87072m.setText(getString(R.string.ad4));
                this.f87071i.setText(getString(R.string.acu) + this.f87076q + "%");
                this.f87073n.setText(getString(R.string.ad9));
                return;
            }
            return;
        }
        if (this.f87069g) {
            this.f87072m.setText(getString(R.string.ad8));
            this.f87073n.setText(getString(R.string.ad7));
            this.f87071i.setText(getString(R.string.acy) + this.f87076q + "%");
            return;
        }
        this.f87072m.setText(getString(R.string.ada));
        this.f87071i.setText(getString(R.string.ad0) + this.f87076q + "%");
        this.f87073n.setText(getString(R.string.ad9));
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        ng1.a.h().k().j(null);
        ng1.u uVarK = ng1.a.h().k();
        synchronized (uVarK) {
            uVarK.f311130s = false;
        }
        m2.j("MicroMsg.BakOperatingUI", "BakOperatingUI onDestroy nowCmd:%d", Integer.valueOf(this.f87068f));
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public synchronized boolean onKeyDown(int i16, KeyEvent keyEvent) {
        if (i16 != 4) {
            return super.onKeyDown(i16, keyEvent);
        }
        if (!this.f87069g) {
            this.f87077r = true;
            ng1.u uVarK = ng1.a.h().k();
            synchronized (uVarK) {
                uVarK.f311130s = false;
            }
            N6(1);
            return true;
        }
        Q6();
        ng1.u uVarK2 = ng1.a.h().k();
        int i17 = uVarK2.f311125n;
        if (i17 == 1) {
            ng1.j jVar = uVarK2.f311122h;
            jVar.getClass();
            m2.j("MicroMsg.BakPCServer", "pause", null);
            jVar.f311102f = true;
        } else if (i17 == 6) {
            ng1.d0 d0Var = uVarK2.f311123i;
            d0Var.getClass();
            m2.j("MicroMsg.RecoverPCServer", "pause", null);
            d0Var.f311065g = true;
        }
        return true;
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() {
        ng1.u uVarK = ng1.a.h().k();
        synchronized (uVarK) {
            uVarK.f311130s = false;
        }
        super.onPause();
        m2.j("MicroMsg.BakOperatingUI", "onPause nowCmd:%d", Integer.valueOf(this.f87068f));
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        ng1.u uVarK = ng1.a.h().k();
        synchronized (uVarK) {
            uVarK.f311130s = true;
        }
        ng1.a.h().k().j(this);
        m2.j("MicroMsg.BakOperatingUI", "onResume nowCmd:%d", Integer.valueOf(this.f87068f));
        super.onResume();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStart() {
        super.onStart();
    }

    @Override // ng1.s
    public synchronized void x4() {
        if (this.f87077r) {
            return;
        }
        if (6 == this.f87068f || 5 == ng1.a.h().k().f311129r) {
            this.f87068f = 6;
            this.f87069g = true;
            ((ur.d) ((v1) n0.c(v1.class))).f375172d.getClass();
            nb.e();
            ng1.a.h().k().m();
        } else {
            m2.e("MicroMsg.BakOperatingUI", "onNetFinish now cmd:%d", Integer.valueOf(this.f87068f));
        }
        this.f87074o.post(new t(this));
    }
}
