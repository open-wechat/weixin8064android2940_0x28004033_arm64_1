package l95;

import android.util.SparseArray;
import com.tencent.mm.sdk.platformtools.m2;
import java.io.Closeable;
import java.lang.ref.WeakReference;
import java.nio.ByteBuffer;
import java.util.concurrent.ConcurrentLinkedDeque;
import kotlin.jvm.internal.o;

/* loaded from: classes10.dex */
public final class b implements Closeable {

    /* renamed from: d */
    public final SparseArray f296900d = new SparseArray();

    /* renamed from: e */
    public final SparseArray f296901e = new SparseArray();

    /* renamed from: f */
    public int f296902f;

    public final void a(ByteBuffer buffer) {
        o.g(buffer, "buffer");
        SparseArray sparseArray = this.f296901e;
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
        this.f296900d.clear();
    }
}
