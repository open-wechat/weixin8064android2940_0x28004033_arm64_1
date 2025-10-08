package f83;

import android.util.SparseArray;
import com.tencent.mm.sdk.platformtools.m2;
import java.io.Closeable;
import java.lang.ref.WeakReference;
import java.nio.ByteBuffer;
import java.util.concurrent.ConcurrentLinkedDeque;
import kotlin.jvm.internal.o;

/* loaded from: classes13.dex */
public final class b implements Closeable {

    /* renamed from: d, reason: collision with root package name */
    public final SparseArray f227328d = new SparseArray();

    /* renamed from: e, reason: collision with root package name */
    public final SparseArray f227329e = new SparseArray();

    /* renamed from: f, reason: collision with root package name */
    public int f227330f;

    /* renamed from: g, reason: collision with root package name */
    public int f227331g;

    public final a a(int i16) {
        byte[] bArr;
        WeakReference weakReference;
        SparseArray sparseArray = this.f227328d;
        ConcurrentLinkedDeque concurrentLinkedDeque = (ConcurrentLinkedDeque) sparseArray.get(i16);
        do {
            bArr = (concurrentLinkedDeque == null || (weakReference = (WeakReference) concurrentLinkedDeque.poll()) == null) ? null : (byte[]) weakReference.get();
            if ((concurrentLinkedDeque != null ? concurrentLinkedDeque.size() : 0) <= 0) {
                break;
            }
        } while (bArr == null);
        int i17 = this.f227330f;
        this.f227330f = i17 + 1;
        if (i17 % 200 == 0) {
            m2.j("MicroMsg.MTR.BufferManager", "clear cache", null);
            sparseArray.clear();
        }
        if (bArr == null) {
            bArr = new byte[i16];
        }
        return new a(this, bArr, null, 2, null);
    }

    public final void b(byte[] buffer) {
        o.g(buffer, "buffer");
        SparseArray sparseArray = this.f227328d;
        if (sparseArray.indexOfKey(buffer.length) < 0) {
            sparseArray.put(buffer.length, new ConcurrentLinkedDeque());
        }
        ConcurrentLinkedDeque concurrentLinkedDeque = (ConcurrentLinkedDeque) sparseArray.get(buffer.length);
        if (concurrentLinkedDeque != null) {
            concurrentLinkedDeque.add(new WeakReference(buffer));
        }
    }

    public final void c(ByteBuffer buffer) {
        o.g(buffer, "buffer");
        SparseArray sparseArray = this.f227329e;
        if (sparseArray.indexOfKey(buffer.capacity()) < 0) {
            sparseArray.put(buffer.capacity(), new ConcurrentLinkedDeque());
        }
        ConcurrentLinkedDeque concurrentLinkedDeque = (ConcurrentLinkedDeque) sparseArray.get(buffer.capacity());
        if (concurrentLinkedDeque != null) {
            concurrentLinkedDeque.add(new WeakReference(buffer));
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        m2.j("MicroMsg.MTR.BufferManager", "close", null);
        this.f227328d.clear();
    }
}
