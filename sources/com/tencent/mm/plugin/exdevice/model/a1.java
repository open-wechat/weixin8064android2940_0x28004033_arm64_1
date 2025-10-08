package com.tencent.mm.plugin.exdevice.model;

/* loaded from: classes10.dex */
public class a1 extends yv1.f0 {
    public a1(d1 d1Var) {
    }

    @Override // yv1.g0
    public void i6(int i16, int i17, String str, String str2, String str3, int i18, byte[] bArr) {
        int i19 = d1.f93326g;
        ew1.i.a(bArr);
        if (1 == i16) {
            l3.ga().q(str3, str2, false);
        } else if (2 == i16) {
            l3.ga().q(str3, str2, true);
        } else {
            com.tencent.mm.sdk.platformtools.m2.e("com.tencent.mm.plugin.exdevice.model.d1", "unknown message type %d", Integer.valueOf(i16));
        }
        l3.ya().e1(ew1.i.h(str2));
    }
}
