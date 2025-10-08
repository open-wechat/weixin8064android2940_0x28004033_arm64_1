package com.eclipsesource.mmv8;

import java.nio.ByteBuffer;

/* loaded from: classes8.dex */
public class SharedV8ArrayBuffer extends V8ArrayBuffer {
    private SharedV8ArrayBuffer(V8 v86, int i16) {
        super(v86, i16);
        throw new IllegalArgumentException("not support this way construct");
    }

    @Override // com.eclipsesource.mmv8.V8ArrayBuffer, com.eclipsesource.mmv8.V8Value
    public void initialize(long j16, Object obj) {
        this.f25625v8.checkThread();
        ByteBuffer byteBuffer = (ByteBuffer) obj;
        int iLimit = byteBuffer.limit();
        V8 v86 = this.f25625v8;
        long jInitNewSharedV8ArrayBuffer = v86.initNewSharedV8ArrayBuffer(v86.getV8RuntimePtr(), byteBuffer, iLimit);
        this.objectHandle = jInitNewSharedV8ArrayBuffer;
        this.released = false;
        addObjectReference(jInitNewSharedV8ArrayBuffer);
    }

    public void manualRelease() {
        super.release();
    }

    @Override // com.eclipsesource.mmv8.V8Value, com.eclipsesource.mmv8.Releasable
    public void release() {
    }

    public SharedV8ArrayBuffer(V8 v86, ByteBuffer byteBuffer) {
        super(v86, byteBuffer);
    }
}
