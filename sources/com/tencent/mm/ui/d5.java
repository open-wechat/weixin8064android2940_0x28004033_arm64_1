package com.tencent.mm.ui;

import android.graphics.Color;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.QueryGameMessageEvent;
import com.tencent.mm.autogen.events.SetEntranceMsgExposureEvent;
import dl.fp;
import dl.yt;

/* loaded from: classes9.dex */
public class d5 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ QueryGameMessageEvent f195388d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f195389e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f195390f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ FindMoreFriendsUI f195391g;

    public d5(FindMoreFriendsUI findMoreFriendsUI, QueryGameMessageEvent queryGameMessageEvent, String str, boolean z16) {
        this.f195391g = findMoreFriendsUI;
        this.f195388d = queryGameMessageEvent;
        this.f195389e = str;
        this.f195390f = z16;
    }

    @Override // java.lang.Runnable
    public void run() {
        String str;
        long j16;
        boolean z16;
        boolean z17;
        boolean z18;
        fp fpVar;
        boolean z19;
        fp fpVar2;
        boolean z26;
        boolean z27;
        boolean z28;
        boolean z29;
        fp fpVar3;
        boolean z36;
        fp fpVar4;
        GameIconViewTipPreference gameIconViewTipPreference;
        boolean z37;
        GameIconViewTipPreference gameIconViewTipPreference2;
        fp fpVar5;
        FindMoreFriendsUI findMoreFriendsUI;
        FindMoreFriendsUI findMoreFriendsUI2;
        String str2 = this.f195389e;
        boolean z38 = this.f195390f;
        FindMoreFriendsUI findMoreFriendsUI3 = this.f195391g;
        GameIconViewTipPreference gameIconViewTipPreference3 = (GameIconViewTipPreference) findMoreFriendsUI3.f185066w.h("more_tab_game_recommend");
        if (gameIconViewTipPreference3 == null) {
            return;
        }
        gameIconViewTipPreference3.m0();
        findMoreFriendsUI3.G = false;
        QueryGameMessageEvent queryGameMessageEvent = this.f195388d;
        long j17 = queryGameMessageEvent.f51984g.f212837h;
        Long lValueOf = Long.valueOf(j17);
        fp fpVar6 = queryGameMessageEvent.f51984g;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FindMoreFriendsUI", "gamelog.reddot, finder, update, gamemsg | msgid:%d | showType:%d", lValueOf, Integer.valueOf(fpVar6.f212830a));
        int i16 = fpVar6.f212830a;
        if (gameIconViewTipPreference3.j(i16 == 0 || i16 == 1 || i16 == 2 || i16 == 3 || i16 == 4 || i16 == 5)) {
            return;
        }
        if (com.tencent.mm.plugin.game.commlib.i.r().booleanValue()) {
            ((com.tencent.mm.plugin.game.m1) ((vt2.r1) bv4.n0.c(vt2.r1.class))).fa().c(com.tencent.mm.plugin.game.model.n1.GAME_REDDOT_EXIT_EXPOSURE_SILENT);
            findMoreFriendsUI3.U0(gameIconViewTipPreference3, 8, 8, 8, false, 8, 8, 8);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FindMoreFriendsUI", "gamelog.reddot, finder, update, gamemsg handleUpdateGame but in silenceMode.", null);
            return;
        }
        if (j17 == 0 || findMoreFriendsUI3.f185064v.a()) {
            findMoreFriendsUI3.V0(gameIconViewTipPreference3, 8, 8, 8, false, 8, 8, 8, queryGameMessageEvent);
            findMoreFriendsUI3.O0(false);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FindMoreFriendsUI", "gamelog.reddot, finder, update, msg is empty", null);
            return;
        }
        gameIconViewTipPreference3.i0(8);
        gameIconViewTipPreference3.V();
        int i17 = fpVar6.f212830a;
        if (i17 == 1) {
            gameIconViewTipPreference3.U = findMoreFriendsUI3.getString(R.string.f46472wv);
            gameIconViewTipPreference3.V = R.drawable.asx;
            findMoreFriendsUI3.V0(gameIconViewTipPreference3, 0, 8, 8, false, 8, 8, 8, queryGameMessageEvent);
            fpVar2 = fpVar6;
            findMoreFriendsUI3.R0(j17, fpVar2.f212830a, str2, z38);
            findMoreFriendsUI3.O0(true);
            gameIconViewTipPreference3.p(com.tencent.mm.plugin.newtips.model.q.MMNEWTIPS_SHOWTYPE_NEW, true);
            str = "MicroMsg.FindMoreFriendsUI";
            j16 = j17;
            z27 = true;
            z26 = false;
        } else {
            str = "MicroMsg.FindMoreFriendsUI";
            if (i17 == 2) {
                String strCa = fpVar6.f212832c;
                String str3 = fpVar6.f212831b;
                if (com.tencent.mm.sdk.platformtools.x8.K0(strCa)) {
                    strCa = ((cs.c) ((ds.i0) bv4.n0.c(ds.i0.class))).Ca(findMoreFriendsUI3.getContext(), str3);
                }
                gameIconViewTipPreference3.j0(strCa, -1, Color.parseColor("#8c8c8c"));
                j16 = j17;
                findMoreFriendsUI3.V0(gameIconViewTipPreference3, 8, 8, 0, true, 8, 8, 8, queryGameMessageEvent);
                fpVar3 = fpVar6;
                findMoreFriendsUI3.R0(j16, fpVar6.f212830a, str2, z38);
                findMoreFriendsUI3.O0(true);
                gameIconViewTipPreference3.p(com.tencent.mm.plugin.newtips.model.q.MMNEWTIPS_SHOWTYPE_REDPOINT_TITLE, true);
                z29 = false;
                z28 = true;
            } else {
                boolean z39 = true;
                j16 = j17;
                GameIconViewTipPreference gameIconViewTipPreference4 = gameIconViewTipPreference3;
                if (i17 != 3) {
                    boolean z46 = false;
                    if (i17 == 4) {
                        String strCa2 = fpVar6.f212832c;
                        String str4 = fpVar6.f212831b;
                        if (com.tencent.mm.sdk.platformtools.x8.K0(strCa2)) {
                            strCa2 = ((cs.c) ((ds.i0) bv4.n0.c(ds.i0.class))).Ca(findMoreFriendsUI3.getContext(), str4);
                        }
                        String str5 = strCa2;
                        if (com.tencent.mm.sdk.platformtools.x8.K0(str5)) {
                            findMoreFriendsUI3.E = true;
                            z18 = true;
                            z36 = false;
                            fpVar4 = fpVar6;
                            gameIconViewTipPreference = gameIconViewTipPreference4;
                            findMoreFriendsUI3.V0(gameIconViewTipPreference4, 8, 8, 8, false, 8, 8, 8, queryGameMessageEvent);
                            z37 = false;
                        } else {
                            gameIconViewTipPreference4.j0(str5, -1, Color.parseColor("#8c8c8c"));
                            if (com.tencent.mm.sdk.platformtools.x8.K0(fpVar6.f212833d)) {
                                gameIconViewTipPreference4.Y(((cs.c) ((ds.i0) bv4.n0.c(ds.i0.class))).ga(fpVar6.f212831b, 1, is4.a.g(findMoreFriendsUI3.getContext())));
                                findMoreFriendsUI3.V0(gameIconViewTipPreference4, 8, 8, 0, false, 0, 0, 0, queryGameMessageEvent);
                                int i18 = fpVar6.f212830a;
                                gameIconViewTipPreference2 = gameIconViewTipPreference4;
                                fpVar5 = fpVar6;
                                z46 = false;
                                z37 = true;
                                findMoreFriendsUI3.R0(j16, i18, str2, z38);
                                findMoreFriendsUI = findMoreFriendsUI3;
                            } else {
                                z37 = true;
                                gameIconViewTipPreference2 = gameIconViewTipPreference4;
                                fpVar5 = fpVar6;
                                findMoreFriendsUI = findMoreFriendsUI3;
                                findMoreFriendsUI3.k0(queryGameMessageEvent, gameIconViewTipPreference2, queryGameMessageEvent, str5, str2, z38);
                            }
                            findMoreFriendsUI.O0(z37);
                            findMoreFriendsUI3 = findMoreFriendsUI;
                            z18 = z37;
                            z36 = z46;
                            fpVar4 = fpVar5;
                            gameIconViewTipPreference = gameIconViewTipPreference2;
                        }
                        gameIconViewTipPreference.p(com.tencent.mm.plugin.newtips.model.q.MMNEWTIPS_SHOWTYPE_REDPOINT_TITLE_ICON, z18);
                        z17 = z36;
                        fpVar = fpVar4;
                        z19 = z37;
                    } else if (i17 == 5) {
                        findMoreFriendsUI3.E = true;
                        findMoreFriendsUI3.V0(gameIconViewTipPreference4, 8, 0, 8, false, 8, 8, 8, queryGameMessageEvent);
                        int i19 = fpVar6.f212830a;
                        z28 = true;
                        z29 = false;
                        fpVar3 = fpVar6;
                        findMoreFriendsUI3.R0(j16, i19, str2, z38);
                        findMoreFriendsUI3.O0(true);
                        gameIconViewTipPreference4.p(com.tencent.mm.plugin.newtips.model.q.MMNEWTIPS_SHOWTYPE_REDPOINT, true);
                    } else if (i17 == 6) {
                        findMoreFriendsUI3.V0(gameIconViewTipPreference4, 8, 8, 0, false, 8, 8, 8, queryGameMessageEvent);
                        int i26 = fpVar6.f212830a;
                        fpVar2 = fpVar6;
                        z26 = false;
                        z27 = true;
                        findMoreFriendsUI3.R0(j16, i26, str2, z38);
                        gameIconViewTipPreference4.j0(fpVar2.f212844o, R.drawable.asx, Color.parseColor("#FFFFFF"));
                        findMoreFriendsUI3.O0(true);
                    } else {
                        if (i17 == 0) {
                            findMoreFriendsUI3.R0(j16, i17, str2, z38);
                            z16 = true;
                        } else {
                            z16 = false;
                        }
                        findMoreFriendsUI3.E = true;
                        z17 = false;
                        z18 = true;
                        fpVar = fpVar6;
                        findMoreFriendsUI3.V0(gameIconViewTipPreference4, 8, 8, 8, false, 8, 8, 8, queryGameMessageEvent);
                        findMoreFriendsUI3.O0(false);
                        z19 = z16;
                    }
                    if (z19 || !findMoreFriendsUI3.I) {
                    }
                    ((com.tencent.mm.plugin.game.m1) ((vt2.r1) bv4.n0.c(vt2.r1.class))).da().getClass();
                    SetEntranceMsgExposureEvent setEntranceMsgExposureEvent = new SetEntranceMsgExposureEvent();
                    yt ytVar = setEntranceMsgExposureEvent.f52106g;
                    long j18 = j16;
                    ytVar.f214677a = j18;
                    ytVar.f214678b = z18;
                    ytVar.f214679c = z38;
                    ytVar.f214680d = findMoreFriendsUI3.L;
                    setEntranceMsgExposureEvent.e();
                    findMoreFriendsUI3.L = z17;
                    com.tencent.mm.sdk.platformtools.m2.j(str, "gamelog.reddot, finder, update, gamemsg finish | msgid:%d | showType:%d | title:%s", Long.valueOf(j18), Integer.valueOf(fpVar.f212830a), fpVar.f212832c);
                    return;
                }
                if (com.tencent.mm.sdk.platformtools.x8.K0(fpVar6.f212833d)) {
                    gameIconViewTipPreference4.Y(((cs.c) ((ds.i0) bv4.n0.c(ds.i0.class))).ga(fpVar6.f212831b, 1, is4.a.g(findMoreFriendsUI3.getContext())));
                    findMoreFriendsUI2 = findMoreFriendsUI3;
                    findMoreFriendsUI2.V0(gameIconViewTipPreference4, 8, 8, 8, false, 0, 0, 0, queryGameMessageEvent);
                    gameIconViewTipPreference4 = gameIconViewTipPreference4;
                    z26 = false;
                    z39 = true;
                    fpVar2 = fpVar6;
                } else {
                    fpVar2 = fpVar6;
                    z26 = false;
                    findMoreFriendsUI2 = findMoreFriendsUI3;
                    findMoreFriendsUI3.k0(queryGameMessageEvent, gameIconViewTipPreference4, queryGameMessageEvent, "", str2, z38);
                }
                findMoreFriendsUI2.O0(z39);
                gameIconViewTipPreference4.p(com.tencent.mm.plugin.newtips.model.q.MMNEWTIPS_SHOWTYPE_REDPOINT_ICON, z39);
                findMoreFriendsUI3 = findMoreFriendsUI2;
                z27 = z39;
            }
            boolean z47 = z28;
            fpVar2 = fpVar3;
            z26 = z29;
            z27 = z47;
        }
        z17 = z26;
        z18 = z27;
        z19 = z18;
        fpVar = fpVar2;
        if (z19) {
        }
    }
}
