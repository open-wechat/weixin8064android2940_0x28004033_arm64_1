package org.tensorflow.lite;

import java.lang.reflect.Array;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;
import java.nio.IntBuffer;
import java.nio.LongBuffer;
import java.util.Arrays;

/* loaded from: classes11.dex */
public final class Tensor {

    /* renamed from: a, reason: collision with root package name */
    public long f321663a;

    /* renamed from: b, reason: collision with root package name */
    public final a f321664b;

    /* renamed from: c, reason: collision with root package name */
    public int[] f321665c;

    public Tensor(long j16) {
        this.f321663a = j16;
        int iDtype = dtype(j16);
        for (a aVar : a.f321673n) {
            if (aVar.f321675d == iDtype) {
                this.f321664b = aVar;
                this.f321665c = shape(j16);
                shapeSignature(j16);
                quantizationScale(j16);
                quantizationZeroPoint(j16);
                return;
            }
        }
        StringBuilder sb6 = new StringBuilder("DataType error: DataType ");
        sb6.append(iDtype);
        sb6.append(" is not recognized in Java (version ");
        TensorFlowLite.a();
        sb6.append(TensorFlowLite.nativeRuntimeVersion());
        sb6.append(")");
        throw new IllegalArgumentException(sb6.toString());
    }

    private static native ByteBuffer buffer(long j16);

    public static int c(Object obj) {
        if (obj == null || !obj.getClass().isArray()) {
            return 0;
        }
        if (Array.getLength(obj) != 0) {
            return c(Array.get(obj, 0)) + 1;
        }
        throw new IllegalArgumentException("Array lengths cannot be 0.");
    }

    private static native long create(long j16, int i16);

    private static native void delete(long j16);

    private static native int dtype(long j16);

    public static void f(Object obj, int i16, int[] iArr) {
        if (iArr == null || i16 == iArr.length) {
            return;
        }
        int length = Array.getLength(obj);
        int i17 = iArr[i16];
        if (i17 == 0) {
            iArr[i16] = length;
        } else if (i17 != length) {
            throw new IllegalArgumentException(String.format("Mismatched lengths (%d and %d) in dimension %d", Integer.valueOf(iArr[i16]), Integer.valueOf(length), Integer.valueOf(i16)));
        }
        for (int i18 = 0; i18 < length; i18++) {
            f(Array.get(obj, i18), i16 + 1, iArr);
        }
    }

    public static Tensor g(long j16, int i16) {
        return new Tensor(create(j16, i16));
    }

    private static native boolean hasDelegateBufferHandle(long j16);

    private static native int index(long j16);

    private static native String name(long j16);

    private static native int numBytes(long j16);

    private static native float quantizationScale(long j16);

    private static native int quantizationZeroPoint(long j16);

    private static native void readMultiDimensionalArray(long j16, Object obj);

    private static native int[] shape(long j16);

    private static native int[] shapeSignature(long j16);

    private static native void writeDirectBuffer(long j16, Buffer buffer);

    private static native void writeMultiDimensionalArray(long j16, Object obj);

    private static native void writeScalar(long j16, Object obj);

    public final ByteBuffer a() {
        return buffer(this.f321663a).order(ByteOrder.nativeOrder());
    }

    public void b() {
        delete(this.f321663a);
        this.f321663a = 0L;
    }

    public int[] d(Object obj) {
        int iC = c(obj);
        if (this.f321664b == a.STRING) {
            Class<?> componentType = obj.getClass();
            if (componentType.isArray()) {
                while (componentType.isArray()) {
                    componentType = componentType.getComponentType();
                }
                if (Byte.TYPE.equals(componentType)) {
                    iC--;
                }
            }
        }
        int[] iArr = new int[iC];
        f(obj, 0, iArr);
        return iArr;
    }

    public Object e(Object obj) {
        if (obj == null) {
            if (hasDelegateBufferHandle(this.f321663a)) {
                return obj;
            }
            throw new IllegalArgumentException("Null outputs are allowed only if the Tensor is bound to a buffer handle.");
        }
        l(obj);
        boolean z16 = obj instanceof Buffer;
        if (z16) {
            Buffer buffer = (Buffer) obj;
            int iNumBytes = numBytes(this.f321663a);
            int iCapacity = obj instanceof ByteBuffer ? buffer.capacity() : buffer.capacity() * this.f321664b.h();
            if (iNumBytes > iCapacity) {
                throw new IllegalArgumentException(String.format("Cannot copy from a TensorFlowLite tensor (%s) with %d bytes to a Java Buffer with %d bytes.", h(), Integer.valueOf(iNumBytes), Integer.valueOf(iCapacity)));
            }
        } else {
            int[] iArrD = d(obj);
            if (!Arrays.equals(iArrD, this.f321665c)) {
                throw new IllegalArgumentException(String.format("Cannot copy from a TensorFlowLite tensor (%s) with shape %s to a Java object with shape %s.", h(), Arrays.toString(this.f321665c), Arrays.toString(iArrD)));
            }
        }
        if (z16) {
            Buffer buffer2 = (Buffer) obj;
            if (buffer2 instanceof ByteBuffer) {
                ((ByteBuffer) buffer2).put(a());
            } else if (buffer2 instanceof FloatBuffer) {
                ((FloatBuffer) buffer2).put(a().asFloatBuffer());
            } else if (buffer2 instanceof LongBuffer) {
                ((LongBuffer) buffer2).put(a().asLongBuffer());
            } else {
                if (!(buffer2 instanceof IntBuffer)) {
                    throw new IllegalArgumentException("Unexpected output buffer type: " + buffer2);
                }
                ((IntBuffer) buffer2).put(a().asIntBuffer());
            }
        } else {
            readMultiDimensionalArray(this.f321663a, obj);
        }
        return obj;
    }

