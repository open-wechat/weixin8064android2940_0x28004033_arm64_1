package ph1;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public final class e0 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ z0 f327175d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ com.tencent.wechat.aff.affroam.g f327176e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ jh1.f0 f327177f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ ih1.d f327178g;

    public e0(z0 z0Var, com.tencent.wechat.aff.affroam.g gVar, jh1.f0 f0Var, ih1.d dVar) {
        this.f327175d = z0Var;
        this.f327176e = gVar;
        this.f327177f = f0Var;
        this.f327178g = dVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/backup/roambackup/ui/component/BaseTaskStatusView$onDisconnectedError$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        this.f327175d.p(this.f327176e, this.f327177f, this.f327178g);
        ie0.a.h(this, "com/tencent/mm/plugin/backup/roambackup/ui/component/BaseTaskStatusView$onDisconnectedError$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
