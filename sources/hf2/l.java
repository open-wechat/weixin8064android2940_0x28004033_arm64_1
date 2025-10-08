package hf2;

import android.content.Intent;
import android.view.View;
import com.tencent.mm.sdk.platformtools.x8;
import fk2.k2;
import java.util.ArrayList;
import rg0.j1;

/* loaded from: classes2.dex */
public final class l implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ x f261159d;

    public l(x xVar) {
        this.f261159d = xVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/member/area/uic/FinderMemberAreaHeaderUIC$initViews$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        StringBuilder sb6 = new StringBuilder();
        sb6.append(j1.b().j());
        sb6.append('_');
        boolean z16 = x8.f182599a;
        sb6.append(System.currentTimeMillis());
        String string = sb6.toString();
        k2 k2Var = k2.f230402a;
        k2Var.S(string, null);
        x xVar = this.f261159d;
        k2Var.V(k2Var.i(xVar.getContext(), 29, false));
        ((com.tencent.mm.plugin.finder.assist.j0) bv4.n0.c(com.tencent.mm.plugin.finder.assist.j0.class)).Af(xVar.getContext(), new Intent(), xVar.D, 3);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/member/area/uic/FinderMemberAreaHeaderUIC$initViews$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
