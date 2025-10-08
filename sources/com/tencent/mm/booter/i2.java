package com.tencent.mm.booter;

/* loaded from: classes8.dex */
public class i2 implements ru0.c {
    @Override // ru0.c
    public boolean onGetLocation(boolean z16, float f16, float f17, int i16, double d16, double d17, double d18) {
        if (z16) {
            l2.f60507b = f17;
            l2.f60508c = f16;
            l2.f60509d = true;
            ru0.e eVar = l2.f60506a;
            if (eVar != null) {
                ((ru0.p) eVar).k(l2.f60513h);
                l2.f60509d = false;
            }
        } else {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.PostTaskStartRangeForIBeacon", "getLocation fail", null);
        }
        return false;
    }
}
