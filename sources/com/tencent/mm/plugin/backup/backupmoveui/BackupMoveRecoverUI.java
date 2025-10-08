package com.tencent.mm.plugin.backup.backupmoveui;

import android.net.wifi.WifiManager;
import android.os.Bundle;
import android.view.KeyEvent;
import android.widget.ImageView;
import android.widget.TextView;
import bg1.d;
import bv4.n0;
import cg1.a1;
import cg1.b;
import cg1.b1;
import cg1.c1;
import cg1.y0;
import cg1.z0;
import com.tencent.mm.R;
import com.tencent.mm.app.f7;
import com.tencent.mm.plugin.backup.backupmoveui.BackupMoveRecoverUI;
import com.tencent.mm.sdk.platformtools.c4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.MMWizardActivity;
import com.tencent.mm.ui.nb;
import com.tencent.mm.ui.widget.progress.RoundProgressBtn;
import java.lang.reflect.Method;
import java.util.HashSet;
import tw4.a;
import tw4.e1;
import uh1.m;
import vr.v1;
import zf1.e;
import zf1.g;

@a(3)
/* loaded from: classes14.dex */
public class BackupMoveRecoverUI extends MMWizardActivity {

    /* renamed from: r, reason: collision with root package name */
    public static boolean f87014r;

    /* renamed from: s, reason: collision with root package name */
    public static boolean f87015s;

    /* renamed from: f, reason: collision with root package name */
    public TextView f87016f;

    /* renamed from: g, reason: collision with root package name */
    public TextView f87017g;

    /* renamed from: h, reason: collision with root package name */
    public TextView f87018h;

    /* renamed from: i, reason: collision with root package name */
    public TextView f87019i;

    /* renamed from: m, reason: collision with root package name */
    public TextView f87020m;

    /* renamed from: n, reason: collision with root package name */
    public ImageView f87021n;

    /* renamed from: o, reason: collision with root package name */
    public RoundProgressBtn f87022o;

    /* renamed from: p, reason: collision with root package name */
    public boolean f87023p = true;

    /* renamed from: q, reason: collision with root package name */
    public final e f87024q = new y0(this);

    public static void Q6(BackupMoveRecoverUI backupMoveRecoverUI) {
        backupMoveRecoverUI.f87020m.setText(R.string.a7g);
        backupMoveRecoverUI.f87020m.setOnClickListener(new z0(backupMoveRecoverUI));
    }

    public static void R6(BackupMoveRecoverUI backupMoveRecoverUI) {
        backupMoveRecoverUI.f87020m.setText(R.string.a7l);
        backupMoveRecoverUI.f87020m.setOnClickListener(new c1(backupMoveRecoverUI));
    }

    public final void S6() {
        g gVarE = d.i().e();
        gVarE.getClass();
        boolean z16 = x8.f182599a;
        int i16 = gVarE.f444539a;
        m2.j("MicroMsg.BackupMoveRecoverUI", "close btn, backupPcState:%d, backupPcState:%d ", Integer.valueOf(i16), Integer.valueOf(i16));
        if (i16 != -22 && i16 != -21 && i16 != -14 && i16 != -13 && i16 != -5 && i16 != 1) {
            if (i16 == 24) {
                d.i().e().f444539a = 25;
                N6(1);
                return;
            }
            if (i16 != 30) {
                if (i16 == 52) {
                    e1.l(this, R.string.f46649a80, R.string.a7z, R.string.a9g, R.string.f46643a72, false, new a1(this, i16), null, R.color.f35538ek);
                    return;
                }
                if (i16 != -3 && i16 != -2 && i16 != -1) {
                    if (i16 != 26) {
                        if (i16 != 27) {
                            N6(1);
                            return;
                        }
                        m2.j("MicroMsg.BackupMoveRecoverUI", "recover finish, user click close, backupState[%d].", Integer.valueOf(i16));
                        d.i().j().e(true, false, -100);
                        d.i().h().e();
                        return;
                    }
                }
            }
            e1.l(this, R.string.f46667aa5, R.string.f46666aa4, R.string.abb, R.string.f46643a72, false, new b1(this, i16), null, R.color.f35538ek);
            return;
        }
        d.i().j().e(false, false, -100);
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.f44266ja;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() {
        this.f87020m = (TextView) findViewById(R.id.ab7);
        this.f87021n = (ImageView) findViewById(R.id.ab9);
        this.f87018h = (TextView) findViewById(R.id.abo);
        this.f87019i = (TextView) findViewById(R.id.abn);
        this.f87016f = (TextView) findViewById(R.id.aau);
        this.f87017g = (TextView) findViewById(R.id.aat);
        this.f87022o = (RoundProgressBtn) findViewById(R.id.abh);
    }

    @Override // com.tencent.mm.ui.MMWizardActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) throws NoSuchMethodException, SecurityException {
        super.onCreate(bundle);
        if (getIntent().getExtras().getBoolean("MMWizardActivity.WIZARD_ROOT_KILLSELF", false)) {
            return;
        }
        m2.j("MicroMsg.BackupMoveRecoverUI", "onCreate.", null);
        getSupportActionBar().o();
        ((f7) ((ur.d) ((v1) n0.c(v1.class))).aa()).getClass();
        nb.e();
        initView();
        if (!b.a(this, new di5.a() { // from class: cg1.x$$a
            @Override // di5.a
            public final Object invoke() {
                boolean z16 = BackupMoveRecoverUI.f87014r;
                this.f23638d.finish();
                return null;
            }
        })) {
            this.f87023p = false;
            return;
        }
        try {
            Method method = WifiManager.class.getMethod("isWifiApEnabled", new Class[0]);
            WifiManager wifiManager = (WifiManager) getSystemService("wifi");
            d.i().j().f15437z = ((Boolean) method.invoke(wifiManager, new Object[0])).booleanValue();
            d.i().j().g(this);
            boolean z16 = d.i().j().f15437z;
        } catch (Exception unused) {
            m2.e("MicroMsg.BackupMoveRecoverUI", "no such method WifiManager.isWifiApEnabled:%s", new c4());
        }
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        m2.j("MicroMsg.BackupMoveRecoverUI", "BackupMoveRecoverUI onDestroy.", null);
        super.onDestroy();
        bg1.e eVarJ = d.i().j();
        m mVar = eVarJ.G;
        if (mVar != null) {
            mVar.b();
            eVarJ.G = null;
        }
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i16, KeyEvent keyEvent) {
        if (i16 != 4) {
            return super.onKeyDown(i16, keyEvent);
        }
        S6();
        return true;
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        m2.j("MicroMsg.BackupMoveRecoverUI", "onPause.", null);
        f87015s = false;
        bg1.e eVarJ = d.i().j();
        e eVar = this.f87024q;
        synchronized (eVarJ.P) {
            ((HashSet) eVarJ.P).remove(eVar);
        }
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        if (this.f87023p) {
            f87015s = true;
            bg1.e eVarJ = d.i().j();
            e eVar = this.f87024q;
            synchronized (eVarJ.P) {
                ((HashSet) eVarJ.P).add(eVar);
            }
            f87014r = getIntent().getBooleanExtra("isRecoverTransferFinishFromBanner", false);
            e eVar2 = this.f87024q;
            g gVarE = d.i().e();
            gVarE.getClass();
            boolean z16 = x8.f182599a;
            ((y0) eVar2).D(gVarE.f444539a);
        }
    }
}
