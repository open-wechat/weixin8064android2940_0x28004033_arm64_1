package com.tencent.mm.plugin.appbrand.game.preload;

import com.tencent.mm.plugin.appbrand.appcache.WxaPkgLoadProgress;
import com.tencent.mm.sdk.platformtools.m2;
import da1.o;
import java.util.List;

/* loaded from: classes8.dex */
public class g implements o {

    /* renamed from: a */
    public final /* synthetic */ String f73764a;

    /* renamed from: b */
    public final /* synthetic */ i f73765b;

    public g(i iVar, String str) {
        this.f73765b = iVar;
        this.f73764a = str;
    }

    @Override // da1.o
    public void a(WxaPkgLoadProgress wxaPkgLoadProgress) {
        m2.j("MicroMsg.WAGamePreloadManager", "hy: on load module progress %s", wxaPkgLoadProgress);
    }

    @Override // da1.o
    public void b(boolean z16, List list) {
        m2.j("MicroMsg.WAGamePreloadManager", "onLoad, module:%s, succeed:%b", this.f73764a, Boolean.valueOf(z16));
        if (z16) {
            this.f73765b.f73779k.addAndGet(1);
        }
    }
}
