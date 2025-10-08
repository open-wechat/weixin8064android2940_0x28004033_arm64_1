package ph1;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public final class z implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ z0 f327307d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ com.tencent.wechat.aff.affroam.g f327308e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ ih1.d f327309f;

    public z(z0 z0Var, com.tencent.wechat.aff.affroam.g gVar, ih1.d dVar) {
        this.f327307d = z0Var;
        this.f327308e = gVar;
        this.f327309f = dVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/backup/roambackup/ui/component/BaseTaskStatusView$onAutoBackupConsecutiveFail$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        this.f327307d.a(this.f327308e, this.f327309f, true);
        ie0.a.h(this, "com/tencent/mm/plugin/backup/roambackup/ui/component/BaseTaskStatusView$onAutoBackupConsecutiveFail$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
