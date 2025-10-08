package com.tencent.mm.plugin.mv.ui.uic;

import com.tencent.mm.plugin.mvvmlist.MvvmList;
import com.tencent.mm.view.recyclerview.WxLinearLayoutManager;
import wq4.j05;

/* loaded from: classes4.dex */
public final class h implements at4.a {

    /* renamed from: d */
    public final /* synthetic */ q f142339d;

    public h(q qVar) {
        this.f142339d = qVar;
    }

    @Override // at4.a
    public void onChanged(Object obj) {
        androidx.lifecycle.g0 g0Var;
        hb3.a state = (hb3.a) obj;
        kotlin.jvm.internal.o.g(state, "state");
        ft4.d dVar = state.f233567d;
        if (dVar == null || !(dVar instanceof hb3.b)) {
            return;
        }
        j05 j05Var = ((hb3.b) dVar).f260460b;
        ab3.g gVar = new ab3.g(j05Var);
        final q qVar = this.f142339d;
        qVar.f142550h = gVar;
        gVar.f2154e = j05Var.f402012f;
        MusicMvAlbumPreviewRecyclerUIC$MvPreviewLiveList musicMvAlbumPreviewRecyclerUIC$MvPreviewLiveList = new MvvmList<ab3.j>(qVar, gVar, new pb3.n0()) { // from class: com.tencent.mm.plugin.mv.ui.uic.MusicMvAlbumPreviewRecyclerUIC$MvPreviewLiveList
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public MusicMvAlbumPreviewRecyclerUIC$MvPreviewLiveList(final q qVar2, qb3.f gVar2, pb3.n0 config) {
                super(gVar2, config, qVar2.getActivity(), null, null, 24, null);
                kotlin.jvm.internal.o.g(gVar2, "dataSource");
                kotlin.jvm.internal.o.g(config, "config");
            }

            @Override // com.tencent.mm.plugin.mvvmlist.MvvmList
            public String c() {
                return "MicroMsg.Mv.MusicMvAlbumPreviewRecyclerUIC";
            }
        };
        qVar2.f142551i = musicMvAlbumPreviewRecyclerUIC$MvPreviewLiveList;
        qVar2.f142552m = new pb3.t0(musicMvAlbumPreviewRecyclerUIC$MvPreviewLiveList, new c75.s() { // from class: com.tencent.mm.plugin.mv.ui.uic.MusicMvAlbumPreviewRecyclerUIC$buildItemConvertFactory$1
            @Override // c75.s
            public c75.r getItemConvert(int type) {
                return type != 1 ? type != 3 ? new ab3.f(qVar2.D3()) : new ab3.i(qVar2.D3()) : new ab3.a();
            }
        }, false);
        qVar2.getRecyclerView().setAdapter(qVar2.f142552m);
        qVar2.getRecyclerView().setLayoutManager((WxLinearLayoutManager) ((oh5.n) qVar2.f142547e).getValue());
        ((com.tencent.mm.plugin.mv.ui.view.i) ((oh5.n) qVar2.f142548f).getValue()).b(qVar2.getRecyclerView());
        MusicMvAlbumPreviewRecyclerUIC$MvPreviewLiveList musicMvAlbumPreviewRecyclerUIC$MvPreviewLiveList2 = qVar2.f142551i;
        if (musicMvAlbumPreviewRecyclerUIC$MvPreviewLiveList2 == null || (g0Var = musicMvAlbumPreviewRecyclerUIC$MvPreviewLiveList2.f143245u) == null) {
            return;
        }
        g0Var.observe(qVar2.getActivity(), new g(qVar2, dVar));
    }
}
