package com.tencent.mm.plugin.finder.activity.poi.uic;

import android.content.res.Resources;
import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.view.HardTouchableLayout;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class o0 implements View.OnLongClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ u0 f96269d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ TextView f96270e;

    public o0(u0 u0Var, TextView textView) {
        this.f96269d = u0Var;
        this.f96270e = textView;
    }

    @Override // android.view.View.OnLongClickListener
    public final boolean onLongClick(View view) throws Resources.NotFoundException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/activity/poi/uic/FinderPoiHeaderUIC$updatePoiBasicInfo$1$5", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z", this, array);
        u0 u0Var = this.f96269d;
        o55.r rVar = new o55.r(u0Var.getContext(), view);
        rVar.f316747u = new l0(u0Var);
        rVar.f316750x = new m0(u0Var, this.f96270e);
        rVar.L = new n0(view, u0Var);
        view.setBackgroundColor(u0Var.getContext().getResources().getColor(R.color.BW_0_Alpha_0_0_5));
        int i16 = HardTouchableLayout.f199991q;
        boolean zN = rVar.n(HardTouchableLayout.f199991q, HardTouchableLayout.f199992r);
        ie0.a.i(zN, this, "com/tencent/mm/plugin/finder/activity/poi/uic/FinderPoiHeaderUIC$updatePoiBasicInfo$1$5", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z");
        return zN;
    }
}
