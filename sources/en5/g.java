package en5;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* loaded from: classes15.dex */
public class g extends d {

    /* renamed from: g */
    public final i f222271g;

    public g(boolean z16, i iVar) {
        this.f222260a = z16;
        this.f222271g = iVar;
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(4);
        byteBufferAllocate.order(z16 ? ByteOrder.BIG_ENDIAN : ByteOrder.LITTLE_ENDIAN);
        iVar.b(byteBufferAllocate, 16L);
        this.f222261b = iVar.f(byteBufferAllocate, 28L);
        this.f222262c = iVar.f(byteBufferAllocate, 32L);
        this.f222263d = iVar.b(byteBufferAllocate, 42L);
        this.f222264e = iVar.b(byteBufferAllocate, 44L);
        this.f222265f = iVar.b(byteBufferAllocate, 46L);
        iVar.b(byteBufferAllocate, 48L);
        iVar.b(byteBufferAllocate, 50L);
    }

    @Override // en5.d
    public c a(long j16, int i16) {
        return new a(this.f222271g, this, j16, i16);
    }

    @Override // en5.d
    public e b(long j16) {
        return new j(this.f222271g, this, j16);
    }

    @Override // en5.d
    public f c(int i16) {
        return new l(this.f222271g, this, i16);
    }
}
