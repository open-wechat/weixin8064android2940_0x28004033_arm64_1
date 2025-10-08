package com.tencent.mm.plugin.webview.model;

import android.view.MenuItem;
import java.util.ArrayList;
import wq4.c80;
import wq4.d80;
import wq4.vi5;

/* loaded from: classes6.dex */
public final class q2 implements tw4.t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ u2 f172998d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f172999e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ vi5 f173000f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ wd1.h1 f173001g;

    public q2(u2 u2Var, int i16, vi5 vi5Var, wd1.h1 h1Var) {
        this.f172998d = u2Var;
        this.f172999e = i16;
        this.f173000f = vi5Var;
        this.f173001g = h1Var;
    }

    @Override // tw4.t4
    public final void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        u2 u2Var = this.f172998d;
        ArrayList arrayList = new ArrayList(u2Var.f173069f);
        int i17 = this.f172999e;
        arrayList.remove(i17);
        if (((wd1.h1) u2Var.f173069f.get(i17)).f390668h == u2Var.f173072i) {
            ((wd1.h1) arrayList.get(0)).f390666f = true;
        }
        u2 u2Var2 = this.f172998d;
        u2Var2.a(this.f173000f, u2Var2.f173066c, arrayList, u2Var2.f173070g, u2Var2.f173071h);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.OauthMultiAccountMgr", "[[OauthDialog.showDialog] try delete avatarIdx = " + i17, null);
        c80 c80Var = new c80();
        c80Var.f396221d = this.f173001g.f390668h;
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = c80Var;
        lVar.f66575b = new d80();
        lVar.f66576c = "/cgi-bin/mmbiz-bin/oauth_delavatar";
        lVar.f66577d = 2700;
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        ((z30.i) ((com.tencent.mm.ipcinvoker.wx_extension.x) bv4.n0.c(com.tencent.mm.ipcinvoker.wx_extension.x.class))).aa(lVar.a(), new p2(u2Var, arrayList, this.f173000f));
    }
}
