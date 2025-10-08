package com.tencent.mm.plugin.finder.view;

import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.Collections;
import wq4.tf2;

/* loaded from: classes.dex */
public final class f3 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ FinderChooseOriginalView f124178d;

    public f3(FinderChooseOriginalView finderChooseOriginalView) {
        this.f124178d = finderChooseOriginalView;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r15v1 */
    /* JADX WARN: Type inference failed for: r15v2, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r15v3 */
    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ?? r152;
        tf2 tf2Var;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/view/FinderChooseOriginalView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        FinderChooseOriginalView finderChooseOriginalView = this.f124178d;
        w2 w2Var = new w2(finderChooseOriginalView.getContext());
        w2Var.f(R.layout.b4s);
        com.tencent.mm.ui.oj.o0(((TextView) w2Var.f125216f.findViewById(R.id.kmo)).getPaint(), 0.8f);
        View viewFindViewById = w2Var.f125216f.findViewById(R.id.kmp);
        View viewFindViewById2 = w2Var.f125216f.findViewById(R.id.kmn);
        if (finderChooseOriginalView.getFlag() == 1) {
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList2.add(0);
            Collections.reverse(arrayList2);
            r152 = 0;
            ie0.a.d(viewFindViewById, arrayList2.toArray(), "com/tencent/mm/plugin/finder/view/FinderChooseOriginalView$1", "onClick", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/finder/view/FinderChooseOriginalView$1", "onClick", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            ArrayList arrayList3 = new ArrayList();
            arrayList3.add(8);
            Collections.reverse(arrayList3);
            ie0.a.d(viewFindViewById2, arrayList3.toArray(), "com/tencent/mm/plugin/finder/view/FinderChooseOriginalView$1", "onClick", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById2.setVisibility(((Integer) arrayList3.get(0)).intValue());
            ie0.a.f(viewFindViewById2, "com/tencent/mm/plugin/finder/view/FinderChooseOriginalView$1", "onClick", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        } else {
            r152 = 0;
            ArrayList arrayList4 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList4.add(8);
            Collections.reverse(arrayList4);
            ie0.a.d(viewFindViewById, arrayList4.toArray(), "com/tencent/mm/plugin/finder/view/FinderChooseOriginalView$1", "onClick", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById.setVisibility(((Integer) arrayList4.get(0)).intValue());
            ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/finder/view/FinderChooseOriginalView$1", "onClick", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            ArrayList arrayList5 = new ArrayList();
            arrayList5.add(0);
            Collections.reverse(arrayList5);
            ie0.a.d(viewFindViewById2, arrayList5.toArray(), "com/tencent/mm/plugin/finder/view/FinderChooseOriginalView$1", "onClick", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById2.setVisibility(((Integer) arrayList5.get(0)).intValue());
            ie0.a.f(viewFindViewById2, "com/tencent/mm/plugin/finder/view/FinderChooseOriginalView$1", "onClick", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        com.tencent.mm.plugin.finder.assist.m5 m5Var = com.tencent.mm.plugin.finder.assist.m5.f96902a;
        q12.b bVarV2 = k12.a.v2(k12.b.f285577e, r152, 1, null);
        int integer = (bVarV2 == null || (tf2Var = bVarV2.field_originalInfo) == 0) ? 1 : tf2Var.getInteger(r152);
        int i16 = integer < 0 ? r152 : integer;
        ((TextView) w2Var.f125216f.findViewById(R.id.kc9)).setText(finderChooseOriginalView.getContext().getString(R.string.et9, String.valueOf(i16)));
        if (i16 > 0) {
            w2Var.f125216f.findViewById(R.id.kmb).setOnClickListener(new b3(finderChooseOriginalView, w2Var));
        } else {
            w2Var.f125216f.findViewById(R.id.kmb).setClickable(r152);
            ((TextView) w2Var.f125216f.findViewById(R.id.kc_)).setTextColor(finderChooseOriginalView.getContext().getResources().getColor(R.color.BW_70));
        }
        w2Var.f125216f.findViewById(R.id.kmq).setOnClickListener(new c3(finderChooseOriginalView, w2Var));
        w2Var.f125216f.findViewById(R.id.kmm).setOnClickListener(new e3(finderChooseOriginalView, w2Var));
        w2Var.i();
        ie0.a.h(this, "com/tencent/mm/plugin/finder/view/FinderChooseOriginalView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
