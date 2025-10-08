package kg3;

import android.view.View;
import com.tencent.mm.protocal.protobuf.FinderObject;
import java.util.ArrayList;
import rg0.j1;
import wq4.j5;

/* loaded from: classes13.dex */
public final class w0 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ j5 f289383d;

    /* renamed from: e */
    public final /* synthetic */ x0 f289384e;

    public w0(j5 j5Var, x0 x0Var) {
        this.f289383d = j5Var;
        this.f289384e = x0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws IllegalAccessException, InstantiationException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/profile/ui/tab/msg/holder/SmallLiveViewHolder$filling$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        xi1.h hVar = xi1.h.f423997a;
        j5 j5Var = this.f289383d;
        FinderObject finderObjectD = hVar.d(j5Var.f402087f, j5Var.f402086e);
        String str = j5Var.f402087f;
        String str2 = j5Var.f402085d;
        x0 x0Var = this.f289384e;
        hVar.g(14, str, finderObjectD, str2, x0Var.f289164d.f269966f.h1());
        ((rj1.f0) ((sj1.u) j1.s(sj1.u.class))).r(x0Var.f289388g, x0Var.f289164d.f269966f.h1(), j5Var.f402087f, 14, ((rj1.f0) ((sj1.u) j1.s(sj1.u.class))).i(x0Var.f289164d.f269966f.h1()), finderObjectD != null ? finderObjectD.getLiveInfo() : null);
        ie0.a.h(this, "com/tencent/mm/plugin/profile/ui/tab/msg/holder/SmallLiveViewHolder$filling$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
