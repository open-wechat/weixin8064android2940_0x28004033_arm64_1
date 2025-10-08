package com.tencent.mm.plugin.mv.ui.uic;

/* loaded from: classes4.dex */
public final class g implements androidx.lifecycle.k0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ q f142320d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ft4.d f142321e;

    public g(q qVar, ft4.d dVar) {
        this.f142320d = qVar;
        this.f142321e = dVar;
    }

    @Override // androidx.lifecycle.k0
    public void onChanged(Object obj) {
        androidx.lifecycle.g0 g0Var;
        qb3.o oVar = (qb3.o) obj;
        if ((oVar != null ? oVar.f335231a : null) == qb3.p.f335235f) {
            q qVar = this.f142320d;
            qVar.getRecyclerView().post(new f(qVar, this.f142321e));
            MusicMvAlbumPreviewRecyclerUIC$MvPreviewLiveList musicMvAlbumPreviewRecyclerUIC$MvPreviewLiveList = qVar.f142551i;
            if (musicMvAlbumPreviewRecyclerUIC$MvPreviewLiveList == null || (g0Var = musicMvAlbumPreviewRecyclerUIC$MvPreviewLiveList.f143245u) == null) {
                return;
            }
            g0Var.removeObserver(this);
        }
    }
}
