package en5;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* loaded from: classes15.dex */
public class h extends d {

    /* renamed from: g */
    public final i f222272g;

    public h(boolean z16, i iVar) {
        this.f222260a = z16;
        this.f222272g = iVar;
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(8);
        byteBufferAllocate.order(z16 ? ByteOrder.BIG_ENDIAN : ByteOrder.LITTLE_ENDIAN);
        iVar.b(byteBufferAllocate, 16L);
        iVar.a(byteBufferAllocate, 32L, 8);
        this.f222261b = byteBufferAllocate.getLong();
        iVar.a(byteBufferAllocate, 40L, 8);
        this.f222262c = byteBufferAllocate.getLong();
        this.f222263d = iVar.b(byteBufferAllocate, 54L);
        this.f222264e = iVar.b(byteBufferAllocate, 56L);
        this.f222265f = iVar.b(byteBufferAllocate, 58L);
        iVar.b(byteBufferAllocate, 60L);
        iVar.b(byteBufferAllocate, 62L);
    }

    @Override // en5.d
    public c a(long j16, int i16) {
        return new b(this.f222272g, this, j16, i16);
    }

    @Override // en5.d
    public e b(long j16) {
        return new k(this.f222272g, this, j16);
    }

    @Override // en5.d
    public f c(int i16) {
        return new m(this.f222272g, this, i16);
    }
}
