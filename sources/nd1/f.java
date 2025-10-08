package nd1;

import java.nio.ByteBuffer;
import java.util.Arrays;

/* loaded from: classes8.dex */
public class f implements c {

    /* renamed from: d, reason: collision with root package name */
    public static final byte[] f310104d = new byte[0];

    /* renamed from: a, reason: collision with root package name */
    public boolean f310105a;

    /* renamed from: b, reason: collision with root package name */
    public d f310106b;

    /* renamed from: c, reason: collision with root package name */
    public ByteBuffer f310107c;

    public f(d dVar) {
        this.f310106b = dVar;
        this.f310107c = ByteBuffer.wrap(f310104d);
    }

    @Override // nd1.e
    public ByteBuffer a() {
        return this.f310107c;
    }

    @Override // nd1.c
    public void b(ByteBuffer byteBuffer) {
        this.f310107c = byteBuffer;
    }

    public void c(e eVar) {
        ByteBuffer byteBufferA = eVar.a();
        if (this.f310107c == null) {
            this.f310107c = ByteBuffer.allocate(byteBufferA.remaining());
            byteBufferA.mark();
            this.f310107c.put(byteBufferA);
            byteBufferA.reset();
        } else {
            byteBufferA.mark();
            ByteBuffer byteBuffer = this.f310107c;
            byteBuffer.position(byteBuffer.limit());
            ByteBuffer byteBuffer2 = this.f310107c;
            byteBuffer2.limit(byteBuffer2.capacity());
            if (byteBufferA.remaining() > this.f310107c.remaining()) {
                ByteBuffer byteBufferAllocate = ByteBuffer.allocate(byteBufferA.remaining() + this.f310107c.capacity());
                this.f310107c.flip();
                byteBufferAllocate.put(this.f310107c);
                byteBufferAllocate.put(byteBufferA);
                this.f310107c = byteBufferAllocate;
            } else {
                this.f310107c.put(byteBufferA);
            }
            this.f310107c.rewind();
            byteBufferA.reset();
        }
        this.f310105a = ((f) eVar).f310105a;
    }

    public String toString() {
        return "Framedata{ optcode:" + this.f310106b + ", fin:" + this.f310105a + ", payloadlength:[pos:" + this.f310107c.position() + ", len:" + this.f310107c.remaining() + "], payload:" + Arrays.toString(pd1.c.b(new String(this.f310107c.array()))) + "}";
    }

    public f(e eVar) {
        f fVar = (f) eVar;
        this.f310105a = fVar.f310105a;
        this.f310106b = fVar.f310106b;
        this.f310107c = eVar.a();
    }
}
