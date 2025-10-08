package com.tencent.mm.plugin.finder.convert;

import android.content.res.Resources;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* loaded from: classes2.dex */
public final class tm extends mj {

    /* renamed from: r, reason: collision with root package name */
    public final boolean f98927r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tm(int i16, ql2.b itemViewConfig, boolean z16) {
        super(i16, itemViewConfig, null, null, 12, null);
        kotlin.jvm.internal.o.g(itemViewConfig, "itemViewConfig");
        this.f98927r = z16;
    }

    @Override // com.tencent.mm.plugin.finder.convert.mj, c75.r
    /* renamed from: q */
    public void h(c75.s0 holder, BaseFinderFeed item, int i16, int i17, boolean z16, List list) throws Resources.NotFoundException {
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(item, "item");
        super.h(holder, item, i16, i17, z16, list);
        if (this.f98927r) {
            x(holder, item);
        }
        View viewN = holder.n(R.id.f41390fs4);
        if (viewN != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(viewN, arrayList.toArray(), "com/tencent/mm/plugin/finder/convert/FinderMemberFeedVideoRoundCornerConvert", "onBindViewHolder", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/model/BaseFinderFeed;IIZLjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewN.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewN, "com/tencent/mm/plugin/finder/convert/FinderMemberFeedVideoRoundCornerConvert", "onBindViewHolder", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/model/BaseFinderFeed;IIZLjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        y(holder, item);
        ri.w(this, holder, item, 0.0f, 4, null);
    }

    @Override // com.tencent.mm.plugin.finder.convert.ri
    public void t(c75.s0 holder, BaseFinderFeed item) {
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(item, "item");
        if (this.f98927r) {
            return;
        }
        super.t(holder, item);
    }

    @Override // com.tencent.mm.plugin.finder.convert.ri
    public void u(c75.s0 holder, BaseFinderFeed item) {
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(item, "item");
        super.u(holder, item);
        ri.w(this, holder, item, 0.0f, 4, null);
    }
}
