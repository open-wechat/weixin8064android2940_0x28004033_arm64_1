package kg3;

import android.view.View;
import com.tencent.mm.protocal.protobuf.FinderObject;
import java.util.ArrayList;
import rg0.j1;
import wq4.j5;

/* loaded from: classes13.dex */
public final class m0 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ j5 f289297d;

    /* renamed from: e */
    public final /* synthetic */ p0 f289298e;

    public m0(j5 j5Var, p0 p0Var) {
        this.f289297d = j5Var;
        this.f289298e = p0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws IllegalAccessException, InstantiationException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/profile/ui/tab/msg/holder/LargeLiveViewHolder$bindClick$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        xi1.h hVar = xi1.h.f423997a;
        j5 j5Var = this.f289297d;
        FinderObject finderObjectD = hVar.d(j5Var.f402087f, j5Var.f402086e);
        String str = j5Var.f402087f;
        String str2 = j5Var.f402085d;
        p0 p0Var = this.f289298e;
        hVar.g(14, str, finderObjectD, str2, p0Var.f289164d.f269966f.h1());
        ((rj1.f0) ((sj1.u) j1.s(sj1.u.class))).r(p0Var.f289321h, p0Var.f289164d.f269966f.h1(), j5Var.f402087f, 14, ((rj1.f0) ((sj1.u) j1.s(sj1.u.class))).i(p0Var.f289164d.f269966f.h1()), finderObjectD != null ? finderObjectD.getLiveInfo() : null);
        ie0.a.h(this, "com/tencent/mm/plugin/profile/ui/tab/msg/holder/LargeLiveViewHolder$bindClick$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
