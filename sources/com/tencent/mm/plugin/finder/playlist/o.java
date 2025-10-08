package com.tencent.mm.plugin.finder.playlist;

import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.plugin.finder.view.manager.FinderLinearLayoutManager;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import sf2.j5;
import wq4.ss0;

/* loaded from: classes2.dex */
public final class o extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ m0 f115476d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(m0 m0Var) {
        super(0);
        this.f115476d = m0Var;
    }

    @Override // di5.a
    public Object invoke() {
        int i16;
        RecyclerView.LayoutManager layoutManager = this.f115476d.t().getRecyclerView().getLayoutManager();
        FinderLinearLayoutManager finderLinearLayoutManager = layoutManager instanceof FinderLinearLayoutManager ? (FinderLinearLayoutManager) layoutManager : null;
        if (finderLinearLayoutManager != null) {
            m0 m0Var = this.f115476d;
            ArrayList arrayList = m0Var.f115441d.f115525b.f115399a;
            synchronized (arrayList) {
                Iterator it = arrayList.iterator();
                i16 = 0;
                while (true) {
                    if (!it.hasNext()) {
                        i16 = -1;
                        break;
                    }
                    j5 j5Var = (j5) it.next();
                    a2 a2Var = j5Var instanceof a2 ? (a2) j5Var : null;
                    if (a2Var != null && a2Var.f115352d) {
                        break;
                    }
                    i16++;
                }
            }
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderPlayListDrawerBuilder", "checkPlayingHolder index: " + i16 + ", size:" + m0Var.f115441d.f115525b.f115399a.size(), null);
            if (i16 >= 3) {
                ss0 ss0Var = m0Var.f115441d.h().f115392d;
                if ((ss0Var != null ? ss0Var.getInteger(4) : 0) - i16 > 2) {
                    ArrayList arrayList2 = new ArrayList();
                    ThreadLocal threadLocal = je0.c.f279565a;
                    arrayList2.add(0);
                    arrayList2.add(Integer.valueOf(i16 - 1));
                    Collections.reverse(arrayList2);
                    FinderLinearLayoutManager finderLinearLayoutManager2 = finderLinearLayoutManager;
                    ie0.a.d(finderLinearLayoutManager2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/playlist/FinderPlayListDrawerBuilder$checkPlayingHolder$1", "invoke", "()V", "Undefined", "scrollToPositionWithOffset", "(II)V");
                    finderLinearLayoutManager.P(((Integer) arrayList2.get(0)).intValue(), ((Integer) arrayList2.get(1)).intValue());
                    ie0.a.f(finderLinearLayoutManager2, "com/tencent/mm/plugin/finder/playlist/FinderPlayListDrawerBuilder$checkPlayingHolder$1", "invoke", "()V", "Undefined", "scrollToPositionWithOffset", "(II)V");
                } else {
                    ArrayList arrayList3 = new ArrayList();
                    ThreadLocal threadLocal2 = je0.c.f279565a;
                    arrayList3.add(Integer.valueOf(i16));
                    Collections.reverse(arrayList3);
                    FinderLinearLayoutManager finderLinearLayoutManager3 = finderLinearLayoutManager;
                    ie0.a.d(finderLinearLayoutManager3, arrayList3.toArray(), "com/tencent/mm/plugin/finder/playlist/FinderPlayListDrawerBuilder$checkPlayingHolder$1", "invoke", "()V", "Undefined", "scrollToPosition", "(I)V");
                    finderLinearLayoutManager.scrollToPosition(((Integer) arrayList3.get(0)).intValue());
                    ie0.a.f(finderLinearLayoutManager3, "com/tencent/mm/plugin/finder/playlist/FinderPlayListDrawerBuilder$checkPlayingHolder$1", "invoke", "()V", "Undefined", "scrollToPosition", "(I)V");
                }
            }
        }
        return oh5.f0.f319900a;
    }
}
