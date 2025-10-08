package com.tencent.mm.plugin.appbrand.jsapi.bluetooth;

/* loaded from: classes8.dex */
public interface s extends com.tencent.mm.plugin.appbrand.jsapi.g0 {
    static /* synthetic */ void s4(s sVar, boolean z16, int i16, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: disable");
        }
        if ((i16 & 1) != 0) {
            z16 = false;
        }
        sVar.c7(z16);
    }

    void c7(boolean z16);

    void e4(r rVar);

    boolean k3();

    String m3();

    void o();

    void o2();

    void p3(r rVar);
}
