package com.tencent.mm.plugin.appbrand.headless;

import android.os.SystemClock;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import j11.u0;

/* loaded from: classes8.dex */
public final class e implements p {

    /* renamed from: a */
    public final /* synthetic */ int f73863a;

    /* renamed from: b */
    public final /* synthetic */ long f73864b;

    /* renamed from: c */
    public final /* synthetic */ p f73865c;

    public e(int i16, long j16, p pVar) {
        this.f73863a = i16;
        this.f73864b = j16;
        this.f73865c = pVar;
    }

    @Override // com.tencent.mm.plugin.appbrand.headless.p
    public void a(int i16, String str) {
        StringBuilder sb6 = new StringBuilder("onError, requestId:");
        sb6.append(this.f73863a);
        sb6.append(", errCode:");
        sb6.append(u0.f275947a.a(i16));
        sb6.append(", errMsg:");
        sb6.append(str);
        sb6.append(", cost:");
        boolean z16 = x8.f182599a;
        sb6.append(SystemClock.elapsedRealtime() - this.f73864b);
        m2.e("MicroMsg.AppBrandHeadlessStartService", sb6.toString(), null);
        p pVar = this.f73865c;
        if (pVar != null) {
            pVar.a(i16, str);
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.headless.p
    public void onSuccess(String processName) {
        kotlin.jvm.internal.o.g(processName, "processName");
        StringBuilder sb6 = new StringBuilder("onSuccess, requestId:");
        sb6.append(this.f73863a);
        sb6.append(", cost:");
        boolean z16 = x8.f182599a;
        sb6.append(SystemClock.elapsedRealtime() - this.f73864b);
        m2.j("MicroMsg.AppBrandHeadlessStartService", sb6.toString(), null);
        p pVar = this.f73865c;
        if (pVar != null) {
            pVar.onSuccess(processName);
        }
    }
}
