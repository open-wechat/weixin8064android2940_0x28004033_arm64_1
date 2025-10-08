package com.tencent.mm.plugin.backup.roambackup.ui.pkg;

import ah0.v;
import android.content.Context;
import android.os.Bundle;
import android.util.AttributeSet;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.plugin.backup.roambackup.q0;
import com.tencent.mm.plugin.backup.roambackup.u1;
import com.tencent.mm.plugin.secdata.ui.MMSecDataActivity;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.MMActivity;
import jh1.c1;
import jh1.f0;
import jh1.g0;
import jh1.i0;
import jh1.i1;
import jh1.j0;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import oh5.l;
import ph1.z0;
import sh1.j5;
import sh1.k5;

@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003:\u0001\u0006B\u0007\u00a2\u0006\u0004\b\u0004\u0010\u0005\u00a8\u0006\u0007"}, d2 = {"Lcom/tencent/mm/plugin/backup/roambackup/ui/pkg/StartBackupIngUI;", "Lcom/tencent/mm/plugin/secdata/ui/MMSecDataActivity;", "Lbh1/c;", "", "<init>", "()V", "BackupTaskStatusView", "app_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes7.dex */
public final class StartBackupIngUI extends MMSecDataActivity implements bh1.c {

    /* renamed from: f, reason: collision with root package name */
    public BackupTaskStatusView f87458f;

    /* renamed from: h, reason: collision with root package name */
    public com.tencent.wechat.aff.affroam.g f87460h;

    /* renamed from: e, reason: collision with root package name */
    public final String f87457e = "MicroMsg.StartBackupIngUI";

    /* renamed from: g, reason: collision with root package name */
    public long f87459g = -1;

    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001\u00a8\u0006\u0002"}, d2 = {"Lcom/tencent/mm/plugin/backup/roambackup/ui/pkg/StartBackupIngUI$BackupTaskStatusView;", "Lph1/z0;", "app_release"}, k = 1, mv = {1, 9, 0})
    public static final class BackupTaskStatusView extends z0 {

        /* renamed from: v, reason: collision with root package name */
        public final String f87461v;

        /* renamed from: w, reason: collision with root package name */
        public MMActivity f87462w;

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public BackupTaskStatusView(Context context, AttributeSet attrs) {
            this(context, attrs, 0, 0, 12, null);
            o.g(context, "context");
            o.g(attrs, "attrs");
        }

        @Override // ph1.z0
        public void p(com.tencent.wechat.aff.affroam.g pkgInfo, f0 task, ih1.d device) {
            o.g(pkgInfo, "pkgInfo");
            o.g(task, "task");
            o.g(device, "device");
            getLinkBtn().setOnClickListener(new a(this, pkgInfo));
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public BackupTaskStatusView(Context context, AttributeSet attrs, int i16) {
            this(context, attrs, i16, 0, 8, null);
            o.g(context, "context");
            o.g(attrs, "attrs");
        }

        /* JADX WARN: Illegal instructions before constructor call */
        public BackupTaskStatusView(Context context, AttributeSet attrs, int i16, int i17, int i18, kotlin.jvm.internal.i iVar) {
            i16 = (i18 & 4) != 0 ? 0 : i16;
            i17 = (i18 & 8) != 0 ? 0 : i17;
            o.g(context, "context");
            o.g(attrs, "attrs");
            super(context, attrs, i16, i17);
            this.f87461v = "BackupTaskStatusView";
        }
    }

    @Override // bh1.c
    public void E2(f0 task, float f16) {
        o.g(task, "task");
        long j16 = this.f87459g;
        if (j16 == task.f279950i) {
            com.tencent.wechat.aff.affroam.g gVarK = q0.f87256a.k(j16);
            if (gVarK == null && (gVarK = this.f87460h) == null) {
                o.o("mPkgInfo");
                throw null;
            }
            this.f87460h = gVarK;
            m2.j(this.f87457e, "onProgressChanged, pkgId=" + this.f87459g + ", percentage = " + f16, null);
            v.V(new b(this, f16, task));
        }
    }

    @Override // bh1.c
    public void a2(j0 task, com.tencent.wechat.aff.affroam.q0 state, i0 error) {
        o.g(task, "task");
        o.g(state, "state");
        o.g(error, "error");
        if (this.f87459g == task.a()) {
            m2.j(this.f87457e, "onTaskStateChanged, pkgId=" + this.f87459g + ", status=" + state, null);
            v.V(new c(this, task, state, error));
        }
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.dxo;
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        com.tencent.wechat.aff.affroam.g gVarK;
        super.onCreate(bundle);
        u1 u1Var = u1.f87319a;
        AppCompatActivity context = getContext();
        o.f(context, "getContext(...)");
        boolean zA = u1Var.a(context, new j5(this));
        String str = this.f87457e;
        if (!zA) {
            m2.e(str, "onCreate, can not backup ", null);
        }
        long longExtra = getIntent().getLongExtra("packageId", -1L);
        this.f87459g = longExtra;
        if (longExtra > 0) {
            gVarK = q0.f87256a.k(longExtra);
        } else {
            m2.e(str, "Invalid packageId = " + this.f87459g, null);
            gVarK = null;
        }
        if (gVarK == null) {
            m2.e(str, "Fail to get package by packageId=" + this.f87459g, null);
            finish();
            return;
        }
        this.f87460h = gVarK;
        getWindow().addFlags(128);
        setMMTitle(R.string.mzh);
        setBounceEnabled(false);
        setBackBtn(new k5(this));
        View viewFindViewById = findViewById(R.id.s79);
        o.f(viewFindViewById, "findViewById(...)");
        BackupTaskStatusView backupTaskStatusView = (BackupTaskStatusView) viewFindViewById;
        this.f87458f = backupTaskStatusView;
        backupTaskStatusView.f87462w = this;
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        i1.f279987a.e(this.f87459g, false);
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        q0 q0Var = q0.f87256a;
        q0Var.p(this);
        q0.f87259d.remove(this);
        q0Var.e(true);
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        q0 q0Var = q0.f87256a;
        q0Var.b(this);
        q0.f87259d.add(this);
        j0 j0VarD = i1.f279987a.d(this.f87459g);
        boolean z16 = j0VarD instanceof c1;
        if (z16 && j0VarD.b()) {
            m2.e(this.f87457e, "error task type, task=" + j0VarD, null);
            finish();
            return;
        }
        if (z16) {
            j0VarD = new g0(this.f87459g);
        }
        l lVarD = j0VarD.d();
        BackupTaskStatusView backupTaskStatusView = this.f87458f;
        if (backupTaskStatusView == null) {
            o.o("statueView");
            throw null;
        }
        com.tencent.wechat.aff.affroam.g gVar = this.f87460h;
        if (gVar == null) {
            o.o("mPkgInfo");
            throw null;
        }
        backupTaskStatusView.v(gVar, j0VarD, (com.tencent.wechat.aff.affroam.q0) lVarD.f319907d, (i0) lVarD.f319908e);
        q0Var.e(false);
    }
}
