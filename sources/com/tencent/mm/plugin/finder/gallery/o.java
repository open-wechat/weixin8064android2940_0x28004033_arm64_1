package com.tencent.mm.plugin.finder.gallery;

import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.feed.model.internal.IResponse;
import com.tencent.mm.view.RefreshLoadMoreLayout;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes2.dex */
public final class o extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderGalleryFragment f105562d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(FinderGalleryFragment finderGalleryFragment) {
        super(1);
        this.f105562d = finderGalleryFragment;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        TextView textView;
        TextView textView2;
        IResponse it = (IResponse) obj;
        kotlin.jvm.internal.o.g(it, "it");
        if (!((s) it).getHasMore()) {
            FinderGalleryFragment finderGalleryFragment = this.f105562d;
            v0 v0Var = finderGalleryFragment.f105497x;
            if (v0Var == null) {
                kotlin.jvm.internal.o.o("viewCallback");
                throw null;
            }
            RefreshLoadMoreLayout refreshLoadMoreLayout = v0Var.f101166n;
            FinderGalleryLoader finderGalleryLoader = finderGalleryFragment.f105498y;
            if (finderGalleryLoader == null) {
                kotlin.jvm.internal.o.o("feedLoader");
                throw null;
            }
            refreshLoadMoreLayout.setEnableLoadMore(finderGalleryLoader.getSize() > 10);
            v0 v0Var2 = finderGalleryFragment.f105497x;
            if (v0Var2 == null) {
                kotlin.jvm.internal.o.o("viewCallback");
                throw null;
            }
            View f200111x = v0Var2.f101166n.getF200111x();
            if (f200111x != null && (textView2 = (TextView) f200111x.findViewById(R.id.ili)) != null) {
                textView2.setText(R.string.f47781el3);
            }
            v0 v0Var3 = finderGalleryFragment.f105497x;
            if (v0Var3 == null) {
                kotlin.jvm.internal.o.o("viewCallback");
                throw null;
            }
            View f200111x2 = v0Var3.f101166n.getF200111x();
            if (f200111x2 != null && (textView = (TextView) f200111x2.findViewById(R.id.ili)) != null) {
                textView.setTextColor(finderGalleryFragment.getResources().getColor(R.color.FG_2));
            }
            v0 v0Var4 = finderGalleryFragment.f105497x;
            if (v0Var4 == null) {
                kotlin.jvm.internal.o.o("viewCallback");
                throw null;
            }
            View f200111x3 = v0Var4.f101166n.getF200111x();
            TextView textView3 = f200111x3 != null ? (TextView) f200111x3.findViewById(R.id.ili) : null;
            if (textView3 != null) {
                textView3.setVisibility(8);
            }
            v0 v0Var5 = finderGalleryFragment.f105497x;
            if (v0Var5 == null) {
                kotlin.jvm.internal.o.o("viewCallback");
                throw null;
            }
            View f200111x4 = v0Var5.f101166n.getF200111x();
            View viewFindViewById = f200111x4 != null ? f200111x4.findViewById(R.id.ilg) : null;
            if (viewFindViewById != null) {
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(0);
                Collections.reverse(arrayList);
                View view = viewFindViewById;
                ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/gallery/FinderGalleryFragment$initOnCreate$2$2", "invoke", "(Lcom/tencent/mm/plugin/finder/feed/model/internal/IResponse;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(view, "com/tencent/mm/plugin/finder/gallery/FinderGalleryFragment$initOnCreate$2$2", "invoke", "(Lcom/tencent/mm/plugin/finder/feed/model/internal/IResponse;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
        }
        return oh5.f0.f319900a;
    }
}
