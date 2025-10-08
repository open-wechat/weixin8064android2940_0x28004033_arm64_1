package com.eclipsesource.mmv8;

import java.nio.ByteBuffer;

/* loaded from: classes8.dex */
public class V8TypedArray extends V8Array {

    public static class V8ArrayData {
        private V8ArrayBuffer buffer;
        private int offset;
        private int size;
        private int type;

        public V8ArrayData(V8ArrayBuffer v8ArrayBuffer, int i16, int i17, int i18) {
            this.buffer = v8ArrayBuffer;
            this.offset = i16;
            this.size = i17;
            this.type = i18;
        }
    }

    public V8TypedArray(V8 v86, V8ArrayBuffer v8ArrayBuffer, int i16, int i17, int i18) {
        super(v86, new V8ArrayData(v8ArrayBuffer, i17, i18, i16));
    }

    private void checkArrayProperties(V8ArrayData v8ArrayData) {
        checkOffset(v8ArrayData);
        checkSize(v8ArrayData);
    }

    private void checkOffset(V8ArrayData v8ArrayData) {
        if (v8ArrayData.offset % getStructureSize(v8ArrayData.type) == 0) {
            return;
        }
        throw new IllegalStateException("RangeError: Start offset of Int32Array must be a multiple of " + getStructureSize(v8ArrayData.type));
    }

    private void checkSize(V8ArrayData v8ArrayData) {
        if (v8ArrayData.size < 0) {
            throw new IllegalStateException("RangeError: Invalid typed array length");
        }
        if ((v8ArrayData.size * getStructureSize(v8ArrayData.type)) + v8ArrayData.offset > v8ArrayData.buffer.getBackingStore().limit()) {
            throw new IllegalStateException("RangeError: Invalid typed array length");
        }
    }

    private long createTypedArray(long j16, V8ArrayData v8ArrayData) {
        int i16 = v8ArrayData.type;
        if (i16 == 1) {
            return this.f25625v8.initNewV8Int32Array(j16, v8ArrayData.buffer.objectHandle, v8ArrayData.offset, v8ArrayData.size);
        }
        if (i16 == 2) {
            return this.f25625v8.initNewV8Float64Array(j16, v8ArrayData.buffer.objectHandle, v8ArrayData.offset, v8ArrayData.size);
        }
        if (i16 == 9) {
            return this.f25625v8.initNewV8Int8Array(j16, v8ArrayData.buffer.objectHandle, v8ArrayData.offset, v8ArrayData.size);
        }
        switch (i16) {
            case 11:
                return this.f25625v8.initNewV8UInt8Array(j16, v8ArrayData.buffer.objectHandle, v8ArrayData.offset, v8ArrayData.size);
            case 12:
                return this.f25625v8.initNewV8UInt8ClampedArray(j16, v8ArrayData.buffer.objectHandle, v8ArrayData.offset, v8ArrayData.size);
            case 13:
                return this.f25625v8.initNewV8Int16Array(j16, v8ArrayData.buffer.objectHandle, v8ArrayData.offset, v8ArrayData.size);
            case 14:
                return this.f25625v8.initNewV8UInt16Array(j16, v8ArrayData.buffer.objectHandle, v8ArrayData.offset, v8ArrayData.size);
            case 15:
                return this.f25625v8.initNewV8UInt32Array(j16, v8ArrayData.buffer.objectHandle, v8ArrayData.offset, v8ArrayData.size);
            case 16:
                return this.f25625v8.initNewV8Float32Array(j16, v8ArrayData.buffer.objectHandle, v8ArrayData.offset, v8ArrayData.size);
            default:
                throw new IllegalArgumentException("Cannot create a typed array of type " + V8Value.getStringRepresentation(v8ArrayData.type));
        }
    }

    public static int getStructureSize(int i16) {
        if (i16 == 1) {
            return 4;
        }
        if (i16 == 2) {
            return 8;
        }
        if (i16 != 9) {
            switch (i16) {
                case 11:
                case 12:
                    break;
                case 13:
                case 14:
                    return 2;
                case 15:
                case 16:
                    return 4;
                default:
                    throw new IllegalArgumentException("Cannot create a typed array of type " + V8Value.getStringRepresentation(i16));
            }
        }
        return 1;
    }

    @Override // com.eclipsesource.mmv8.V8Array, com.eclipsesource.mmv8.V8Object, com.eclipsesource.mmv8.V8Value
    public V8Value createTwin() {
        return new V8TypedArray(this.f25625v8);
    }

    public V8ArrayBuffer getBuffer() {
        return (V8ArrayBuffer) get("buffer");
    }

    public ByteBuffer getByteBuffer() {
        V8ArrayBuffer buffer = getBuffer();
        try {
            return buffer.getBackingStore();
        } finally {
            buffer.release();
        }
    }

    @Override // com.eclipsesource.mmv8.V8Array, com.eclipsesource.mmv8.V8Value
    public void initialize(long j16, Object obj) {
        this.f25625v8.checkThread();
        if (obj == null) {
            super.initialize(j16, obj);
            return;
        }
        V8ArrayData v8ArrayData = (V8ArrayData) obj;
        checkArrayProperties(v8ArrayData);
        long jCreateTypedArray = createTypedArray(j16, v8ArrayData);
        this.released = false;
        addObjectReference(jCreateTypedArray);
    }

    private V8TypedArray(V8 v86) {
        super(v86);
    }
}
