package com.tencent.mm.plugin.finder.feed.ui;

import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.feed.model.internal.IResponse;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes2.dex */
public final class i4 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ FinderGalleryTimelineUI f104390d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i4(FinderGalleryTimelineUI finderGalleryTimelineUI) {
        super(1);
        this.f104390d = finderGalleryTimelineUI;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        TextView textView;
        TextView textView2;
        IResponse it = (IResponse) obj;
        kotlin.jvm.internal.o.g(it, "it");
        if (!it.getHasMore()) {
            FinderGalleryTimelineUI finderGalleryTimelineUI = this.f104390d;
            com.tencent.mm.plugin.finder.gallery.t0 t0Var = finderGalleryTimelineUI.f103452v;
            if (t0Var == null) {
                kotlin.jvm.internal.o.o("viewCallback");
                throw null;
            }
            View f200111x = t0Var.l().getF200111x();
            if (f200111x != null && (textView2 = (TextView) f200111x.findViewById(R.id.ili)) != null) {
                textView2.setText(R.string.el3);
            }
            com.tencent.mm.plugin.finder.gallery.t0 t0Var2 = finderGalleryTimelineUI.f103452v;
            if (t0Var2 == null) {
                kotlin.jvm.internal.o.o("viewCallback");
                throw null;
            }
            View f200111x2 = t0Var2.l().getF200111x();
            if (f200111x2 != null && (textView = (TextView) f200111x2.findViewById(R.id.ili)) != null) {
                textView.setTextColor(finderGalleryTimelineUI.getResources().getColor(R.color.FG_2));
            }
            com.tencent.mm.plugin.finder.gallery.t0 t0Var3 = finderGalleryTimelineUI.f103452v;
            if (t0Var3 == null) {
                kotlin.jvm.internal.o.o("viewCallback");
                throw null;
            }
            View f200111x3 = t0Var3.l().getF200111x();
            TextView textView3 = f200111x3 != null ? (TextView) f200111x3.findViewById(R.id.ili) : null;
            if (textView3 != null) {
                textView3.setVisibility(8);
            }
            com.tencent.mm.plugin.finder.gallery.t0 t0Var4 = finderGalleryTimelineUI.f103452v;
            if (t0Var4 == null) {
                kotlin.jvm.internal.o.o("viewCallback");
                throw null;
            }
            View f200111x4 = t0Var4.l().getF200111x();
            View viewFindViewById = f200111x4 != null ? f200111x4.findViewById(R.id.ilg) : null;
            if (viewFindViewById != null) {
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(0);
                Collections.reverse(arrayList);
                View view = viewFindViewById;
                ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/feed/ui/FinderGalleryTimelineUI$initOnCreate$1$2", "invoke", "(Lcom/tencent/mm/plugin/finder/feed/model/internal/IResponse;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(view, "com/tencent/mm/plugin/finder/feed/ui/FinderGalleryTimelineUI$initOnCreate$1$2", "invoke", "(Lcom/tencent/mm/plugin/finder/feed/model/internal/IResponse;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
        }
        return oh5.f0.f319900a;
    }
}
