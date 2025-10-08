package ph1;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public final class f0 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ z0 f327180d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ com.tencent.wechat.aff.affroam.g f327181e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ jh1.f0 f327182f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ ih1.d f327183g;

    public f0(z0 z0Var, com.tencent.wechat.aff.affroam.g gVar, jh1.f0 f0Var, ih1.d dVar) {
        this.f327180d = z0Var;
        this.f327181e = gVar;
        this.f327182f = f0Var;
        this.f327183g = dVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/backup/roambackup/ui/component/BaseTaskStatusView$onDisconnectedError$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        this.f327180d.p(this.f327181e, this.f327182f, this.f327183g);
        ie0.a.h(this, "com/tencent/mm/plugin/backup/roambackup/ui/component/BaseTaskStatusView$onDisconnectedError$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
