package com.tencent.mm.plugin.backup.roambackup.roamlite;

import android.animation.ObjectAnimator;
import android.content.Intent;
import android.os.Bundle;
import android.widget.ProgressBar;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.z;
import bh1.c;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.backup.roambackup.o1;
import com.tencent.mm.plugin.backup.roambackup.u1;
import com.tencent.mm.plugin.backup.roambackup.v1;
import com.tencent.mm.plugin.secdata.ui.MMSecDataActivity;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.widget.dialog.b4;
import com.tencent.mm.ui.widget.dialog.c4;
import com.tencent.mm.ui.xa;
import com.tencent.wechat.aff.affroam.e2;
import com.tencent.wechat.aff.affroam.g;
import com.tencent.wechat.aff.affroam.q0;
import com.tencent.wechat.aff.affroam.r0;
import com.tencent.wechat.aff.affroam.s0;
import fh1.a;
import fh1.i0;
import fh1.k0;
import fh1.l0;
import fh1.m0;
import fh1.o0;
import hl.s2;
import java.lang.ref.WeakReference;
import java.util.List;
import jh1.c1;
import jh1.d1;
import jh1.f0;
import jh1.g0;
import jh1.i1;
import jh1.j0;
import jh1.v0;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.o;
import kotlinx.coroutines.l;
import oh5.h;
import oh5.j;
import org.json.JSONObject;
import tt.x;
import yg1.s;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u0007\u00a2\u0006\u0004\b\u0003\u0010\u0004\u00a8\u0006\u0005"}, d2 = {"Lcom/tencent/mm/plugin/backup/roambackup/roamlite/RoamLiteTaskDetailUI;", "Lcom/tencent/mm/plugin/secdata/ui/MMSecDataActivity;", "Lbh1/c;", "<init>", "()V", "app_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes7.dex */
public final class RoamLiteTaskDetailUI extends MMSecDataActivity implements c {

    /* renamed from: p, reason: collision with root package name */
    public static WeakReference f87286p;

    /* renamed from: f, reason: collision with root package name */
    public g f87288f;

    /* renamed from: g, reason: collision with root package name */
    public s2 f87289g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f87290h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f87291i;

    /* renamed from: o, reason: collision with root package name */
    public ObjectAnimator f87294o;

    /* renamed from: e, reason: collision with root package name */
    public long f87287e = -1;

    /* renamed from: m, reason: collision with root package name */
    public a f87292m = a.f229229d;

