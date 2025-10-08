package com.tencent.mm.plugin.backup.roambackup.ui.pkg;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.autogen.mmdata.rpt.RoamBackupRecoverReport28098Struct;
import com.tencent.mm.plugin.backup.roambackup.o1;
import com.tencent.mm.plugin.backup.roambackup.q0;
import com.tencent.mm.plugin.backup.roambackup.storage.entity.BackupRangeInfo;
import com.tencent.mm.plugin.backup.roambackup.x1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.widget.dialog.l3;
import com.tencent.mm.ui.widget.dialog.o3;
import com.tencent.wechat.aff.affroam.u;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import sh1.r2;
import sh1.s2;
import sh1.t2;
import sh1.u2;
import sh1.v2;
import sh1.x2;
import tt.x;
import yg1.s;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/plugin/backup/roambackup/ui/pkg/PackageManagerUI;", "Lcom/tencent/mm/ui/MMActivity;", "<init>", "()V", "app_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes7.dex */
public final class PackageManagerUI extends MMActivity {

    /* renamed from: n, reason: collision with root package name */
    public static final /* synthetic */ int f87419n = 0;

    /* renamed from: e, reason: collision with root package name */
    public long f87420e = -1;

    /* renamed from: f, reason: collision with root package name */
    public com.tencent.wechat.aff.affroam.g f87421f;

    /* renamed from: g, reason: collision with root package name */
    public TextView f87422g;

    /* renamed from: h, reason: collision with root package name */
    public TextView f87423h;

    /* renamed from: i, reason: collision with root package name */
    public TextView f87424i;

    /* renamed from: m, reason: collision with root package name */
    public TextView f87425m;

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.dxk;
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) {
        super.onActivityResult(i16, i17, intent);
        m2.j("MicroMsg.PackageManagerUI", "onActivityResult requestCode=" + i16 + ", resultCode=" + i17, null);
        if (i16 == 125 && i17 == -1) {
            final o3 o3Var = new o3(getContext(), 2, 0, false, false);
            o3Var.w(getResources().getString(R.string.f46425vi));
            o3Var.F = new l3() { // from class: sh1.q2
                @Override // com.tencent.mm.ui.widget.dialog.l3
                public final void a() {
                    o3Var.z();
                }
            };
            o3Var.v(1);
            o3Var.i(R.layout.dq6);
            o3Var.A();
        }
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (!((o1) ((x) n0.c(x.class))).ya()) {
            m2.e("MicroMsg.PackageManagerUI", "Roam is disable", null);
            finish();
        }
        setMMTitle(R.string.mwf);
        setBackBtn(new r2(this));
        long longExtra = getIntent().getLongExtra("packageId", -1L);
        this.f87420e = longExtra;
        if (longExtra == -1) {
            m2.e("MicroMsg.PackageManagerUI", "Get a invalid package id", null);
            finish();
            return;
        }
        m2.j("MicroMsg.RoamReport28098", "start simple report for pageAction=" + x1.K, null);
        RoamBackupRecoverReport28098Struct roamBackupRecoverReport28098Struct = new RoamBackupRecoverReport28098Struct();
        roamBackupRecoverReport28098Struct.f57142d = 8L;
        roamBackupRecoverReport28098Struct.f57143e = 1L;
        roamBackupRecoverReport28098Struct.k();
        ((LinearLayout) findViewById(R.id.rzd)).setOnClickListener(new s2(this));
        ((LinearLayout) findViewById(R.id.rz9)).setOnClickListener(new t2(this));
        ((LinearLayout) findViewById(R.id.rzf)).setOnClickListener(new u2(this));
        ((LinearLayout) findViewById(R.id.rzb)).setOnClickListener(new v2(this));
        ((Button) findViewById(R.id.rza)).setOnClickListener(new x2(this));
        View viewFindViewById = findViewById(R.id.rze);
        o.f(viewFindViewById, "findViewById(...)");
        this.f87422g = (TextView) viewFindViewById;
        View viewFindViewById2 = findViewById(R.id.rz_);
        o.f(viewFindViewById2, "findViewById(...)");
        this.f87423h = (TextView) viewFindViewById2;
        View viewFindViewById3 = findViewById(R.id.rzg);
        o.f(viewFindViewById3, "findViewById(...)");
        this.f87424i = (TextView) viewFindViewById3;
        View viewFindViewById4 = findViewById(R.id.rzc);
        o.f(viewFindViewById4, "findViewById(...)");
        this.f87425m = (TextView) viewFindViewById4;
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        q0.f87256a.e(true);
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        q0 q0Var = q0.f87256a;
        com.tencent.wechat.aff.affroam.g gVarK = q0Var.k(this.f87420e);
        if (gVarK == null) {
            m2.e("MicroMsg.PackageManagerUI", "Fail to get package by id=" + this.f87420e, null);
            finish();
            return;
        }
        this.f87421f = gVarK;
        String strA = zg1.c.f444641a.a(gVarK);
        com.tencent.wechat.aff.affroam.g gVar = this.f87421f;
        if (gVar == null) {
            o.o("pkgInfo");
            throw null;
        }
        String strS1 = x8.S1(gVar.f202448o.f202451d);
        m2.j("MicroMsg.PackageManagerUI", "Package(pkgId=" + this.f87420e + ", displayName=" + strA + ", size=" + strS1 + ')', null);
        TextView textView = this.f87422g;
        if (textView == null) {
            o.o("nameTv");
            throw null;
        }
        textView.setText(strA);
        TextView textView2 = this.f87423h;
        if (textView2 == null) {
            o.o("backedUpConvsTv");
            throw null;
        }
        textView2.setText(strS1);
        ih1.a aVar = BackupRangeInfo.CREATOR;
        com.tencent.wechat.aff.affroam.g gVar2 = this.f87421f;
        if (gVar2 == null) {
            o.o("pkgInfo");
            throw null;
        }
        com.tencent.wechat.aff.affroam.i iVar = gVar2.f202445i;
        o.f(iVar, "getBackupRange(...)");
        BackupRangeInfo backupRangeInfoA = aVar.a(iVar);
        TextView textView3 = this.f87424i;
        if (textView3 == null) {
            o.o("rangeTv");
            throw null;
        }
        AppCompatActivity context = getContext();
        o.f(context, "getContext(...)");
        textView3.setText(s.c(backupRangeInfoA, context));
        ih1.c cVar = ih1.d.f270020i;
        com.tencent.wechat.aff.affroam.g gVar3 = this.f87421f;
        if (gVar3 == null) {
            o.o("pkgInfo");
            throw null;
        }
        u uVar = gVar3.f202443g;
        o.f(uVar, "getTargetDevice(...)");
        ih1.d dVarA = cVar.a(uVar);
        TextView textView4 = this.f87425m;
        if (textView4 == null) {
            o.o("locationTv");
            throw null;
        }
        textView4.setText(dVarA.b());
        q0Var.e(false);
    }
}
