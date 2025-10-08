package com.tencent.mm.plugin.finder.feed.ui;

import android.content.Intent;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.gallery.FinderGalleryLoader;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.view.manager.FinderLinearLayoutManager;
import java.util.ArrayList;
import wq4.q04;

/* loaded from: classes2.dex */
public final class j4 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderGalleryTimelineUI f104427d;

    public j4(FinderGalleryTimelineUI finderGalleryTimelineUI) {
        this.f104427d = finderGalleryTimelineUI;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        Intent intent;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/feed/ui/FinderGalleryTimelineUI$initOnCreate$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        FinderGalleryTimelineUI finderGalleryTimelineUI = this.f104427d;
        com.tencent.mm.plugin.finder.gallery.t0 t0Var = finderGalleryTimelineUI.f103452v;
        if (t0Var == null) {
            kotlin.jvm.internal.o.o("viewCallback");
            throw null;
        }
        if (t0Var.getRecyclerView().getLayoutManager() instanceof FinderLinearLayoutManager) {
            com.tencent.mm.plugin.finder.gallery.t0 t0Var2 = finderGalleryTimelineUI.f103452v;
            if (t0Var2 == null) {
                kotlin.jvm.internal.o.o("viewCallback");
                throw null;
            }
            RecyclerView.LayoutManager layoutManager = t0Var2.getRecyclerView().getLayoutManager();
            kotlin.jvm.internal.o.e(layoutManager, "null cannot be cast to non-null type com.tencent.mm.plugin.finder.view.manager.FinderLinearLayoutManager");
            int iW = ((FinderLinearLayoutManager) layoutManager).w();
            Intent intent2 = new Intent();
            FinderGalleryLoader finderGalleryLoader = finderGalleryTimelineUI.f103455y;
            if (finderGalleryLoader == null) {
                kotlin.jvm.internal.o.o("feedLoader");
                throw null;
            }
            Object obj = finderGalleryLoader.getDataList().get(iW);
            kotlin.jvm.internal.o.e(obj, "null cannot be cast to non-null type com.tencent.mm.plugin.finder.model.BaseFinderFeed");
            BaseFinderFeed baseFinderFeed = (BaseFinderFeed) obj;
            long intExtra = finderGalleryTimelineUI.getIntent().getIntExtra("MINI_DURATION", -1) * 1000;
            long intExtra2 = finderGalleryTimelineUI.getIntent().getIntExtra("MAX_DURATION", -1) * 1000;
            if (intExtra < 0 && intExtra2 <= 0) {
                intent = intent2;
            } else {
                if (baseFinderFeed.h() != 4) {
                    tw4.u7.makeText(finderGalleryTimelineUI, R.string.eq8, 0).show();
                    ie0.a.h(this, "com/tencent/mm/plugin/finder/feed/ui/FinderGalleryTimelineUI$initOnCreate$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
                    return;
                }
                q04 q04Var = (q04) ph5.n0.X(baseFinderFeed.getFeedObject().getMediaList());
                long j16 = q04Var != null ? q04Var.getLong(24) : 0L;
                intent = intent2;
                com.tencent.mm.sdk.platformtools.m2.j("GalleryTimelineUI", "onItemClick: videoDurationMs=" + j16 + ", miniVideoDurationMs=" + intExtra + ", maxVideoDurationMs=" + intExtra2 + ", position=" + iW, null);
                if (j16 < intExtra) {
                    tw4.u7.makeText(finderGalleryTimelineUI, finderGalleryTimelineUI.getResources().getString(R.string.eq6, Long.valueOf(intExtra / 1000)), 0).show();
                    ie0.a.h(this, "com/tencent/mm/plugin/finder/feed/ui/FinderGalleryTimelineUI$initOnCreate$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
                    return;
                } else if (j16 > intExtra2) {
                    tw4.u7.makeText(finderGalleryTimelineUI, finderGalleryTimelineUI.getResources().getString(R.string.f47827lk2, Long.valueOf(intExtra2 / 1000)), 0).show();
                    ie0.a.h(this, "com/tencent/mm/plugin/finder/feed/ui/FinderGalleryTimelineUI$initOnCreate$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
                    return;
                }
            }
            Intent intent3 = intent;
            intent3.putExtra("SELECT_OBJECT", baseFinderFeed.getFeedObject().getFeedObject().toByteArray());
            intent3.putExtra("TAB_TYPE", finderGalleryTimelineUI.A);
            finderGalleryTimelineUI.setResult(-1, intent3);
            super/*com.tencent.mm.plugin.finder.ui.MMFinderUI*/.finish();
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/feed/ui/FinderGalleryTimelineUI$initOnCreate$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
