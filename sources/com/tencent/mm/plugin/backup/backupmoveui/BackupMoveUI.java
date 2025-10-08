package com.tencent.mm.plugin.backup.backupmoveui;

import android.net.wifi.WifiManager;
import android.os.Bundle;
import android.view.KeyEvent;
import android.widget.ImageView;
import android.widget.TextView;
import bg1.d;
import bg1.d0;
import bv4.n0;
import cg1.e1;
import cg1.f1;
import cg1.g1;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.c4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.MMWizardActivity;
import com.tencent.mm.ui.nb;
import java.lang.reflect.Method;
import java.util.HashSet;
import tw4.a;
import vr.v1;
import zf1.e;
import zf1.g;

@a(3)
/* loaded from: classes14.dex */
public class BackupMoveUI extends MMWizardActivity {

    /* renamed from: p, reason: collision with root package name */
    public static final /* synthetic */ int f87025p = 0;

    /* renamed from: f, reason: collision with root package name */
    public TextView f87026f;

    /* renamed from: g, reason: collision with root package name */
    public TextView f87027g;

    /* renamed from: h, reason: collision with root package name */
    public TextView f87028h;

    /* renamed from: i, reason: collision with root package name */
    public TextView f87029i;

    /* renamed from: m, reason: collision with root package name */
    public TextView f87030m;

    /* renamed from: n, reason: collision with root package name */
    public ImageView f87031n;

    /* renamed from: o, reason: collision with root package name */
    public final e f87032o = new e1(this);

    public static void Q6(BackupMoveUI backupMoveUI) {
        backupMoveUI.f87030m.setText(R.string.a7g);
        backupMoveUI.f87030m.setOnClickListener(new f1(backupMoveUI));
    }

    public final void R6() {
        g gVarE = d.i().e();
        gVarE.getClass();
        boolean z16 = x8.f182599a;
        int i16 = gVarE.f444539a;
        m2.j("MicroMsg.BackupMoveUI", "close btn, backupMoveState:%d", Integer.valueOf(i16));
        if (i16 != -23 && i16 != -21 && i16 != -11 && i16 != -4 && i16 != 1 && i16 != 4 && i16 != 51) {
            switch (i16) {
                case 12:
                case 13:
                case 14:
                    break;
                case 15:
                    m2.j("MicroMsg.BackupMoveUI", "backup move finish, user click close.", null);
                    d.i().l().e();
                    d.i().k().e(true);
                    d.i().h().e();
                    d.i().e().f444539a = -100;
                    N6(1);
                    break;
                default:
                    N6(1);
                    break;
            }
        }
        tw4.e1.l(this, R.string.a96, R.string.f46660a95, R.string.a9p, R.string.f46643a72, false, new g1(this), null, R.color.f35538ek);
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.f44266ja;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() {
        this.f87030m = (TextView) findViewById(R.id.ab7);
        this.f87031n = (ImageView) findViewById(R.id.ab9);
        this.f87028h = (TextView) findViewById(R.id.abo);
        this.f87029i = (TextView) findViewById(R.id.abn);
        this.f87026f = (TextView) findViewById(R.id.aau);
        this.f87027g = (TextView) findViewById(R.id.aat);
    }

    @Override // com.tencent.mm.ui.MMWizardActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) throws NoSuchMethodException, SecurityException {
        super.onCreate(bundle);
        if (getIntent().getExtras().getBoolean("MMWizardActivity.WIZARD_ROOT_KILLSELF", false)) {
            return;
        }
        m2.j("MicroMsg.BackupMoveUI", "onCreate.", null);
        getSupportActionBar().o();
        ((ur.d) ((v1) n0.c(v1.class))).f375172d.getClass();
        nb.e();
        initView();
        try {
            Method method = WifiManager.class.getMethod("isWifiApEnabled", new Class[0]);
            WifiManager wifiManager = (WifiManager) getSystemService("wifi");
            d.i().k().f15407i = ((Boolean) method.invoke(wifiManager, new Object[0])).booleanValue();
            boolean z16 = d.i().k().f15407i;
        } catch (Exception unused) {
            m2.e("MicroMsg.BackupMoveUI", "no such method WifiManager.isWifiApEnabled:%s", new c4());
        }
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
        super.onPause();
        d0 d0VarK = d.i().k();
        e eVar = this.f87032o;
        synchronized (d0VarK.f15410l) {
            ((HashSet) d0VarK.f15410l).remove(eVar);
        }
        if (d.i().k().f15416r != null) {
            d.i().k().f15416r.e();
        }
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        d0 d0VarK = d.i().k();
        e eVar = this.f87032o;
        d0VarK.c(eVar);
        g gVarE = d.i().e();
        gVarE.getClass();
        boolean z16 = x8.f182599a;
        ((e1) eVar).D(gVarE.f444539a);
    }
}
