package en5;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* loaded from: classes15.dex */
public class k extends e {
    public k(i iVar, d dVar, long j16) {
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(8);
        byteBufferAllocate.order(dVar.f222260a ? ByteOrder.BIG_ENDIAN : ByteOrder.LITTLE_ENDIAN);
        long j17 = dVar.f222261b + (j16 * dVar.f222263d);
        this.f222266a = iVar.f(byteBufferAllocate, j17);
        iVar.a(byteBufferAllocate, 8 + j17, 8);
        this.f222267b = byteBufferAllocate.getLong();
        iVar.a(byteBufferAllocate, 16 + j17, 8);
        this.f222268c = byteBufferAllocate.getLong();
        iVar.a(byteBufferAllocate, j17 + 40, 8);
        this.f222269d = byteBufferAllocate.getLong();
    }
}
