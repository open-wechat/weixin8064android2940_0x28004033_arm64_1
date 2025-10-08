package en5;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* loaded from: classes15.dex */
public class l extends f {
    public l(i iVar, d dVar, int i16) {
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(4);
        byteBufferAllocate.order(dVar.f222260a ? ByteOrder.BIG_ENDIAN : ByteOrder.LITTLE_ENDIAN);
        this.f222270a = iVar.f(byteBufferAllocate, dVar.f222262c + (i16 * dVar.f222265f) + 28);
    }
}
