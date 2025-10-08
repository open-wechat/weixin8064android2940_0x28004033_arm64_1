package com.tencent.mm.modelstat;

import com.tencent.mm.sdk.platformtools.c4;
import com.tencent.mm.sdk.platformtools.d4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.wcdb.core.Database;

/* loaded from: classes8.dex */
public class i0 implements d4 {
    @Override // com.tencent.mm.sdk.platformtools.d4
    public boolean onTimerExpired() {
        try {
            l0.f67394e = Database.DictDefaultMatchValue;
            int i16 = l0.f67395f;
            if (i16 >= 2000 || i16 <= 1000) {
                l0.f(i16, 0.0f, 0.0f, 0, 0L);
            } else {
                l0.a(i16, 0.0f, 0.0f, 0, 0L);
            }
            return false;
        } catch (Exception e16) {
            boolean z16 = x8.f182599a;
            m2.e("MicroMsg.NetTypeReporter", "run :%s", c4.c(e16));
            return false;
        }
    }
}
