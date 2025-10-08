package com.tencent.mm.plugin.appbrand.debugger.console;

import android.os.Bundle;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.concurrent.Future;
import rd5.t0;

/* loaded from: classes14.dex */
public final class g extends s0 {

    /* renamed from: a */
    public final String f73242a;

    /* renamed from: b */
    public int f73243b;

    /* renamed from: c */
    public final b f73244c;

    /* renamed from: d */
    public long f73245d;

    /* renamed from: e */
    public Future f73246e;

    /* renamed from: f */
    public final f f73247f;

    public g(String simpleProcessName) {
        kotlin.jvm.internal.o.g(simpleProcessName, "simpleProcessName");
        this.f73242a = simpleProcessName;
        this.f73243b = 2;
        this.f73244c = new b();
        this.f73245d = -1L;
        this.f73247f = new f(this);
    }

    public static final void a(g gVar) {
        gVar.getClass();
        m2.j("MicroMsg.AppBrand.ConsoleDebugLogImpl", "flushLogBuffer", null);
        Bundle bundle = new Bundle();
        bundle.setClassLoader(ConsoleDebugLogImpl$LogInfo.class.getClassLoader());
        b bVar = gVar.f73244c;
        int i16 = bVar.f73221b + 1;
        ConsoleDebugLogImpl$LogInfo[] consoleDebugLogImpl$LogInfoArr = new ConsoleDebugLogImpl$LogInfo[i16];
        for (int i17 = 0; i17 < i16; i17++) {
            ConsoleDebugLogImpl$LogInfo consoleDebugLogImpl$LogInfo = bVar.f73220a[i17];
            kotlin.jvm.internal.o.d(consoleDebugLogImpl$LogInfo);
            consoleDebugLogImpl$LogInfoArr[i17] = consoleDebugLogImpl$LogInfo;
        }
        bVar.f73221b = -1;
        bVar.f73222c = 0;
        bundle.putParcelableArray("BatchLogInfo", consoleDebugLogImpl$LogInfoArr);
        df0.a.d(bundle, e.f73237a);
        gVar.f73246e = null;
    }

    public final void b(int i16, String str) {
        ((t0) t0.f344539d).q(new c(this, i16, str), "ConsoleDebugLog");
    }

    @Override // com.tencent.mm.sdk.platformtools.o2
    public void logD(long j16, String str, String str2, String str3, int i16, int i17, long j17, long j18, String str4) {
        if (str4 != null && 3 >= this.f73243b) {
            b(3, "[" + this.f73242a + "] " + str4);
        }
    }

    @Override // com.tencent.mm.sdk.platformtools.o2
    public void logE(long j16, String str, String str2, String str3, int i16, int i17, long j17, long j18, String str4) {
        if (str4 != null && 6 >= this.f73243b) {
            b(6, "[" + this.f73242a + ']' + str4);
        }
    }

    @Override // com.tencent.mm.sdk.platformtools.o2
    public void logI(long j16, String str, String str2, String str3, int i16, int i17, long j17, long j18, String str4) {
        if (str4 != null && 4 >= this.f73243b) {
            b(4, "[" + this.f73242a + "] " + str4);
        }
    }

    @Override // com.tencent.mm.sdk.platformtools.o2
    public void logV(long j16, String str, String str2, String str3, int i16, int i17, long j17, long j18, String str4) {
        if (str4 != null && 2 >= this.f73243b) {
            b(2, "[" + this.f73242a + "] " + str4);
        }
    }

    @Override // com.tencent.mm.sdk.platformtools.o2
    public void logW(long j16, String str, String str2, String str3, int i16, int i17, long j17, long j18, String str4) {
        if (str4 != null && 5 >= this.f73243b) {
            b(5, "[" + this.f73242a + "] " + str4);
        }
    }
}
