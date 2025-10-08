package com.tencent.mm.plugin.appbrand.headless;

import android.os.PowerManager;

/* loaded from: classes8.dex */
public final class f implements p {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ PowerManager.WakeLock f73866a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p f73867b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f73868c;

    public f(PowerManager.WakeLock wakeLock, p pVar, String str) {
        this.f73866a = wakeLock;
        this.f73867b = pVar;
        this.f73868c = str;
    }

    @Override // com.tencent.mm.plugin.appbrand.headless.p
    public void a(int i16, String str) {
        PowerManager.WakeLock wakeLock = this.f73866a;
        if (wakeLock != null) {
            j.a(j.f73874a, wakeLock, this.f73868c);
        }
        p pVar = this.f73867b;
        if (pVar != null) {
            pVar.a(i16, str);
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.headless.p
    public void onSuccess(String processName) {
        kotlin.jvm.internal.o.g(processName, "processName");
        PowerManager.WakeLock wakeLock = this.f73866a;
        if (wakeLock != null) {
            j.a(j.f73874a, wakeLock, this.f73868c);
        }
        p pVar = this.f73867b;
        if (pVar != null) {
            pVar.onSuccess(processName);
        }
    }
}
