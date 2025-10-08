package com.tencent.mm.plugin.finder.convert;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;
import java.util.ArrayList;
import java.util.Collections;
import org.json.JSONException;

/* loaded from: classes2.dex */
public final class nl extends h42.d {

    /* renamed from: g, reason: collision with root package name */
    public long f98419g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.finder.feed.j8 f98420h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ lm f98421i;

    public nl(com.tencent.mm.plugin.finder.feed.j8 j8Var, lm lmVar) {
        this.f98420h = j8Var;
        this.f98421i = lmVar;
    }

    @Override // h42.d
    public boolean l0() {
        return false;
    }

    @Override // h42.d
    public boolean m0(h42.c dispatcher, h42.a event) {
        kotlin.jvm.internal.o.g(dispatcher, "dispatcher");
        kotlin.jvm.internal.o.g(event, "event");
        return (event instanceof g42.f) || ((event instanceof h42.r) && ((h42.r) event).f258961d == 2) || (event instanceof h42.s);
    }

    @Override // h42.d
    public void n0(h42.a ev5) throws JSONException {
        c75.s0 s0Var;
        c75.s0 s0VarF;
        kotlin.jvm.internal.o.g(ev5, "ev");
        boolean z16 = ev5 instanceof g42.f;
        com.tencent.mm.plugin.finder.feed.j8 j8Var = this.f98420h;
        lm lmVar = this.f98421i;
        if (z16) {
            com.tencent.mm.plugin.finder.feed.zk zkVar = j8Var instanceof com.tencent.mm.plugin.finder.feed.zk ? (com.tencent.mm.plugin.finder.feed.zk) j8Var : null;
            if (zkVar == null || (s0VarF = zkVar.f()) == null) {
                RecyclerView recyclerView = lmVar.C;
                androidx.recyclerview.widget.c2 adapter = recyclerView != null ? recyclerView.getAdapter() : null;
                WxRecyclerAdapter wxRecyclerAdapter = adapter instanceof WxRecyclerAdapter ? (WxRecyclerAdapter) adapter : null;
                if (wxRecyclerAdapter == null || (s0VarF = (c75.s0) c75.n0.V(wxRecyclerAdapter, ((g42.f) ev5).f236022j, false, 2, null)) == null) {
                    return;
                }
            }
            g42.f fVar = (g42.f) ev5;
            int i16 = fVar.f236016d;
            if (i16 == 2) {
                if (fVar.f236022j == ((sf2.j5) s0VarF.f20435i).getItemId()) {
                    lmVar.i0(s0VarF, s0VarF.getAdapterPosition(), s0VarF.getItemViewType(), 0);
                    return;
                }
                return;
            }
            if (i16 == 3 && fVar.f236022j == ((sf2.j5) s0VarF.f20435i).getItemId()) {
                int i17 = fVar.f236021i;
                a20 a20Var = a20.f118939a;
                if (i17 > a20Var.S0() && fVar.f236020h >= a20Var.S0() / 2) {
                    Object obj = s0VarF.f20435i;
                    sf2.r1 r1Var = obj instanceof sf2.r1 ? (sf2.r1) obj : null;
                    if (r1Var != null && fVar.f236020h >= a20Var.S0() && !r1Var.getIsDeepEnjoy()) {
                        com.tencent.mm.sdk.platformtools.m2.j("FinderLongVideoConvert", "onEventHappen: VIDEO_PROGRESS long video total = " + fVar.f236021i + ", offset = " + fVar.f236020h + ", feedId=" + ah0.v.t(fVar.f236022j), null);
                        lmVar.i0(s0VarF, s0VarF.getAdapterPosition(), s0VarF.getItemViewType(), 1);
                    }
                }
                if (fVar.f236020h >= lmVar.N()) {
                    Object obj2 = s0VarF.f20435i;
                    sf2.r1 r1Var2 = obj2 instanceof sf2.r1 ? (sf2.r1) obj2 : null;
                    if (r1Var2 == null || r1Var2.getHasShowFollowAnim()) {
                        return;
                    }
                    com.tencent.mm.sdk.platformtools.m2.j("FinderLongVideoConvert", "onEventHappen: VIDEO_PROGRESS ten sec enjoy offset = " + fVar.f236020h + ", feedId=" + ah0.v.t(fVar.f236022j), null);
                    lmVar.r0(s0VarF);
                    return;
                }
                return;
            }
            return;
        }
        if (ev5 instanceof h42.r) {
            h42.r rVar = (h42.r) ev5;
            if (rVar.f258961d == 2) {
                if (rVar.f258963f != rVar.f258964g) {
                    com.tencent.mm.plugin.finder.feed.zk zkVar2 = j8Var instanceof com.tencent.mm.plugin.finder.feed.zk ? (com.tencent.mm.plugin.finder.feed.zk) j8Var : null;
                    if (zkVar2 != null) {
                        lmVar.j0(zkVar2.f());
                        return;
                    }
                    return;
                }
                return;
            }
        }
        if (ev5 instanceof h42.s) {
            RecyclerView recyclerView2 = lmVar.C;
            androidx.recyclerview.widget.c2 adapter2 = recyclerView2 != null ? recyclerView2.getAdapter() : null;
            WxRecyclerAdapter wxRecyclerAdapter2 = adapter2 instanceof WxRecyclerAdapter ? (WxRecyclerAdapter) adapter2 : null;
            if (wxRecyclerAdapter2 == null) {
                return;
            }
            h42.s sVar = (h42.s) ev5;
            int i18 = sVar.f258965d;
            if (i18 == 6) {
                if (this.f98419g != sVar.f258972k) {
                    c75.s0 s0Var2 = lmVar.f98501z;
                    if (s0Var2 != null) {
                        lmVar.s0(s0Var2, s0Var2.getAdapterPosition(), s0Var2.getItemViewType(), true);
                    }
                    long j16 = sVar.f258972k;
                    this.f98419g = j16;
                    c75.s0 s0Var3 = (c75.s0) c75.n0.V(wxRecyclerAdapter2, j16, false, 2, null);
                    if (s0Var3 != null) {
                        lmVar.j0(s0Var3);
                    }
                }
                lmVar.K1().removeCallbacksAndMessages(null);
                return;
            }
            if (i18 == 10) {
                c75.s0 s0Var4 = (c75.s0) c75.n0.V(wxRecyclerAdapter2, sVar.f258972k, false, 2, null);
                if (s0Var4 != null) {
                    if (!(s0Var4.f20435i instanceof sf2.g1)) {
                        lmVar.s0(s0Var4, s0Var4.getAdapterPosition(), s0Var4.getItemViewType(), false);
                        return;
                    }
                    com.tencent.mm.sdk.platformtools.m2.e("FinderLongVideoConvert", "FinderFeedLiveList info:lastCenterFeedId:" + this.f98419g, null);
                    return;
                }
                return;
            }
            if (i18 != 9) {
                if (i18 != 0 || (s0Var = (c75.s0) c75.n0.V(wxRecyclerAdapter2, sVar.f258972k, false, 2, null)) == null) {
                    return;
                }
                lmVar.q0(sVar.f258972k, s0Var);
                return;
            }
            RecyclerView recyclerView3 = lmVar.C;
            if (recyclerView3 != null) {
                int childCount = recyclerView3.getChildCount();
                for (int i19 = 0; i19 < childCount; i19++) {
                    View childAt = recyclerView3.getChildAt(i19);
                    if (!(childAt != null && childAt.getVisibility() == 0) && childAt != null) {
                        ArrayList arrayList = new ArrayList();
                        ThreadLocal threadLocal = je0.c.f279565a;
                        arrayList.add(0);
                        Collections.reverse(arrayList);
                        ie0.a.d(childAt, arrayList.toArray(), "com/tencent/mm/plugin/finder/convert/FinderLongVideoConvert$1", "onEventHappen", "(Lcom/tencent/mm/plugin/finder/event/base/Event;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                        childAt.setVisibility(((Integer) arrayList.get(0)).intValue());
                        ie0.a.f(childAt, "com/tencent/mm/plugin/finder/convert/FinderLongVideoConvert$1", "onEventHappen", "(Lcom/tencent/mm/plugin/finder/event/base/Event;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    }
                }
            }
        }
    }

    @Override // h42.d
    public void o0() {
        this.f98421i.K1().removeCallbacksAndMessages(null);
    }
}
