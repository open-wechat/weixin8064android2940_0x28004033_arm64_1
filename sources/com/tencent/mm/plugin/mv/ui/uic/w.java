package com.tencent.mm.plugin.mv.ui.uic;

import android.view.View;
import com.tencent.mm.plugin.mvvmlist.MvvmList;
import com.tencent.mm.view.recyclerview.WxLinearLayoutManager;
import wq4.j05;

/* loaded from: classes4.dex */
public final class w implements at4.a {

    /* renamed from: d */
    public final /* synthetic */ c0 f142692d;

    /* renamed from: e */
    public final /* synthetic */ b f142693e;

    public w(c0 c0Var, b bVar) {
        this.f142692d = c0Var;
        this.f142693e = bVar;
    }

    @Override // at4.a
    public void onChanged(Object obj) {
        j05 j05Var;
        hb3.a state = (hb3.a) obj;
        kotlin.jvm.internal.o.g(state, "state");
        if (!(state.f233567d instanceof hb3.b) || (j05Var = state.f260458e) == null) {
            return;
        }
        ab3.k kVar = new ab3.k(j05Var);
        c0 c0Var = this.f142692d;
        c0Var.getClass();
        MusicMvAlbumPreviewSelectedUIC$MvPreviewLiveList musicMvAlbumPreviewSelectedUIC$MvPreviewLiveList = new MvvmList<ab3.j>(c0Var, kVar, new pb3.n0()) { // from class: com.tencent.mm.plugin.mv.ui.uic.MusicMvAlbumPreviewSelectedUIC$MvPreviewLiveList
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public MusicMvAlbumPreviewSelectedUIC$MvPreviewLiveList(c0 c0Var2, qb3.f kVar2, pb3.n0 config) {
                super(kVar2, config, c0Var2.getActivity(), null, null, 24, null);
                kotlin.jvm.internal.o.g(kVar2, "dataSource");
                kotlin.jvm.internal.o.g(config, "config");
            }

            @Override // com.tencent.mm.plugin.mvvmlist.MvvmList
            public String c() {
                return "MicroMsg.Mv.MusicMvAlbumPreviewSelectedUIC";
            }
        };
        c0Var2.f142254g = musicMvAlbumPreviewSelectedUIC$MvPreviewLiveList;
        androidx.lifecycle.g0 g0Var = musicMvAlbumPreviewSelectedUIC$MvPreviewLiveList.f143245u;
        if (g0Var != null) {
            g0Var.observe(c0Var2.getActivity(), new u(c0Var2));
        }
        MusicMvAlbumPreviewSelectedUIC$MvPreviewLiveList musicMvAlbumPreviewSelectedUIC$MvPreviewLiveList2 = c0Var2.f142254g;
        if (musicMvAlbumPreviewSelectedUIC$MvPreviewLiveList2 != null) {
            c0Var2.f142255h = new pb3.t0(musicMvAlbumPreviewSelectedUIC$MvPreviewLiveList2, new c75.s() { // from class: com.tencent.mm.plugin.mv.ui.uic.MusicMvAlbumPreviewSelectedUIC$buildItemConvertFactory$1
                @Override // c75.s
                public c75.r getItemConvert(int type) {
                    return new ab3.l();
                }
            }, false);
        }
        c0.B3(c0Var2).setAdapter(c0Var2.f142255h);
        c0.B3(c0Var2).setLayoutManager((WxLinearLayoutManager) ((oh5.n) c0Var2.f142253f).getValue());
        c0.B3(c0Var2).N(new r(c0Var2));
        int iB = is4.a.b(com.tencent.mm.sdk.platformtools.a3.f181960a, 10);
        View view = new View(c0Var2.getActivity());
        view.setPadding(iB, 0, 0, 0);
        pb3.t0 t0Var = c0Var2.f142255h;
        if (t0Var != null) {
            c75.n0.Q(t0Var, view, view.hashCode(), false, 4, null);
        }
        View view2 = new View(c0Var2.getActivity());
        view2.setPadding(iB, 0, 0, 0);
        pb3.t0 t0Var2 = c0Var2.f142255h;
        if (t0Var2 != null) {
            c75.n0.L(t0Var2, view2, view2.hashCode(), false, 4, null);
        }
        pb3.t0 t0Var3 = c0Var2.f142255h;
        if (t0Var3 != null) {
            t0Var3.f20416o = new v(this.f142693e);
        }
        if (j05Var.f402011e.size() > 0) {
            c0.B3(c0Var2).setVisibility(0);
            c0Var2.C3().setEnabled(true);
        } else {
            c0.B3(c0Var2).setVisibility(8);
            c0Var2.C3().setEnabled(false);
        }
    }
}
