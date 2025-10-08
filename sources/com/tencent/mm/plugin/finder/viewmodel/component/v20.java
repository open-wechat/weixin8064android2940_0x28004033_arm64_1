package com.tencent.mm.plugin.finder.viewmodel.component;

import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.ui.MMFragmentActivity;
import java.util.ArrayList;
import java.util.Collections;
import org.json.JSONException;
import wq4.kr2;

/* loaded from: classes2.dex */
public final class v20 implements androidx.lifecycle.k0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ t40 f128061d;

    public v20(t40 t40Var) {
        this.f128061d = t40Var;
    }

    @Override // androidx.lifecycle.k0
    public void onChanged(Object obj) throws JSONException {
        kr2 kr2Var;
        com.tencent.mm.plugin.finder.extension.reddot.ra raVar;
        com.tencent.mm.plugin.finder.extension.reddot.j9 j9Var = (com.tencent.mm.plugin.finder.extension.reddot.j9) obj;
        StringBuilder sb6 = new StringBuilder("[SHOW first_fav] red=");
        sb6.append(j9Var != null && j9Var.f99557a);
        com.tencent.mm.sdk.platformtools.m2.j("Finder.SelfUIC", sb6.toString(), null);
        boolean z16 = j9Var != null && j9Var.f99557a;
        t40 t40Var = this.f128061d;
        if (!z16) {
            View viewFindViewById = t40Var.findViewById(R.id.egk);
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/finder/viewmodel/component/FinderSelfUIC$initView$11", "onChanged", "(Lcom/tencent/mm/plugin/finder/extension/reddot/FinderRedDotNotifier$Result;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/finder/viewmodel/component/FinderSelfUIC$initView$11", "onChanged", "(Lcom/tencent/mm/plugin/finder/extension/reddot/FinderRedDotNotifier$Result;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            return;
        }
        View viewFindViewById2 = t40Var.findViewById(R.id.egk);
        ArrayList arrayList2 = new ArrayList();
        ThreadLocal threadLocal2 = je0.c.f279565a;
        arrayList2.add(0);
        Collections.reverse(arrayList2);
        ie0.a.d(viewFindViewById2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/viewmodel/component/FinderSelfUIC$initView$11", "onChanged", "(Lcom/tencent/mm/plugin/finder/extension/reddot/FinderRedDotNotifier$Result;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewFindViewById2.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(viewFindViewById2, "com/tencent/mm/plugin/finder/viewmodel/component/FinderSelfUIC$initView$11", "onChanged", "(Lcom/tencent/mm/plugin/finder/extension/reddot/FinderRedDotNotifier$Result;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        String str = (j9Var == null || (raVar = j9Var.f99559c) == null) ? null : raVar.field_tipsId;
        if (str == null) {
            str = "";
        }
        if (kotlin.jvm.internal.o.b(str, t40Var.f127851p0)) {
            return;
        }
        bv4.m mVarC = bv4.n0.c(fk2.f3.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        fk2.f3 f3Var = (fk2.f3) mVarC;
        AppCompatActivity context = t40Var.getActivity();
        kotlin.jvm.internal.o.g(context, "context");
        jz jzVar = context instanceof MMFragmentActivity ? (jz) d05.z.f207384a.a(context).a(jz.class) : null;
        fk2.f3.ob(f3Var, "4", 6, 1, 0, 0, 0, null, null, 0L, jzVar != null ? jzVar.J3() : null, 0, 0, 3520, null);
        t40Var.f127851p0 = str;
        com.tencent.mm.plugin.finder.extension.reddot.ra raVar2 = j9Var.f99559c;
        if (raVar2 == null || (kr2Var = j9Var.f99558b) == null) {
            return;
        }
        fk2.q2 q2Var = fk2.q2.f230565a;
        AppCompatActivity context2 = t40Var.getActivity();
        kotlin.jvm.internal.o.g(context2, "context");
        jz jzVar2 = context2 instanceof MMFragmentActivity ? (jz) d05.z.f207384a.a(context2).a(jz.class) : null;
        fk2.q2.i(q2Var, "4", raVar2, kr2Var, 1, jzVar2 != null ? jzVar2.J3() : null, 0, null, 0, 0, 480, null);
    }
}
