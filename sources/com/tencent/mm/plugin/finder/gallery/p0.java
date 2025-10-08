package com.tencent.mm.plugin.finder.gallery;

import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.convert.ee;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.ui.MMActivity;
import com.tencent.neattextview.textview.view.NeatTextView;
import dz0.d2;
import dz0.pa;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import sf2.c1;

/* loaded from: classes2.dex */
public final class p0 extends ee {
    public final /* synthetic */ r0 Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p0(r0 r0Var, boolean z16, int i16) {
        super(r0Var, z16, i16, false, 8, null);
        this.Z = r0Var;
    }

    @Override // com.tencent.mm.plugin.finder.convert.ee, c75.r
    /* renamed from: I1 */
    public void h(c75.s0 holder, c1 item, int i16, int i17, boolean z16, List list) throws Exception {
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(item, "item");
        super.h(holder, item, i16, i17, z16, list);
        u0.f105578a.a(holder);
        String strLc = ((d2) ((pa) bv4.n0.c(pa.class))).lc(item.getFeedObject().getDescription());
        NeatTextView neatTextView = (NeatTextView) holder.n(R.id.f43463o45);
        x90.x xVar = (x90.x) bv4.n0.c(x90.x.class);
        MMActivity mMActivity = this.Z.f101370d;
        float dimension = holder.f20431e.getResources().getDimension(R.dimen.f36662gz);
        ((w90.e) xVar).getClass();
        neatTextView.b(com.tencent.mm.pluginsdk.ui.span.a0.j(mMActivity, strLc, dimension));
        View viewN = holder.n(R.id.eeb);
        if (viewN != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(viewN, arrayList.toArray(), "com/tencent/mm/plugin/finder/gallery/FinderGalleryTimelineContract$Presenter$buildItemCoverts$1$getItemConvert$2", "onBindViewHolder", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/model/FinderFeedImage;IIZLjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewN.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewN, "com/tencent/mm/plugin/finder/gallery/FinderGalleryTimelineContract$Presenter$buildItemCoverts$1$getItemConvert$2", "onBindViewHolder", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/model/FinderFeedImage;IIZLjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        View viewN2 = holder.n(R.id.eec);
        if (viewN2 != null) {
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(8);
            Collections.reverse(arrayList2);
            ie0.a.d(viewN2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/gallery/FinderGalleryTimelineContract$Presenter$buildItemCoverts$1$getItemConvert$2", "onBindViewHolder", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/model/FinderFeedImage;IIZLjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewN2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(viewN2, "com/tencent/mm/plugin/finder/gallery/FinderGalleryTimelineContract$Presenter$buildItemCoverts$1$getItemConvert$2", "onBindViewHolder", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/model/FinderFeedImage;IIZLjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        t(holder);
    }

    @Override // com.tencent.mm.plugin.finder.convert.od
    public void L0(c75.s0 holder, BaseFinderFeed baseFinderFeed) {
        c1 item = (c1) baseFinderFeed;
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(item, "item");
    }

    @Override // com.tencent.mm.plugin.finder.convert.od
    public void M0(c75.s0 holder) {
        kotlin.jvm.internal.o.g(holder, "holder");
        ((TextView) holder.n(R.id.f41976i44)).setVisibility(8);
    }

    @Override // com.tencent.mm.plugin.finder.convert.od
    public void P0(c75.s0 holder) {
        kotlin.jvm.internal.o.g(holder, "holder");
        ((TextView) holder.n(R.id.ggt)).setVisibility(8);
    }

    @Override // com.tencent.mm.plugin.finder.convert.od
    public boolean c0() {
        return true;
    }

    @Override // com.tencent.mm.plugin.finder.convert.od
    public void i0(c75.s0 holder, int i16, int i17, int i18) {
        kotlin.jvm.internal.o.g(holder, "holder");
    }

    @Override // com.tencent.mm.plugin.finder.convert.od
    public void r0(c75.s0 holder) {
        kotlin.jvm.internal.o.g(holder, "holder");
    }
}
