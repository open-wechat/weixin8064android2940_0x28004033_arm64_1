package com.tencent.mm.plugin.appbrand.debugger.console;

import android.os.SystemClock;
import java.util.Objects;
import rd5.t0;
import rd5.u0;

/* loaded from: classes14.dex */
public final class c implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ g f73224d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f73225e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f73226f;

    public c(g gVar, int i16, String str) {
        this.f73224d = gVar;
        this.f73225e = i16;
        this.f73226f = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        b bVar = this.f73224d.f73244c;
        ConsoleDebugLogImpl$LogInfo consoleDebugLogImpl$LogInfo = new ConsoleDebugLogImpl$LogInfo(this.f73225e, this.f73226f);
        bVar.getClass();
        int i16 = (bVar.f73221b + 1) % 100;
        int i17 = bVar.f73222c + consoleDebugLogImpl$LogInfo.f73218f;
        bVar.f73220a[i16] = consoleDebugLogImpl$LogInfo;
        bVar.f73221b = i16;
        bVar.f73222c = i17;
        if (true == (99 <= i16 || 524288 <= i17)) {
            g.a(this.f73224d);
        }
        this.f73224d.f73245d = SystemClock.elapsedRealtime() + 200;
        g gVar = this.f73224d;
        if (gVar.f73246e == null) {
            u0 u0Var = t0.f344539d;
            f fVar = this.f73224d.f73247f;
            t0 t0Var = (t0) u0Var;
            t0Var.getClass();
            Objects.requireNonNull(fVar);
            gVar.f73246e = t0Var.t(fVar, 200L, null);
        }
    }
}
