package nh1;

import android.view.View;
import com.tencent.mm.plugin.backup.roambackup.q0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.widget.dialog.v1;
import java.util.ArrayList;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.g0;

/* loaded from: classes7.dex */
public final class d implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ f0 f311453d;

    /* renamed from: e */
    public final /* synthetic */ g0 f311454e;

    /* renamed from: f */
    public final /* synthetic */ long f311455f;

    /* renamed from: g */
    public final /* synthetic */ v1 f311456g;

    public d(f0 f0Var, g0 g0Var, long j16, v1 v1Var) {
        this.f311453d = f0Var;
        this.f311454e = g0Var;
        this.f311455f = j16;
        this.f311456g = v1Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/backup/roambackup/ui/BackupUIUtils$showAutoBackupBottomDialog$3$1$getView$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        this.f311453d.f292775d |= 1;
        g0 g0Var = this.f311454e;
        if (g0Var.f292780d > 0) {
            m2.j("BackupUIUtils", "[111] clear pause time. restartTime=" + g0Var.f292780d, null);
            xg1.a aVar = xg1.a.f423373a;
            long j16 = this.f311455f;
            aVar.b(j16, 0L);
            q0.f87256a.q(j16);
            g0Var.f292780d = 0L;
        }
        this.f311456g.o();
        ie0.a.h(this, "com/tencent/mm/plugin/backup/roambackup/ui/BackupUIUtils$showAutoBackupBottomDialog$3$1$getView$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
