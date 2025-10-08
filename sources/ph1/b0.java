package ph1;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public final class b0 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ z0 f327160d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ com.tencent.wechat.aff.affroam.g f327161e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ jh1.j0 f327162f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ ih1.d f327163g;

    public b0(z0 z0Var, com.tencent.wechat.aff.affroam.g gVar, jh1.j0 j0Var, ih1.d dVar) {
        this.f327160d = z0Var;
        this.f327161e = gVar;
        this.f327162f = j0Var;
        this.f327163g = dVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/backup/roambackup/ui/component/BaseTaskStatusView$onDeletingState$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        jh1.j0 j0Var = this.f327162f;
        kotlin.jvm.internal.o.e(j0Var, "null cannot be cast to non-null type com.tencent.mm.plugin.backup.roambackup.task.BaseRoamTask");
        ih1.d dVar = this.f327163g;
        this.f327160d.p(this.f327161e, (jh1.f0) j0Var, dVar);
        ie0.a.h(this, "com/tencent/mm/plugin/backup/roambackup/ui/component/BaseTaskStatusView$onDeletingState$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
