package ph1;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public final class s0 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ z0 f327272d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ com.tencent.wechat.aff.affroam.g f327273e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ jh1.f0 f327274f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ ih1.d f327275g;

    public s0(z0 z0Var, com.tencent.wechat.aff.affroam.g gVar, jh1.f0 f0Var, ih1.d dVar) {
        this.f327272d = z0Var;
        this.f327273e = gVar;
        this.f327274f = f0Var;
        this.f327275g = dVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/backup/roambackup/ui/component/BaseTaskStatusView$onRestError$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        this.f327272d.p(this.f327273e, this.f327274f, this.f327275g);
        ie0.a.h(this, "com/tencent/mm/plugin/backup/roambackup/ui/component/BaseTaskStatusView$onRestError$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
