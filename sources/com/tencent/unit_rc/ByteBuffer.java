package com.tencent.unit_rc;

import kotlin.Metadata;
import kotlin.jvm.internal.o;

@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0016\u0018\u00002\u00020\u0001B\u000f\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004B\u000f\b\u0016\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u00a2\u0006\u0002\u0010\u0007R\u0011\u0010\u0005\u001a\u00020\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t\u00a8\u0006\n"}, d2 = {"Lcom/tencent/unit_rc/ByteBuffer;", "Lcom/tencent/unit_rc/BaseObject;", "capacity", "", "(I)V", "data", "Ljava/nio/ByteBuffer;", "(Ljava/nio/ByteBuffer;)V", "getData", "()Ljava/nio/ByteBuffer;", "unit_rc_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
/* loaded from: classes12.dex */
public class ByteBuffer extends BaseObject {
    private final java.nio.ByteBuffer data;

    public ByteBuffer(int i16) {
        java.nio.ByteBuffer byteBufferAllocateDirect = java.nio.ByteBuffer.allocateDirect(i16);
        o.f(byteBufferAllocateDirect, "allocateDirect(capacity)");
        this.data = byteBufferAllocateDirect;
    }

    public final java.nio.ByteBuffer getData() {
        return this.data;
    }

    public ByteBuffer(java.nio.ByteBuffer data) {
        o.g(data, "data");
        if (data.isDirect()) {
            this.data = data;
            return;
        }
        java.nio.ByteBuffer byteBufferAllocateDirect = java.nio.ByteBuffer.allocateDirect(data.capacity());
        byteBufferAllocateDirect.put(data);
        this.data = byteBufferAllocateDirect;
    }
}
