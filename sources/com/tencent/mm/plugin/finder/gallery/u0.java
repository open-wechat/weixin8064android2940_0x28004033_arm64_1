package com.tencent.mm.plugin.finder.gallery;

import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.video.FinderFullSeekBarLayout;
import com.tencent.mm.plugin.finder.view.FinderMediaLayout;
import com.tencent.mm.plugin.finder.view.SimpleTouchableLayout;
import com.tencent.mm.plugin.finder.view.pq;
import com.tencent.mm.ui.widget.FlowTextMixView;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import com.tencent.neattextview.textview.view.NeatTextView;
import java.util.ArrayList;
import java.util.Collections;
import s65.f1;

/* loaded from: classes2.dex */
public final class u0 {

    /* renamed from: a, reason: collision with root package name */
    public static final u0 f105578a = new u0();

    public final void a(c75.s0 holder) throws Resources.NotFoundException {
        kotlin.jvm.internal.o.g(holder, "holder");
        FlowTextMixView flowTextMixView = (FlowTextMixView) holder.itemView.findViewById(R.id.g9g);
        Context context = holder.f20431e;
        kotlin.jvm.internal.o.e(context, "null cannot be cast to non-null type android.app.Activity");
        flowTextMixView.setMaxWidth(((Activity) context).getBaseContext().getResources().getDisplayMetrics().widthPixels);
        int color = context.getResources().getColor(R.color.BW_100_Alpha_0_5);
        View viewN = holder.n(R.id.gbz);
        if (viewN != null) {
            View viewFindViewById = viewN.findViewById(R.id.msw);
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/finder/gallery/FinderGalleryUILogic", "bindGalleryTimelineUI", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/finder/gallery/FinderGalleryUILogic", "bindGalleryTimelineUI", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            View viewFindViewById2 = viewN.findViewById(R.id.c79);
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(8);
            Collections.reverse(arrayList2);
            ie0.a.d(viewFindViewById2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/gallery/FinderGalleryUILogic", "bindGalleryTimelineUI", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(viewFindViewById2, "com/tencent/mm/plugin/finder/gallery/FinderGalleryUILogic", "bindGalleryTimelineUI", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            View viewFindViewById3 = viewN.findViewById(R.id.f43303ng5);
            if (viewFindViewById3 != null) {
                ArrayList arrayList3 = new ArrayList();
                arrayList3.add(8);
                Collections.reverse(arrayList3);
                ie0.a.d(viewFindViewById3, arrayList3.toArray(), "com/tencent/mm/plugin/finder/gallery/FinderGalleryUILogic", "bindGalleryTimelineUI", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewFindViewById3.setVisibility(((Integer) arrayList3.get(0)).intValue());
                ie0.a.f(viewFindViewById3, "com/tencent/mm/plugin/finder/gallery/FinderGalleryUILogic", "bindGalleryTimelineUI", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            View viewFindViewById4 = viewN.findViewById(R.id.a_x);
            viewFindViewById4.setEnabled(false);
            ViewGroup.LayoutParams layoutParams = viewFindViewById4.getLayoutParams();
            kotlin.jvm.internal.o.e(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            marginLayoutParams.bottomMargin = (int) context.getResources().getDimension(R.dimen.f36468bp);
            marginLayoutParams.setMarginEnd(0);
            marginLayoutParams.rightMargin = 0;
            viewFindViewById4.setLayoutParams(marginLayoutParams);
            ((TextView) viewN.findViewById(R.id.i1g)).setTextColor(color);
            ((WeImageView) viewN.findViewById(R.id.h6i)).setIconColor(color);
            View viewN2 = holder.n(R.id.a_4);
            if (viewN2 != null) {
                viewN2.setEnabled(false);
            }
            if (viewN2 != null) {
                viewN2.setClickable(false);
            }
            TextView textView = (TextView) holder.n(R.id.a8p);
            if (textView != null) {
                textView.setEnabled(false);
            }
            if (textView != null) {
                textView.setClickable(false);
            }
            if (textView != null) {
                textView.setTextColor(color);
            }
        }
        View viewN3 = holder.n(R.id.ghd);
        if (viewN3 != null && (viewN3 instanceof FinderFullSeekBarLayout)) {
            ((FinderFullSeekBarLayout) viewN3).setHidePrivateLike(true);
        }
        TextView textView2 = (TextView) holder.n(R.id.f41976i44);
        if (textView2 != null) {
            textView2.setVisibility(8);
        }
        TextView textView3 = (TextView) holder.n(R.id.ggt);
        if (textView3 != null) {
            textView3.setVisibility(8);
        }
        View viewN4 = holder.n(R.id.gac);
        if (viewN4 != null) {
            ArrayList arrayList4 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList4.add(8);
            Collections.reverse(arrayList4);
            ie0.a.d(viewN4, arrayList4.toArray(), "com/tencent/mm/plugin/finder/gallery/FinderGalleryUILogic", "bindGalleryTimelineUI", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewN4.setVisibility(((Integer) arrayList4.get(0)).intValue());
            ie0.a.f(viewN4, "com/tencent/mm/plugin/finder/gallery/FinderGalleryUILogic", "bindGalleryTimelineUI", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        View viewN5 = holder.n(R.id.lkf);
        if (viewN5 != null) {
            ArrayList arrayList5 = new ArrayList();
            ThreadLocal threadLocal3 = je0.c.f279565a;
            arrayList5.add(8);
            Collections.reverse(arrayList5);
            ie0.a.d(viewN5, arrayList5.toArray(), "com/tencent/mm/plugin/finder/gallery/FinderGalleryUILogic", "bindGalleryTimelineUI", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewN5.setVisibility(((Integer) arrayList5.get(0)).intValue());
            ie0.a.f(viewN5, "com/tencent/mm/plugin/finder/gallery/FinderGalleryUILogic", "bindGalleryTimelineUI", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        View viewFindViewById5 = holder.itemView.findViewById(R.id.gac);
        if (viewFindViewById5 != null) {
            ArrayList arrayList6 = new ArrayList();
            ThreadLocal threadLocal4 = je0.c.f279565a;
            arrayList6.add(8);
            Collections.reverse(arrayList6);
            ie0.a.d(viewFindViewById5, arrayList6.toArray(), "com/tencent/mm/plugin/finder/gallery/FinderGalleryUILogic", "bindGalleryTimelineUI", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById5.setVisibility(((Integer) arrayList6.get(0)).intValue());
            ie0.a.f(viewFindViewById5, "com/tencent/mm/plugin/finder/gallery/FinderGalleryUILogic", "bindGalleryTimelineUI", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        NeatTextView neatTextView = (NeatTextView) holder.n(R.id.f43463o45);
        if (neatTextView != null) {
            neatTextView.setMaxLines(1);
        }
        if (neatTextView != null) {
            neatTextView.setEllipsize(TextUtils.TruncateAt.END);
        }
        if (neatTextView != null) {
            neatTextView.setTextColor(color);
        }
        float dimension = context.getResources().getDimension(R.dimen.f36550dv);
        if (neatTextView != null) {
            int i16 = (int) dimension;
            neatTextView.setPadding(neatTextView.getPaddingLeft(), i16, neatTextView.getPaddingRight(), i16);
        }
        View viewN6 = holder.n(R.id.dzo);
        ViewGroup.LayoutParams layoutParams2 = viewN6.getLayoutParams();
        kotlin.jvm.internal.o.e(layoutParams2, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
        FrameLayout.LayoutParams layoutParams3 = (FrameLayout.LayoutParams) layoutParams2;
        layoutParams3.bottomMargin = (int) context.getResources().getDimension(R.dimen.f36468bp);
        layoutParams3.rightMargin = (int) context.getResources().getDimension(R.dimen.f36530db);
        layoutParams3.setMarginEnd((int) context.getResources().getDimension(R.dimen.f36530db));
        viewN6.setLayoutParams(layoutParams3);
        View view = holder.itemView;
        SimpleTouchableLayout simpleTouchableLayout = view instanceof SimpleTouchableLayout ? (SimpleTouchableLayout) view : null;
        if (simpleTouchableLayout != null) {
            simpleTouchableLayout.setOnDoubleClickListener(null);
            simpleTouchableLayout.setOnLongClickListener((pq) null);
        }
        FinderMediaLayout finderMediaLayout = (FinderMediaLayout) holder.n(R.id.fs6);
        if (finderMediaLayout != null) {
            finderMediaLayout.setOnDoubleClickListener(null);
            finderMediaLayout.setOnLongClickListener((f1) null);
        }
    }
}
