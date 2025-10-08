package com.tencent.mm.plugin.backup.backuppcui;

import ag1.m;
import android.content.Intent;
import android.os.Bundle;
import android.view.KeyEvent;
import android.widget.ImageView;
import android.widget.TextView;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.repairer.config.backup.RepairerConfigBackupCacheClear;
import com.tencent.mm.sdk.platformtools.c4;
import com.tencent.mm.sdk.platformtools.e4;
import com.tencent.mm.sdk.platformtools.k2;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.b4;
import com.tencent.mm.ui.MMWizardActivity;
import com.tencent.mm.ui.nb;
import fg1.c;
import fg1.c0;
import fg1.t;
import gg1.j0;
import gg1.j1;
import gg1.k0;
import java.util.HashSet;
import java.util.LinkedList;
import nt0.g9;
import oq4.l;
import r53.i3;
import rg1.j;
import tw4.a;
import tw4.e1;
import v55.c1;
import vr.v1;
import zf1.d;
import zf1.g;
import zf1.i;

@a(3)
/* loaded from: classes14.dex */
public class BackupPcUI extends MMWizardActivity implements m {

    /* renamed from: p, reason: collision with root package name */
    public static boolean f87047p;

    /* renamed from: f, reason: collision with root package name */
    public TextView f87048f;

    /* renamed from: g, reason: collision with root package name */
    public TextView f87049g;

    /* renamed from: h, reason: collision with root package name */
    public TextView f87050h;

    /* renamed from: i, reason: collision with root package name */
    public TextView f87051i;

    /* renamed from: m, reason: collision with root package name */
    public TextView f87052m;

    /* renamed from: n, reason: collision with root package name */
    public ImageView f87053n;

    /* renamed from: o, reason: collision with root package name */
    public final d f87054o = new j1(this);

    public static void Q6(BackupPcUI backupPcUI) {
        backupPcUI.getClass();
        m2.j("MicroMsg.BackupPcUI", "jumpToNetworkDisconnectDoc.", null);
        Intent intent = new Intent();
        intent.putExtra(FFmpegMetadataRetriever.METADATA_KEY_TITLE, backupPcUI.getString(R.string.aao));
        intent.putExtra("rawUrl", backupPcUI.getString(R.string.aan, k2.d()));
        intent.putExtra("showShare", false);
        intent.putExtra("neverGetA8Key", true);
        l.j(backupPcUI, "webview", ".ui.tools.WebViewUI", intent, null);
    }

    public final void R6() {
        g gVarE = c.i().e();
        gVarE.getClass();
        boolean z16 = x8.f182599a;
        int i16 = gVarE.f444539a;
        int i17 = c.i().j().f228972a;
        m2.j("MicroMsg.BackupPcUI", "closeImpl, backupPcState:%d, commandMode:%d", Integer.valueOf(i16), Integer.valueOf(i17));
        if (i16 != -22 && i16 != -21 && i16 != -13 && i16 != -5 && i16 != 1 && i16 != 11) {
            if (i16 == 15) {
                m2.j("MicroMsg.BackupPcUI", "closeImpl backup finish, user click close.", null);
                S6();
                return;
            }
            if (i16 != 21) {
                if (i16 == 24) {
                    c.i().e().f444539a = 25;
                    N6(1);
                    return;
                }
                if (i16 != 30) {
                    if (i16 != -3 && i16 != -2 && i16 != -1) {
                        if (i16 != 26) {
                            if (i16 != 27) {
                                N6(1);
                                return;
                            } else {
                                m2.j("MicroMsg.BackupPcUI", "closeImpl recover finish, user click close.", null);
                                S6();
                                return;
                            }
                        }
                    }
                }
                e1.l(this, R.string.f46667aa5, R.string.f46666aa4, R.string.abb, R.string.f46643a72, false, new k0(this), null, R.color.f35538ek);
                return;
            }
        }
        if (1 == i17 || 3 == i17) {
            c.i().l().e(false);
            c.i().e().f444539a = -100;
            N6(1);
        } else if (2 == i17 || 4 == i17) {
            c.i().k().b(false, false, -100);
        } else {
            c.i().e().f444539a = -100;
            N6(1);
        }
    }

    public final void S6() {
        m2.j("MicroMsg.BackupPcUI", "exitBackupPc.", null);
        if (1 != c.i().j().f228972a && 3 != c.i().j().f228972a) {
            if (2 == c.i().j().f228972a || 4 == c.i().j().f228972a) {
                c.i().k().b(true, true, -100);
                c.i().h().e();
                return;
            }
            return;
        }
        c.i().m().e();
        c.i().m().f();
        c.i().l().e(true);
        c.i().h().e();
        c.i().e().f444539a = -100;
        boolean z16 = x8.f182599a;
        N6(1);
    }

