package com.tencent.mm.plugin.mv.ui.uic;

import com.tencent.mm.plugin.mvvmlist.MvvmList;
import wq4.j05;

/* loaded from: classes4.dex */
public final class j implements at4.a {

    /* renamed from: d */
    public final /* synthetic */ q f142397d;

    public j(q qVar) {
        this.f142397d = qVar;
    }

    @Override // at4.a
    public void onChanged(Object obj) {
        hb3.a state = (hb3.a) obj;
        kotlin.jvm.internal.o.g(state, "state");
        ft4.d dVar = state.f233567d;
        if (dVar == null || !(dVar instanceof hb3.d)) {
            return;
        }
        hb3.d dVar2 = (hb3.d) dVar;
        int iOrdinal = dVar2.f260465b.ordinal();
        q qVar = this.f142397d;
        ab3.j jVar = dVar2.f260466c;
        if (iOrdinal == 0) {
            qVar.C3().setChecked(jVar.f2165h);
            return;
        }
        if (iOrdinal != 1) {
            return;
        }
        qVar.C3().setChecked(jVar.f2165h);
        ab3.g gVar = qVar.f142550h;
        String str = jVar.f2164g;
        if (gVar != null) {
            gVar.f2154e = str;
        }
        MusicMvAlbumPreviewRecyclerUIC$MvPreviewLiveList musicMvAlbumPreviewRecyclerUIC$MvPreviewLiveList = qVar.f142551i;
        if (musicMvAlbumPreviewRecyclerUIC$MvPreviewLiveList != null) {
            MvvmList.q(musicMvAlbumPreviewRecyclerUIC$MvPreviewLiveList, null, 1, null);
        }
        j05 j05Var = state.f260458e;
        if (j05Var != null) {
            MusicMvAlbumPreviewRecyclerUIC$MvPreviewLiveList musicMvAlbumPreviewRecyclerUIC$MvPreviewLiveList2 = qVar.f142551i;
            pb3.n0 n0Var = musicMvAlbumPreviewRecyclerUIC$MvPreviewLiveList2 != null ? musicMvAlbumPreviewRecyclerUIC$MvPreviewLiveList2.f143232e : null;
            if (n0Var == null) {
                return;
            }
            n0Var.d(q.B3(qVar, j05Var, str, jVar.f2161d));
        }
    }
}
