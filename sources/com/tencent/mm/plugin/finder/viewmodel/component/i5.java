package com.tencent.mm.plugin.finder.viewmodel.component;

import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.CheckBox;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.ui.FinderCreateContactUI;
import java.util.ArrayList;

/* loaded from: classes9.dex */
public final class i5 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ s5 f126613d;

    public i5(s5 s5Var) {
        this.f126613d = s5Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws Throwable {
        View view2;
        View view3;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/viewmodel/component/FinderBaseCreateAccountHalfScreenUIC$initView$2$3$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        s5 s5Var = this.f126613d;
        com.tencent.mm.ui.widget.dialog.v1 v1Var = s5Var.f127729d;
        CheckBox checkBox = null;
        View viewFindViewById = (v1Var == null || (view3 = v1Var.f198618f) == null) ? null : view3.findViewById(R.id.g4c);
        com.tencent.mm.ui.widget.dialog.v1 v1Var2 = s5Var.f127729d;
        if (v1Var2 != null && (view2 = v1Var2.f198618f) != null) {
            checkBox = (CheckBox) view2.findViewById(R.id.g4b);
        }
        if (checkBox != null && checkBox.isChecked()) {
            String strQ = com.tencent.mm.vfs.w6.q(s5.f127727g);
            int iL = (int) com.tencent.mm.vfs.w6.l(s5.f127727g);
            String strA = FinderCreateContactUI.f120842x1.a(strQ, iL);
            String str = (String) FinderCreateContactUI.K1.get(strA);
            if ((strA.length() == 0) || str == null) {
                kotlin.jvm.internal.o.d(strQ);
                bv4.m mVarC = bv4.n0.c(ap.i.class);
                kotlin.jvm.internal.o.f(mVarC, "getService(...)");
                ap.i iVar = (ap.i) mVarC;
                String str2 = s5.f127727g;
                androidx.lifecycle.y fragment = s5Var.getFragment();
                if (fragment == null) {
                    fragment = s5Var.getActivity();
                }
                ap.m0.g(iVar, str2, 1, strQ, iL, fragment, new m5(s5Var), new o5(s5Var));
            } else {
                s5Var.M3(str);
            }
            qp2.f fVar = s5Var.f127730e;
            if (fVar != null) {
                fVar.b();
            }
            qp2.f fVarA = qp2.c.a(qp2.f.f338740d, s5Var.getContext(), s5Var.getContext().getString(R.string.yb), 500L, null, 8, null);
            s5Var.f127730e = fVarA;
            fVarA.a();
        } else {
            Animation animationLoadAnimation = AnimationUtils.loadAnimation(s5Var.getContext(), R.anim.y);
            if (viewFindViewById != null) {
                viewFindViewById.startAnimation(animationLoadAnimation);
            }
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/viewmodel/component/FinderBaseCreateAccountHalfScreenUIC$initView$2$3$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
