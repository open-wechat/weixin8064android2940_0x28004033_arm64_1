package com.tencent.mm.feature.finder.live;

import com.tencent.mm.autogen.mmdata.rpt.FinderLiveEntranceLogStruct;

@cv4.b
/* loaded from: classes3.dex */
public final class i1 extends bv4.w implements s00.q0 {
    public void aa(long j16, long j17, long j18, String anchorUsername, int i16) {
        kotlin.jvm.internal.o.g(anchorUsername, "anchorUsername");
        yc2.u1 u1Var = yc2.u1.f434585e;
        if (j16 != 1) {
            u1Var = yc2.u1.f434586f;
            if (j16 != 2) {
                u1Var = yc2.u1.f434587g;
                if (j16 != 3) {
                    u1Var = yc2.u1.f434588h;
                    if (j16 != 4) {
                        u1Var = yc2.u1.f434589i;
                        if (j16 != 5) {
                            u1Var = yc2.u1.f434590m;
                            if (j16 != 6) {
                                u1Var = yc2.u1.f434591n;
                                if (j16 != 7) {
                                    u1Var = yc2.u1.f434592o;
                                    if (j16 != 8) {
                                        u1Var = yc2.u1.f434593p;
                                        if (j16 != 9) {
                                            u1Var = yc2.u1.f434594q;
                                            if (j16 != 10) {
                                                u1Var = yc2.u1.f434595r;
                                                if (j16 != 11) {
                                                    u1Var = yc2.u1.f434596s;
                                                    if (j16 != 23) {
                                                        u1Var = yc2.u1.f434597t;
                                                        if (j16 != 12) {
                                                            u1Var = yc2.u1.f434598u;
                                                            if (j16 != 13) {
                                                                throw new IllegalArgumentException("Unknown exploreType " + j16);
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        yc2.h0 h0Var = (yc2.h0) bv4.n0.c(yc2.h0.class);
        long j19 = i16;
        yc2.m1 m1Var = yc2.m1.f434097d;
        h0Var.ya(j19, "temp_6");
        ((yc2.h0) bv4.n0.c(yc2.h0.class)).getClass();
        yc2.h4.o(yc2.h0.f433913i, u1Var, 0, null, 6, null);
        FinderLiveEntranceLogStruct finderLiveEntranceLogStruct = new FinderLiveEntranceLogStruct();
        ((yc2.h0) bv4.n0.c(yc2.h0.class)).Ba(finderLiveEntranceLogStruct, anchorUsername);
        finderLiveEntranceLogStruct.t(ah0.v.t(j17));
        finderLiveEntranceLogStruct.f54295e = j18;
        ((mz.m) ((nz.r) bv4.n0.c(nz.r.class))).getClass();
        finderLiveEntranceLogStruct.u(fx1.b.s(j18));
        finderLiveEntranceLogStruct.f54299i = u1Var.f434604d;
        finderLiveEntranceLogStruct.r("temp_6");
        finderLiveEntranceLogStruct.f54301k = j19;
        finderLiveEntranceLogStruct.f54302l = 0L;
        yc2.l3[] l3VarArr = yc2.l3.f434084d;
        finderLiveEntranceLogStruct.f54303m = 2;
        finderLiveEntranceLogStruct.w("");
        ((mz.m) ((nz.r) bv4.n0.c(nz.r.class))).getClass();
        finderLiveEntranceLogStruct.s(fx1.b.c());
        finderLiveEntranceLogStruct.f54306p = -1L;
        finderLiveEntranceLogStruct.f54313w = 0L;
        ((mz.m) ((nz.r) bv4.n0.c(nz.r.class))).getClass();
        finderLiveEntranceLogStruct.q(fx1.b.d());
        finderLiveEntranceLogStruct.f54316z = finderLiveEntranceLogStruct.b("ClickSubTabContextId", "", true);
        finderLiveEntranceLogStruct.p("");
        finderLiveEntranceLogStruct.v("temp_6");
        finderLiveEntranceLogStruct.k();
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderChatRoomLiveReporter", "reportTipsBar action:" + finderLiveEntranceLogStruct.f54299i + ", feedId:" + finderLiveEntranceLogStruct.f54296f + ", liveId:" + finderLiveEntranceLogStruct.f54310t, null);
    }
}
