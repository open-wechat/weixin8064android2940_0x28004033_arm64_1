package com.tencent.mm.plugin.mv.ui.view;

import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.view.recyclerview.WxRecyclerView;
import java.util.ArrayList;
import java.util.concurrent.Future;
import wq4.vh4;

/* loaded from: classes13.dex */
public final class h3 extends androidx.recyclerview.widget.t2 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MusicMvLyricView f143043d;

    public h3(MusicMvLyricView musicMvLyricView) {
        this.f143043d = musicMvLyricView;
    }

    @Override // androidx.recyclerview.widget.t2
    public void onScrollStateChanged(RecyclerView recyclerView, int i16) {
        androidx.recyclerview.widget.h3 h3VarO0;
        View view;
        androidx.recyclerview.widget.h3 h3VarO02;
        View view2;
        ArrayList arrayList = new ArrayList();
        arrayList.add(recyclerView);
        arrayList.add(Integer.valueOf(i16));
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/mv/ui/view/MusicMvLyricView$scrollListener$1", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrollStateChanged", "(Landroidx/recyclerview/widget/RecyclerView;I)V", this, array);
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        MusicMvLyricView musicMvLyricView = this.f143043d;
        if (i16 == 1) {
            Future future = musicMvLyricView.D;
            if (future != null) {
                future.cancel(false);
            }
            musicMvLyricView.f();
            if (musicMvLyricView.C) {
                musicMvLyricView.C = false;
            }
        }
        if (!musicMvLyricView.f142884v && i16 == 1) {
            musicMvLyricView.f142884v = true;
            z2 eventListener = musicMvLyricView.getEventListener();
            if (eventListener != null) {
                com.tencent.mm.plugin.mv.ui.uic.j1 j1Var = (com.tencent.mm.plugin.mv.ui.uic.j1) eventListener;
                vh4 vh4Var = (vh4) ((y80.e) ((z80.e) bv4.n0.c(z80.e.class))).ya(j1Var.f142400b, 7, vh4.class);
                if (vh4Var != null) {
                    vh4Var.f412538u = 1;
                }
                long jCurrentTimeMillis = System.currentTimeMillis();
                com.tencent.mm.plugin.mv.ui.uic.s1 s1Var = j1Var.f142399a;
                if (jCurrentTimeMillis - s1Var.f142613v > 2000) {
                    s1Var.f142613v = jCurrentTimeMillis;
                    com.tencent.mm.plugin.mv.ui.uic.s1.D3(s1Var, 54);
                }
            }
        }
        LinearLayoutManager linearLayoutManager = musicMvLyricView.f142871f;
        if (linearLayoutManager != null) {
            int iW = linearLayoutManager.w();
            WxRecyclerView lyricRv = musicMvLyricView.getLyricRv();
            if (lyricRv != null && (h3VarO02 = lyricRv.o0(iW)) != null && (view2 = h3VarO02.itemView) != null) {
                view2.getLocationOnScreen(musicMvLyricView.getFirstVisibleItemPos());
            }
        }
        LinearLayoutManager linearLayoutManager2 = musicMvLyricView.f142871f;
        if (linearLayoutManager2 != null) {
            int iY = linearLayoutManager2.y();
            WxRecyclerView lyricRv2 = musicMvLyricView.getLyricRv();
            if (lyricRv2 != null && (h3VarO0 = lyricRv2.o0(iY)) != null && (view = h3VarO0.itemView) != null) {
                view.getLocationOnScreen(musicMvLyricView.getLastVisibleItemPos());
            }
        }
        ie0.a.h(this, "com/tencent/mm/plugin/mv/ui/view/MusicMvLyricView$scrollListener$1", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrollStateChanged", "(Landroidx/recyclerview/widget/RecyclerView;I)V");
    }

    @Override // androidx.recyclerview.widget.t2
    public void onScrolled(RecyclerView recyclerView, int i16, int i17) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(recyclerView);
        arrayList.add(Integer.valueOf(i16));
        arrayList.add(Integer.valueOf(i17));
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/mv/ui/view/MusicMvLyricView$scrollListener$1", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrolled", "(Landroidx/recyclerview/widget/RecyclerView;II)V", this, array);
        ie0.a.h(this, "com/tencent/mm/plugin/mv/ui/view/MusicMvLyricView$scrollListener$1", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrolled", "(Landroidx/recyclerview/widget/RecyclerView;II)V");
    }
}
