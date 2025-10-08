package com.tencent.mm.ui;

/* loaded from: classes9.dex */
public class g5 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ j5 f195524d;

    public g5(j5 j5Var) {
        this.f195524d = j5Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        j5 j5Var = this.f195524d;
        FindMoreFriendsUI findMoreFriendsUI = j5Var.f195827j;
        findMoreFriendsUI.E = false;
        j5Var.f195827j.V0((GameIconViewTipPreference) findMoreFriendsUI.f185066w.h("more_tab_game_recommend"), 8, 8, 8, false, 8, 8, 8, j5Var.f195818a);
    }
}
