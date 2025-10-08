package com.tencent.mm.plugin.nearby.ui;

import android.view.View;
import com.tencent.mm.R;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public class e1 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ NearbySayHiListUI f143308d;

    public e1(NearbySayHiListUI nearbySayHiListUI) {
        this.f143308d = nearbySayHiListUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/nearby/ui/NearbySayHiListUI$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        sb3.f fVar = new sb3.f(2, 0.0f, 0.0f, 0, 0, "", "");
        NearbySayHiListUI nearbySayHiListUI = this.f143308d;
        nearbySayHiListUI.f143291p = fVar;
        rg0.j1.d().g(nearbySayHiListUI.f143291p);
        nearbySayHiListUI.f143290o = tw4.e1.P(nearbySayHiListUI.getContext(), nearbySayHiListUI.getString(R.string.f46545yv), nearbySayHiListUI.getString(R.string.h5z), true, true, new d1(this));
        com.tencent.mm.plugin.report.service.g0.INSTANCE.kvStat(11429, "0");
        ie0.a.h(this, "com/tencent/mm/plugin/nearby/ui/NearbySayHiListUI$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
