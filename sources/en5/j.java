package en5;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* loaded from: classes15.dex */
public class j extends e {
    public j(i iVar, d dVar, long j16) {
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(4);
        byteBufferAllocate.order(dVar.f222260a ? ByteOrder.BIG_ENDIAN : ByteOrder.LITTLE_ENDIAN);
        long j17 = dVar.f222261b + (j16 * dVar.f222263d);
        this.f222266a = iVar.f(byteBufferAllocate, j17);
        this.f222267b = iVar.f(byteBufferAllocate, 4 + j17);
        this.f222268c = iVar.f(byteBufferAllocate, 8 + j17);
        this.f222269d = iVar.f(byteBufferAllocate, j17 + 20);
    }
}
