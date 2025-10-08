package ph1;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public final class j0 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ z0 f327218d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ com.tencent.wechat.aff.affroam.g f327219e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ jh1.f0 f327220f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ ih1.d f327221g;

    public j0(z0 z0Var, com.tencent.wechat.aff.affroam.g gVar, jh1.f0 f0Var, ih1.d dVar) {
        this.f327218d = z0Var;
        this.f327219e = gVar;
        this.f327220f = f0Var;
        this.f327221g = dVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/backup/roambackup/ui/component/BaseTaskStatusView$onDiskFullError$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        this.f327218d.p(this.f327219e, this.f327220f, this.f327221g);
        ie0.a.h(this, "com/tencent/mm/plugin/backup/roambackup/ui/component/BaseTaskStatusView$onDiskFullError$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
