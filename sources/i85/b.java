package i85;

import android.util.SparseArray;
import java.io.Closeable;
import java.lang.ref.WeakReference;
import java.nio.ByteBuffer;
import java.util.concurrent.ConcurrentLinkedDeque;
import kotlin.jvm.internal.o;

/* loaded from: classes10.dex */
public final class b implements Closeable {

    /* renamed from: d, reason: collision with root package name */
    public final SparseArray f268369d = new SparseArray();

    /* renamed from: e, reason: collision with root package name */
    public final SparseArray f268370e = new SparseArray();

    /* renamed from: f, reason: collision with root package name */
    public int f268371f;

    public final void a(ByteBuffer buffer) {
        o.g(buffer, "buffer");
        SparseArray sparseArray = this.f268370e;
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
        n85.c.f309425a.i("MicroMsg.MTR.BufferManager", "close", new Object[0]);
        this.f268369d.clear();
    }
}
