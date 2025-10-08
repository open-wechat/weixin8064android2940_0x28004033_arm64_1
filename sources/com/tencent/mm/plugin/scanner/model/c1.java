package com.tencent.mm.plugin.scanner.model;

/* loaded from: classes13.dex */
public final class c1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public static final c1 f149504d = new c1();

    public c1() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        int iNativeFocusEngineVersion;
        try {
            iNativeFocusEngineVersion = h1.f149568j.nativeFocusEngineVersion();
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ScanFastFocusEngineManager", "focusEngineVersion " + iNativeFocusEngineVersion, null);
        } catch (Throwable th6) {
            iNativeFocusEngineVersion = 0;
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.ScanFastFocusEngineManager", th6, "getFocusEngineVersion exception", new Object[0]);
        }
        return Integer.valueOf(iNativeFocusEngineVersion);
    }
}
