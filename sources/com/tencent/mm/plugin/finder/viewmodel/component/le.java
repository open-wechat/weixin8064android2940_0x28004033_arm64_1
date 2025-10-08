package com.tencent.mm.plugin.finder.viewmodel.component;

import android.view.View;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.Collections;
import wq4.hf2;

/* loaded from: classes.dex */
public final class le implements androidx.lifecycle.k0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ TextView f127016d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ me f127017e;

    public le(TextView textView, me meVar) {
        this.f127016d = textView;
        this.f127017e = meVar;
    }

    @Override // androidx.lifecycle.k0
    public void onChanged(Object obj) {
        hf2 hf2Var = (hf2) obj;
        if (hf2Var.getInteger(1) == 1) {
            String string = hf2Var.getString(0);
            if (string == null) {
                string = "";
            }
            this.f127016d.setText(string);
            View view = this.f127017e.f127104d;
            if (view != null) {
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(0);
                Collections.reverse(arrayList);
                ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/viewmodel/component/FinderFeedRecommendUIC$refreshStarRecommendLayout$1", "onChanged", "(Lcom/tencent/mm/protocal/protobuf/FinderObjectWordingInfo;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(view, "com/tencent/mm/plugin/finder/viewmodel/component/FinderFeedRecommendUIC$refreshStarRecommendLayout$1", "onChanged", "(Lcom/tencent/mm/protocal/protobuf/FinderObjectWordingInfo;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            com.tencent.mm.sdk.platformtools.m2.j("FinderFeedRecommendUIC", "recommendReason: " + ((Object) string), null);
        }
    }
}
