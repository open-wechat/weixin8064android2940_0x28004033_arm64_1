package ph1;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public final class g0 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ z0 f327185d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ com.tencent.wechat.aff.affroam.g f327186e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ ih1.d f327187f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ jh1.f0 f327188g;

    public g0(z0 z0Var, com.tencent.wechat.aff.affroam.g gVar, ih1.d dVar, jh1.f0 f0Var) {
        this.f327185d = z0Var;
        this.f327186e = gVar;
        this.f327187f = dVar;
        this.f327188g = f0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/backup/roambackup/ui/component/BaseTaskStatusView$onDisconnectedError$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        this.f327185d.a(this.f327186e, this.f327187f, !(this.f327188g instanceof jh1.c1));
        ie0.a.h(this, "com/tencent/mm/plugin/backup/roambackup/ui/component/BaseTaskStatusView$onDisconnectedError$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
