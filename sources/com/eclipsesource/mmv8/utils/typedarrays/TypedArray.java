package com.eclipsesource.mmv8.utils.typedarrays;

import com.eclipsesource.mmv8.V8TypedArray;
import java.nio.ByteBuffer;

/* loaded from: classes8.dex */
public abstract class TypedArray {
    protected ByteBuffer buffer;

    public TypedArray(ByteBuffer byteBuffer) {
        if (!byteBuffer.isDirect()) {
            throw new IllegalArgumentException("ByteBuffer must be a allocated as a direct ByteBuffer");
        }
        if (byteBuffer.limit() % V8TypedArray.getStructureSize(getType()) != 0) {
            throw new IllegalArgumentException("ByteBuffer must be a allocated as a direct ByteBuffer");
        }
        this.buffer = byteBuffer;
    }

    public ByteBuffer getByteBuffer() {
        return this.buffer;
    }

    public abstract int getType();

    public abstract int length();
}
