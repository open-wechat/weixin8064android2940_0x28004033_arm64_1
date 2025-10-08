package com.tencent.mm.plugin.appbrand;

import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes8.dex */
public class t implements com.tencent.mm.plugin.appbrand.appcache.u5 {

    /* renamed from: a */
    public final /* synthetic */ AtomicBoolean f83762a;

    public t(p pVar, AtomicBoolean atomicBoolean) {
        this.f83762a = atomicBoolean;
    }

    @Override // com.tencent.mm.plugin.appbrand.appcache.u5
    public boolean a() {
        return this.f83762a.get();
    }
}
