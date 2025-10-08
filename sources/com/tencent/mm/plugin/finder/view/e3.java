package com.tencent.mm.plugin.finder.view;

import android.view.View;
import com.tencent.mm.R;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class e3 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderChooseOriginalView f124098d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ w2 f124099e;

    public e3(FinderChooseOriginalView finderChooseOriginalView, w2 w2Var) {
        this.f124098d = finderChooseOriginalView;
        this.f124099e = w2Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/view/FinderChooseOriginalView$1$1$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        w2 w2Var = new w2(this.f124098d.getContext());
        w2Var.f(R.layout.b4q);
        w2Var.f125216f.findViewById(R.id.f40425bz1).setOnClickListener(new d3(w2Var));
        w2Var.i();
        this.f124099e.h();
        ie0.a.h(this, "com/tencent/mm/plugin/finder/view/FinderChooseOriginalView$1$1$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
