package com.tencent.mm.plugin.backup.roambackup.ui.pkg;

import ah0.v;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.util.AttributeSet;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.autogen.mmdata.rpt.RoamBackupRecoverReport28098Struct;
import com.tencent.mm.plugin.backup.roambackup.u1;
import com.tencent.mm.plugin.backup.roambackup.x1;
import com.tencent.mm.plugin.secdata.ui.MMSecDataActivity;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.widget.dialog.b4;
import com.tencent.mm.ui.widget.dialog.c4;
import com.tencent.tinker.loader.hotplug.EnvConsts;
import com.tencent.wechat.aff.affroam.q0;
import com.tencent.wechat.aff.affroam.u;
import jh1.f0;
import jh1.g0;
import jh1.i0;
import jh1.i1;
import jh1.j0;
import jh1.v0;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import oh5.j;
import oh5.l;
import ph1.z0;
import ph5.z;
import sh1.l5;
import sh1.m5;

@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003:\u0001\u0006B\u0007\u00a2\u0006\u0004\b\u0004\u0010\u0005\u00a8\u0006\u0007"}, d2 = {"Lcom/tencent/mm/plugin/backup/roambackup/ui/pkg/StartRestoringUI;", "Lcom/tencent/mm/plugin/secdata/ui/MMSecDataActivity;", "Lbh1/c;", "", "<init>", "()V", "RestoreTaskStatusView", "app_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes7.dex */
public final class StartRestoringUI extends MMSecDataActivity implements bh1.c {

    /* renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ int f87463h = 0;

    /* renamed from: e, reason: collision with root package name */
    public RestoreTaskStatusView f87464e;

    /* renamed from: f, reason: collision with root package name */
    public long f87465f = -1;

    /* renamed from: g, reason: collision with root package name */
    public com.tencent.wechat.aff.affroam.g f87466g;

    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001\u00a8\u0006\u0002"}, d2 = {"Lcom/tencent/mm/plugin/backup/roambackup/ui/pkg/StartRestoringUI$RestoreTaskStatusView;", "Lph1/z0;", "app_release"}, k = 1, mv = {1, 9, 0})
    public static final class RestoreTaskStatusView extends z0 {

        /* renamed from: v, reason: collision with root package name */
        public StartRestoringUI f87467v;

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public RestoreTaskStatusView(Context context, AttributeSet attrs) {
            this(context, attrs, 0, 0, 12, null);
            o.g(context, "context");
            o.g(attrs, "attrs");
        }

        @Override // ph1.z0
        public void k(com.tencent.wechat.aff.affroam.g pkgInfo, j0 task, ih1.d device, int i16) {
            o.g(pkgInfo, "pkgInfo");
            o.g(task, "task");
            o.g(device, "device");
            r();
            getIconRectangle().setVisibility(0);
            getIconRectangle().setImageResource(i16);
            getTitleTv().setText(R.string.mzj);
            getGreenBtn().setVisibility(0);
            getGreenBtn().setText(R.string.mwn);
            getGreenBtn().setOnClickListener(new d(this, pkgInfo, device));
            getLinkBtn().setVisibility(0);
            getLinkBtn().setText(R.string.mzi);
            getLinkBtn().setOnClickListener(new g(this, device, pkgInfo));
        }

        @Override // ph1.z0
        public void p(com.tencent.wechat.aff.affroam.g pkgInfo, f0 task, ih1.d device) {
            o.g(pkgInfo, "pkgInfo");
            o.g(task, "task");
            o.g(device, "device");
            m2.j("MicroMsg.StartRestoringUI", "stop restore task by pkgId=" + pkgInfo.f202440d, null);
            i1.f279987a.i(pkgInfo.f202440d);
            StartRestoringUI startRestoringUI = this.f87467v;
            if (startRestoringUI == null) {
                o.o(EnvConsts.ACTIVITY_MANAGER_SRVNAME);
                throw null;
            }
            int i16 = StartRestoringUI.f87463h;
            startRestoringUI.L6();
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public RestoreTaskStatusView(Context context, AttributeSet attrs, int i16) {
            this(context, attrs, i16, 0, 8, null);
            o.g(context, "context");
            o.g(attrs, "attrs");
        }

        /* JADX WARN: Illegal instructions before constructor call */
        public RestoreTaskStatusView(Context context, AttributeSet attrs, int i16, int i17, int i18, kotlin.jvm.internal.i iVar) {
            i16 = (i18 & 4) != 0 ? 0 : i16;
            i17 = (i18 & 8) != 0 ? 0 : i17;
            o.g(context, "context");
            o.g(attrs, "attrs");
            super(context, attrs, i16, i17);
            setDummyAsRestore(true);
        }
    }

