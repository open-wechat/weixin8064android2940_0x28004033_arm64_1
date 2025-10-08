package com.tencent.xweb.sys;

import android.webkit.CookieManager;
import gg5.w3;
import java.util.concurrent.Callable;

/* loaded from: classes6.dex */
public class l implements Callable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ q f204554d;

    public l(q qVar) {
        this.f204554d = qVar;
    }

    @Override // java.util.concurrent.Callable
    public Object call() {
        w3.f("SysWebFactory", "getCookieManager, not yet init, try create CookieManager");
        CookieManager.getInstance();
        return this.f204554d.h();
    }
}
