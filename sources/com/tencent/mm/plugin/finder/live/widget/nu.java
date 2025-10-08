package com.tencent.mm.plugin.finder.live.widget;

import android.view.View;
import java.util.ArrayList;
import org.json.JSONException;
import wq4.sq1;

/* loaded from: classes9.dex */
public final class nu implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ wu f112634d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ sq1 f112635e;

    public nu(wu wuVar, sq1 sq1Var) {
        this.f112634d = wuVar;
        this.f112635e = sq1Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/widget/FinderLiveRequestSingingSongWidget$populateSong$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        wu wuVar = this.f112634d;
        wuVar.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveRequestSingingSongWidget", "show tune panel", null);
        g72.a aVar = (g72.a) wuVar.f113561b.controller(g72.a.class);
        if (aVar != null) {
            aVar.O3(1);
        }
        wuVar.e(2, od2.f9.f318156e, 1, this.f112635e.f410100o.f412736d);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/widget/FinderLiveRequestSingingSongWidget$populateSong$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
