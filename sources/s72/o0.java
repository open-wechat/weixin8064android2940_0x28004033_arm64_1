package s72;

import android.view.View;
import java.util.ArrayList;
import qb2.fd;

/* loaded from: classes2.dex */
public final class o0 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ v0 f353182d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ fd f353183e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ t72.a f353184f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ uo.a f353185g;

    public o0(v0 v0Var, fd fdVar, t72.a aVar, uo.a aVar2) {
        this.f353182d = v0Var;
        this.f353183e = fdVar;
        this.f353184f = aVar;
        this.f353185g = aVar2;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        t72.p bulletManager;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/convert/convertcontroller/LiveConvertDanmakuController$initView$1$1$3$onClickEvent$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        v0 v0Var = this.f353182d;
        fd fdVar = this.f353183e;
        v0Var.M3(fdVar);
        t72.a aVar = this.f353184f;
        aVar.g(fdVar);
        t72.k kVar = v0Var.f353394g;
        if (kVar != null && (bulletManager = kVar.getBulletManager()) != null) {
            bulletManager.a().d(this.f353185g, aVar);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/convert/convertcontroller/LiveConvertDanmakuController$initView$1$1$3$onClickEvent$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
