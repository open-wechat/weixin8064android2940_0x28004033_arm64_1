package com.tencent.mm.plugin.finder.live.plugin;

import android.content.res.Resources;
import android.view.View;
import java.util.ArrayList;
import java.util.Collections;
import org.json.JSONException;

/* loaded from: classes.dex */
public final class rp implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ nr f108158d;

    public rp(nr nrVar) {
        this.f108158d = nrVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException, Resources.NotFoundException {
        y62.ec ecVar;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/plugin/FinderLiveInputPlugin$checkRoleTipsLocation$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        bv4.m mVarC = bv4.n0.c(yc2.p0.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        ((yc2.p0) mVarC).Rb(28, null);
        com.tencent.mm.plugin.finder.live.view.k0 k0Var = qb2.nc.f334687d;
        if (k0Var != null && (ecVar = (y62.ec) k0Var.getController(y62.ec.class)) != null) {
            ecVar.N3(false, new oh5.l(30, null), 6);
        }
        View view2 = this.f108158d.F;
        ArrayList arrayList2 = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList2.add(8);
        Collections.reverse(arrayList2);
        ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/live/plugin/FinderLiveInputPlugin$checkRoleTipsLocation$2", "onClick", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(view2, "com/tencent/mm/plugin/finder/live/plugin/FinderLiveInputPlugin$checkRoleTipsLocation$2", "onClick", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/plugin/FinderLiveInputPlugin$checkRoleTipsLocation$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
