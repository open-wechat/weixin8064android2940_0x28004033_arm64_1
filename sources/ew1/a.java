package ew1;

import java.nio.ByteBuffer;

/* loaded from: classes10.dex */
public class a {

    /* renamed from: a, reason: collision with root package name */
    public ByteBuffer f224346a;

    /* renamed from: b, reason: collision with root package name */
    public ByteBuffer f224347b;

    public a(int i16) {
        nh5.a.g(null, i16 >= 0);
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(i16);
        this.f224347b = byteBufferAllocate;
        this.f224346a = byteBufferAllocate.asReadOnlyBuffer();
        nh5.a.g(null, this.f224347b != null);
        nh5.a.g(null, this.f224346a != null);
    }

    public void a(byte[] bArr, int i16, int i17) {
        nh5.a.g(null, i16 >= 0);
        nh5.a.g(null, i17 >= 0);
        nh5.a.g(null, bArr.length >= i16);
        nh5.a.g(null, bArr.length >= i16 + i17);
        nh5.a.g(null, this.f224346a.remaining() >= i17);
        this.f224346a.get(bArr, i16, i17);
    }

    public void b(byte[] bArr, int i16, int i17) {
        nh5.a.g(null, i16 >= 0);
        nh5.a.g(null, i17 >= 0);
        nh5.a.g(null, bArr != null);
        if (i17 <= this.f224347b.remaining()) {
            this.f224347b.put(bArr, i16, i17);
            return;
        }
        this.f224347b.capacity();
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(this.f224347b.capacity() + i17 + 1024);
        int iPosition = this.f224346a.position();
        byteBufferAllocate.put(this.f224347b.array());
        byteBufferAllocate.put(bArr, i16, i17);
        this.f224347b = byteBufferAllocate;
        ByteBuffer byteBufferAsReadOnlyBuffer = byteBufferAllocate.asReadOnlyBuffer();
        this.f224346a = byteBufferAsReadOnlyBuffer;
        byteBufferAsReadOnlyBuffer.position(iPosition);
    }
}
