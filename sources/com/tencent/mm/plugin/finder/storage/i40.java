package com.tencent.mm.plugin.finder.storage;

import android.content.res.Resources;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewOutlineProvider;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;

/* loaded from: classes2.dex */
public final class i40 extends com.tencent.mm.plugin.finder.convert.mj {

    /* renamed from: r, reason: collision with root package name */
    public final boolean f119801r;

    /* renamed from: s, reason: collision with root package name */
    public final int f119802s;

    /* renamed from: t, reason: collision with root package name */
    public final int f119803t;

    /* renamed from: u, reason: collision with root package name */
    public final ViewOutlineProvider f119804u;

    public i40(boolean z16, int i16, int i17) {
        ql2.b bVar = new ql2.b();
        bVar.f338000a = false;
        super(0, bVar, null, null, 13, null);
        this.f119801r = z16;
        this.f119802s = i16;
        this.f119803t = i17;
        new HashMap();
        this.f119804u = new h40();
    }

    @Override // com.tencent.mm.plugin.finder.convert.ri, c75.r
    public int e() {
        return R.layout.aic;
    }

    @Override // com.tencent.mm.plugin.finder.convert.mj, c75.r
    /* renamed from: q */
    public void h(c75.s0 holder, BaseFinderFeed item, int i16, int i17, boolean z16, List list) throws Resources.NotFoundException {
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(item, "item");
        super.h(holder, item, i16, i17, z16, list);
        ImageView imageView = (ImageView) holder.n(R.id.f43475o70);
        ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
        int i18 = this.f119802s;
        layoutParams.width = i18;
        layoutParams.height = this.f119803t;
        imageView.setLayoutParams(layoutParams);
        imageView.setClipToOutline(true);
        imageView.setOutlineProvider(this.f119804u);
        View viewN = holder.n(R.id.e_e);
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(viewN, arrayList.toArray(), "com/tencent/mm/plugin/finder/storage/FinderMemberPreviewVideoConfig$FinderFeedPreviewVideoConvert", "onBindViewHolder", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/model/BaseFinderFeed;IIZLjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewN.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(viewN, "com/tencent/mm/plugin/finder/storage/FinderMemberPreviewVideoConfig$FinderFeedPreviewVideoConvert", "onBindViewHolder", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/model/BaseFinderFeed;IIZLjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View viewN2 = holder.n(R.id.fuv);
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(8);
        Collections.reverse(arrayList2);
        ie0.a.d(viewN2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/storage/FinderMemberPreviewVideoConfig$FinderFeedPreviewVideoConvert", "onBindViewHolder", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/model/BaseFinderFeed;IIZLjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewN2.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(viewN2, "com/tencent/mm/plugin/finder/storage/FinderMemberPreviewVideoConfig$FinderFeedPreviewVideoConvert", "onBindViewHolder", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/model/BaseFinderFeed;IIZLjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View viewN3 = holder.n(R.id.f40027a85);
        ArrayList arrayList3 = new ArrayList();
        arrayList3.add(8);
        Collections.reverse(arrayList3);
        ie0.a.d(viewN3, arrayList3.toArray(), "com/tencent/mm/plugin/finder/storage/FinderMemberPreviewVideoConfig$FinderFeedPreviewVideoConvert", "onBindViewHolder", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/model/BaseFinderFeed;IIZLjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewN3.setVisibility(((Integer) arrayList3.get(0)).intValue());
        ie0.a.f(viewN3, "com/tencent/mm/plugin/finder/storage/FinderMemberPreviewVideoConfig$FinderFeedPreviewVideoConvert", "onBindViewHolder", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/model/BaseFinderFeed;IIZLjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View viewN4 = holder.n(R.id.f41390fs4);
        ViewGroup.LayoutParams layoutParams2 = viewN4.getLayoutParams();
        layoutParams2.width = i18;
        viewN4.setLayoutParams(layoutParams2);
        y(holder, item);
        com.tencent.mm.plugin.finder.convert.ri.w(this, holder, item, 0.0f, 4, null);
        TextView textView = (TextView) holder.n(R.id.l1s);
        if (textView != null) {
            textView.setPadding(0, 0, 0, 0);
        }
        if (com.tencent.mm.ui.oj.C()) {
            holder.n(R.id.f41390fs4).setBackgroundColor(com.tencent.mm.sdk.platformtools.a3.a(R.color.f35332c));
        }
    }

    @Override // com.tencent.mm.plugin.finder.convert.ri
    public void s(c75.s0 holder, BaseFinderFeed item) {
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(item, "item");
        super.s(holder, item);
        TextView textView = (TextView) holder.n(R.id.ebv);
        ViewGroup.LayoutParams layoutParams = textView != null ? textView.getLayoutParams() : null;
        ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
        if (marginLayoutParams == null) {
            return;
        }
        marginLayoutParams.leftMargin = 0;
    }

    @Override // com.tencent.mm.plugin.finder.convert.ri
    public void t(c75.s0 holder, BaseFinderFeed item) {
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(item, "item");
        if (!this.f119801r) {
            super.t(holder, item);
            return;
        }
        TextView textView = (TextView) holder.n(R.id.i1g);
        ImageView imageView = (ImageView) holder.n(R.id.i1n);
        textView.setVisibility(8);
        imageView.setVisibility(8);
    }
}
