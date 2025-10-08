package com.tencent.mm.plugin.appbrand.page;

/* loaded from: classes6.dex */
public class c9 implements ya {

    /* renamed from: a */
    public final /* synthetic */ com.tencent.xweb.l2 f81426a;

    /* renamed from: b */
    public final /* synthetic */ d9 f81427b;

    public c9(d9 d9Var, com.tencent.xweb.l2 l2Var) {
        this.f81427b = d9Var;
        this.f81426a = l2Var;
    }

    @Override // com.tencent.mm.plugin.appbrand.page.ya
    public void release() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandWebView", "getImageFromDiskCache release, url = %s", this.f81427b.f81491b);
        this.f81426a.d();
    }
}
