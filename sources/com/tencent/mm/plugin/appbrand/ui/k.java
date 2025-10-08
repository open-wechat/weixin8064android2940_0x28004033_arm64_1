package com.tencent.mm.plugin.appbrand.ui;

import java.util.LinkedList;
import java.util.List;
import wq4.ic4;
import wq4.m07;
import wq4.n07;

/* loaded from: classes4.dex */
public class k implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ List f84588d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ z0 f84589e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ AppBrandAuthorizeUI f84590f;

    public k(AppBrandAuthorizeUI appBrandAuthorizeUI, List list, z0 z0Var) {
        this.f84590f = appBrandAuthorizeUI;
        this.f84588d = list;
        this.f84589e = z0Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        AppBrandAuthorizeUI appBrandAuthorizeUI = this.f84590f;
        if (appBrandAuthorizeUI.f84097z) {
            appBrandAuthorizeUI.f84097z = false;
            String str = appBrandAuthorizeUI.f84081g;
            LinkedList linkedList = new LinkedList();
            int iB7 = appBrandAuthorizeUI.b7();
            int iA7 = appBrandAuthorizeUI.a7();
            for (wq4.ya yaVar : appBrandAuthorizeUI.f84079e) {
                if (this.f84588d.contains(yaVar.f415023d)) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandAuthorizeUI", "setAuthState scope=%s", yaVar.f415023d);
                    if (appBrandAuthorizeUI.E || !appBrandAuthorizeUI.D || !yaVar.f415023d.equals("scope.userLocationBackground") || iB7 == 2) {
                        if (appBrandAuthorizeUI.K || !appBrandAuthorizeUI.f84078J || !yaVar.f415023d.equals("scope.bluetoothBackground") || iA7 == 2) {
                            ic4 ic4Var = new ic4();
                            if (yaVar.f415023d.equals("scope.userInfo")) {
                                ic4Var.f401485f = appBrandAuthorizeUI.f84095x;
                            }
                            if (yaVar.f415023d.equals("scope.userProfileChange")) {
                                ic4Var.f401485f = appBrandAuthorizeUI.f84096y;
                            }
                            ic4Var.f401483d = yaVar.f415023d;
                            ic4Var.f401484e = yaVar.f415025f;
                            linkedList.add(ic4Var);
                        }
                    }
                }
            }
            com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
            lVar.f66574a = new m07();
            lVar.f66575b = new n07();
            lVar.f66576c = "/cgi-bin/mmbiz-bin/wxaapp_modauth";
            lVar.f66577d = 1188;
            lVar.f66578e = 0;
            lVar.f66579f = 0;
            m07 m07Var = new m07();
            m07Var.f404576d = str;
            m07Var.f404577e = linkedList;
            lVar.f66574a = m07Var;
            com.tencent.mm.sdk.platformtools.x3.h(new n(appBrandAuthorizeUI));
            com.tencent.mm.modelbase.c3.e(lVar.a(), new p(appBrandAuthorizeUI, this.f84589e), true, appBrandAuthorizeUI);
        }
    }
}
