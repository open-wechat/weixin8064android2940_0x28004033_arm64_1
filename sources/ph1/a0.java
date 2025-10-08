package ph1;

import android.view.View;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public final class a0 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ jh1.f0 f327151d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ z0 f327152e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ com.tencent.wechat.aff.affroam.g f327153f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ ih1.d f327154g;

    public a0(jh1.f0 f0Var, z0 z0Var, com.tencent.wechat.aff.affroam.g gVar, ih1.d dVar) {
        this.f327151d = f0Var;
        this.f327152e = z0Var;
        this.f327153f = gVar;
        this.f327154g = dVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/backup/roambackup/ui/component/BaseTaskStatusView$onAutoBackupConsecutiveFail$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        if (this.f327151d.o()) {
            jh1.f0 f0Var = this.f327151d;
            synchronized (f0Var) {
                m2.j("MicroMsg.BaseRoamTask", "clearConsecutiveFailure, pkgId=" + f0Var.f279950i, null);
                com.tencent.mm.plugin.backup.roambackup.u.f87310a.d().l(f0Var.f279950i, 0L);
            }
        }
        this.f327152e.p(this.f327153f, this.f327151d, this.f327154g);
        ie0.a.h(this, "com/tencent/mm/plugin/backup/roambackup/ui/component/BaseTaskStatusView$onAutoBackupConsecutiveFail$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
