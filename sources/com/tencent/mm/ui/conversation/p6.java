package com.tencent.mm.ui.conversation;

import com.tencent.mm.ui.HomeUI;
import com.tencent.mm.ui.LauncherUI;
import com.tencent.mm.ui.MainTabUI;

/* loaded from: classes7.dex */
public class p6 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f195082d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ x6 f195083e;

    public p6(x6 x6Var, boolean z16) {
        this.f195083e = x6Var;
        this.f195082d = z16;
    }

    @Override // java.lang.Runnable
    public void run() {
        boolean z16;
        LauncherUI launcherUI;
        HomeUI homeUI;
        MainTabUI mainTabUI;
        x6 x6Var = this.f195083e;
        if ((x6Var.f195292d.getContext() instanceof LauncherUI) && (launcherUI = (LauncherUI) x6Var.f195292d.getContext()) != null && (homeUI = launcherUI.getHomeUI()) != null && (mainTabUI = homeUI.getMainTabUI()) != null) {
            ConvExposeHelper.f194352d.getClass();
            ConvExposeHelper.f194363r.set(mainTabUI.g() == x6Var.f195292d);
        }
        ConvExposeHelper convExposeHelper = ConvExposeHelper.f194352d;
        MainUI mainUI = x6Var.f195292d;
        ConversationListView conversationListView = mainUI.f194433o;
        r3 r3Var = mainUI.f194440v;
        boolean z17 = this.f195082d;
        convExposeHelper.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ConvExposeHelper", "isAppStateChangeAffectingVisibility isAppForegroundForLastCheckOfficialAccount=" + ConvExposeHelper.f194366u + " isAppForeground=" + ConvExposeHelper.f194365t, null);
        boolean z18 = ConvExposeHelper.f194366u;
        boolean z19 = ConvExposeHelper.f194365t;
        if (z18 != z19) {
            ConvExposeHelper.f194366u = z19;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ConvExposeHelper", "isAppStateChangeAffectingVisibility set isAppForegroundForLastCheckOfficialAccount=" + ConvExposeHelper.f194366u, null);
            z16 = true;
        } else {
            z16 = false;
        }
        convExposeHelper.c(conversationListView, r3Var, z17, false, z16);
    }
}
