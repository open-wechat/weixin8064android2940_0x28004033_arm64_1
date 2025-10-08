package ph1;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public final class o0 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ z0 f327250d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ com.tencent.wechat.aff.affroam.g f327251e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ ih1.d f327252f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ jh1.f0 f327253g;

    public o0(z0 z0Var, com.tencent.wechat.aff.affroam.g gVar, ih1.d dVar, jh1.f0 f0Var) {
        this.f327250d = z0Var;
        this.f327251e = gVar;
        this.f327252f = dVar;
        this.f327253g = f0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/backup/roambackup/ui/component/BaseTaskStatusView$onLockFailedError$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        this.f327250d.a(this.f327251e, this.f327252f, !(this.f327253g instanceof jh1.c1));
        ie0.a.h(this, "com/tencent/mm/plugin/backup/roambackup/ui/component/BaseTaskStatusView$onLockFailedError$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
