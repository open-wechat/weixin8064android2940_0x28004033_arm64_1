package com.tencent.mm.plugin.appbrand;

import java.util.concurrent.ConcurrentLinkedDeque;

/* loaded from: classes8.dex */
public class m2 extends ConcurrentLinkedDeque {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AppBrandRuntime f80792d;

    public m2(AppBrandRuntime appBrandRuntime) {
        this.f80792d = appBrandRuntime;
    }

    @Override // java.util.concurrent.ConcurrentLinkedDeque, java.util.AbstractCollection, java.util.Collection, java.util.Deque, java.util.Queue
    public boolean add(Object obj) {
        com.tencent.mm.plugin.appbrand.jsapi.f0 f0Var = (com.tencent.mm.plugin.appbrand.jsapi.f0) obj;
        boolean zAdd = super.add(f0Var);
        if (f0Var instanceof h21.o0) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandRuntime", "mConfigs.add(AppBrandSysConfig[%s]) appId[%s], ret[%b]", f0Var.getClass().getName(), this.f80792d.f70470m, Boolean.valueOf(zAdd));
            com.tencent.mm.plugin.appbrand.appcache.u9.o(this.f80792d, true);
        }
        return zAdd;
    }
}
