package com.tencent.mm.plugin.mv.ui.uic;

import android.app.Activity;
import android.os.SystemClock;
import android.text.TextUtils;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.Iterator;
import java.util.LinkedList;
import wq4.ig4;
import wq4.k72;
import wq4.mg4;
import wq4.og4;
import wq4.rg4;
import wq4.ug4;
import wq4.uh4;
import wq4.vg4;
import wq4.wz0;
import wq4.xg4;
import wq4.zg4;

/* loaded from: classes9.dex */
public final class r2 implements com.tencent.mm.modelbase.u0 {

    /* renamed from: d */
    public final /* synthetic */ AppCompatActivity f142585d;

    /* renamed from: e */
    public final /* synthetic */ MusicMvMainUIC f142586e;

    public r2(AppCompatActivity appCompatActivity, MusicMvMainUIC musicMvMainUIC) {
        this.f142585d = appCompatActivity;
        this.f142586e = musicMvMainUIC;
    }

    @Override // com.tencent.mm.modelbase.u0
    public final void onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        za3.c cVar;
        String str2;
        vg4 vg4Var;
        oh5.f0 f0Var;
        com.tencent.mm.protobuf.f fVar;
        rg4 rg4Var;
        rg4 rg4Var2;
        rg4 rg4Var3;
        rg4 rg4Var4;
        ig4 ig4Var;
        xa3.u uVar;
        LinkedList linkedList;
        xg4 xg4Var;
        int i18;
        if ((n1Var instanceof za3.a) && (i18 = ((za3.a) n1Var).f443117d) != 0 && i18 != this.f142585d.hashCode()) {
            com.tencent.mm.sdk.platformtools.m2.j(this.f142586e.f142159d, "not the same page of netscene", null);
            return;
        }
        d05.u uVar2 = d05.u.f207372a;
        androidx.lifecycle.c1 c1VarA = uVar2.c(this.f142585d).a(n0.class);
        kotlin.jvm.internal.o.f(c1VarA, "get(...)");
        n0 n0Var = (n0) c1VarA;
        if (n1Var instanceof za3.p) {
            if (i16 == 0 && i17 == 0 && (xg4Var = ((za3.p) n1Var).f443174o) != null) {
                this.f142586e.K3(xg4Var);
            }
            this.f142586e.f142173u = true;
            return;
        }
        int i19 = 6;
        if (n1Var instanceof za3.q) {
            if (i16 == 0 && i17 == 0) {
                zg4 zg4Var = ((za3.q) n1Var).f443178o;
                if (zg4Var != null) {
                    MusicMvMainUIC musicMvMainUIC = this.f142586e;
                    AppCompatActivity appCompatActivity = this.f142585d;
                    String str3 = zg4Var.f416003d;
                    if (str3 != null) {
                        if (!((str3.length() > 0) && TextUtils.isEmpty(n0Var.f142495i.getString(6)))) {
                            str3 = null;
                        }
                        if (str3 != null) {
                            n0Var.f142495i.set(6, str3);
                        }
                    }
                    String str4 = zg4Var.f416004e;
                    if (str4 != null) {
                        if (!(str4.length() > 0)) {
                            str4 = null;
                        }
                        if (str4 != null) {
                            n0Var.f142495i.set(7, str4);
                        }
                    }
                    String str5 = zg4Var.f416005f;
                    if (str5 != null) {
                        if (!(str5.length() > 0)) {
                            str5 = null;
                        }
                        if (str5 != null) {
                            n0Var.f142495i.set(8, str5);
                        }
                    }
                    String str6 = zg4Var.f416006g;
                    if (str6 != null) {
                        if (!(str6.length() > 0)) {
                            str6 = null;
                        }
                        if (str6 != null) {
                            n0Var.f142495i.set(9, str6);
                        }
                    }
                    Long lValueOf = Long.valueOf(zg4Var.f416008i);
                    if (!(lValueOf.longValue() > 0)) {
                        lValueOf = null;
                    }
                    if (lValueOf != null) {
                        n0Var.f142495i.set(11, Long.valueOf(lValueOf.longValue()));
                    }
                    String str7 = zg4Var.f416009m;
                    if (str7 != null) {
                        if (!(str7.length() > 0)) {
                            str7 = null;
                        }
                        if (str7 != null) {
                            n0Var.f142495i.set(16, str7);
                        }
                    }
                    yq4.n0 n0Var2 = zg4Var.f416010n;
                    if (n0Var2 != null) {
                        n0Var.f142505v = n0Var2;
                    }
                    uh4 uh4Var = zg4Var.f416011o;
                    if (uh4Var != null) {
                        n0Var.f142507x = uh4Var;
                    }
                    String str8 = musicMvMainUIC.f142159d;
                    bb3.h1.f14026a.c(n0Var.f142495i);
                    String str9 = musicMvMainUIC.f142159d;
                    StringBuilder sb6 = new StringBuilder("resp.musician finder_username:");
                    uh4 uh4Var2 = zg4Var.f416011o;
                    sb6.append(uh4Var2 != null ? uh4Var2.f411631d : null);
                    sb6.append(" jumpType:");
                    uh4 uh4Var3 = zg4Var.f416011o;
                    sb6.append(uh4Var3 != null ? Integer.valueOf(uh4Var3.f411633f) : null);
                    com.tencent.mm.sdk.platformtools.m2.j(str9, sb6.toString(), null);
                    com.tencent.mm.sdk.platformtools.m2.j(musicMvMainUIC.f142160e, "get lyric from SongStatus " + zg4Var.f416003d, null);
                    n0Var.F3();
                    ((s1) uVar2.c(appCompatActivity).a(s1.class)).J3(n0Var.f142495i, n0Var.f142496m, false);
                    n0Var.G3();
                    ((rd5.t0) rd5.t0.f344539d).g(new p2(appCompatActivity, zg4Var));
                }
                xa3.j0.f421921a.i(this.f142585d, n0Var.f142495i, n0Var.f142494h, n0Var.D3(), n0Var.B3(), n0Var.C3());
                return;
            }
            return;
        }
        if (n1Var instanceof za3.m) {
            if (i16 == 0 && i17 == 0) {
                za3.m mVar = (za3.m) n1Var;
                wz0 wz0Var = mVar.f443164r;
                if (wz0Var != null) {
                    MusicMvMainUIC.C3(this.f142586e, wz0Var, mVar.f443160n);
                    return;
                }
                return;
            }
            MusicMvMainUIC musicMvMainUIC2 = this.f142586e;
            Iterator it = musicMvMainUIC2.f142162g.iterator();
            int i26 = 0;
            while (it.hasNext()) {
                Object next = it.next();
                int i27 = i26 + 1;
                if (i26 < 0) {
                    ph5.c0.p();
                    throw null;
                }
                db3.e eVar = (db3.e) next;
                if (eVar.f209781d.hashCode() == ((za3.m) n1Var).f443160n) {
                    xa3.u mv5 = eVar.f209781d;
                    kotlin.jvm.internal.o.g(mv5, "mv");
                    mv5.f421981r = true;
                    mv5.f421973j = null;
                    mv5.f421972i = null;
                    mv5.f421970g.clear();
                    mv5.f421974k = 0;
                    mv5.f421975l = 0;
                    mv5.f421976m = 0;
                    mv5.f421977n = false;
                    mv5.f421980q = null;
                    mv5.f421983t = null;
                    mv5.f421984u.clear();
                    com.tencent.mm.sdk.platformtools.m2.j(musicMvMainUIC2.f142159d, "notifyItemChanged5:" + i26, null);
                    musicMvMainUIC2.G3().notifyItemChanged(i26, "NetSceneMusicMvGetFinderFeedDetail_fail");
                    musicMvMainUIC2.O3(eVar.f209781d);
                }
                i26 = i27;
            }
            return;
        }
        if (n1Var instanceof za3.j) {
            if (i16 == 0 && i17 == 0) {
                MusicMvMainUIC musicMvMainUIC3 = this.f142586e;
                musicMvMainUIC3.f142172t = true;
                String str10 = musicMvMainUIC3.f142159d;
                StringBuilder sb7 = new StringBuilder("onSceneEnd MusicLiveGetBeatTrack songId:");
                za3.j jVar = (za3.j) n1Var;
                sb7.append(jVar.f443146i.getString(5));
                sb7.append(" trackPoint:");
                mg4 mg4Var = jVar.f443151q;
                sb7.append(mg4Var != null ? mg4Var.f404889d : null);
                sb7.append(" flexSize:");
                mg4 mg4Var2 = jVar.f443151q;
                sb7.append((mg4Var2 == null || (linkedList = mg4Var2.f404890e) == null) ? null : Integer.valueOf(linkedList.size()));
                com.tencent.mm.sdk.platformtools.m2.j(str10, sb7.toString(), null);
                int i28 = jVar.f443147m;
                mg4 mg4Var3 = jVar.f443151q;
                if (mg4Var3 != null) {
                    MusicMvMainUIC musicMvMainUIC4 = this.f142586e;
                    n0Var.f142504u = mg4Var3.f404890e.size();
                    Iterator it5 = musicMvMainUIC4.f142162g.iterator();
                    int i29 = 0;
                    while (true) {
                        if (!it5.hasNext()) {
                            i29 = -1;
                            uVar = null;
                            break;
                        }
                        Object next2 = it5.next();
                        int i36 = i29 + 1;
                        if (i29 < 0) {
                            ph5.c0.p();
                            throw null;
                        }
                        db3.e eVar2 = (db3.e) next2;
                        if (eVar2.f209781d.hashCode() == jVar.f443148n) {
                            uVar = eVar2.f209781d;
                            break;
                        }
                        i29 = i36;
                    }
                    if (uVar != null) {
                        if (!(i29 >= 0 && uVar.f421970g.isEmpty())) {
                            uVar = null;
                        }
                        if (uVar != null) {
                            LinkedList<Integer> break_point_ms = mg4Var3.f404889d;
                            kotlin.jvm.internal.o.f(break_point_ms, "break_point_ms");
                            int iIntValue = 0;
                            for (Integer num : break_point_ms) {
                                k72 k72Var = new k72();
                                k72Var.set(2, 0L);
                                k72Var.set(3, "");
                                k72Var.set(0, Long.valueOf(iIntValue));
                                k72Var.set(1, Integer.valueOf(num.intValue() - iIntValue));
                                k72Var.set(4, 0L);
                                uVar.f421970g.add(k72Var);
                                iIntValue = num.intValue();
                            }
                            if (iIntValue < i28) {
                                k72 k72Var2 = new k72();
                                k72Var2.set(2, 0L);
                                k72Var2.set(3, "");
                                k72Var2.set(0, Long.valueOf(iIntValue));
                                k72Var2.set(1, Integer.valueOf(i28 - iIntValue));
                                k72Var2.set(4, 0L);
                                uVar.f421970g.add(k72Var2);
                            }
                        }
                    }
                    if (musicMvMainUIC4.f142173u) {
                        com.tencent.mm.sdk.platformtools.m2.j(musicMvMainUIC4.f142159d, "get beat track notify", null);
                        com.tencent.mm.sdk.platformtools.m2.j(musicMvMainUIC4.f142159d, "notifyItemChanged6:" + i29, null);
                        musicMvMainUIC4.G3().notifyItemChanged(i29, "NetSceneMusicMvGetBeatTrack");
                        return;
                    }
                    return;
                }
                return;
            }
            return;
        }
        if (n1Var instanceof za3.g) {
            if (i16 == 0 && i17 == 0 && (ig4Var = ((za3.g) n1Var).f443140o) != null) {
                MusicMvMainUIC musicMvMainUIC5 = this.f142586e;
                n0Var.f142498o = ig4Var.f401571d;
                n0Var.f142495i.set(5, ig4Var.f401573f);
                n0Var.f142499p = ig4Var.f401572e;
                String str11 = ig4Var.f401574g;
                if (str11 == null) {
                    str11 = "";
                }
                n0Var.A = str11;
                String str12 = ig4Var.f401575h;
                n0Var.B = str12 != null ? str12 : "";
                musicMvMainUIC5.F = true;
                musicMvMainUIC5.J3();
                com.tencent.mm.sdk.platformtools.m2.j(musicMvMainUIC5.f142159d, "NetSceneMusicMvCheckPermission songId:" + ig4Var.f401573f + " mvPostPermissionBit:" + ig4Var.f401571d + " statusVerifyInfo:" + ig4Var.f401572e, null);
                return;
            }
            return;
        }
        boolean z16 = n1Var instanceof za3.o;
        if (z16) {
            if (i16 == 0 && i17 == 0) {
                za3.o oVar = z16 ? (za3.o) n1Var : null;
                String str13 = (oVar == null || (rg4Var4 = oVar.f443170n) == null) ? null : rg4Var4.f409047d;
                za3.o oVar2 = z16 ? (za3.o) n1Var : null;
                String str14 = (oVar2 == null || (rg4Var3 = oVar2.f443170n) == null) ? null : rg4Var3.f409048e;
                za3.o oVar3 = z16 ? (za3.o) n1Var : null;
                String str15 = (oVar3 == null || (rg4Var2 = oVar3.f443170n) == null) ? null : rg4Var2.f409049f;
                za3.o oVar4 = z16 ? (za3.o) n1Var : null;
                String str16 = (oVar4 == null || (rg4Var = oVar4.f443170n) == null) ? null : rg4Var.f409050g;
                com.tencent.mm.sdk.platformtools.m2.j(this.f142586e.f142159d, "get ticket token:%s, scheme:%s, description:%s, confirmText:%s", str13, str14, str15, str16);
                androidx.lifecycle.c1 c1VarA2 = uVar2.c(this.f142585d).a(n0.class);
                kotlin.jvm.internal.o.f(c1VarA2, "get(...)");
                n0 n0Var3 = (n0) c1VarA2;
                androidx.lifecycle.c1 c1VarA3 = uVar2.c(this.f142585d).a(MusicMvSongInfoUIC.class);
                kotlin.jvm.internal.o.f(c1VarA3, "get(...)");
                MusicMvSongInfoUIC musicMvSongInfoUIC = (MusicMvSongInfoUIC) c1VarA3;
                MusicMvMainUIC musicMvMainUIC6 = this.f142586e;
                db3.e eVar3 = (db3.e) ph5.n0.Y(musicMvMainUIC6.f142162g, musicMvMainUIC6.f142167o);
                xa3.u uVar3 = eVar3 != null ? eVar3.f209781d : null;
                y50.q0 q0Var = (y50.q0) bv4.n0.c(y50.q0.class);
                Activity context = this.f142586e.getContext();
                iv0.r rVarB = iv0.m.b();
                kotlin.jvm.internal.o.f(rVarB, "getMusicWrapper(...)");
                ((x50.m0) q0Var).aa(context, str13, str14, str15, str16, rVarB, musicMvSongInfoUIC.f142184d, new q2(musicMvSongInfoUIC, uVar3, this.f142586e, n0Var3));
                return;
            }
            return;
        }
        if (n1Var instanceof za3.f) {
            if (i16 == 0 && i17 == 0) {
                iv0.r rVarB2 = iv0.m.b();
                com.tencent.mm.modelbase.o oVar5 = ((za3.f) n1Var).f443136e;
                LinkedList linkedList2 = (oVar5 == null || (fVar = oVar5.f66621b.f66604a) == null) ? null : ((ug4) fVar).f411591d;
                androidx.lifecycle.c1 c1VarA4 = uVar2.c(this.f142585d).a(MusicMvSongInfoUIC.class);
                kotlin.jvm.internal.o.f(c1VarA4, "get(...)");
                MusicMvSongInfoUIC musicMvSongInfoUIC2 = (MusicMvSongInfoUIC) c1VarA4;
                androidx.lifecycle.c1 c1VarA5 = uVar2.c(this.f142585d).a(n0.class);
                kotlin.jvm.internal.o.f(c1VarA5, "get(...)");
                n0 n0Var4 = (n0) c1VarA5;
                if (linkedList2 == null || (vg4Var = (vg4) linkedList2.get(0)) == null) {
                    return;
                }
                MusicMvMainUIC musicMvMainUIC7 = this.f142586e;
                AppCompatActivity appCompatActivity2 = this.f142585d;
                if (vg4Var.f412500d != 0) {
                    com.tencent.mm.sdk.platformtools.m2.e(musicMvMainUIC7.f142159d, "errCode:" + vg4Var.f412500d + ", errMsg:" + vg4Var.f412501e, null);
                    return;
                }
                if (vg4Var.f412502f != null) {
                    if (vg4Var.f412504h == 1 && musicMvSongInfoUIC2.f142187g) {
                        ((x50.i0) ((y50.o0) bv4.n0.c(y50.o0.class))).getClass();
                        ea3.c.f220024a.a(linkedList2);
                        n0Var4.f142495i.set(6, vg4Var.f412506m);
                        rVarB2.Q = vg4Var.f412503g;
                        iv0.m.i(rVarB2);
                        n0Var4.F3();
                        ((s1) uVar2.c(appCompatActivity2).a(s1.class)).J3(n0Var4.f142495i, n0Var4.f142496m, false);
                        musicMvSongInfoUIC2.F3();
                        musicMvSongInfoUIC2.f142187g = false;
                    }
                    f0Var = oh5.f0.f319900a;
                } else {
                    f0Var = null;
                }
                if (f0Var == null) {
                    com.tencent.mm.sdk.platformtools.m2.e(musicMvMainUIC7.f142159d, "linkInfo.info is null", null);
                    return;
                }
                return;
            }
            return;
        }
        if (n1Var instanceof za3.e) {
            if (i16 == 0 && i17 == 0) {
                AppCompatActivity appCompatActivity3 = this.f142585d;
                com.tencent.mm.protobuf.f fVar2 = ((za3.e) n1Var).f443133m.f66621b.f66604a;
                kotlin.jvm.internal.o.e(fVar2, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.MusicLiveGetInteractionInfoResp");
                og4 og4Var = (og4) fVar2;
                androidx.lifecycle.c1 c1VarA6 = uVar2.c(appCompatActivity3).a(n0.class);
                kotlin.jvm.internal.o.f(c1VarA6, "get(...)");
                n0 n0Var5 = (n0) c1VarA6;
                n0Var5.C = og4Var.f406543d;
                n0Var5.D = og4Var.f406546g;
                this.f142586e.G3().notifyItemChanged(0, "UniComponent");
                return;
            }
            return;
        }
        if (n1Var instanceof za3.d) {
            if (i16 == 0 && i17 == 0) {
                AppCompatActivity appCompatActivity4 = this.f142585d;
                MusicMvMainUIC musicMvMainUIC8 = this.f142586e;
                za3.d dVar = (za3.d) n1Var;
                com.tencent.mm.protobuf.f fVar3 = dVar.f443131f.f66621b.f66604a;
                kotlin.jvm.internal.o.e(fVar3, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.mv.MMListenItemResponse");
                xq4.f fVar4 = (xq4.f) fVar3;
                androidx.lifecycle.c1 c1VarA7 = uVar2.c(appCompatActivity4).a(n0.class);
                kotlin.jvm.internal.o.f(c1VarA7, "get(...)");
                n0 n0Var6 = (n0) c1VarA7;
                n0Var6.F.clear();
                n0Var6.G.clear();
                LinkedList linkedList3 = fVar4.f427092d;
                if (linkedList3 == null || linkedList3.size() <= 0) {
                    com.tencent.mm.sdk.platformtools.m2.e(musicMvMainUIC8.f142159d, "NetSceneMMListenItem music results is empty", null);
                    return;
                }
                LinkedList<xq4.h> results = fVar4.f427092d;
                kotlin.jvm.internal.o.f(results, "results");
                for (xq4.h hVar : results) {
                    if (hVar != null && (str2 = hVar.f427113d) != null) {
                        n0Var6.F.add(str2);
                        com.tencent.mm.sdk.platformtools.m2.j(musicMvMainUIC8.f142159d, "NetSceneMMListenItem tingIds:" + hVar.f427113d, null);
                    }
                }
                if (n0Var6.F.size() <= 0) {
                    com.tencent.mm.sdk.platformtools.m2.e(musicMvMainUIC8.f142159d, "NetSceneMMListenItem tingIds is empty, don't getMusicStory", null);
                    return;
                }
                LinkedList linkedList4 = n0Var6.F;
                String str17 = dVar.f443129d;
                musicMvMainUIC8.getClass();
                com.tencent.mm.sdk.platformtools.m2.j(musicMvMainUIC8.f142159d, "getMusicStory ids size:", Integer.valueOf(linkedList4.size()));
                AppCompatActivity activity = musicMvMainUIC8.getActivity();
                kotlin.jvm.internal.o.g(activity, "activity");
                androidx.lifecycle.c1 c1VarA8 = d05.z.f207384a.a(activity).a(n0.class);
                kotlin.jvm.internal.o.f(c1VarA8, "get(...)");
                rg0.j1.d().g(new za3.c(linkedList4, 1, ((n0) c1VarA8).f142495i.getString(18), str17));
                return;
            }
            return;
        }
        if ((n1Var instanceof za3.c) && i16 == 0 && i17 == 0) {
            MusicMvMainUIC musicMvMainUIC9 = this.f142586e;
            AppCompatActivity activity2 = this.f142585d;
            za3.c cVar2 = (za3.c) n1Var;
            com.tencent.mm.protobuf.f fVar5 = cVar2.f443127f.f66621b.f66604a;
            kotlin.jvm.internal.o.e(fVar5, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.mv.MMListenGetLyricResponse");
            com.tencent.mm.sdk.platformtools.m2.j(musicMvMainUIC9.f142159d, "NetSceneMMListenGetLyric get music listen lyric callback", null);
            LinkedList linkedList5 = ((xq4.d) fVar5).f427087d;
            if (linkedList5 != null) {
                int i37 = 0;
                for (Object obj : linkedList5) {
                    int i38 = i37 + 1;
                    if (i37 < 0) {
                        ph5.c0.p();
                        throw null;
                    }
                    xq4.a aVar = (xq4.a) obj;
                    com.tencent.mm.sdk.platformtools.m2.j(musicMvMainUIC9.f142159d, "getLyricRespItem.lyric:%s", aVar.f427078d);
                    if (aVar.f427078d != null) {
                        kotlin.jvm.internal.o.g(activity2, "activity");
                        d05.z zVar = d05.z.f207384a;
                        androidx.lifecycle.c1 c1VarA9 = zVar.a(activity2).a(n0.class);
                        kotlin.jvm.internal.o.f(c1VarA9, "get(...)");
                        n0 n0Var7 = (n0) c1VarA9;
                        n0Var7.f142495i.set(i19, aVar.f427078d);
                        n0Var7.F3();
                        n0Var7.f142497n = false;
                        ((s1) zVar.a(activity2).a(s1.class)).J3(n0Var7.f142495i, n0Var7.f142496m, true);
                        com.tencent.mm.sdk.platformtools.m2.j(musicMvMainUIC9.f142159d, "putLyricsCache cacheKey:%s", cVar2.f443125d);
                        xa3.y yVar = xa3.y.f422004a;
                        String key = cVar2.f443125d;
                        String str18 = aVar.f427078d;
                        kotlin.jvm.internal.o.d(str18);
                        kotlin.jvm.internal.o.g(key, "key");
                        boolean z17 = x8.f182599a;
                        long jElapsedRealtime = SystemClock.elapsedRealtime();
                        cVar = cVar2;
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Mv.MusicMvCgiRetCache", "putLyricsCache, key:" + key + ", timestamp:" + jElapsedRealtime, null);
                        xa3.y.f422007d.put(new xa3.d0(key), new xa3.c0(str18, jElapsedRealtime));
                        yVar.a(jElapsedRealtime);
                    } else {
                        cVar = cVar2;
                    }
                    cVar2 = cVar;
                    i37 = i38;
                    i19 = 6;
                }
            }
        }
    }
}
