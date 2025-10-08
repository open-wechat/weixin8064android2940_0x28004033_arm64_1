package com.tencent.mm.memory;

import java.nio.ByteBuffer;

/* loaded from: classes8.dex */
public class j implements Runnable {
    @Override // java.lang.Runnable
    public void run() {
        int i16;
        for (int i17 = 0; i17 < 10; i17++) {
            k kVar = k.f64956d;
            ByteBuffer byteBufferAllocate = ByteBuffer.allocate(16384);
            Object[] objArr = kVar.f181975a;
            if (objArr != null && (i16 = kVar.f181976b) < objArr.length) {
                objArr[i16] = byteBufferAllocate;
                kVar.f181976b = i16 + 1;
            }
        }
    }
}
