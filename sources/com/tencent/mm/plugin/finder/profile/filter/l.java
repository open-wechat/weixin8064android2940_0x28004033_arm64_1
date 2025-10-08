package com.tencent.mm.plugin.finder.profile.filter;

import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;
import java.util.ArrayList;
import org.json.JSONException;

/* loaded from: classes2.dex */
public final class l implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderTopicFilterView f116452d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ TextView f116453e;

    public l(FinderTopicFilterView finderTopicFilterView, TextView textView) {
        this.f116452d = finderTopicFilterView;
        this.f116453e = textView;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/profile/filter/FinderTopicFilterView$refreshArrow$1$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        FinderTopicFilterView finderTopicFilterView = this.f116452d;
        finderTopicFilterView.setFold(!finderTopicFilterView.isFold);
        boolean z16 = finderTopicFilterView.isFold;
        TextView textView = this.f116453e;
        if (z16) {
            textView.setText(finderTopicFilterView.getContext().getString(R.string.f0i));
        } else {
            textView.setText(finderTopicFilterView.getContext().getString(R.string.f0j));
        }
        FinderTopicFilterView.b(finderTopicFilterView, finderTopicFilterView.isFold);
        FinderTopicFilterView.a(finderTopicFilterView, true, finderTopicFilterView.isFold);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/profile/filter/FinderTopicFilterView$refreshArrow$1$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
