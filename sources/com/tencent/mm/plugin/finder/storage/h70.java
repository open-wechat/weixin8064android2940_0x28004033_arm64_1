package com.tencent.mm.plugin.finder.storage;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import com.tencent.mm.autogen.mmdata.rpt.MvCardActionReportStruct;
import wq4.bb2;
import wq4.rh4;

/* loaded from: classes9.dex */
public final class h70 {

    /* renamed from: a */
    public static final h70 f119756a = new h70();

    public static void k(h70 h70Var, Context context, bb2 bb2Var, String str, boolean z16, gf5.vc0 vc0Var, int i16, Object obj) {
        boolean z17 = (i16 & 8) != 0 ? true : z16;
        gf5.vc0 vc0Var2 = (i16 & 16) != 0 ? gf5.vc0.TingScene_FinderProfileMusic : vc0Var;
        gf5.kb0 kb0VarD = h70Var.d(bb2Var, str);
        boolean zI = x74.l.f421331a.i(context);
        x74.e eVar = new x74.e(null, 0, h70Var.b(context, vc0Var2).f245476d, z17, null, null, 0, 0, false, false, null, null, null, null, null, null, false, false, null, null, false, null, false, 8388595, null);
        eVar.f421313s.f421320c = zI;
        vj.i9 i9VarF = h70Var.f();
        String strB = kb0VarD.b();
        kotlin.jvm.internal.o.f(strB, "getClientId(...)");
        ((f74.k8) i9VarF).ob(strB, kb0VarD, eVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean a(String musicId, boolean z16) {
        kotlin.jvm.internal.o.g(musicId, "musicId");
        if ((musicId.length() == 0) == true) {
            f74.k8 k8Var = (f74.k8) f();
            f74.k8 k8Var2 = k8Var.cb() ? k8Var : null;
            if (k8Var2 != null) {
                k8Var2.lb();
            }
            if (iv0.m.c()) {
                MvCardActionReportStruct mvCardActionReportStruct = new MvCardActionReportStruct();
                mvCardActionReportStruct.f56549j = 2L;
                mvCardActionReportStruct.f56550k = 8L;
                pp2.fb.b(mvCardActionReportStruct);
                iv0.m.f();
            }
            return false;
        }
        if (z16) {
            if (!h(musicId, true)) {
                return false;
            }
            ((f74.k8) f()).lb();
            com.tencent.mm.sdk.platformtools.m2.j("FinderMvLogic", "stopMusic", null);
            return true;
        }
        iv0.r rVarB = iv0.m.b();
        if ((rVarB != null ? rVarB.f272608e : null) == null || !com.tencent.mm.sdk.platformtools.x8.D0(rVarB.f272608e, musicId) || !iv0.m.c()) {
            return false;
        }
        MvCardActionReportStruct mvCardActionReportStruct2 = new MvCardActionReportStruct();
        mvCardActionReportStruct2.f56549j = 2L;
        mvCardActionReportStruct2.f56550k = 8L;
        pp2.fb.b(mvCardActionReportStruct2);
        iv0.m.f();
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final gf5.vc0 b(Context context, gf5.vc0 scene) {
        Intent intent;
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(scene, "scene");
        if (context instanceof vj.d9) {
            if (((vj.d9) context).getF103741s()) {
                int iOrdinal = scene.ordinal();
                return iOrdinal != 116 ? iOrdinal != 126 ? iOrdinal != 134 ? iOrdinal != 128 ? iOrdinal != 129 ? scene : gf5.vc0.TingScene_FinderProfileCategoryHalfScreen : gf5.vc0.TingScene_FinderProfileSingerHalfScreen : gf5.vc0.TingScene_FinderProfileAudioHalfScreen : gf5.vc0.TingScene_FinderProfileMusicHalfScreen : gf5.vc0.TingScene_BrandProfileHalfScreen;
            }
            Activity activity = context instanceof Activity ? (Activity) context : null;
            boolean z16 = false;
            if (activity != null && (intent = activity.getIntent()) != null && j45.t.c(intent)) {
                z16 = true;
            }
            if (z16 && g70.f119705a[scene.ordinal()] == 4) {
                return gf5.vc0.TingScene_FinderProfileAudioTabFromFinder;
            }
        }
        return scene;
    }

    public final iv0.r c(bb2 musicInfo, String musicId, int i16) {
        kotlin.jvm.internal.o.g(musicInfo, "musicInfo");
        kotlin.jvm.internal.o.g(musicId, "musicId");
        iv0.r rVar = new iv0.r();
        rVar.f272607d = i16;
        rVar.f272608e = musicId;
        rVar.f272620t = musicInfo.getString(6);
        rVar.f272612i = musicInfo.getString(4);
        rVar.f272610g = musicInfo.getString(2);
        rVar.f272611h = musicInfo.getString(3);
        rVar.f272613m = musicInfo.getString(8);
        rVar.f272624x = musicInfo.getString(1);
        rVar.f272616p = musicInfo.getString(7);
        rVar.f272614n = musicInfo.getString(5);
        rVar.T = true;
        rVar.P = musicInfo.getString(0);
        rVar.M = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).ya(iw1.d0.clicfg_new_music_use_network_data_play, v55.y.RepairerConfig_Mv_UseNetworkDataPlay_Int, 0) == 1;
        return rVar;
    }

    public final gf5.kb0 d(bb2 bb2Var, String str) {
        gf5.fz fzVar = new gf5.fz();
        fzVar.A(1);
        gf5.d10 d10Var = new gf5.d10();
        String string = bb2Var.getString(2);
        if (string == null) {
            string = "";
        }
        d10Var.D(string);
        String string2 = bb2Var.getString(3);
        if (string2 == null) {
            string2 = "";
        }
        d10Var.C(string2);
        String string3 = bb2Var.getString(7);
        if (string3 == null) {
            string3 = "";
        }
        d10Var.B(string3);
        String string4 = bb2Var.getString(5);
        if (string4 == null) {
            string4 = "";
        }
        d10Var.z(string4);
        String string5 = bb2Var.getString(6);
        if (string5 == null) {
            string5 = "";
        }
        d10Var.y(string5);
        String string6 = bb2Var.getString(4);
        if (string6 == null) {
            string6 = "";
        }
        d10Var.s(string6);
        String string7 = bb2Var.getString(8);
        if (string7 == null) {
            string7 = "";
        }
        d10Var.t(string7);
        String string8 = bb2Var.getString(0);
        if (string8 == null) {
            string8 = "";
        }
        d10Var.A(string8);
        fzVar.y(d10Var);
        String strP = fzVar.j().p();
        if (strP == null) {
            strP = "";
        }
        fzVar.r(strP);
        String strM = fzVar.j().m();
        if (strM == null) {
            strM = "";
        }
        fzVar.z(strM);
        String strC = fzVar.j().c();
        fzVar.s(strC != null ? strC : "");
        fzVar.w(true);
        gf5.kb0 kb0Var = new gf5.kb0();
        kb0Var.j(fzVar);
        if (str.length() == 0) {
            str = fzVar.getListenId();
        }
        if (str.length() == 0) {
            str = String.valueOf(System.currentTimeMillis());
        }
        kb0Var.g(str);
        return kb0Var;
    }

    public final void e(bb2 bb2Var, String str, int i16, rh4 rh4Var, boolean z16) {
        iv0.r rVarC = c(bb2Var, str, i16);
        if (!z16) {
            rVarC.N = false;
        }
        jv0.i iVar = (jv0.i) bv4.n0.c(jv0.i.class);
        iv0.t tVarA = iv0.t.a(str, rh4Var);
        ((da3.j1) iVar).getClass();
        da3.q0.e(rVarC, tVarA);
        if (rh4Var != null) {
            if (!(!com.tencent.mm.sdk.platformtools.x8.K0(rh4Var.getString(11)))) {
                rh4Var = null;
            }
            if (rh4Var != null) {
                rVarC.P = rh4Var.getString(11);
            }
        }
        iv0.m.i(rVarC);
    }

    public final vj.i9 f() {
        return (vj.i9) bv4.n0.c(vj.i9.class);
    }

    public final boolean g(Context context, bb2 musicSongInfo, String musicId, boolean z16, gf5.vc0 scene) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(musicSongInfo, "musicSongInfo");
        kotlin.jvm.internal.o.g(musicId, "musicId");
        kotlin.jvm.internal.o.g(scene, "scene");
        gf5.kb0 kb0VarD = d(musicSongInfo, musicId);
        vj.h9.d(((f74.k8) f()).Ka(), context, true, kb0VarD, new x74.e(null, 0, scene.f245476d, z16, null, null, 0, 0, false, false, null, null, null, null, null, null, false, false, null, null, false, null, false, 8388595, null), null, null, scene, null, 176, null);
        ((f74.b6) ((vj.g9) bv4.n0.c(vj.g9.class))).ma(kb0VarD, scene);
        fk2.h0.f230346a.a(context, "Ting");
        return true;
    }

    public final boolean h(String playId, boolean z16) {
        kotlin.jvm.internal.o.g(playId, "playId");
        if (z16) {
            return ((f74.k8) f()).hb(playId);
        }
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

    public final boolean i(Context context, bb2 musicSongInfo, String musicId, int i16, rh4 rh4Var, boolean z16, gf5.vc0 tingScene) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(musicSongInfo, "musicSongInfo");
        kotlin.jvm.internal.o.g(musicId, "musicId");
        kotlin.jvm.internal.o.g(tingScene, "tingScene");
        if (z16) {
            if (h(musicId, true)) {
                ((f74.k8) f()).Zb();
                com.tencent.mm.sdk.platformtools.m2.j("FinderMvLogic", "stopMusic", null);
                return true;
            }
            com.tencent.mm.sdk.platformtools.m2.j("FinderMvLogic", "playMusic", null);
            k(this, context, musicSongInfo, musicId, false, tingScene, 8, null);
            return false;
        }
        iv0.r rVarB = iv0.m.b();
        if ((rVarB != null ? rVarB.f272608e : null) == null || !com.tencent.mm.sdk.platformtools.x8.D0(rVarB.f272608e, musicId)) {
            com.tencent.mm.sdk.platformtools.m2.j("FinderMvLogic", "playMusic", null);
            e(musicSongInfo, musicId, i16, rh4Var, z16);
        } else {
            if (iv0.m.c()) {
                MvCardActionReportStruct mvCardActionReportStruct = new MvCardActionReportStruct();
                mvCardActionReportStruct.f56549j = 2L;
                mvCardActionReportStruct.f56550k = 8L;
                pp2.fb.b(mvCardActionReportStruct);
                iv0.m.j();
                return true;
            }
            e(musicSongInfo, musicId, i16, rh4Var, z16);
        }
        return false;
    }
}
