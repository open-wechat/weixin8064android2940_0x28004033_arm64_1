package com.tencent.mm.plugin.scanner.model;

/* loaded from: classes13.dex */
public final class e1 implements i1 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f149520d;

    public e1(int i16) {
        this.f149520d = i16;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i16 = this.f149520d;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ScanFastFocusEngineManager", "setServerState: %d", Integer.valueOf(i16));
        h1 h1Var = h1.f149559a;
        h1.f149570l = i16;
        if (h1.f149569k == b1.f149491e) {
            h1.f149568j.setServerState(i16);
        }
    }
}
