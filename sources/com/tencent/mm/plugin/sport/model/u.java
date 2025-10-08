package com.tencent.mm.plugin.sport.model;

import com.tencent.mm.storage.n2;

/* loaded from: classes10.dex */
public class u extends n2 {
    @Override // com.tencent.mm.storage.n2
    public synchronized long d(int i16, long j16) {
        if (i()) {
            return this.f183643i.d(i16, j16);
        }
        Object objA = a(i16);
        if (objA instanceof Long) {
            return ((Long) objA).longValue();
        }
        if (!(objA instanceof Integer)) {
            return j16;
        }
        return ((Integer) objA).longValue();
    }
}
