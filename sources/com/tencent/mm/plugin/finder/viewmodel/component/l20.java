package com.tencent.mm.plugin.finder.viewmodel.component;

import android.content.Intent;
import android.view.View;
import com.tencent.mm.plugin.finder.feed.ui.FinderSelfAggregationUI;
import java.util.ArrayList;
import org.json.JSONException;

/* loaded from: classes.dex */
public final class l20 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ t40 f126972d;

    public l20(t40 t40Var) {
        this.f126972d = t40Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/viewmodel/component/FinderSelfUIC$initMergeView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        t40 t40Var = this.f126972d;
        t40Var.getClass();
        Intent intent = new Intent();
        fz.e(jz.f126821y1, t40Var.getActivity(), intent, 0L, null, 0, 0, false, 0, 252, null);
        intent.setClass(t40Var.getActivity(), FinderSelfAggregationUI.class);
        t40Var.getActivity().startActivityForResult(intent, 3);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/viewmodel/component/FinderSelfUIC$initMergeView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
