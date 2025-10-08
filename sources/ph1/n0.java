package ph1;

import android.view.View;
import com.tencent.mm.plugin.backup.roambackup.x1;
import com.tencent.mm.plugin.backup.roambackup.z1;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public final class n0 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.wechat.aff.affroam.g f327242d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ jh1.j0 f327243e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ ih1.d f327244f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ z0 f327245g;

    public n0(com.tencent.wechat.aff.affroam.g gVar, jh1.j0 j0Var, ih1.d dVar, z0 z0Var) {
        this.f327242d = gVar;
        this.f327243e = j0Var;
        this.f327244f = dVar;
        this.f327245g = z0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/backup/roambackup/ui/component/BaseTaskStatusView$onInitialState$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        z1.a(z1.f87555a, x1.F, this.f327242d, this.f327243e, this.f327244f, null, null, 48, null);
        this.f327245g.a(this.f327242d, this.f327244f, !(this.f327243e instanceof jh1.c1));
        ie0.a.h(this, "com/tencent/mm/plugin/backup/roambackup/ui/component/BaseTaskStatusView$onInitialState$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
