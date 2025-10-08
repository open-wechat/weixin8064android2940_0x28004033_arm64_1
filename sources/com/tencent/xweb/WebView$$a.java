package com.tencent.xweb;

import gg5.w3;
import java.util.concurrent.Callable;

/* loaded from: classes6.dex */
public final /* synthetic */ class WebView$$a implements Callable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ zf5.i f204189d;

    public /* synthetic */ WebView$$a(zf5.i iVar) {
        this.f204189d = iVar;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        f1 f1Var = WebView.f204177m;
        w3.a("WebView", "initWebViewCoreComponentsWrapper, setting ProfileStore, CookieManager, WebStorage.");
        c0 c0VarA = c0.a();
        zf5.i iVar = this.f204189d;
        zf5.d profileStore = iVar.getProfileStore();
        c0VarA.getClass();
        gg5.b1.a();
        w3.f("ProfileStore", "setProfileStoreWrapper:" + profileStore);
        c0VarA.f204207a = profileStore;
        d dVarG = d.g();
        zf5.b cookieManager = iVar.getCookieManager();
        dVarG.getClass();
        if (cookieManager == null) {
            w3.g("CookieManager", "Constructing with null object.");
        } else {
            w3.f("CookieManager", "setCookieManagerWrapper: " + cookieManager);
            dVarG.f204225a = cookieManager;
        }
        a1 a1VarC = a1.c();
        zf5.e eVarE = iVar.e();
        a1VarC.getClass();
        if (eVarE == null) {
            w3.g("WebStorage", "Constructing with null object.");
            return null;
        }
        w3.f("WebStorage", "setWebStorageWrapper: " + eVarE);
        a1VarC.f204195a = eVarE;
        return null;
    }
}
