package com.tencent.mm.plugin.finder.storage;

import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.view.manager.FinderStaggeredGridLayoutManager;
import com.tencent.mm.ui.MMActivity;
import java.util.ArrayList;
import java.util.Collections;
import wq4.jp1;

/* loaded from: classes2.dex */
public final class z30 extends jd0 {

    /* renamed from: a */
    public final MMActivity f120737a;

    /* renamed from: b */
    public final int f120738b;

    public z30(MMActivity context) {
        kotlin.jvm.internal.o.g(context, "context");
        this.f120737a = context;
        this.f120738b = 2;
    }

    public static final void f(z30 z30Var, c75.s0 s0Var, BaseFinderFeed baseFinderFeed) {
        z30Var.getClass();
        View viewN = s0Var.n(R.id.eig);
        ImageView imageView = (ImageView) s0Var.n(R.id.i1n);
        TextView textView = (TextView) s0Var.n(R.id.i1g);
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(viewN, arrayList.toArray(), "com/tencent/mm/plugin/finder/storage/FinderLbsStaggeredConfig", "bindConvert", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/model/BaseFinderFeed;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewN.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(viewN, "com/tencent/mm/plugin/finder/storage/FinderLbsStaggeredConfig", "bindConvert", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/model/BaseFinderFeed;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        String recommendReason = baseFinderFeed.getFeedObject().getFeedObject().getRecommendReason();
        if (recommendReason == null) {
            recommendReason = "";
        }
        textView.setText(recommendReason);
        int recommendReasonType = baseFinderFeed.getFeedObject().getFeedObject().getRecommendReasonType();
        Context context = s0Var.f20431e;
        if (recommendReasonType != 1) {
            switch (recommendReasonType) {
                case 9:
                    ArrayList arrayList2 = new ArrayList();
                    arrayList2.add(0);
                    Collections.reverse(arrayList2);
                    ie0.a.d(viewN, arrayList2.toArray(), "com/tencent/mm/plugin/finder/storage/FinderLbsStaggeredConfig", "bindConvert", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/model/BaseFinderFeed;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    viewN.setVisibility(((Integer) arrayList2.get(0)).intValue());
                    ie0.a.f(viewN, "com/tencent/mm/plugin/finder/storage/FinderLbsStaggeredConfig", "bindConvert", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/model/BaseFinderFeed;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    imageView.setImageDrawable(com.tencent.mm.ui.gk.e(context, R.raw.icons_filled_me, context.getResources().getColor(R.color.an)));
                    imageView.setVisibility(0);
                    break;
                case 10:
                    ArrayList arrayList3 = new ArrayList();
                    arrayList3.add(0);
                    Collections.reverse(arrayList3);
                    ie0.a.d(viewN, arrayList3.toArray(), "com/tencent/mm/plugin/finder/storage/FinderLbsStaggeredConfig", "bindConvert", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/model/BaseFinderFeed;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    viewN.setVisibility(((Integer) arrayList3.get(0)).intValue());
                    ie0.a.f(viewN, "com/tencent/mm/plugin/finder/storage/FinderLbsStaggeredConfig", "bindConvert", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/model/BaseFinderFeed;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    imageView.setImageDrawable(com.tencent.mm.ui.gk.e(context, R.raw.finder_icons_filled_topic, context.getResources().getColor(R.color.an)));
                    imageView.setVisibility(0);
                    break;
                case 11:
                    ArrayList arrayList4 = new ArrayList();
                    arrayList4.add(0);
                    Collections.reverse(arrayList4);
                    ie0.a.d(viewN, arrayList4.toArray(), "com/tencent/mm/plugin/finder/storage/FinderLbsStaggeredConfig", "bindConvert", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/model/BaseFinderFeed;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    viewN.setVisibility(((Integer) arrayList4.get(0)).intValue());
                    ie0.a.f(viewN, "com/tencent/mm/plugin/finder/storage/FinderLbsStaggeredConfig", "bindConvert", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/model/BaseFinderFeed;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    imageView.setImageDrawable(com.tencent.mm.ui.gk.e(context, R.raw.finder_icons_filled_sight, context.getResources().getColor(R.color.an)));
                    imageView.setVisibility(0);
                    break;
                case 12:
                    ArrayList arrayList5 = new ArrayList();
                    arrayList5.add(0);
                    Collections.reverse(arrayList5);
                    ie0.a.d(viewN, arrayList5.toArray(), "com/tencent/mm/plugin/finder/storage/FinderLbsStaggeredConfig", "bindConvert", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/model/BaseFinderFeed;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    viewN.setVisibility(((Integer) arrayList5.get(0)).intValue());
                    ie0.a.f(viewN, "com/tencent/mm/plugin/finder/storage/FinderLbsStaggeredConfig", "bindConvert", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/model/BaseFinderFeed;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    imageView.setImageDrawable(com.tencent.mm.ui.gk.e(context, R.raw.finder_filled_fire, context.getResources().getColor(R.color.an)));
                    imageView.setVisibility(0);
                    break;
                case 13:
                    ArrayList arrayList6 = new ArrayList();
                    arrayList6.add(0);
                    Collections.reverse(arrayList6);
                    ie0.a.d(viewN, arrayList6.toArray(), "com/tencent/mm/plugin/finder/storage/FinderLbsStaggeredConfig", "bindConvert", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/model/BaseFinderFeed;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    viewN.setVisibility(((Integer) arrayList6.get(0)).intValue());
                    ie0.a.f(viewN, "com/tencent/mm/plugin/finder/storage/FinderLbsStaggeredConfig", "bindConvert", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/model/BaseFinderFeed;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    imageView.setImageDrawable(com.tencent.mm.ui.gk.e(context, R.raw.finder_icons_filled_food, context.getResources().getColor(R.color.an)));
                    imageView.setVisibility(0);
                    break;
            }
        } else {
            ArrayList arrayList7 = new ArrayList();
            arrayList7.add(0);
            Collections.reverse(arrayList7);
            ie0.a.d(viewN, arrayList7.toArray(), "com/tencent/mm/plugin/finder/storage/FinderLbsStaggeredConfig", "bindConvert", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/model/BaseFinderFeed;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewN.setVisibility(((Integer) arrayList7.get(0)).intValue());
            ie0.a.f(viewN, "com/tencent/mm/plugin/finder/storage/FinderLbsStaggeredConfig", "bindConvert", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/model/BaseFinderFeed;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            imageView.setImageDrawable(com.tencent.mm.ui.gk.e(context, R.raw.icons_filled_location, context.getResources().getColor(R.color.an)));
            imageView.setVisibility(0);
        }
        if (baseFinderFeed.getFeedObject().isLiveFeed()) {
            jp1 liveInfo = baseFinderFeed.getFeedObject().getLiveInfo();
            if (!(liveInfo != null && liveInfo.getInteger(2) == 1)) {
                ArrayList arrayList8 = new ArrayList();
                arrayList8.add(8);
                Collections.reverse(arrayList8);
                ie0.a.d(viewN, arrayList8.toArray(), "com/tencent/mm/plugin/finder/storage/FinderLbsStaggeredConfig", "bindConvert", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/model/BaseFinderFeed;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewN.setVisibility(((Integer) arrayList8.get(0)).intValue());
                ie0.a.f(viewN, "com/tencent/mm/plugin/finder/storage/FinderLbsStaggeredConfig", "bindConvert", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/model/BaseFinderFeed;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                return;
            }
            jp1 liveInfo2 = baseFinderFeed.getFeedObject().getLiveInfo();
            int integer = liveInfo2 != null ? liveInfo2.getInteger(10) : 0;
            if (integer <= 0) {
                ArrayList arrayList9 = new ArrayList();
                arrayList9.add(8);
                Collections.reverse(arrayList9);
                ie0.a.d(viewN, arrayList9.toArray(), "com/tencent/mm/plugin/finder/storage/FinderLbsStaggeredConfig", "bindConvert", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/model/BaseFinderFeed;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewN.setVisibility(((Integer) arrayList9.get(0)).intValue());
                ie0.a.f(viewN, "com/tencent/mm/plugin/finder/storage/FinderLbsStaggeredConfig", "bindConvert", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/model/BaseFinderFeed;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                return;
            }
            ArrayList arrayList10 = new ArrayList();
            arrayList10.add(0);
            Collections.reverse(arrayList10);
            ie0.a.d(viewN, arrayList10.toArray(), "com/tencent/mm/plugin/finder/storage/FinderLbsStaggeredConfig", "bindConvert", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/model/BaseFinderFeed;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewN.setVisibility(((Integer) arrayList10.get(0)).intValue());
            ie0.a.f(viewN, "com/tencent/mm/plugin/finder/storage/FinderLbsStaggeredConfig", "bindConvert", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/model/BaseFinderFeed;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            imageView.setVisibility(8);
            textView.setText(context.getString(R.string.dtv, com.tencent.mm.plugin.finder.assist.w2.g(2, integer)));
        }
    }

    @Override // com.tencent.mm.plugin.finder.storage.jd0
    public c75.s b(di5.l lVar) {
        return new FinderLbsStaggeredConfig$getItemConvertFactory$1(this, lVar);
    }

    @Override // com.tencent.mm.plugin.finder.storage.jd0
    public androidx.recyclerview.widget.m2 c() {
        return new y30();
    }

    @Override // com.tencent.mm.plugin.finder.storage.jd0
    public RecyclerView.LayoutManager d(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        FinderStaggeredGridLayoutManager finderStaggeredGridLayoutManager = new FinderStaggeredGridLayoutManager(this.f120738b, 1);
        finderStaggeredGridLayoutManager.setItemPrefetchEnabled(true);
        return finderStaggeredGridLayoutManager;
    }

    @Override // com.tencent.mm.plugin.finder.storage.jd0
    public androidx.recyclerview.widget.v2 e(MMActivity context) {
        kotlin.jvm.internal.o.g(context, "context");
        return ((to2.d1) d05.z.f207384a.a(context).a(to2.d1.class)).f366189f;
    }
}