    public String h() {
        return name(this.f321663a);
    }

    public int i() {
        int i16 = 1;
        for (int i17 : this.f321665c) {
            i16 *= i17;
        }
        return i16;
    }

    public void j() {
        this.f321665c = shape(this.f321663a);
    }

    public void k(Object obj) {
        if (obj == null) {
            if (!hasDelegateBufferHandle(this.f321663a)) {
                throw new IllegalArgumentException("Null inputs are allowed only if the Tensor is bound to a buffer handle.");
            }
            return;
        }
        l(obj);
        boolean z16 = obj instanceof Buffer;
        if (z16) {
            Buffer buffer = (Buffer) obj;
            int iNumBytes = numBytes(this.f321663a);
            int iCapacity = obj instanceof ByteBuffer ? buffer.capacity() : buffer.capacity() * this.f321664b.h();
            if (iNumBytes != iCapacity) {
                throw new IllegalArgumentException(String.format("Cannot copy to a TensorFlowLite tensor (%s) with %d bytes from a Java Buffer with %d bytes.", h(), Integer.valueOf(iNumBytes), Integer.valueOf(iCapacity)));
            }
        } else {
            int[] iArrD = d(obj);
            if (!Arrays.equals(iArrD, this.f321665c)) {
                throw new IllegalArgumentException(String.format("Cannot copy to a TensorFlowLite tensor (%s) with shape %s from a Java object with shape %s.", h(), Arrays.toString(this.f321665c), Arrays.toString(iArrD)));
            }
        }
        if (!z16) {
            if (obj.getClass().isArray()) {
                writeMultiDimensionalArray(this.f321663a, obj);
                return;
            } else {
                writeScalar(this.f321663a, obj);
                return;
            }
        }
        Buffer buffer2 = (Buffer) obj;
        if (buffer2 instanceof ByteBuffer) {
            ByteBuffer byteBuffer = (ByteBuffer) buffer2;
            if (byteBuffer.isDirect() && byteBuffer.order() == ByteOrder.nativeOrder()) {
                writeDirectBuffer(this.f321663a, buffer2);
                return;
            } else {
                a().put(byteBuffer);
                return;
            }
        }
        if (buffer2 instanceof LongBuffer) {
            LongBuffer longBuffer = (LongBuffer) buffer2;
            if (longBuffer.isDirect() && longBuffer.order() == ByteOrder.nativeOrder()) {
                writeDirectBuffer(this.f321663a, buffer2);
                return;
            } else {
                a().asLongBuffer().put(longBuffer);
                return;
            }
        }
        if (buffer2 instanceof FloatBuffer) {
            FloatBuffer floatBuffer = (FloatBuffer) buffer2;
            if (floatBuffer.isDirect() && floatBuffer.order() == ByteOrder.nativeOrder()) {
                writeDirectBuffer(this.f321663a, buffer2);
                return;
            } else {
                a().asFloatBuffer().put(floatBuffer);
                return;
            }
        }
        if (!(buffer2 instanceof IntBuffer)) {
            throw new IllegalArgumentException("Unexpected input buffer type: " + buffer2);
        }
        IntBuffer intBuffer = (IntBuffer) buffer2;
        if (intBuffer.isDirect() && intBuffer.order() == ByteOrder.nativeOrder()) {
            writeDirectBuffer(this.f321663a, buffer2);
        } else {
            a().asIntBuffer().put(intBuffer);
        }
    }

    public final void l(Object obj) {
        a aVar;
        if (obj instanceof ByteBuffer) {
            return;
        }
        if (obj != null) {
            Class<?> componentType = obj.getClass();
            boolean zIsArray = componentType.isArray();
            a aVar2 = this.f321664b;
            if (!zIsArray) {
                if (Float.class.equals(componentType) || (obj instanceof FloatBuffer)) {
                    aVar = a.FLOAT32;
                } else if (Integer.class.equals(componentType) || (obj instanceof IntBuffer)) {
                    aVar = a.INT32;
                } else if (Byte.class.equals(componentType)) {
                    aVar = a.UINT8;
                } else if (Long.class.equals(componentType) || (obj instanceof LongBuffer)) {
                    aVar = a.INT64;
                } else if (Boolean.class.equals(componentType)) {
                    aVar = a.BOOL;
                } else if (String.class.equals(componentType)) {
                    aVar = a.STRING;
                }
                if (aVar == aVar2) {
                    return;
                } else {
                    return;
                }
            }
            while (componentType.isArray()) {
                componentType = componentType.getComponentType();
            }
            if (Float.TYPE.equals(componentType)) {
                aVar = a.FLOAT32;
            } else if (Integer.TYPE.equals(componentType)) {
                aVar = a.INT32;
            } else if (Byte.TYPE.equals(componentType)) {
                aVar = a.STRING;
                if (aVar2 != aVar) {
                    aVar = a.UINT8;
                }
            } else if (Long.TYPE.equals(componentType)) {
                aVar = a.INT64;
            } else if (Boolean.TYPE.equals(componentType)) {
                aVar = a.BOOL;
            } else if (String.class.equals(componentType)) {
                aVar = a.STRING;
            }
            if (aVar == aVar2 && !aVar.i().equals(aVar2.i())) {
                throw new IllegalArgumentException(String.format("Cannot convert between a TensorFlowLite tensor with type %s and a Java object of type %s (which is compatible with the TensorFlowLite type %s).", aVar2, obj.getClass().getName(), aVar));
            }
            return;
        }
        throw new IllegalArgumentException("DataType error: cannot resolve DataType of ".concat(obj.getClass().getName()));
    }
}
