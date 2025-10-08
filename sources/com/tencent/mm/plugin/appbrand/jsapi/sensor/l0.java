package com.tencent.mm.plugin.appbrand.jsapi.sensor;

import android.hardware.SensorEventListener;
import com.tencent.mm.plugin.appbrand.v0;
import com.tencent.mm.plugin.appbrand.w0;

/* loaded from: classes8.dex */
public abstract class l0 extends v0 implements SensorEventListener {
    public l0(com.tencent.mm.plugin.appbrand.jsapi.l lVar) {
    }

    @Override // com.tencent.mm.plugin.appbrand.v0
    public void e(w0 w0Var) {
        int iOrdinal = w0Var.ordinal();
        if ((iOrdinal == 0 || iOrdinal == 1 || iOrdinal == 4 || iOrdinal == 6 || iOrdinal == 7) && f0.f78099e.I7()) {
            h(true);
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.v0
    public void g() {
        if (f0.f78099e.I7()) {
            h(false);
        }
    }

    public abstract void h(boolean z16);
}
