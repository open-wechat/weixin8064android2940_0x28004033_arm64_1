package com.tencent.mm.plugin.finder.live.plugin;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.R;
import java.util.ArrayList;
import wq4.oz5;

/* loaded from: classes.dex */
public final class t10 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ v10 f108342d;

    /* renamed from: e */
    public final /* synthetic */ ViewGroup f108343e;

    public t10(v10 v10Var, ViewGroup viewGroup) {
        this.f108342d = v10Var;
        this.f108343e = viewGroup;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        String string;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/plugin/FinderLiveOptionPanelPlugin$6", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        v10 v10Var = this.f108342d;
        oz5 oz5Var = ((zd2.v0) v10Var.P0(zd2.v0.class)).M;
        boolean z16 = oz5Var != null && oz5Var.getInteger(3) == 1;
        ViewGroup viewGroup = this.f108343e;
        if (!z16) {
            y62.to toVar = (y62.to) v10Var.T0(y62.to.class);
            if (toVar != null && toVar.T3()) {
                tw4.u7.m(viewGroup.getContext(), viewGroup.getContext().getResources().getString(R.string.nos));
                ie0.a.h(this, "com/tencent/mm/plugin/finder/live/plugin/FinderLiveOptionPanelPlugin$6", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
                return;
            } else {
                v10 v10Var2 = this.f108342d;
                ld2.u.n(v10Var2, null, null, new s10(viewGroup, v10Var2, null), 3, null);
                v10Var.s1();
                ie0.a.h(this, "com/tencent/mm/plugin/finder/live/plugin/FinderLiveOptionPanelPlugin$6", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
                return;
            }
        }
        oz5 oz5Var2 = ((zd2.v0) v10Var.P0(zd2.v0.class)).M;
        if (oz5Var2 != null && (string = oz5Var2.getString(4)) != null) {
            String str = string.length() == 0 ? string : null;
            if (str != null) {
                Context context = viewGroup.getContext();
                int i16 = com.tencent.mm.ui.widget.dialog.c4.f198366n;
                com.tencent.mm.ui.widget.dialog.b4 b4Var = new com.tencent.mm.ui.widget.dialog.b4(context);
                b4Var.f198353c = str;
                b4Var.c();
            }
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/plugin/FinderLiveOptionPanelPlugin$6", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
