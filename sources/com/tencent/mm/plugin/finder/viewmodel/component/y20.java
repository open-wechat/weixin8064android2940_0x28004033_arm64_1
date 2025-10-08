package com.tencent.mm.plugin.finder.viewmodel.component;

import android.view.View;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.ui.MMFragmentActivity;
import java.util.ArrayList;
import java.util.Collections;
import org.json.JSONException;
import wq4.kr2;

/* loaded from: classes2.dex */
public final class y20 implements androidx.lifecycle.k0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ t40 f128351d;

    public y20(t40 t40Var) {
        this.f128351d = t40Var;
    }

    @Override // androidx.lifecycle.k0
    public void onChanged(Object obj) throws JSONException {
        kr2 kr2Var;
        kr2 kr2Var2;
        com.tencent.mm.plugin.finder.extension.reddot.ra raVar;
        com.tencent.mm.plugin.finder.extension.reddot.j9 j9Var = (com.tencent.mm.plugin.finder.extension.reddot.j9) obj;
        StringBuilder sb6 = new StringBuilder("[wxMessageEntrance] red=");
        sb6.append(j9Var != null && j9Var.f99557a);
        sb6.append(" ctrlType=");
        sb6.append((j9Var == null || (raVar = j9Var.f99559c) == null) ? null : Integer.valueOf(raVar.field_ctrInfo.f404135e));
        com.tencent.mm.sdk.platformtools.m2.j("Finder.SelfUIC", sb6.toString(), null);
        String str = (j9Var == null || (kr2Var2 = j9Var.f99558b) == null) ? null : kr2Var2.f403391z;
        if (!(str == null || str.length() == 0)) {
            if (!kotlin.jvm.internal.o.b((j9Var == null || (kr2Var = j9Var.f99558b) == null) ? null : kr2Var.f403391z, k12.b.f285577e.m0())) {
                StringBuilder sb7 = new StringBuilder("return show this reddot ");
                sb7.append(j9Var != null ? j9Var.f99559c : null);
                com.tencent.mm.sdk.platformtools.m2.s("Finder.SelfUIC", sb7.toString(), null);
                return;
            }
        }
        boolean z16 = j9Var != null && j9Var.f99557a;
        t40 t40Var = this.f128351d;
        if (!z16) {
            View viewFindViewById = t40Var.T3().findViewById(R.id.qci);
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/finder/viewmodel/component/FinderSelfUIC$initView$15", "onChanged", "(Lcom/tencent/mm/plugin/finder/extension/reddot/FinderRedDotNotifier$Result;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/finder/viewmodel/component/FinderSelfUIC$initView$15", "onChanged", "(Lcom/tencent/mm/plugin/finder/extension/reddot/FinderRedDotNotifier$Result;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            return;
        }
        kr2 kr2Var3 = j9Var.f99558b;
        int i16 = kr2Var3 != null ? kr2Var3.f403373e : 0;
        if (i16 <= 0) {
            View viewFindViewById2 = t40Var.T3().findViewById(R.id.qci);
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(8);
            Collections.reverse(arrayList2);
            ie0.a.d(viewFindViewById2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/viewmodel/component/FinderSelfUIC$initView$15", "onChanged", "(Lcom/tencent/mm/plugin/finder/extension/reddot/FinderRedDotNotifier$Result;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(viewFindViewById2, "com/tencent/mm/plugin/finder/viewmodel/component/FinderSelfUIC$initView$15", "onChanged", "(Lcom/tencent/mm/plugin/finder/extension/reddot/FinderRedDotNotifier$Result;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            return;
        }
        if (t40Var.T3().getVisibility() == 8) {
            View viewT3 = t40Var.T3();
            ArrayList arrayList3 = new ArrayList();
            ThreadLocal threadLocal3 = je0.c.f279565a;
            arrayList3.add(0);
            Collections.reverse(arrayList3);
            ie0.a.d(viewT3, arrayList3.toArray(), "com/tencent/mm/plugin/finder/viewmodel/component/FinderSelfUIC$initView$15", "onChanged", "(Lcom/tencent/mm/plugin/finder/extension/reddot/FinderRedDotNotifier$Result;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewT3.setVisibility(((Integer) arrayList3.get(0)).intValue());
            ie0.a.f(viewT3, "com/tencent/mm/plugin/finder/viewmodel/component/FinderSelfUIC$initView$15", "onChanged", "(Lcom/tencent/mm/plugin/finder/extension/reddot/FinderRedDotNotifier$Result;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        TextView textView = (TextView) t40Var.T3().findViewById(R.id.qci);
        if (textView != null) {
            textView.setVisibility(0);
            textView.setText(com.tencent.mm.plugin.finder.assist.w2.a(i16));
            textView.setBackgroundResource(com.tencent.mm.ui.tools.tb.b(t40Var.getActivity(), i16));
            textView.setTextSize(0, is4.a.f(t40Var.getActivity(), R.dimen.f37437ad3) * is4.a.m(t40Var.getActivity()));
        }
        kr2 kr2VarG0 = ((dz0.w6) bv4.n0.c(dz0.w6.class)).ke().G0("finder_wx_private_msg_entrance");
        com.tencent.mm.plugin.finder.extension.reddot.ra raVarI0 = ((dz0.w6) bv4.n0.c(dz0.w6.class)).ke().I0("finder_wx_private_msg_entrance");
        if (kr2VarG0 == null || raVarI0 == null) {
            return;
        }
        String str2 = raVarI0.field_ctrInfo.f404138h;
        if (str2 == null) {
            str2 = "";
        }
        if (kotlin.jvm.internal.o.b(str2, t40Var.L)) {
            return;
        }
        t40Var.L = str2;
        fk2.q2 q2Var = fk2.q2.f230565a;
        AppCompatActivity context = t40Var.getActivity();
        kotlin.jvm.internal.o.g(context, "context");
        jz jzVar = context instanceof MMFragmentActivity ? (jz) d05.z.f207384a.a(context).a(jz.class) : null;
        fk2.q2.i(q2Var, "4", raVarI0, kr2VarG0, 1, jzVar != null ? jzVar.J3() : null, 0, null, 0, 0, 480, null);
    }
}