    @Override // bh1.c
    public void E2(f0 task, float f16) {
        o.g(task, "task");
        if (this.f87465f == task.f279950i) {
            m2.j("MicroMsg.StartRestoringUI", "onProgressChanged, pkgId=" + this.f87465f + ", percentage=" + f16, null);
            v.V(new h(this, f16, task));
        }
    }

    public final void L6() {
        finish();
        overridePendingTransition(R.anim.f34574q, R.anim.f34702dd);
    }

    @Override // bh1.c
    public void a2(j0 task, q0 state, i0 error) {
        o.g(task, "task");
        o.g(state, "state");
        o.g(error, "error");
        com.tencent.wechat.aff.affroam.g gVarK = com.tencent.mm.plugin.backup.roambackup.q0.f87256a.k(this.f87465f);
        if (gVarK == null && (gVarK = this.f87466g) == null) {
            o.o("mPkgInfo");
            throw null;
        }
        this.f87466g = gVarK;
        m2.j("MicroMsg.StartRestoringUI", "onTaskStateChanged, pkgId=" + this.f87465f + ", status=" + state, null);
        v.V(new i(this, task, state, error));
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.dxp;
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) {
        boolean zB;
        super.onActivityResult(i16, i17, intent);
        if (i16 == 126 && i17 == -1) {
            if (!(intent == null)) {
                String[] stringArrayExtra = intent.getStringArrayExtra("Select_Contact");
                if (stringArrayExtra == null) {
                    m2.s("MicroMsg.StartRestoringUI", "result is null", null);
                    return;
                }
                ih1.c cVar = ih1.d.f270020i;
                com.tencent.wechat.aff.affroam.g gVar = this.f87466g;
                if (gVar == null) {
                    o.o("mPkgInfo");
                    throw null;
                }
                u uVar = gVar.f202443g;
                o.f(uVar, "getTargetDevice(...)");
                ih1.d dVarA = cVar.a(uVar);
                if (dVarA.f270022b != ih1.g.f270036h) {
                    zB = true;
                } else {
                    ih1.d dVarE = kh1.v.f289500a.e(dVarA.f270021a);
                    zB = ((dVarE == null || lh1.b.f298093a.h(dVarE)) ? lh1.g.f298105a : mh1.g.f304946a).b(this, dVarA);
                }
                if (!zB) {
                    m2.s("MicroMsg.StartRestoringUI", "Request permission failed", null);
                    return;
                }
                m2.j("MicroMsg.StartRestoringUI", "start restore task, pkgId=" + this.f87465f, null);
                i1 i1Var = i1.f279987a;
                com.tencent.wechat.aff.affroam.g gVar2 = this.f87466g;
                if (gVar2 == null) {
                    o.o("mPkgInfo");
                    throw null;
                }
                int iOrdinal = i1Var.h(gVar2, z.u0(stringArrayExtra)).ordinal();
                if (iOrdinal == 0) {
                    m2.j("MicroMsg.StartRestoringUI", "task launched(pkgId=" + this.f87465f + "), finish current activity.", null);
                    setResult(-1, getIntent());
                    L6();
                    return;
                }
                int i18 = R.string.n0p;
                if (iOrdinal != 1) {
                    if (iOrdinal == 2) {
                        i18 = R.string.n0q;
                    } else if (iOrdinal != 3) {
                        throw new j();
                    }
                }
                int i19 = c4.f198366n;
                b4 b4Var = new b4(this);
                b4Var.d(i18);
                b4Var.b(R.raw.icons_filled_info);
                b4Var.c();
                return;
            }
        }
        StringBuilder sb6 = new StringBuilder("skip for invalid data, reqCode=");
        sb6.append(i16);
        sb6.append(", resultCode=");
        sb6.append(i17);
        sb6.append(", dataIsNull=");
        sb6.append(intent == null);
        m2.j("MicroMsg.StartRestoringUI", sb6.toString(), null);
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        L6();
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        com.tencent.wechat.aff.affroam.g gVarK;
        super.onCreate(bundle);
        u1 u1Var = u1.f87319a;
        AppCompatActivity context = getContext();
        o.f(context, "getContext(...)");
        if (!u1Var.a(context, new l5(this))) {
            m2.e("MicroMsg.StartRestoringUI", "onCreate, can not backup ", null);
        }
        m2.j("MicroMsg.RoamReport28098", "start simple report for pageAction=" + x1.Z, null);
        RoamBackupRecoverReport28098Struct roamBackupRecoverReport28098Struct = new RoamBackupRecoverReport28098Struct();
        roamBackupRecoverReport28098Struct.f57142d = 10L;
        roamBackupRecoverReport28098Struct.f57143e = 1L;
        roamBackupRecoverReport28098Struct.k();
        long longExtra = getIntent().getLongExtra("packageId", -1L);
        this.f87465f = longExtra;
        if (longExtra > 0) {
            gVarK = com.tencent.mm.plugin.backup.roambackup.q0.f87256a.k(longExtra);
        } else {
            m2.e("MicroMsg.StartRestoringUI", "Invalid packageId = " + this.f87465f, null);
            gVarK = null;
        }
        if (gVarK == null) {
            m2.e("MicroMsg.StartRestoringUI", "Fail to get package by packageId=" + this.f87465f, null);
            L6();
            return;
        }
        this.f87466g = gVarK;
        getWindow().addFlags(128);
        setMMTitle(R.string.mzk);
        setBounceEnabled(false);
        setBackBtn(new m5(this), R.raw.icons_outlined_arrow_down_circle);
        View viewFindViewById = findViewById(R.id.s7_);
        o.f(viewFindViewById, "findViewById(...)");
        RestoreTaskStatusView restoreTaskStatusView = (RestoreTaskStatusView) viewFindViewById;
        this.f87464e = restoreTaskStatusView;
        restoreTaskStatusView.f87467v = this;
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        i1.f279987a.e(this.f87465f, false);
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        com.tencent.mm.plugin.backup.roambackup.q0 q0Var = com.tencent.mm.plugin.backup.roambackup.q0.f87256a;
        q0Var.p(this);
        com.tencent.mm.plugin.backup.roambackup.q0.f87259d.remove(this);
        q0Var.e(true);
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        com.tencent.mm.plugin.backup.roambackup.q0 q0Var = com.tencent.mm.plugin.backup.roambackup.q0.f87256a;
        q0Var.b(this);
        com.tencent.mm.plugin.backup.roambackup.q0.f87259d.add(this);
        j0 j0VarD = i1.f279987a.d(this.f87465f);
        boolean z16 = j0VarD instanceof v0;
        if (z16 && j0VarD.b()) {
            m2.e("MicroMsg.StartRestoringUI", "error task type, task=" + j0VarD, null);
            L6();
            return;
        }
        if (z16) {
            j0VarD = new g0(this.f87465f);
        }
        l lVarD = j0VarD.d();
        RestoreTaskStatusView restoreTaskStatusView = this.f87464e;
        if (restoreTaskStatusView == null) {
            o.o("statueView");
            throw null;
        }
        com.tencent.wechat.aff.affroam.g gVar = this.f87466g;
        if (gVar == null) {
            o.o("mPkgInfo");
            throw null;
        }
        restoreTaskStatusView.v(gVar, j0VarD, (q0) lVarD.f319907d, (i0) lVarD.f319908e);
        q0Var.e(false);
    }
}
