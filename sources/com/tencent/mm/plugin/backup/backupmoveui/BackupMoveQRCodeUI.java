package com.tencent.mm.plugin.backup.backupmoveui;

import ag1.s;
import android.content.Context;
import android.os.Bundle;
import android.view.KeyEvent;
import android.widget.ImageView;
import android.widget.TextView;
import bg1.d;
import bg1.d0;
import bv4.n0;
import cg1.u;
import cg1.v;
import cg1.w;
import com.tencent.mm.R;
import com.tencent.mm.app.g2;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.MMWizardActivity;
import hg1.i;
import hg1.s0;
import java.util.HashSet;
import kotlin.jvm.internal.o;
import rg0.j1;
import rg0.m;
import tw4.e1;
import u3.j;
import ur.a;
import zf1.e;
import zf1.f;
import zf1.g;

/* loaded from: classes14.dex */
public class BackupMoveQRCodeUI extends MMWizardActivity {

    /* renamed from: n, reason: collision with root package name */
    public static final /* synthetic */ int f87008n = 0;

    /* renamed from: f, reason: collision with root package name */
    public ImageView f87009f;

    /* renamed from: g, reason: collision with root package name */
    public TextView f87010g;

    /* renamed from: h, reason: collision with root package name */
    public TextView f87011h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f87012i = false;

    /* renamed from: m, reason: collision with root package name */
    public final e f87013m = new u(this);

    public static void Q6(BackupMoveQRCodeUI backupMoveQRCodeUI) {
        backupMoveQRCodeUI.f87012i = false;
        d.i().k().f(false);
        d.i().h().e();
        d.i().k().e(false);
        d.i().e().f444539a = -100;
        boolean z16 = x8.f182599a;
        backupMoveQRCodeUI.N6(1);
    }

    public final void R6() {
        if (m.s()) {
            e1.l(this, R.string.a96, R.string.f46660a95, R.string.a9p, R.string.f46643a72, false, new w(this), null, R.color.f35538ek);
            return;
        }
        m2.j("MicroMsg.BackupMoveQRCodeUI", "user click close. stop move.", null);
        d.i().h().e();
        d.i().k().e(true);
        d.i().e().f444539a = -100;
        boolean z16 = x8.f182599a;
        N6(1);
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.f44265j7;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() {
        setMMTitle(R.string.a7n);
        this.f87009f = (ImageView) findViewById(R.id.abc);
        this.f87010g = (TextView) findViewById(R.id.abe);
        this.f87011h = (TextView) findViewById(R.id.abd);
        setBackBtn(new v(this));
    }

    @Override // com.tencent.mm.ui.MMWizardActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (getIntent().getExtras().getBoolean("WizardRootKillSelf", false)) {
            return;
        }
        if (!j1.a()) {
            finish();
            return;
        }
        initView();
        i.O();
        d0 d0VarK = d.i().k();
        i.f261357p = new s0(d0VarK.f15414p);
        f.f444530g = 21;
        i.f261361t = d0VarK.f15413o;
        d.i().f();
        i.f261353i = d0VarK.f15411m;
        i.f261354m = d.i().h();
        i.f261355n = 2;
        d dVarI = d.i();
        synchronized (dVarI) {
            dVarI.f444537e = null;
        }
        d0VarK.f15403e = false;
        d0VarK.f15400b = new s(d.i(), 2, d0VarK.f15412n);
        d.i().k().f15404f = 0;
        m2.j("MicroMsg.BackupModel", "holdReset", null);
        f.f444533j = true;
        ((a) ((g2) n0.c(g2.class))).da();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        ((a) ((g2) n0.c(g2.class))).aa();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i16, KeyEvent keyEvent) {
        if (i16 != 4) {
            return super.onKeyDown(i16, keyEvent);
        }
        R6();
        return true;
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() {
        m2.j("MicroMsg.BackupMoveQRCodeUI", "BackupMoveQRCodeUI onPause.", null);
        d0 d0VarK = d.i().k();
        e eVar = this.f87013m;
        synchronized (d0VarK.f15410l) {
            ((HashSet) d0VarK.f15410l).remove(eVar);
        }
        if (d.i().k().f15416r != null) {
            d.i().k().f15416r.e();
        }
        super.onPause();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        Context context = a3.f181960a;
        o.g(context, "context");
        if (j.a(context, "android.permission.ACCESS_FINE_LOCATION") != 0) {
        }
        d.i().k().f15416r.d(null, null);
        d0 d0VarK = d.i().k();
        e eVar = this.f87013m;
        d0VarK.c(eVar);
        g gVarE = d.i().e();
        gVarE.getClass();
        boolean z16 = x8.f182599a;
        ((u) eVar).D(gVarE.f444539a);
    }
}
