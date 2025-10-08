package en5;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* loaded from: classes15.dex */
public class a extends c {
    public a(i iVar, d dVar, long j16, int i16) {
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(4);
        byteBufferAllocate.order(dVar.f222260a ? ByteOrder.BIG_ENDIAN : ByteOrder.LITTLE_ENDIAN);
        long j17 = j16 + (i16 * 8);
        this.f222258a = iVar.f(byteBufferAllocate, j17);
        this.f222259b = iVar.f(byteBufferAllocate, j17 + 4);
    }
}
