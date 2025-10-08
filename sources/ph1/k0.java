package ph1;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public final class k0 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ z0 f327226d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ com.tencent.wechat.aff.affroam.g f327227e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ ih1.d f327228f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ jh1.j0 f327229g;

    public k0(z0 z0Var, com.tencent.wechat.aff.affroam.g gVar, ih1.d dVar, jh1.j0 j0Var) {
        this.f327226d = z0Var;
        this.f327227e = gVar;
        this.f327228f = dVar;
        this.f327229g = j0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/backup/roambackup/ui/component/BaseTaskStatusView$onExtState$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        this.f327226d.a(this.f327227e, this.f327228f, !(this.f327229g instanceof jh1.c1));
        ie0.a.h(this, "com/tencent/mm/plugin/backup/roambackup/ui/component/BaseTaskStatusView$onExtState$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
