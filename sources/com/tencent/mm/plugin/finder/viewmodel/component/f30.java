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
import wq4.lk2;

/* loaded from: classes2.dex */
public final class f30 extends com.tencent.mm.plugin.finder.extension.reddot.za {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ t40 f126286d;

    public f30(t40 t40Var) {
        this.f126286d = t40Var;
    }

    @Override // com.tencent.mm.plugin.finder.extension.reddot.za
    public void a(com.tencent.mm.plugin.finder.extension.reddot.j9 j9Var) throws JSONException {
        String str;
        String str2;
        lk2 lk2Var;
        t40 t40Var = this.f126286d;
        View viewFindViewById = t40Var.findViewById(R.id.cmn);
        View viewFindViewById2 = t40Var.findViewById(R.id.cmi);
        TextView textView = (TextView) t40Var.findViewById(R.id.cmm);
        StringBuilder sb6 = new StringBuilder("finderCreatorEntrance, reddot show:");
        sb6.append(j9Var != null ? Boolean.valueOf(j9Var.f99557a) : null);
        com.tencent.mm.sdk.platformtools.m2.j("Finder.SelfUIC", sb6.toString(), null);
        if (!(j9Var != null && j9Var.f99557a)) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(4);
            Collections.reverse(arrayList);
            ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/finder/viewmodel/component/FinderSelfUIC$initView$21", "onRedDotChanged", "(Lcom/tencent/mm/plugin/finder/extension/reddot/FinderRedDotNotifier$Result;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/finder/viewmodel/component/FinderSelfUIC$initView$21", "onRedDotChanged", "(Lcom/tencent/mm/plugin/finder/extension/reddot/FinderRedDotNotifier$Result;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(8);
            Collections.reverse(arrayList2);
            ie0.a.d(viewFindViewById2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/viewmodel/component/FinderSelfUIC$initView$21", "onRedDotChanged", "(Lcom/tencent/mm/plugin/finder/extension/reddot/FinderRedDotNotifier$Result;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(viewFindViewById2, "com/tencent/mm/plugin/finder/viewmodel/component/FinderSelfUIC$initView$21", "onRedDotChanged", "(Lcom/tencent/mm/plugin/finder/extension/reddot/FinderRedDotNotifier$Result;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            t40Var.c4();
            return;
        }
        ArrayList arrayList3 = new ArrayList();
        ThreadLocal threadLocal2 = je0.c.f279565a;
        arrayList3.add(0);
        Collections.reverse(arrayList3);
        ie0.a.d(viewFindViewById, arrayList3.toArray(), "com/tencent/mm/plugin/finder/viewmodel/component/FinderSelfUIC$initView$21", "onRedDotChanged", "(Lcom/tencent/mm/plugin/finder/extension/reddot/FinderRedDotNotifier$Result;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewFindViewById.setVisibility(((Integer) arrayList3.get(0)).intValue());
        ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/finder/viewmodel/component/FinderSelfUIC$initView$21", "onRedDotChanged", "(Lcom/tencent/mm/plugin/finder/extension/reddot/FinderRedDotNotifier$Result;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        kr2 kr2VarG0 = ((dz0.w6) bv4.n0.c(dz0.w6.class)).ke().G0("CreatorCenter");
        com.tencent.mm.plugin.finder.extension.reddot.ra raVarI0 = ((dz0.w6) bv4.n0.c(dz0.w6.class)).ke().I0("CreatorCenter");
        if (raVarI0 == null || (lk2Var = raVarI0.field_ctrInfo) == null || (str = lk2Var.f404138h) == null) {
            str = "";
        }
        if (!kotlin.jvm.internal.o.b(str, t40Var.N)) {
            t40Var.getClass();
            t40Var.N = str;
            if (raVarI0 != null && kr2VarG0 != null) {
                fk2.q2 q2Var = fk2.q2.f230565a;
                AppCompatActivity context = t40Var.getActivity();
                kotlin.jvm.internal.o.g(context, "context");
                jz jzVar = context instanceof MMFragmentActivity ? (jz) d05.z.f207384a.a(context).a(jz.class) : null;
                fk2.q2.i(q2Var, "4", raVarI0, kr2VarG0, 1, jzVar != null ? jzVar.J3() : null, 0, null, 0, 0, 480, null);
            }
        }
        StringBuilder sb7 = new StringBuilder("finderCreatorEntrance, showtype:");
        sb7.append(kr2VarG0 != null ? Integer.valueOf(kr2VarG0.f403372d) : null);
        sb7.append(",title:");
        sb7.append(kr2VarG0 != null ? kr2VarG0.f403374f : null);
        com.tencent.mm.sdk.platformtools.m2.j("Finder.SelfUIC", sb7.toString(), null);
        Integer numValueOf = kr2VarG0 != null ? Integer.valueOf(kr2VarG0.f403372d) : null;
        if (numValueOf != null && numValueOf.intValue() == 1) {
            textView.setVisibility(8);
            ArrayList arrayList4 = new ArrayList();
            arrayList4.add(0);
            Collections.reverse(arrayList4);
            ie0.a.d(viewFindViewById2, arrayList4.toArray(), "com/tencent/mm/plugin/finder/viewmodel/component/FinderSelfUIC$initView$21", "onRedDotChanged", "(Lcom/tencent/mm/plugin/finder/extension/reddot/FinderRedDotNotifier$Result;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById2.setVisibility(((Integer) arrayList4.get(0)).intValue());
            ie0.a.f(viewFindViewById2, "com/tencent/mm/plugin/finder/viewmodel/component/FinderSelfUIC$initView$21", "onRedDotChanged", "(Lcom/tencent/mm/plugin/finder/extension/reddot/FinderRedDotNotifier$Result;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        } else if (numValueOf != null && numValueOf.intValue() == 17) {
            textView.setVisibility(0);
            ArrayList arrayList5 = new ArrayList();
            arrayList5.add(8);
            Collections.reverse(arrayList5);
            ie0.a.d(viewFindViewById2, arrayList5.toArray(), "com/tencent/mm/plugin/finder/viewmodel/component/FinderSelfUIC$initView$21", "onRedDotChanged", "(Lcom/tencent/mm/plugin/finder/extension/reddot/FinderRedDotNotifier$Result;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById2.setVisibility(((Integer) arrayList5.get(0)).intValue());
            ie0.a.f(viewFindViewById2, "com/tencent/mm/plugin/finder/viewmodel/component/FinderSelfUIC$initView$21", "onRedDotChanged", "(Lcom/tencent/mm/plugin/finder/extension/reddot/FinderRedDotNotifier$Result;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            String str3 = kr2VarG0.f403374f;
            if (str3 == null) {
                str3 = "";
            }
            textView.setText(str3);
        } else if (numValueOf != null && numValueOf.intValue() == 3) {
            textView.setVisibility(0);
            ArrayList arrayList6 = new ArrayList();
            arrayList6.add(0);
            Collections.reverse(arrayList6);
            ie0.a.d(viewFindViewById2, arrayList6.toArray(), "com/tencent/mm/plugin/finder/viewmodel/component/FinderSelfUIC$initView$21", "onRedDotChanged", "(Lcom/tencent/mm/plugin/finder/extension/reddot/FinderRedDotNotifier$Result;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById2.setVisibility(((Integer) arrayList6.get(0)).intValue());
            ie0.a.f(viewFindViewById2, "com/tencent/mm/plugin/finder/viewmodel/component/FinderSelfUIC$initView$21", "onRedDotChanged", "(Lcom/tencent/mm/plugin/finder/extension/reddot/FinderRedDotNotifier$Result;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            String str4 = kr2VarG0.f403374f;
            if (str4 == null) {
                str4 = "";
            }
            textView.setText(str4);
        } else {
            textView.setVisibility(8);
            ArrayList arrayList7 = new ArrayList();
            arrayList7.add(8);
            Collections.reverse(arrayList7);
            ie0.a.d(viewFindViewById2, arrayList7.toArray(), "com/tencent/mm/plugin/finder/viewmodel/component/FinderSelfUIC$initView$21", "onRedDotChanged", "(Lcom/tencent/mm/plugin/finder/extension/reddot/FinderRedDotNotifier$Result;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById2.setVisibility(((Integer) arrayList7.get(0)).intValue());
            ie0.a.f(viewFindViewById2, "com/tencent/mm/plugin/finder/viewmodel/component/FinderSelfUIC$initView$21", "onRedDotChanged", "(Lcom/tencent/mm/plugin/finder/extension/reddot/FinderRedDotNotifier$Result;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            if (kr2VarG0 == null || (str2 = kr2VarG0.f403374f) == null) {
                str2 = "";
            }
            textView.setText(str2);
        }
        if (raVarI0 != null) {
            pp2.z8.Q0(((dz0.w6) bv4.n0.c(dz0.w6.class)).ke(), raVarI0, "CreatorCenter", nt0.kc.c(), false, 8, null);
        }
    }
}
