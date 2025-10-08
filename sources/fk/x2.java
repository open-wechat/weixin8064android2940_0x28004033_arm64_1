package fk;

import android.util.SparseArray;
import java.nio.ByteBuffer;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes8.dex */
public class x2 implements u {

    /* renamed from: a, reason: collision with root package name */
    public final AtomicInteger f230169a = new AtomicInteger(0);

    /* renamed from: b, reason: collision with root package name */
    public final AtomicInteger f230170b = new AtomicInteger(0);

    /* renamed from: c, reason: collision with root package name */
    public final SparseArray f230171c = new SparseArray();

    @Override // fk.u
    public void bufferStoreBindTo(long j16, long j17) {
        com.tencent.mm.sdk.platformtools.m2.e("V8EngineBufferStore", "no bind to here", null);
        String str = com.tencent.mm.sdk.platformtools.z.f182616a;
    }

    @Override // fk.u
    public int generateId() {
        int iAddAndGet;
        synchronized (this) {
            iAddAndGet = this.f230169a.addAndGet(1);
            this.f230171c.put(iAddAndGet, null);
        }
        com.tencent.mm.sdk.platformtools.m2.j("V8EngineBufferStore", "generateId:%d", Integer.valueOf(iAddAndGet));
        return iAddAndGet;
    }

    @Override // fk.u
    public ByteBuffer getBuffer(int i16, boolean z16) {
        ByteBuffer byteBuffer;
        synchronized (this) {
            byteBuffer = (ByteBuffer) this.f230171c.get(i16);
            this.f230171c.remove(i16);
        }
        if (byteBuffer == null) {
            com.tencent.mm.sdk.platformtools.m2.e("V8EngineBufferStore", "getBuffer:%d not contains", Integer.valueOf(i16));
            return null;
        }
        com.tencent.mm.sdk.platformtools.m2.j("V8EngineBufferStore", "getBuffer:%d remains[%d]", Integer.valueOf(i16), Integer.valueOf(this.f230170b.addAndGet(-byteBuffer.capacity())));
        return byteBuffer;
    }

    @Override // fk.u
    public void releaseDirectByteBuffer(ByteBuffer byteBuffer) {
    }

    @Override // fk.u
    public void setBuffer(int i16, ByteBuffer byteBuffer) {
        if (byteBuffer == null) {
            return;
        }
        ByteBuffer byteBufferA = com.tencent.mm.plugin.appbrand.utils.u3.a(byteBuffer);
        if (!byteBufferA.isDirect()) {
            com.tencent.mm.sdk.platformtools.m2.j("V8EngineBufferStore", "setBuffer:%d cannot convert to direct buffer", Integer.valueOf(i16));
            return;
        }
        synchronized (this) {
            if (this.f230171c.indexOfKey(i16) < 0) {
                com.tencent.mm.sdk.platformtools.m2.j("V8EngineBufferStore", "setBuffer:%d not contains", Integer.valueOf(i16));
            } else {
                this.f230171c.put(i16, byteBufferA);
                com.tencent.mm.sdk.platformtools.m2.j("V8EngineBufferStore", "setBuffer %d isDirect:%b remains[%d]", Integer.valueOf(i16), Boolean.valueOf(byteBuffer.isDirect()), Integer.valueOf(this.f230170b.addAndGet(byteBuffer.capacity())));
            }
        }
    }

    @Override // fk.u
    public boolean supportBufferStoreBindTo() {
        return false;
    }
}
