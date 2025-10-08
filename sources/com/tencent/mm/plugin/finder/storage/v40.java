package com.tencent.mm.plugin.finder.storage;

import wq4.i72;
import wq4.rh4;

/* loaded from: classes9.dex */
public final class v40 {

    /* renamed from: a */
    public static final v40 f120541a = new v40();

    public final iv0.r a(i72 i72Var, String str, int i16) {
        iv0.r rVar = new iv0.r();
        rVar.f272607d = i16;
        rVar.f272608e = str;
        rVar.f272620t = i72Var.getString(3);
        rVar.f272612i = i72Var.getString(7);
        rVar.f272610g = i72Var.getString(0);
        rVar.f272611h = i72Var.getString(1);
        rVar.f272613m = i72Var.getString(8);
        rVar.f272624x = i72Var.getString(8);
        rVar.f272616p = i72Var.getString(4);
        rVar.f272614n = i72Var.getString(2);
        rVar.T = true;
        rVar.M = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).ya(iw1.d0.clicfg_new_music_use_network_data_play, v55.y.RepairerConfig_Mv_UseNetworkDataPlay_Int, 0) == 1;
        if (!com.tencent.mm.sdk.platformtools.x8.K0(i72Var.getString(18))) {
            rVar.P = i72Var.getString(18);
        }
        return rVar;
    }

    public final gf5.kb0 b(i72 musicSongInfo, String musicId) {
        kotlin.jvm.internal.o.g(musicSongInfo, "musicSongInfo");
        kotlin.jvm.internal.o.g(musicId, "musicId");
        gf5.fz fzVar = new gf5.fz();
        fzVar.A(1);
        gf5.d10 d10Var = new gf5.d10();
        d10Var.D(musicSongInfo.getString(0));
        d10Var.C(musicSongInfo.getString(1));
        d10Var.B(musicSongInfo.getString(4));
        d10Var.z(musicSongInfo.getString(2));
        d10Var.y(musicSongInfo.getString(3));
        d10Var.s(musicSongInfo.getString(7));
        d10Var.t(musicSongInfo.getString(8));
        d10Var.A(musicSongInfo.getString(18));
        d10Var.w(musicSongInfo.getString(13));
        d10Var.f239165s = musicSongInfo.getString(12);
        d10Var.f239162p0[13] = true;
        fzVar.y(d10Var);
        fzVar.r(fzVar.j().p());
        fzVar.z(fzVar.j().m());
        fzVar.s(fzVar.j().c());
        gf5.kb0 kb0Var = new gf5.kb0();
        kb0Var.j(fzVar);
        kb0Var.g(musicId);
        return kb0Var;
    }

    public final boolean c(String playId) {
        kotlin.jvm.internal.o.g(playId, "playId");
        iv0.r rVarB = iv0.m.b();
        if ((rVarB != null ? rVarB.f272608e : null) != null && rVarB.f272607d == 0 && iv0.m.c()) {
            try {
                if (com.tencent.mm.sdk.platformtools.x8.D0(rVarB.f272608e, playId)) {
                    return true;
                }
            } catch (Exception unused) {
            }
        }
        return false;
    }

    public final void d(i72 musicSongInfo, String musicId, int i16, String musicCoverUrl) {
        kotlin.jvm.internal.o.g(musicSongInfo, "musicSongInfo");
        kotlin.jvm.internal.o.g(musicId, "musicId");
        kotlin.jvm.internal.o.g(musicCoverUrl, "musicCoverUrl");
        if (c(musicId)) {
            com.tencent.mm.sdk.platformtools.m2.j("FinderMvLogic", "same music", null);
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("FinderMvLogic", "playMusic", null);
        iv0.r rVarA = a(musicSongInfo, musicId, i16);
        jv0.i iVar = (jv0.i) bv4.n0.c(jv0.i.class);
        iv0.t tVar = new iv0.t();
        tVar.f272627a = musicId;
        tVar.f272629c = musicCoverUrl;
        ((da3.j1) iVar).getClass();
        da3.q0.e(rVarA, tVar);
        iv0.m.i(rVarA);
    }

    public final void e(i72 musicSongInfo, String musicId, int i16, rh4 rh4Var) {
        kotlin.jvm.internal.o.g(musicSongInfo, "musicSongInfo");
        kotlin.jvm.internal.o.g(musicId, "musicId");
        if (c(musicId)) {
            com.tencent.mm.sdk.platformtools.m2.j("FinderMvLogic", "same music", null);
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("FinderMvLogic", "playMusic", null);
        iv0.r rVarA = a(musicSongInfo, musicId, i16);
        jv0.i iVar = (jv0.i) bv4.n0.c(jv0.i.class);
        iv0.t tVarA = iv0.t.a(musicId, rh4Var);
        ((da3.j1) iVar).getClass();
        da3.q0.e(rVarA, tVarA);
        if (rh4Var != null) {
            if (!(!com.tencent.mm.sdk.platformtools.x8.K0(rh4Var.getString(11)))) {
                rh4Var = null;
            }
            if (rh4Var != null) {
                rVarA.P = rh4Var.getString(11);
            }
        }
        iv0.m.i(rVarA);
    }
}
