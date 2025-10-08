package fk;

import com.eclipsesource.mmv8.InSandboxByteBuffer;
import com.eclipsesource.mmv8.V8ArrayBuffer;
import java.nio.ByteBuffer;

/* loaded from: classes8.dex */
public final class k0 {

    /* renamed from: a, reason: collision with root package name */
    public V8ArrayBuffer f230019a;

    /* renamed from: b, reason: collision with root package name */
    public final InSandboxByteBuffer f230020b;

    /* renamed from: c, reason: collision with root package name */
    public final ByteBuffer f230021c;

    /* renamed from: d, reason: collision with root package name */
    public final q0 f230022d;

    public k0(q0 v86, V8ArrayBuffer v8Buffer, i0 i0Var) {
        ByteBuffer backingStore;
        kotlin.jvm.internal.o.g(v86, "v8");
        kotlin.jvm.internal.o.g(v8Buffer, "v8Buffer");
        this.f230022d = v86;
        this.f230019a = v8Buffer;
        if (i0Var != i0.f230007e || v8Buffer.getBackingStore().isReadOnly()) {
            backingStore = v8Buffer.getBackingStore();
        } else {
            ByteBuffer backingStore2 = v8Buffer.getBackingStore();
            backingStore = backingStore2 != null ? backingStore2.asReadOnlyBuffer() : null;
        }
        this.f230021c = backingStore;
    }

    public k0(q0 v86, InSandboxByteBuffer byteBufferHolder, i0 i0Var) {
        kotlin.jvm.internal.o.g(v86, "v8");
        kotlin.jvm.internal.o.g(byteBufferHolder, "byteBufferHolder");
        this.f230022d = v86;
        this.f230020b = byteBufferHolder;
        ByteBuffer byteBufferAsByteBuffer = byteBufferHolder.asByteBuffer();
        kotlin.jvm.internal.o.d(byteBufferAsByteBuffer);
        if (i0Var == i0.f230007e && !byteBufferAsByteBuffer.isReadOnly()) {
            byteBufferAsByteBuffer = byteBufferAsByteBuffer.asReadOnlyBuffer();
        }
        this.f230021c = byteBufferAsByteBuffer;
    }
}
