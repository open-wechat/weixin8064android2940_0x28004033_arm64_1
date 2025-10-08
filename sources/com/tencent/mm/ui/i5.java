package com.tencent.mm.ui;

import android.graphics.Color;
import com.tencent.mm.R;

/* loaded from: classes9.dex */
public class i5 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ int f195734d;

    /* renamed from: e */
    public final /* synthetic */ j5 f195735e;

    public i5(j5 j5Var, int i16) {
        this.f195735e = j5Var;
        this.f195734d = i16;
    }

    @Override // java.lang.Runnable
    public void run() {
        j5 j5Var = this.f195735e;
        FindMoreFriendsUI findMoreFriendsUI = j5Var.f195827j;
        findMoreFriendsUI.E = true;
        GameIconViewTipPreference gameIconViewTipPreference = (GameIconViewTipPreference) findMoreFriendsUI.f185066w.h("more_tab_game_recommend");
        int i16 = j5Var.f195822e;
        if (i16 == 3) {
            gameIconViewTipPreference.U = j5Var.f195827j.getString(R.string.wv);
            gameIconViewTipPreference.V = R.drawable.asx;
            j5Var.f195827j.V0(gameIconViewTipPreference, 0, 8, 8, false, 8, 8, 8, j5Var.f195818a);
            j5Var.f195827j.R0(j5Var.f195823f, 1, j5Var.f195824g, j5Var.f195825h);
        } else if (i16 == 4) {
            gameIconViewTipPreference.j0(j5Var.f195826i, -1, Color.parseColor("#8c8c8c"));
            j5Var.f195827j.V0(gameIconViewTipPreference, 8, 8, 0, true, 8, 8, 8, j5Var.f195818a);
            j5Var.f195827j.R0(j5Var.f195823f, 2, j5Var.f195824g, j5Var.f195825h);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FindMoreFriendsUI", "gamelog.reddot, finder, update, download entrance image failed, msgId:%d, showType:%d", Long.valueOf(j5Var.f195823f), Integer.valueOf(j5Var.f195822e));
        com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
        g0Var.idkeyStat(858L, 12L, 1L, false);
        if (this.f195734d == 2) {
            g0Var.idkeyStat(858L, 14L, 1L, false);
        }
    }
}
