package com.tencent.mm.app;

import java.util.HashMap;

/* loaded from: classes10.dex */
public class w2 extends com.tencent.mm.network.x {
    @Override // com.tencent.mm.network.y
    public void h7(int i16, int i17, long j16, long j17) {
        int i18;
        if (i17 < 0) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.IpxxUploadHelper", "Bad percent: %s, observerId: %s", Integer.valueOf(i17), Integer.valueOf(i16));
            synchronized (z2.f51277b) {
                y2 y2Var = (y2) ((HashMap) z2.f51278c).remove(Integer.valueOf(i16));
                if (y2Var != null) {
                    z2.b(y2Var.f51258b, y2Var.f51257a);
                }
            }
            return;
        }
        if (i17 > 100) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.IpxxUploadHelper", "Bad percent: %s, observerId: %s", Integer.valueOf(i17), Integer.valueOf(i16));
            i18 = 100;
        } else {
            i18 = i17;
        }
        synchronized (z2.f51277b) {
            y2 y2Var2 = i18 == 100 ? (y2) ((HashMap) z2.f51278c).remove(Integer.valueOf(i16)) : (y2) ((HashMap) z2.f51278c).get(Integer.valueOf(i16));
            if (y2Var2 != null) {
                x2 x2Var = y2Var2.f51258b;
                String str = y2Var2.f51257a;
                if (x2Var != null) {
                    ((rd5.t0) rd5.t0.f344539d).B(new t2(x2Var, str, i18, j16, j17));
                }
            }
        }
    }
}
