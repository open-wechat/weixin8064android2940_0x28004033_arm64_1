package com.tencent.mm.plugin.finder.convert;

import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import wq4.io2;

/* loaded from: classes.dex */
public final class hp extends c75.r {

    /* renamed from: e, reason: collision with root package name */
    public final boolean f97965e;

    public hp(boolean z16) {
        this.f97965e = z16;
    }

    @Override // c75.r
    public int e() {
        return R.layout.b4g;
    }

    @Override // c75.r
    public void h(c75.s0 holder, c75.c cVar, int i16, int i17, boolean z16, List list) {
        sf2.e4 item = (sf2.e4) cVar;
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(item, "item");
        item.f355332e = i16;
        io2 io2Var = item.f355331d;
        if (io2Var.getInteger(6) != 4 || TextUtils.isEmpty(io2Var.getString(7))) {
            View viewFindViewById = holder.itemView.findViewById(R.id.i_c);
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/finder/convert/FinderNearbyLiveFollowDividerConvert", "onBindViewHolder", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/model/FinderNearbyLiveFollowPlacedDivider;IIZLjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/finder/convert/FinderNearbyLiveFollowDividerConvert", "onBindViewHolder", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/model/FinderNearbyLiveFollowPlacedDivider;IIZLjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            View viewFindViewById2 = holder.itemView.findViewById(R.id.ho8);
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(8);
            Collections.reverse(arrayList2);
            ie0.a.d(viewFindViewById2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/convert/FinderNearbyLiveFollowDividerConvert", "onBindViewHolder", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/model/FinderNearbyLiveFollowPlacedDivider;IIZLjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(viewFindViewById2, "com/tencent/mm/plugin/finder/convert/FinderNearbyLiveFollowDividerConvert", "onBindViewHolder", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/model/FinderNearbyLiveFollowPlacedDivider;IIZLjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        } else {
            ImageView imageView = (ImageView) holder.itemView.findViewById(R.id.ho8);
            View viewFindViewById3 = holder.itemView.findViewById(R.id.i_c);
            ArrayList arrayList3 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList3.add(8);
            Collections.reverse(arrayList3);
            ie0.a.d(viewFindViewById3, arrayList3.toArray(), "com/tencent/mm/plugin/finder/convert/FinderNearbyLiveFollowDividerConvert", "onBindViewHolder", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/model/FinderNearbyLiveFollowPlacedDivider;IIZLjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById3.setVisibility(((Integer) arrayList3.get(0)).intValue());
            ie0.a.f(viewFindViewById3, "com/tencent/mm/plugin/finder/convert/FinderNearbyLiveFollowDividerConvert", "onBindViewHolder", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/model/FinderNearbyLiveFollowPlacedDivider;IIZLjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            imageView.setVisibility(0);
            oe2.p1 p1Var = oe2.p1.f319052a;
            p1Var.a().c(new oe2.w(io2Var.getString(7), null, 2, null), imageView, p1Var.h(oe2.o1.f319037s));
        }
        View viewFindViewById4 = holder.itemView.findViewById(R.id.k6_);
        kotlin.jvm.internal.o.f(viewFindViewById4, "findViewById(...)");
        boolean z17 = this.f97965e;
        if (z17) {
            viewFindViewById4.setBackgroundColor(viewFindViewById4.getResources().getColor(R.color.f35353u));
        } else {
            viewFindViewById4.setBackgroundColor(viewFindViewById4.getResources().getColor(R.color.BW_100));
        }
        View viewFindViewById5 = holder.itemView.findViewById(R.id.k6b);
        kotlin.jvm.internal.o.f(viewFindViewById5, "findViewById(...)");
        TextView textView = (TextView) viewFindViewById5;
        com.tencent.mm.ui.oj.o0(textView.getPaint(), 0.8f);
        if (z17) {
            textView.setTextColor(textView.getResources().getColor(R.color.BW_0_Alpha_0_9_Night_Mode));
            textView.setTextSize(0, is4.a.f(textView.getContext(), R.dimen.f37251xt) * is4.a.q(textView.getContext()));
        }
        if (TextUtils.isEmpty(io2Var.getString(1))) {
            return;
        }
        holder.q(R.id.k6b, io2Var.getString(1));
    }

    @Override // c75.r
    public void i(RecyclerView recyclerView, c75.s0 holder, int i16) {
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        kotlin.jvm.internal.o.g(holder, "holder");
    }
}
