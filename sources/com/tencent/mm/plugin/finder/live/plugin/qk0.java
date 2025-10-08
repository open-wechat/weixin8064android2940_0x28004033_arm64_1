package com.tencent.mm.plugin.finder.live.plugin;

import wq4.q32;

/* loaded from: classes.dex */
public final class qk0 implements i62.h0 {

    /* renamed from: a */
    public final /* synthetic */ FinderVisitorRoleChooserPlugin f107998a;

    /* renamed from: b */
    public final /* synthetic */ int f107999b;

    public qk0(FinderVisitorRoleChooserPlugin finderVisitorRoleChooserPlugin, int i16) {
        this.f107998a = finderVisitorRoleChooserPlugin;
        this.f107999b = i16;
    }

    @Override // i62.h0
    public void a(int i16, int i17, String str) {
        FinderVisitorRoleChooserPlugin finderVisitorRoleChooserPlugin = this.f107998a;
        com.tencent.mm.sdk.platformtools.m2.j(finderVisitorRoleChooserPlugin.getTAG(), "[CgiFinderLiveSwitchIdentity] failed", null);
        ah0.v.V(new nk0(finderVisitorRoleChooserPlugin));
    }

    @Override // i62.h0
    public void b(q32 resp) {
        kotlin.jvm.internal.o.g(resp, "resp");
        FinderVisitorRoleChooserPlugin finderVisitorRoleChooserPlugin = this.f107998a;
        String tag = finderVisitorRoleChooserPlugin.getTAG();
        StringBuilder sb6 = new StringBuilder("[CgiFinderLiveSwitchIdentity] success USERINFO_FINDER_LIVE_VISITOR_ROLE_INT_SYNC ");
        int i16 = this.f107999b;
        sb6.append(i16);
        com.tencent.mm.sdk.platformtools.m2.j(tag, sb6.toString(), null);
        ah0.v.V(new pk0(finderVisitorRoleChooserPlugin, i16));
    }
}
