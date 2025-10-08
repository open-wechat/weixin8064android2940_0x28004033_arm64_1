package en5;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* loaded from: classes15.dex */
public class b extends c {
    public b(i iVar, d dVar, long j16, int i16) {
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(8);
        byteBufferAllocate.order(dVar.f222260a ? ByteOrder.BIG_ENDIAN : ByteOrder.LITTLE_ENDIAN);
        long j17 = j16 + (i16 * 16);
        iVar.a(byteBufferAllocate, j17, 8);
        this.f222258a = byteBufferAllocate.getLong();
        iVar.a(byteBufferAllocate, j17 + 8, 8);
        this.f222259b = byteBufferAllocate.getLong();
    }
}
