package com.tencent.mm.plugin.appbrand.ui;

/* loaded from: classes8.dex */
public class y7 implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AppBrandUI f85121d;

    public y7(AppBrandUI appBrandUI) {
        this.f85121d = appBrandUI;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        Boolean bool = (Boolean) obj;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandUI", "onPause: isScreenOn = [%b]", bool);
        if (bool.booleanValue()) {
            return null;
        }
        AppBrandUI.X6(this.f85121d);
        return null;
    }
}
