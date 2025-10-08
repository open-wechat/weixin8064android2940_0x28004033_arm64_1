package nh;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes.dex */
public final class c0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public static final c0 f311207d = new c0();

    public c0() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        long jL = nl.k.l(nl.k.f312588z, null, 1, null);
        m2.j("Matrix.battery.LifeCycle", "setDeviceChargingApiMode: " + jL, null);
        if (jL < 1) {
            jL = 1;
        }
        if (jL > 3) {
            jL = 3;
        }
        return Integer.valueOf((int) jL);
    }
}
