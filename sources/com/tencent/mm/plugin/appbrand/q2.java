package com.tencent.mm.plugin.appbrand;

import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;

/* loaded from: classes8.dex */
public class q2 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ec f82631d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f82632e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f82633f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ AppBrandRuntime f82634g;

    public q2(AppBrandRuntime appBrandRuntime, ec ecVar, int i16, int i17) {
        this.f82634g = appBrandRuntime;
        this.f82631d = ecVar;
        this.f82632e = i16;
        this.f82633f = i17;
    }

    @Override // java.lang.Runnable
    public void run() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandRuntime", "addKeyEventObserver#scheduled", null);
        int i16 = this.f82632e;
        ec ecVar = this.f82631d;
        ecVar.f73587b = i16;
        int i17 = this.f82633f;
        ecVar.f73586a = i17;
        AppBrandRuntime appBrandRuntime = this.f82634g;
        boolean z16 = appBrandRuntime.J1.get(i17) != null;
        Set copyOnWriteArraySet = z16 ? (Set) appBrandRuntime.J1.get(ecVar.f73586a) : new CopyOnWriteArraySet();
        copyOnWriteArraySet.add(ecVar);
        if (z16) {
            return;
        }
        appBrandRuntime.J1.put(ecVar.f73586a, copyOnWriteArraySet);
    }
}