    /* renamed from: n, reason: collision with root package name */
    public final oh5.g f87293n = h.a(new i0(this));

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:120:0x028d  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x02f0  */
    /* JADX WARN: Removed duplicated region for block: B:238:0x04d1  */
    /* JADX WARN: Removed duplicated region for block: B:247:0x0500  */
    /* JADX WARN: Removed duplicated region for block: B:391:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x001e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object L6(com.tencent.mm.plugin.backup.roambackup.roamlite.RoamLiteTaskDetailUI r16, jh1.j0 r17, com.tencent.wechat.aff.affroam.q0 r18, jh1.i0 r19, kotlin.coroutines.Continuation r20) {
        /*
            Method dump skipped, instructions count: 1890
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.backup.roambackup.roamlite.RoamLiteTaskDetailUI.L6(com.tencent.mm.plugin.backup.roambackup.roamlite.RoamLiteTaskDetailUI, jh1.j0, com.tencent.wechat.aff.affroam.q0, jh1.i0, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // bh1.c
    public void E2(f0 task, float f16) {
        o.g(task, "task");
        if (this.f87287e == task.f279950i) {
            m2.j("MM.Roam.RoamLiteTaskDetailUI", "onProgressChanged, pkgId=" + this.f87287e + ", percentage = " + f16, null);
            l.d(z.a(this), null, null, new m0(this, task, f16, null), 3, null);
        }
    }

    public final void M6() {
        finish();
        overridePendingTransition(R.anim.f34574q, R.anim.f34702dd);
    }

    public final int N6(j0 j0Var) {
        return ((j0Var instanceof c1) || (this.f87290h && (j0Var instanceof g0))) ? j0Var.b() ? R.drawable.icon_restore_from_computer_doing : R.drawable.icon_restore_from_computer_default : j0Var.b() ? R.drawable.icon_backup_to_computer_doing : R.drawable.icon_backup_to_computer_default;
    }

    public final String O6(j0 j0Var) {
        if ((j0Var instanceof g0) && this.f87290h) {
            String str = v1.f87494a;
            return v1.f87495b;
        }
        if (j0Var instanceof c1) {
            String str2 = v1.f87494a;
            return v1.f87495b;
        }
        String str3 = v1.f87494a;
        return v1.f87494a;
    }

    public final void P6(String str, int i16, long j16) {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("result", i16);
        jSONObject.put("packageId", j16);
        x xVar = (x) n0.c(x.class);
        String string = jSONObject.toString();
        o.f(string, "toString(...)");
        ((o1) xVar).ga(str, string);
    }

    public final d1 Q6(g gVar, List list) {
        StringBuilder sb6 = new StringBuilder("checkPermissionAndStartTask, pkgId=");
        sb6.append(gVar.f202440d);
        sb6.append(", convList.size=");
        sb6.append(list != null ? Integer.valueOf(list.size()) : null);
        m2.j("MM.Roam.RoamLiteTaskDetailUI", sb6.toString(), null);
        d1 d1VarG = list == null ? i1.f279987a.g(gVar) : i1.f279987a.h(gVar, list);
        m2.j("MM.Roam.RoamLiteTaskDetailUI", "[checkPermissionAndStartTask] result = " + d1VarG + ", pkgId=" + this.f87287e + '.', null);
        this.f87291i = true;
        int iOrdinal = d1VarG.ordinal();
        if (iOrdinal == 0) {
            this.f87291i = false;
            j0 j0VarD = i1.f279987a.d(gVar.f202440d);
            if (j0VarD instanceof v0) {
                v0 v0Var = (v0) j0VarD;
                if (v0Var.f279943b == r0.AFFROAM_TASK_TYPE_AUTO_BACKUP) {
                    v0Var.f280023x = true;
                }
            }
            return d1VarG;
        }
        int i16 = R.string.n0p;
        if (iOrdinal != 1) {
            if (iOrdinal == 2) {
                i16 = R.string.n0q;
            } else if (iOrdinal != 3) {
                throw new j();
            }
        }
        AppCompatActivity context = getContext();
        int i17 = c4.f198366n;
        b4 b4Var = new b4(context);
        b4Var.d(i16);
        b4Var.b(R.raw.icons_filled_info);
        b4Var.c();
        return d1VarG;
    }

    public final Object R6(f0 f0Var, float f16, Continuation continuation) {
        e2 e2Var = f0Var.f279946e;
        oh5.f0 f0Var2 = oh5.f0.f319900a;
        if (e2Var == null) {
            m2.j("MM.Roam.RoamLiteTaskDetailUI", "fail to get roamTask by pkgId=" + new Long(f0Var.f279950i), null);
            return f0Var2;
        }
        s0 s0VarC = e2Var.c();
        if (f16 < 0.0f) {
            f16 = e2Var.b();
        }
        int i16 = (int) (f16 * 100);
        o.d(s0VarC);
        String strB = s.b(s0VarC);
        m2.j("MM.Roam.RoamLiteTaskDetailUI", "updateProgress, progress = " + i16 + ", hint = " + strB, null);
        s2 s2Var = this.f87289g;
        if (s2Var == null) {
            o.o("uiBinding");
            throw null;
        }
        s2Var.d().setText(strB);
        ObjectAnimator objectAnimator = this.f87294o;
        if (objectAnimator != null && objectAnimator.isRunning()) {
            objectAnimator.cancel();
        }
        s2 s2Var2 = this.f87289g;
        if (s2Var2 == null) {
            o.o("uiBinding");
            throw null;
        }
        ProgressBar progressBarG = s2Var2.g();
        o.f(progressBarG, "getStatusProgress(...)");
        if (progressBarG.getProgress() <= 0 || i16 - progressBarG.getProgress() <= 2.0f) {
            progressBarG.setProgress(i16);
        } else {
            ObjectAnimator objectAnimatorOfInt = ObjectAnimator.ofInt(progressBarG, "progress", progressBarG.getProgress(), i16);
            if (i16 < 90) {
                objectAnimatorOfInt.setDuration(1000L);
            } else {
                objectAnimatorOfInt.setDuration((Math.max(100 - i16, 0) * 50) + 100);
            }
            objectAnimatorOfInt.start();
            this.f87294o = objectAnimatorOfInt;
        }
        return f0Var2;
    }

    @Override // bh1.c
    public void a2(j0 task, q0 state, jh1.i0 error) {
        o.g(task, "task");
        o.g(state, "state");
        o.g(error, "error");
        if (this.f87287e == task.a()) {
            m2.j("MM.Roam.RoamLiteTaskDetailUI", "onTaskStateChanged, pkgId=" + this.f87287e + ", status=" + state, null);
            l.d(z.a(this), null, null, new fh1.n0(this, task, state, error, null), 3, null);
        }
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.ecx;
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) {
        super.onActivityResult(i16, i17, intent);
        if (i16 == 126 && i17 == -1) {
            if (!(intent == null)) {
                String[] stringArrayExtra = intent.getStringArrayExtra("Select_Contact");
                if (stringArrayExtra == null) {
                    m2.s("MM.Roam.RoamLiteTaskDetailUI", "result is null", null);
                    return;
                }
                g gVar = this.f87288f;
                if (gVar != null) {
                    Q6(gVar, ph5.z.u0(stringArrayExtra));
                    return;
                } else {
                    o.o("pkgInfo");
                    throw null;
                }
            }
        }
        StringBuilder sb6 = new StringBuilder("skip for invalid data, reqCode=");
        sb6.append(i16);
        sb6.append(", resultCode=");
        sb6.append(i17);
        sb6.append(", dataIsNull=");
        sb6.append(intent == null);
        m2.j("MM.Roam.RoamLiteTaskDetailUI", sb6.toString(), null);
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        a aVar = this.f87292m;
        if (aVar == a.f229229d) {
            return;
        }
        if (aVar == a.f229230e) {
            P6(this.f87290h ? "roamLiteStartRestoreResult" : "roamLiteStartBackupResult", 1, this.f87287e);
        }
        super.onBackPressed();
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        f87286p = new WeakReference(this);
        overridePendingTransition(R.anim.f34704df, R.anim.f34574q);
        u1 u1Var = u1.f87319a;
        AppCompatActivity context = getContext();
        o.f(context, "getContext(...)");
        if (!u1Var.a(context, new fh1.j0(this))) {
            m2.e("MM.Roam.RoamLiteTaskDetailUI", "onCreate, can not backup ", null);
        }
        onNewIntent(getIntent());
        getWindow().addFlags(128);
        setMMTitle(R.string.o5c);
        setBounceEnabled(false);
        setBackBtn(new k0(this), R.raw.actionbar_icon_dark_close);
        addTextOptionMenu(0, getString(R.string.a7l), new l0(this), null, xa.GREEN);
        setBackBtnVisible(false);
        showOptionMenu(0, false);
        this.f87289g = new s2(getContentView());
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        if (this.f87291i) {
            m2.e("MM.Roam.RoamLiteTaskDetailUI", "[onDestroy] Fail to launch task, pkgId=" + this.f87287e + ", dummyAsRestore=" + this.f87290h, null);
            P6("roamLiteStartRestoreResult", 2, this.f87287e);
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onNewIntent(Intent intent) {
        if (intent == null) {
            return;
        }
        long longExtra = intent.getLongExtra("packageId", -1L);
        this.f87287e = longExtra;
        if (longExtra < 0) {
            m2.e("MM.Roam.RoamLiteTaskDetailUI", "Invalid packageId = " + this.f87287e, null);
            M6();
            return;
        }
        g gVarK = com.tencent.mm.plugin.backup.roambackup.q0.f87256a.k(longExtra);
        if (gVarK != null) {
            this.f87288f = gVarK;
            this.f87290h = intent.getBooleanExtra("dummyAsRestore", false);
        } else {
            m2.e("MM.Roam.RoamLiteTaskDetailUI", "Fail to get package by packageId=" + this.f87287e, null);
            M6();
        }
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        com.tencent.mm.plugin.backup.roambackup.q0 q0Var = com.tencent.mm.plugin.backup.roambackup.q0.f87256a;
        q0Var.p(this);
        q0Var.e(true);
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        com.tencent.mm.plugin.backup.roambackup.q0 q0Var = com.tencent.mm.plugin.backup.roambackup.q0.f87256a;
        q0Var.b(this);
        j0 j0VarD = i1.f279987a.d(this.f87287e);
        oh5.l lVarD = j0VarD.d();
        l.d(z.a(this), null, null, new o0(this, j0VarD, (q0) lVarD.f319907d, (jh1.i0) lVarD.f319908e, null), 3, null);
        q0Var.e(false);
    }

    @Override // com.tencent.mm.ui.MMFragmentActivity
    public boolean supportNavigationSwipeBack() {
        return false;
    }
}
