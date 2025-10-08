package com.tencent.mm.plugin.mv.ui.uic;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.plugin.music.ui.view.MusicMainSeekBar;
import com.tencent.mm.plugin.mv.ui.view.MusicMvLyricPreludeView;
import com.tencent.mm.plugin.mv.ui.view.MusicMvLyricView;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;
import com.tencent.mm.view.recyclerview.WxRecyclerView;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes13.dex */
public final class s7 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f142630d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f142631e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ MusicMvSongInfoUIC f142632f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ AppCompatActivity f142633g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s7(int i16, int i17, MusicMvSongInfoUIC musicMvSongInfoUIC, AppCompatActivity appCompatActivity) {
        super(0);
        this.f142630d = i16;
        this.f142631e = i17;
        this.f142632f = musicMvSongInfoUIC;
        this.f142633g = appCompatActivity;
    }

    @Override // di5.a
    public Object invoke() {
        int i16;
        List data;
        com.tencent.mm.plugin.mv.ui.view.w2 w2Var;
        com.tencent.mm.plugin.mv.ui.view.v2 v2Var;
        LinearLayoutManager linearLayoutManager;
        int i17 = this.f142630d;
        if (i17 >= 0 && (i16 = this.f142631e) >= 0) {
            Collection<WeakReference> collectionValues = this.f142632f.f142193p.values();
            kotlin.jvm.internal.o.f(collectionValues, "<get-values>(...)");
            for (WeakReference weakReference : collectionValues) {
                MusicMainSeekBar musicMainSeekBar = (MusicMainSeekBar) weakReference.get();
                if (musicMainSeekBar != null) {
                    musicMainSeekBar.setProgress(i17);
                }
                MusicMainSeekBar musicMainSeekBar2 = (MusicMainSeekBar) weakReference.get();
                if (musicMainSeekBar2 != null) {
                    musicMainSeekBar2.setMaxProgress(i16);
                }
            }
            AppCompatActivity activity = this.f142633g;
            kotlin.jvm.internal.o.g(activity, "activity");
            s1 s1Var = (s1) d05.z.f207384a.a(activity).a(s1.class);
            s1Var.f142606o = i17;
            int iA = s1Var.f142607p;
            da3.h1 h1Var = s1Var.f142605n;
            if (h1Var != null) {
                iA = h1Var.a(i17);
            }
            int i18 = s1Var.f142607p;
            ArrayList arrayList = s1Var.f142603i;
            int i19 = 1;
            if (iA != i18 && iA >= 0) {
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    RecyclerView recyclerView = (RecyclerView) it.next();
                    if (recyclerView.getVisibility() == 0 && (linearLayoutManager = (LinearLayoutManager) recyclerView.getLayoutManager()) != null) {
                        int iW = linearLayoutManager.w();
                        int iY = linearLayoutManager.y();
                        recyclerView.e1();
                        if (((iA > iY + i19 || iW - i19 > iA) ? 0 : i19) != 0) {
                            ArrayList arrayList2 = new ArrayList();
                            ThreadLocal threadLocal = je0.c.f279565a;
                            arrayList2.add(Integer.valueOf(iA));
                            Collections.reverse(arrayList2);
                            ie0.a.d(recyclerView, arrayList2.toArray(), "com/tencent/mm/plugin/mv/ui/uic/MusicMvLyricUIC", "setCurrentTime", "(I)V", "Undefined", "smoothScrollToPosition", "(I)V");
                            recyclerView.b1(((Integer) arrayList2.get(0)).intValue());
                            ie0.a.f(recyclerView, "com/tencent/mm/plugin/mv/ui/uic/MusicMvLyricUIC", "setCurrentTime", "(I)V", "Undefined", "smoothScrollToPosition", "(I)V");
                        } else {
                            ArrayList arrayList3 = new ArrayList();
                            ThreadLocal threadLocal2 = je0.c.f279565a;
                            arrayList3.add(Integer.valueOf(iA));
                            Collections.reverse(arrayList3);
                            ie0.a.d(recyclerView, arrayList3.toArray(), "com/tencent/mm/plugin/mv/ui/uic/MusicMvLyricUIC", "setCurrentTime", "(I)V", "Undefined", "scrollToPosition", "(I)V");
                            recyclerView.Z0(((Integer) arrayList3.get(0)).intValue());
                            ie0.a.f(recyclerView, "com/tencent/mm/plugin/mv/ui/uic/MusicMvLyricUIC", "setCurrentTime", "(I)V", "Undefined", "scrollToPosition", "(I)V");
                        }
                    }
                    i19 = 1;
                }
            }
            s1Var.f142607p = iA;
            MusicMvLyricView musicMvLyricViewE3 = s1Var.E3();
            if (musicMvLyricViewE3 != null && musicMvLyricViewE3.getVisibility() == 0) {
                MusicMvLyricView musicMvLyricViewE32 = s1Var.E3();
                if (musicMvLyricViewE32 != null) {
                    int i26 = MusicMvLyricView.I;
                    ah0.v.V(new com.tencent.mm.plugin.mv.ui.view.i3(musicMvLyricViewE32, i17, true));
                }
                MusicMvLyricView musicMvLyricViewE33 = s1Var.E3();
                if (musicMvLyricViewE33 != null && musicMvLyricViewE33.A != 0) {
                    WxRecyclerView wxRecyclerView = musicMvLyricViewE33.lyricRv;
                    androidx.recyclerview.widget.m2 m2VarA0 = wxRecyclerView != null ? wxRecyclerView.A0(0) : null;
                    kotlin.jvm.internal.o.e(m2VarA0, "null cannot be cast to non-null type com.tencent.mm.plugin.mv.ui.view.LyricItemDecoration");
                    com.tencent.mm.plugin.mv.ui.view.a0 a0Var = (com.tencent.mm.plugin.mv.ui.view.a0) m2VarA0;
                    if (musicMvLyricViewE33.showPreludeLenNum <= 3) {
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MusicMvCommentView", "checkPreludeTime preludeLen:%d", Long.valueOf(musicMvLyricViewE33.A));
                        musicMvLyricViewE33.showPreludeLenNum++;
                    }
                    long j16 = musicMvLyricViewE33.A;
                    a0Var.f142958r = j16;
                    long j17 = i17;
                    if (j17 < j16 && !a0Var.f142957q) {
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MusicMvCommentView", "startAnim", null);
                        a0Var.k(j17);
                        musicMvLyricViewE33.isShowLyricPrelude = true;
                        if (musicMvLyricViewE33.f142883u == 0) {
                            musicMvLyricViewE33.c(0, 0);
                        }
                    } else if (j17 > j16) {
                        if (a0Var.f142957q) {
                            com.tencent.mm.sdk.platformtools.m2.j(com.tencent.mm.plugin.mv.ui.view.a0.f142946x, "stopAnim", null);
                        }
                        a0Var.f142957q = false;
                        a0Var.f142948e.invalidate();
                        musicMvLyricViewE33.isShowLyricPrelude = false;
                        if (musicMvLyricViewE33.f142883u == 0) {
                            WxRecyclerAdapter wxRecyclerAdapter = musicMvLyricViewE33.f142870e;
                            if ((wxRecyclerAdapter == null || (data = wxRecyclerAdapter.getData()) == null || (w2Var = (com.tencent.mm.plugin.mv.ui.view.w2) data.get(0)) == null || (v2Var = w2Var.f143161d) == null || v2Var.f143151f) ? false : true) {
                                musicMvLyricViewE33.c(0, 0);
                            }
                        }
                    }
                }
            } else {
                long j18 = s1Var.f142615x;
                if (j18 != 0) {
                    int i27 = s1Var.I;
                    String str = s1Var.f142598d;
                    if (i27 <= 10) {
                        com.tencent.mm.sdk.platformtools.m2.j(str, "checkPreludeTime preludeLen:%d, ", Long.valueOf(j18));
                        s1Var.I++;
                    }
                    MusicMvLyricPreludeView musicMvLyricPreludeView = s1Var.f142614w;
                    if (musicMvLyricPreludeView != null) {
                        musicMvLyricPreludeView.setPreludeLen(s1Var.f142615x);
                        long j19 = i17;
                        if (j19 < s1Var.f142615x && !musicMvLyricPreludeView.getEnableAnim()) {
                            com.tencent.mm.sdk.platformtools.m2.j(str, "checkPreludeTime startAnim", null);
                            musicMvLyricPreludeView.setVisibility(0);
                            RecyclerView recyclerView2 = s1Var.f142602h;
                            if (recyclerView2 != null) {
                                recyclerView2.setVisibility(4);
                            }
                            musicMvLyricPreludeView.f(j19);
                            s1Var.f142616y = true;
                        } else if (j19 > s1Var.f142615x) {
                            if (musicMvLyricPreludeView.getEnableAnim()) {
                                musicMvLyricPreludeView.enableAnim = false;
                                musicMvLyricPreludeView.invalidate();
                                com.tencent.mm.sdk.platformtools.m2.j(str, "checkPreludeTime stopAnim", null);
                            }
                            s1Var.f142616y = false;
                            if (musicMvLyricPreludeView.getVisibility() == 0) {
                                musicMvLyricPreludeView.setVisibility(8);
                            }
                            RecyclerView recyclerView3 = s1Var.f142602h;
                            if (!(recyclerView3 != null && recyclerView3.getVisibility() == 0)) {
                                RecyclerView recyclerView4 = s1Var.f142602h;
                                if (recyclerView4 != null) {
                                    recyclerView4.setVisibility(0);
                                }
                                RecyclerView recyclerView5 = s1Var.f142602h;
                                if (recyclerView5 != null) {
                                    recyclerView5.setAlpha(1.0f);
                                }
                                com.tencent.mm.sdk.platformtools.m2.j(str, "scrollToFistLine", null);
                                if (s1Var.f142607p <= 0) {
                                    Iterator it5 = arrayList.iterator();
                                    while (it5.hasNext()) {
                                        RecyclerView recyclerView6 = (RecyclerView) it5.next();
                                        if (recyclerView6.getVisibility() == 0 && ((LinearLayoutManager) recyclerView6.getLayoutManager()) != null) {
                                            ArrayList arrayList4 = new ArrayList();
                                            ThreadLocal threadLocal3 = je0.c.f279565a;
                                            arrayList4.add(0);
                                            Collections.reverse(arrayList4);
                                            ie0.a.d(recyclerView6, arrayList4.toArray(), "com/tencent/mm/plugin/mv/ui/uic/MusicMvLyricUIC", "scrollToFistLine", "()V", "Undefined", "smoothScrollToPosition", "(I)V");
                                            recyclerView6.b1(((Integer) arrayList4.get(0)).intValue());
                                            ie0.a.f(recyclerView6, "com/tencent/mm/plugin/mv/ui/uic/MusicMvLyricUIC", "scrollToFistLine", "()V", "Undefined", "smoothScrollToPosition", "(I)V");
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
            ((n0) d05.z.f207384a.a(activity).a(n0.class)).f142495i.set(14, Integer.valueOf(i16));
        }
        return oh5.f0.f319900a;
    }
}
