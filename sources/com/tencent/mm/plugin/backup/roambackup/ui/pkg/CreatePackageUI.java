package com.tencent.mm.plugin.backup.roambackup.ui.pkg;

import android.content.Intent;
import android.os.Bundle;
import android.os.Parcelable;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.autogen.mmdata.rpt.RoamBackupRecoverReport28098Struct;
import com.tencent.mm.plugin.backup.roambackup.o1;
import com.tencent.mm.plugin.backup.roambackup.q0;
import com.tencent.mm.plugin.backup.roambackup.storage.entity.BackupRangeInfo;
import com.tencent.mm.plugin.backup.roambackup.w;
import com.tencent.mm.plugin.exdevice.model.a2;
import com.tencent.mm.plugin.secdata.ui.MMSecDataActivity;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.widget.dialog.r3;
import com.tencent.mm.ui.widget.dialog.v1;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import com.tencent.wechat.aff.affroam.u;
import di5.l;
import hh1.q;
import java.lang.ref.WeakReference;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import kh1.t;
import kh1.v;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.h0;
import kotlin.jvm.internal.o;
import ph5.c0;
import rd5.t0;
import sh1.a1;
import sh1.e1;
import sh1.f1;
import sh1.g1;
import sh1.h1;
import sh1.i1;
import sh1.j1;
import sh1.l1;
import sh1.m1;
import sh1.x1;
import tt.x;
import wk5.i0;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002:\u0001\u0005B\u0007\u00a2\u0006\u0004\b\u0003\u0010\u0004\u00a8\u0006\u0006"}, d2 = {"Lcom/tencent/mm/plugin/backup/roambackup/ui/pkg/CreatePackageUI;", "Lcom/tencent/mm/plugin/secdata/ui/MMSecDataActivity;", "Lkh1/e;", "<init>", "()V", "sh1/y0", "app_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes7.dex */
public final class CreatePackageUI extends MMSecDataActivity implements kh1.e {

    /* renamed from: v */
    public static WeakReference f87396v;

    /* renamed from: e */
    public WeImageView f87397e;

    /* renamed from: f */
    public TextView f87398f;

    /* renamed from: g */
    public TextView f87399g;

    /* renamed from: h */
    public LinearLayout f87400h;

    /* renamed from: i */
    public TextView f87401i;

    /* renamed from: m */
    public TextView f87402m;

    /* renamed from: n */
    public TextView f87403n;

    /* renamed from: o */
    public Button f87404o;

    /* renamed from: p */
    public TextView f87405p;

    /* renamed from: q */
    public final long f87406q = -1;

    /* renamed from: r */
    public int f87407r;

    /* renamed from: s */
    public BackupRangeInfo f87408s;

    /* renamed from: t */
    public ih1.d f87409t;

    /* renamed from: u */
    public v1 f87410u;

    public static final void L6(CreatePackageUI createPackageUI, ih1.d dVar, r3 r3Var) throws InterruptedException {
        String str;
        createPackageUI.getClass();
        m2.j("MicroMsg.CreatePackageUI", "begin save new package", null);
        com.tencent.wechat.aff.affroam.h hVar = new com.tencent.wechat.aff.affroam.h();
        hVar.f202451d = 0L;
        hVar.f202452e = 0;
        String str2 = dVar.f270021a;
        f0 f0Var = new f0();
        CountDownLatch countDownLatch = new CountDownLatch(1);
        q0.f87256a.g(false, new g1(f0Var, countDownLatch, str2));
        countDownLatch.await();
        m2.j("MicroMsg.CreatePackageUI", "getMaxPackageNumberByDevice maxNumber = " + f0Var.f292775d + ", targetDeviceId=" + str2, null);
        int i16 = f0Var.f292775d + 1;
        if (i16 <= 1) {
            str = "WXGBACKUPPACKAGEPREFIX_" + createPackageUI.getString(R.string.mwy);
        } else {
            str = "WXGBACKUPPACKAGEPREFIX_" + createPackageUI.getString(R.string.mwz, Integer.valueOf(i16));
        }
        com.tencent.wechat.aff.affroam.g gVar = new com.tencent.wechat.aff.affroam.g();
        gVar.f202441e = 0;
        gVar.f202442f = str;
        u uVar = new u();
        uVar.f202604e = dVar.f270021a;
        uVar.f202603d = dVar.f270022b.h();
        uVar.f202606g = dVar.b();
        uVar.f202605f = dVar.f270025e;
        gVar.f202443g = uVar;
        gVar.f202444h = "source_device_id";
        BackupRangeInfo backupRangeInfo = createPackageUI.f87408s;
        if (backupRangeInfo == null) {
            o.o("rangeInfo");
            throw null;
        }
        gVar.f202445i = backupRangeInfo.b();
        gVar.f202446m = createPackageUI.f87407r;
        gVar.f202448o = hVar;
        m2.j("MicroMsg.CreatePackageUI", "Try save package to SDK and backend", null);
        com.tencent.mm.plugin.backup.roambackup.u.f87310a.e().a(c0.d(gVar), new w(new a1(r3Var, createPackageUI, dVar)));
    }

