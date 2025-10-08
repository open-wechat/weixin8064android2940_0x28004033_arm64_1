package ph1;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public final class u0 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ z0 f327281d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ com.tencent.wechat.aff.affroam.g f327282e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ jh1.j0 f327283f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ ih1.d f327284g;

    public u0(z0 z0Var, com.tencent.wechat.aff.affroam.g gVar, jh1.j0 j0Var, ih1.d dVar) {
        this.f327281d = z0Var;
        this.f327282e = gVar;
        this.f327283f = j0Var;
        this.f327284g = dVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/backup/roambackup/ui/component/BaseTaskStatusView$onRunningState$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        this.f327281d.p(this.f327282e, (jh1.f0) this.f327283f, this.f327284g);
        ie0.a.h(this, "com/tencent/mm/plugin/backup/roambackup/ui/component/BaseTaskStatusView$onRunningState$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
