package com.tencent.mm.plugin.appbrand.widget.recent;

import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.h3;
import com.tencent.mm.R;
import com.tencent.mm.plugin.appbrand.appusage.LocalUsageInfo;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.ad;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes8.dex */
public class j1 extends androidx.recyclerview.widget.c2 {

    /* renamed from: d */
    public final /* synthetic */ BaseAppBrandRecentView f86728d;

    public j1(BaseAppBrandRecentView baseAppBrandRecentView, h1 h1Var) {
        this.f86728d = baseAppBrandRecentView;
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemCount() {
        BaseAppBrandRecentView baseAppBrandRecentView = this.f86728d;
        int size = baseAppBrandRecentView.Y1.size();
        int completelyCountPerPage = baseAppBrandRecentView.getCompletelyCountPerPage();
        if (baseAppBrandRecentView.getCustomItemCount() == 1) {
            size--;
        }
        if (size > baseAppBrandRecentView.getShowCount()) {
            size = baseAppBrandRecentView.getShowCount();
        }
        if (baseAppBrandRecentView.getCustomItemCount() == 1) {
            int i16 = size % completelyCountPerPage;
            return (i16 == 0 ? size + 1 : size + ((completelyCountPerPage + 1) - i16)) + baseAppBrandRecentView.getCustomItemCount();
        }
        int i17 = size % completelyCountPerPage;
        return i17 != 0 ? size + (completelyCountPerPage - i17) : size;
    }

    @Override // androidx.recyclerview.widget.c2
    public void onBindViewHolder(h3 h3Var, int i16) {
        m1 m1Var = (m1) h3Var;
        m1Var.f86741h.setVisibility(8);
        ImageView imageView = m1Var.f86742i;
        if (imageView != null) {
            imageView.setVisibility(8);
        }
        BaseAppBrandRecentView baseAppBrandRecentView = this.f86728d;
        if (i16 >= ((ArrayList) baseAppBrandRecentView.Y1).size() || i16 - baseAppBrandRecentView.getCustomItemCount() > baseAppBrandRecentView.getShowCount()) {
            View view = m1Var.f86740g;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(4);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/appbrand/widget/recent/BaseAppBrandRecentView$AppBrandPreviewAdapter", "onBindViewHolder", "(Lcom/tencent/mm/plugin/appbrand/widget/recent/BaseAppBrandRecentView$RecentViewHolder;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/appbrand/widget/recent/BaseAppBrandRecentView$AppBrandPreviewAdapter", "onBindViewHolder", "(Lcom/tencent/mm/plugin/appbrand/widget/recent/BaseAppBrandRecentView$RecentViewHolder;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            baseAppBrandRecentView.i1(m1Var, null, i16);
            return;
        }
        View view2 = m1Var.f86740g;
        ArrayList arrayList2 = new ArrayList();
        ThreadLocal threadLocal2 = je0.c.f279565a;
        arrayList2.add(0);
        Collections.reverse(arrayList2);
        ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/appbrand/widget/recent/BaseAppBrandRecentView$AppBrandPreviewAdapter", "onBindViewHolder", "(Lcom/tencent/mm/plugin/appbrand/widget/recent/BaseAppBrandRecentView$RecentViewHolder;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(view2, "com/tencent/mm/plugin/appbrand/widget/recent/BaseAppBrandRecentView$AppBrandPreviewAdapter", "onBindViewHolder", "(Lcom/tencent/mm/plugin/appbrand/widget/recent/BaseAppBrandRecentView$RecentViewHolder;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        x xVar = (x) ((ArrayList) baseAppBrandRecentView.Y1).get(i16);
        if (xVar != null) {
            m1Var.f86740g.setTag(xVar);
        }
        LocalUsageInfo localUsageInfo = xVar.f86806a;
        if (localUsageInfo != null && !x8.K0(com.tencent.mm.plugin.appbrand.appcache.p.a(localUsageInfo.f71956f))) {
            TextView textView = m1Var.f86741h;
            textView.setVisibility(0);
            textView.setText(com.tencent.mm.plugin.appbrand.appcache.p.a(localUsageInfo.f71956f));
        } else if (imageView != null && localUsageInfo != null && localUsageInfo.f71965r) {
            imageView.setVisibility(0);
            imageView.setImageResource(R.raw.ok_icon);
        }
        baseAppBrandRecentView.i1(m1Var, xVar, i16);
    }

    @Override // androidx.recyclerview.widget.c2
    public h3 onCreateViewHolder(ViewGroup viewGroup, int i16) {
        BaseAppBrandRecentView baseAppBrandRecentView = this.f86728d;
        return new m1(baseAppBrandRecentView, ad.b(baseAppBrandRecentView.W1).inflate(baseAppBrandRecentView.getLayoutId(), viewGroup, false));
    }
}
