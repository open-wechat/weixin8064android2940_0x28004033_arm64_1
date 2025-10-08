package com.tencent.mm.plugin.appbrand.page;

import java.util.Map;

/* loaded from: classes6.dex */
public class h9 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Map f81627d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ p9 f81628e;

    public h9(p9 p9Var, Map map) {
        this.f81628e = p9Var;
        this.f81627d = map;
    }

    @Override // java.lang.Runnable
    public void run() {
        super/*com.tencent.xweb.WebView*/.getSettings().j(this.f81627d);
    }
}
