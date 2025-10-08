package com.tencent.mm.plugin.finder.live.widget;

import android.view.View;
import java.util.ArrayList;
import org.json.JSONException;

/* loaded from: classes3.dex */
public final class bo implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ co f111351d;

    public bo(co coVar) {
        this.f111351d = coVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/widget/FinderLiveMultiStreamBtnWidget$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        ec2.r.b(ec2.r.f220444a, 3, null, null, 6, null);
        co coVar = this.f111351d;
        ((zd2.x6) coVar.f111465e.P0(zd2.x6.class)).f444332f.postValue(Boolean.TRUE);
        xc2.e.b(xc2.e.f422337a, coVar.f111467g, false, false, 6, null);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/widget/FinderLiveMultiStreamBtnWidget$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
