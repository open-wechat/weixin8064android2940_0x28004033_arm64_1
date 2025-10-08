package com.tencent.mm.plugin.appbrand.page;

/* loaded from: classes8.dex */
public class i3 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ u2 f81641d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f81642e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ g3 f81643f;

    public i3(g3 g3Var, u2 u2Var, String str) {
        this.f81643f = g3Var;
        this.f81641d = u2Var;
        this.f81642e = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        int iIndexOf;
        g3 g3Var = this.f81643f;
        u2 u2Var = this.f81641d;
        synchronized (g3Var.f81555o) {
            iIndexOf = g3Var.f81556p.indexOf(u2Var);
        }
        if (iIndexOf < 0) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.AppBrandPageContainer", "navigateBack with appId(%s) Page(%s), but already off stack, maybe frequent clicks were performed", g3Var.getAppId(), u2Var.getCurrentUrl());
        } else {
            g3.f(g3Var, iIndexOf + 1, this.f81642e, null, null);
        }
    }
}
