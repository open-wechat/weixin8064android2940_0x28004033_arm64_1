package kg3;

import android.view.View;
import com.tencent.mm.protocal.protobuf.FinderObject;
import java.util.ArrayList;
import rg0.j1;
import wq4.j5;

/* loaded from: classes13.dex */
public final class x implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ j5 f289385d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ b0 f289386e;

    public x(j5 j5Var, b0 b0Var) {
        this.f289385d = j5Var;
        this.f289386e = b0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws IllegalAccessException, InstantiationException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/profile/ui/tab/msg/holder/FeaturedMsgSingleFinderLiveViewHolder$bindClick$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        xi1.h hVar = xi1.h.f423997a;
        j5 j5Var = this.f289385d;
        FinderObject finderObjectD = hVar.d(j5Var.f402087f, j5Var.f402086e);
        String str = j5Var.f402087f;
        String str2 = j5Var.f402085d;
        b0 b0Var = this.f289386e;
        hVar.g(14, str, finderObjectD, str2, b0Var.f289182d.f269966f.h1());
        ((rj1.f0) ((sj1.u) j1.s(sj1.u.class))).r(b0Var.f289184f, b0Var.f289182d.f269966f.h1(), j5Var.f402087f, 14, ((rj1.f0) ((sj1.u) j1.s(sj1.u.class))).i(b0Var.f289182d.f269966f.h1()), finderObjectD != null ? finderObjectD.getLiveInfo() : null);
        ie0.a.h(this, "com/tencent/mm/plugin/profile/ui/tab/msg/holder/FeaturedMsgSingleFinderLiveViewHolder$bindClick$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
