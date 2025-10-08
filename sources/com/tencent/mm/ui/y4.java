package com.tencent.mm.ui;

import android.app.Activity;
import android.content.DialogInterface;
import com.tencent.mm.plugin.appbrand.report.AppBrandStatObject;

/* loaded from: classes9.dex */
public class y4 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.subapp.jdbiz.n f199208d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ AppBrandStatObject f199209e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ FindMoreFriendsUI f199210f;

    public y4(FindMoreFriendsUI findMoreFriendsUI, com.tencent.mm.plugin.subapp.jdbiz.n nVar, AppBrandStatObject appBrandStatObject) {
        this.f199210f = findMoreFriendsUI;
        this.f199208d = nVar;
        this.f199209e = appBrandStatObject;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        com.tencent.mm.plugin.appbrand.service.b5 b5Var = (com.tencent.mm.plugin.appbrand.service.b5) bv4.n0.c(com.tencent.mm.plugin.appbrand.service.b5.class);
        Activity context = this.f199210f.getContext();
        com.tencent.mm.plugin.subapp.jdbiz.n nVar = this.f199208d;
        ((com.tencent.mm.plugin.appbrand.launching.oc) b5Var).Fa(context, nVar.f162234a, "", 0, nVar.f162236c, nVar.f162235b, this.f199209e);
        rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_JD_ENTRANCE_DECLARE_CLICK_BOOLEAN_SYNC, Boolean.TRUE);
    }
}
