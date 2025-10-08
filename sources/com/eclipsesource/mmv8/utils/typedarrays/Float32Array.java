package com.eclipsesource.mmv8.utils.typedarrays;

import java.nio.ByteBuffer;

/* loaded from: classes8.dex */
public class Float32Array extends TypedArray {
    public Float32Array(ByteBuffer byteBuffer) {
        super(byteBuffer);
    }

    public float get(int i16) {
        return this.buffer.asFloatBuffer().get(i16);
    }

    @Override // com.eclipsesource.mmv8.utils.typedarrays.TypedArray
    public int getType() {
        return 16;
    }

    @Override // com.eclipsesource.mmv8.utils.typedarrays.TypedArray
    public int length() {
        return this.buffer.asFloatBuffer().limit();
    }

    public void put(int i16, float f16) {
        this.buffer.asFloatBuffer().put(i16, f16);
    }

    public Float32Array(ArrayBuffer arrayBuffer) {
        this(arrayBuffer.getByteBuffer());
    }
}
