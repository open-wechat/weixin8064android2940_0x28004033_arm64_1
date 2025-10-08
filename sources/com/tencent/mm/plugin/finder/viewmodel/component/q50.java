package com.tencent.mm.plugin.finder.viewmodel.component;

import android.view.View;
import java.util.ArrayList;
import org.json.JSONException;

/* loaded from: classes2.dex */
public final class q50 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderSpeedControlUIC f127481d;

    public q50(FinderSpeedControlUIC finderSpeedControlUIC) {
        this.f127481d = finderSpeedControlUIC;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/viewmodel/component/FinderSpeedControlUIC$showSpeedControlArea$6", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        FinderSpeedControlUIC.M3(this.f127481d, false, false, 0.0f, 7, null);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/viewmodel/component/FinderSpeedControlUIC$showSpeedControlArea$6", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