    public void T6() {
        j jVarM = c.i().m();
        if (jVarM.f345615f) {
            jVarM.c(jVarM.b());
            c.i().l().b(zf1.l.u(jVarM.h()));
            c.i().l().c(jVarM.h().size());
        }
    }

    @Override // ag1.m
    public void d6(LinkedList linkedList, i iVar, int i16) {
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.f44266ja;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() {
        this.f87052m = (TextView) findViewById(R.id.ab7);
        this.f87053n = (ImageView) findViewById(R.id.ab9);
        this.f87050h = (TextView) findViewById(R.id.abo);
        this.f87051i = (TextView) findViewById(R.id.abn);
        this.f87048f = (TextView) findViewById(R.id.aau);
        this.f87049g = (TextView) findViewById(R.id.aat);
    }

    @Override // ag1.m
    public void k1(LinkedList linkedList) {
        TextView textView = this.f87052m;
        if (textView != null) {
            textView.setVisibility(0);
        }
        g gVarE = c.i().e();
        gVarE.getClass();
        boolean z16 = x8.f182599a;
        if (gVarE.f444539a == 12) {
            T6();
        }
    }

    @Override // ag1.l
    public void l2(LinkedList linkedList) {
    }

    @Override // com.tencent.mm.ui.MMWizardActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (getIntent().getExtras().getBoolean("MMWizardActivity.WIZARD_ROOT_KILLSELF", false)) {
            return;
        }
        m2.j("MicroMsg.BackupPcUI", "onCreate.", null);
        getSupportActionBar().o();
        ((ur.d) ((v1) n0.c(v1.class))).f375172d.getClass();
        nb.e();
        initView();
        if (c.i().j().f228987p) {
            c.i().j().f228987p = false;
            int iD = zf1.l.d();
            if (iD < 20) {
                g0 g0Var = g0.INSTANCE;
                g0Var.idkeyStat(400L, 4L, 1L, false);
                g0Var.c(13736, 4, c.i().j().f228973b, zf1.l.A(this), 0, Integer.valueOf(c.i().j().f228986o));
                e1.l(this, R.string.aab, R.string.aaa, R.string.acg, 0, false, new j0(this, iD), null, R.color.f35537ej);
            }
        }
        if (((b4) ((u1) ((i3) rg0.j1.s(i3.class))).ma()).q0()) {
            g9.a();
        }
        c.i().m().f345613d = this;
        c.i().m().e();
        c.i().m().f();
        c.i().m().d(true);
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        boolean z16 = x8.f182599a;
        m2.j("MicroMsg.BackupPcUI", "onDestroy. stack:%s", new c4());
        super.onDestroy();
        c.i().m().e();
        if (c1.f378898a.g(new RepairerConfigBackupCacheClear()) == 1) {
            j jVarM = c.i().m();
            jVarM.getClass();
            m2.j("MicroMsg.ConvChooseHelper", "clearChooseDataNow", null);
            jVarM.f345630t.clear();
            jVarM.f345631u = null;
            jVarM.f345625o = null;
            jVarM.f345616g = false;
            jVarM.f345615f = false;
            e4 e4Var = jVarM.f345622i;
            if (e4Var != null) {
                e4Var.d();
            }
        } else {
            c.i().m().f();
        }
        c.i().m().f345613d = null;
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
        m2.j("MicroMsg.BackupPcUI", "onPause.", null);
        c0 c0VarL = c.i().l();
        d dVar = this.f87054o;
        synchronized (c0VarL.f228963d) {
            ((HashSet) c0VarL.f228963d).remove(dVar);
        }
        t tVarK = c.i().k();
        synchronized (tVarK.f229026n) {
            ((HashSet) tVarK.f229026n).remove(dVar);
        }
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        m2.j("MicroMsg.BackupPcUI", "onResume.", null);
        c0 c0VarL = c.i().l();
        d dVar = this.f87054o;
        synchronized (c0VarL.f228963d) {
            ((HashSet) c0VarL.f228963d).add(dVar);
        }
        t tVarK = c.i().k();
        synchronized (tVarK.f229026n) {
            ((HashSet) tVarK.f229026n).add(dVar);
        }
        g gVarE = c.i().e();
        gVarE.getClass();
        boolean z16 = x8.f182599a;
        ((j1) dVar).D(gVarE.f444539a);
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStart() {
        super.onStart();
        m2.j("MicroMsg.BackupPcUI", "onStart.", null);
        f87047p = getIntent().getBooleanExtra("isRecoverTransferFinishFromBanner", false);
    }
}
