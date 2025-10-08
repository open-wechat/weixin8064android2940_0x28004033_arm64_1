package com.tencent.mm.plugin.mv.ui.uic;

/* loaded from: classes4.dex */
public final class z implements at4.a {

    /* renamed from: d */
    public final /* synthetic */ c0 f142744d;

    public z(c0 c0Var) {
        this.f142744d = c0Var;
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
        c0 c0Var = this.f142744d;
        ab3.j jVar = dVar2.f260466c;
        if (iOrdinal == 0 || iOrdinal == 1) {
            MusicMvAlbumPreviewSelectedUIC$MvPreviewLiveList musicMvAlbumPreviewSelectedUIC$MvPreviewLiveList = c0Var.f142254g;
            if (musicMvAlbumPreviewSelectedUIC$MvPreviewLiveList != null) {
                musicMvAlbumPreviewSelectedUIC$MvPreviewLiveList.x(new y(jVar));
                return;
            }
            return;
        }
        if (iOrdinal != 2) {
            return;
        }
        if (!jVar.f2165h) {
            MusicMvAlbumPreviewSelectedUIC$MvPreviewLiveList musicMvAlbumPreviewSelectedUIC$MvPreviewLiveList2 = c0Var.f142254g;
            if (musicMvAlbumPreviewSelectedUIC$MvPreviewLiveList2 != null) {
                musicMvAlbumPreviewSelectedUIC$MvPreviewLiveList2.t(jVar);
                return;
            }
            return;
        }
        ab3.j jVar2 = (ab3.j) jVar.F0();
        jVar2.f2162e = 0;
        MusicMvAlbumPreviewSelectedUIC$MvPreviewLiveList musicMvAlbumPreviewSelectedUIC$MvPreviewLiveList3 = c0Var.f142254g;
        if (musicMvAlbumPreviewSelectedUIC$MvPreviewLiveList3 != null) {
            musicMvAlbumPreviewSelectedUIC$MvPreviewLiveList3.y(jVar2, true);
        }
        MusicMvAlbumPreviewSelectedUIC$MvPreviewLiveList musicMvAlbumPreviewSelectedUIC$MvPreviewLiveList4 = c0Var.f142254g;
        if (musicMvAlbumPreviewSelectedUIC$MvPreviewLiveList4 != null) {
            musicMvAlbumPreviewSelectedUIC$MvPreviewLiveList4.x(new x(jVar));
        }
    }
}
