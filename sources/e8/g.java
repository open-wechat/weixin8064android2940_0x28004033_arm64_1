package e8;

import java.nio.ByteBuffer;

/* loaded from: classes13.dex */
public class g extends a {

    /* renamed from: e, reason: collision with root package name */
    public final d f219616e = new d();

    /* renamed from: f, reason: collision with root package name */
    public ByteBuffer f219617f;

    /* renamed from: g, reason: collision with root package name */
    public long f219618g;

    /* renamed from: h, reason: collision with root package name */
    public final int f219619h;

    public g(int i16) {
        this.f219619h = i16;
    }

    public void l() {
        this.f219601d = 0;
        ByteBuffer byteBuffer = this.f219617f;
        if (byteBuffer != null) {
            byteBuffer.clear();
        }
    }

    public final ByteBuffer m(int i16) {
        int i17 = this.f219619h;
        if (i17 == 1) {
            return ByteBuffer.allocate(i16);
        }
        if (i17 == 2) {
            return ByteBuffer.allocateDirect(i16);
        }
        ByteBuffer byteBuffer = this.f219617f;
        throw new IllegalStateException("Buffer too small (" + (byteBuffer == null ? 0 : byteBuffer.capacity()) + " < " + i16 + ")");
    }

    public void n(int i16) {
        ByteBuffer byteBuffer = this.f219617f;
        if (byteBuffer == null) {
            this.f219617f = m(i16);
            return;
        }
        int iCapacity = byteBuffer.capacity();
        int iPosition = this.f219617f.position();
        int i17 = i16 + iPosition;
        if (iCapacity >= i17) {
            return;
        }
        ByteBuffer byteBufferM = m(i17);
        if (iPosition > 0) {
            this.f219617f.position(0);
            this.f219617f.limit(iPosition);
            byteBufferM.put(this.f219617f);
        }
        this.f219617f = byteBufferM;
    }
}