    public final void M6(l lVar) {
        h0 h0Var = new h0();
        r3 r3VarG = r3.g(this, getString(R.string.mx8), true, 3, new f1(h0Var));
        WeakReference weakReference = new WeakReference(lVar);
        h0Var.f292782d = ((t0) t0.f344539d).p(new e1(r3VarG, weakReference));
    }

    public final void N6() {
        if ((this.f87407r & 1) != 0) {
            TextView textView = this.f87403n;
            if (textView != null) {
                textView.setText(R.string.mxw);
                return;
            } else {
                o.o("autoBackupTv");
                throw null;
            }
        }
        TextView textView2 = this.f87403n;
        if (textView2 != null) {
            textView2.setText(R.string.mxu);
        } else {
            o.o("autoBackupTv");
            throw null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:120:0x0022  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x0033  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void O6() {
        /*
            Method dump skipped, instructions count: 490
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.backup.roambackup.ui.pkg.CreatePackageUI.O6():void");
    }

    public final void P6(ih1.d dVar) {
        this.f87409t = dVar;
        TextView textView = this.f87398f;
        if (textView == null) {
            o.o("deviceNameTv");
            throw null;
        }
        textView.setVisibility(0);
        TextView textView2 = this.f87398f;
        if (textView2 == null) {
            o.o("deviceNameTv");
            throw null;
        }
        textView2.setText(dVar.b());
        TextView textView3 = this.f87398f;
        if (textView3 == null) {
            o.o("deviceNameTv");
            throw null;
        }
        textView3.setTextColor(getColor(R.color.abw));
        WeImageView weImageView = this.f87397e;
        if (weImageView == null) {
            o.o("deviceIcon");
            throw null;
        }
        weImageView.setVisibility(0);
        int iOrdinal = dVar.f270022b.ordinal();
        if (iOrdinal == 0 || iOrdinal == 1) {
            WeImageView weImageView2 = this.f87397e;
            if (weImageView2 == null) {
                o.o("deviceIcon");
                throw null;
            }
            weImageView2.setImageResource(R.raw.icons_outlined_display_backup);
        } else if (iOrdinal != 2) {
            WeImageView weImageView3 = this.f87397e;
            if (weImageView3 == null) {
                o.o("deviceIcon");
                throw null;
            }
            weImageView3.setVisibility(8);
        } else {
            WeImageView weImageView4 = this.f87397e;
            if (weImageView4 == null) {
                o.o("deviceIcon");
                throw null;
            }
            weImageView4.setImageResource(R.raw.icons_outlined_usb);
        }
        if (!i0.x(dVar.f270021a, "#OnlineDeviceId@", false, 2, null) && !v.f289500a.f(dVar)) {
            q.f261632a.a(dVar.f270021a);
            return;
        }
        m2.j("MicroMsg.CreatePackageUI", "Target device is a unbound device=" + dVar + ", skip saving to mmkv", null);
    }

    @Override // kh1.e
    public void T4(List devices) {
        o.g(devices, "devices");
        m2.j("MicroMsg.CreatePackageUI", "[onVolumeUnmounted] deviceListSize=" + devices.size(), null);
    }

    @Override // kh1.e
    public void a5(List devices) {
        o.g(devices, "devices");
        if (devices.isEmpty()) {
            return;
        }
        M6(new x1(devices, this));
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.dxg;
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) {
        super.onActivityResult(i16, i17, intent);
        if (i17 == -1 && intent != null && i16 == 125) {
            Parcelable parcelableExtra = intent.getParcelableExtra("convParcelRange");
            if (parcelableExtra == null) {
                m2.s("MicroMsg.CreatePackageUI", "Fail to parse backup range from result intent", null);
                return;
            }
            BackupRangeInfo backupRangeInfo = (BackupRangeInfo) parcelableExtra;
            this.f87408s = backupRangeInfo;
            if (backupRangeInfo.f87307h > 0) {
                this.f87407r &= -2;
            }
            TextView textView = this.f87405p;
            if (textView != null) {
                textView.setVisibility(8);
            } else {
                o.o("estimatedSizeTv");
                throw null;
            }
        }
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (!((o1) ((x) n0.c(x.class))).ya()) {
            m2.e("MicroMsg.CreatePackageUI", "Roam is disable", null);
            finish();
        }
        f87396v = new WeakReference(this);
        setMMTitle("");
        setBackBtn(new h1(this), R.raw.icons_outlined_close);
        hideActionbarLine();
        m2.j("MicroMsg.RoamReport28098", "start simple report for pageAction=" + com.tencent.mm.plugin.backup.roambackup.x1.f87506i, null);
        RoamBackupRecoverReport28098Struct roamBackupRecoverReport28098Struct = new RoamBackupRecoverReport28098Struct();
        roamBackupRecoverReport28098Struct.f57142d = 2L;
        roamBackupRecoverReport28098Struct.f57143e = 1L;
        roamBackupRecoverReport28098Struct.k();
        View viewFindViewById = findViewById(R.id.rhj);
        o.f(viewFindViewById, "findViewById(...)");
        this.f87397e = (WeImageView) viewFindViewById;
        View viewFindViewById2 = findViewById(R.id.rhk);
        o.f(viewFindViewById2, "findViewById(...)");
        this.f87398f = (TextView) viewFindViewById2;
        View viewFindViewById3 = findViewById(R.id.rhn);
        o.f(viewFindViewById3, "findViewById(...)");
        this.f87399g = (TextView) viewFindViewById3;
        View viewFindViewById4 = findViewById(R.id.rho);
        o.f(viewFindViewById4, "findViewById(...)");
        this.f87400h = (LinearLayout) viewFindViewById4;
        View viewFindViewById5 = findViewById(R.id.rhp);
        o.f(viewFindViewById5, "findViewById(...)");
        this.f87401i = (TextView) viewFindViewById5;
        View viewFindViewById6 = findViewById(R.id.rhq);
        o.f(viewFindViewById6, "findViewById(...)");
        this.f87402m = (TextView) viewFindViewById6;
        View viewFindViewById7 = findViewById(R.id.rcs);
        o.f(viewFindViewById7, "findViewById(...)");
        this.f87403n = (TextView) viewFindViewById7;
        View viewFindViewById8 = findViewById(R.id.rht);
        o.f(viewFindViewById8, "findViewById(...)");
        this.f87405p = (TextView) viewFindViewById8;
        ((LinearLayout) findViewById(R.id.rhs)).setOnClickListener(new i1(this));
        ((LinearLayout) findViewById(R.id.rhm)).setOnClickListener(new j1(this));
        ((LinearLayout) findViewById(R.id.rcr)).setOnClickListener(new l1(this));
        View viewFindViewById9 = findViewById(R.id.rhr);
        o.f(viewFindViewById9, "findViewById(...)");
        Button button = (Button) viewFindViewById9;
        this.f87404o = button;
        button.setOnClickListener(new m1(this));
        m2.j("MicroMsg.CreatePackageUI", "setup default rule", null);
        this.f87408s = new BackupRangeInfo(null, null, null, 0L, 0L, 31, null);
        TextView textView = this.f87405p;
        if (textView == null) {
            o.o("estimatedSizeTv");
            throw null;
        }
        textView.setVisibility(8);
        onNewIntent(getIntent());
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        f87396v = null;
    }

    @Override // com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onNewIntent(Intent intent) {
        String stringExtra;
        super.onNewIntent(intent);
        if (intent != null && (stringExtra = intent.getStringExtra("deviceInfo")) != null) {
            m2.j("MicroMsg.CreatePackageUI", "onNewIntent updateTargetDevice, defaultDevice = ".concat(stringExtra), null);
            ih1.d dVarB = ih1.d.f270020i.b(stringExtra);
            if (dVarB == null) {
                m2.e("MicroMsg.CreatePackageUI", "Fail to parse device from ".concat(stringExtra), null);
            } else {
                P6(dVarB);
            }
        }
        v1 v1Var = this.f87410u;
        if (v1Var != null) {
            v1Var.o();
        }
        a2.INSTANCE.h();
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        t tVar = t.f289494d;
        t.f289496f.remove(this);
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        O6();
        N6();
        t tVar = t.f289494d;
        t.f289496f.add(this);
    }
}
