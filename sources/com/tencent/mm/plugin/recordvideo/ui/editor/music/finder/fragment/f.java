package com.tencent.mm.plugin.recordvideo.ui.editor.music.finder.fragment;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.t2;
import ii3.u;
import ii3.v;
import java.util.ArrayList;
import kotlin.jvm.internal.o;
import xj3.k;

/* loaded from: classes12.dex */
public final class f extends t2 {

    /* renamed from: d */
    public final /* synthetic */ MusicPickerRecommendFeedFragment f147050d;

    public f(MusicPickerRecommendFeedFragment musicPickerRecommendFeedFragment) {
        this.f147050d = musicPickerRecommendFeedFragment;
    }

    @Override // androidx.recyclerview.widget.t2
    public void onScrollStateChanged(RecyclerView recyclerView, int i16) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(recyclerView);
        arrayList.add(Integer.valueOf(i16));
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/recordvideo/ui/editor/music/finder/fragment/MusicPickerRecommendFeedFragment$initListeners$1", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrollStateChanged", "(Landroidx/recyclerview/widget/RecyclerView;I)V", this, array);
        o.g(recyclerView, "recyclerView");
        if (i16 == 0) {
            MusicPickerRecommendFeedFragment musicPickerRecommendFeedFragment = this.f147050d;
            k kVar = musicPickerRecommendFeedFragment.f147041x;
            if (kVar != null) {
                kVar.a(false);
            }
            RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
            o.e(layoutManager, "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager");
            int iY = ((LinearLayoutManager) layoutManager).y();
            u uVar = v.f270414h;
            v.f270416j.f58634g = iY;
            oj3.d dVar = musicPickerRecommendFeedFragment.f147035r;
            if (dVar != null && iY == dVar.getItemCount() - 1 && dVar.H0(iY) == 2) {
                musicPickerRecommendFeedFragment.d0(false);
            }
        }
        ie0.a.h(this, "com/tencent/mm/plugin/recordvideo/ui/editor/music/finder/fragment/MusicPickerRecommendFeedFragment$initListeners$1", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrollStateChanged", "(Landroidx/recyclerview/widget/RecyclerView;I)V");
    }

    @Override // androidx.recyclerview.widget.t2
    public void onScrolled(RecyclerView recyclerView, int i16, int i17) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(recyclerView);
        arrayList.add(Integer.valueOf(i16));
        arrayList.add(Integer.valueOf(i17));
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/recordvideo/ui/editor/music/finder/fragment/MusicPickerRecommendFeedFragment$initListeners$1", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrolled", "(Landroidx/recyclerview/widget/RecyclerView;II)V", this, array);
        ie0.a.h(this, "com/tencent/mm/plugin/recordvideo/ui/editor/music/finder/fragment/MusicPickerRecommendFeedFragment$initListeners$1", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrolled", "(Landroidx/recyclerview/widget/RecyclerView;II)V");
    }
}
