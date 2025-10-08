package com.google.protobuf;

import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes14.dex */
public abstract class n5 extends f {
    private static Map<Object, n5> defaultInstanceMap = new ConcurrentHashMap();
    protected xa unknownFields = xa.f27322f;
    protected int memoizedSerializedSize = -1;

    public static k5 access$000(n4 n4Var) {
        n4Var.getClass();
        return (k5) n4Var;
    }

    public static n5 b(n5 n5Var) throws y6 {
        if (n5Var == null || n5Var.isInitialized()) {
            return n5Var;
        }
        pa paVarNewUninitializedMessageException = n5Var.newUninitializedMessageException();
        paVarNewUninitializedMessageException.getClass();
        y6 y6Var = new y6(paVarNewUninitializedMessageException.getMessage());
        y6Var.f27355d = n5Var;
        throw y6Var;
    }

    public static n5 c(n5 n5Var, InputStream inputStream, t4 t4Var) throws IOException {
        try {
            int i16 = inputStream.read();
            if (i16 == -1) {
                return null;
            }
            d0 d0VarG = d0.g(new d(inputStream, d0.y(i16, inputStream)));
            n5 partialFrom = parsePartialFrom(n5Var, d0VarG, t4Var);
            try {
                d0VarG.a(0);
                return partialFrom;
            } catch (y6 e16) {
                e16.f27355d = partialFrom;
                throw e16;
            }
        } catch (IOException e17) {
            throw new y6(e17.getMessage());
        }
    }

    public static n6 emptyBooleanList() {
        return o.f26957g;
    }

    public static o6 emptyDoubleList() {
        return j4.f26848g;
    }

    public static s6 emptyFloatList() {
        return e5.f26674g;
    }

    public static t6 emptyIntList() {
        return m6.f26943g;
    }

    public static u6 emptyLongList() {
        return l7.f26915g;
    }

    public static <E> v6 emptyProtobufList() {
        return i9.f26814g;
    }

    public static <T extends n5> T getDefaultInstance(Class<T> cls) throws ClassNotFoundException {
        n5 n5Var = defaultInstanceMap.get(cls);
        if (n5Var == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                n5Var = defaultInstanceMap.get(cls);
            } catch (ClassNotFoundException e16) {
                throw new IllegalStateException("Class initialization cannot fail.", e16);
            }
        }
        if (n5Var == null) {
            n5Var = (T) ((n5) ib.a(cls)).getDefaultInstanceForType();
            if (n5Var == null) {
                throw new IllegalStateException();
            }
            defaultInstanceMap.put(cls, n5Var);
        }
        return (T) n5Var;
    }

    static Method getMethodOrDie(Class cls, String str, Class... clsArr) {
        try {
            return cls.getMethod(str, clsArr);
        } catch (NoSuchMethodException e16) {
            String name = cls.getName();
            StringBuilder sb6 = new StringBuilder(name.length() + 45 + String.valueOf(str).length());
            sb6.append("Generated message class \"");
            sb6.append(name);
            sb6.append("\" missing method \"");
            sb6.append(str);
            sb6.append("\".");
            throw new RuntimeException(sb6.toString(), e16);
        }
    }

    static Object invokeOrDie(Method method, Object obj, Object... objArr) {
        try {
            return method.invoke(obj, objArr);
        } catch (IllegalAccessException e16) {
            throw new RuntimeException("Couldn't use Java reflection to implement protocol message reflection.", e16);
        } catch (InvocationTargetException e17) {
            Throwable cause = e17.getCause();
            if (cause instanceof RuntimeException) {
                throw ((RuntimeException) cause);
            }
            if (cause instanceof Error) {
                throw ((Error) cause);
            }
            throw new RuntimeException("Unexpected exception thrown by generated accessor method.", cause);
        }
    }

    public static t6 mutableCopy(t6 t6Var) {
        int i16 = ((m6) t6Var).f26945f;
        return ((m6) t6Var).C(i16 == 0 ? 10 : i16 * 2);
    }

    public static Object newMessageInfo(o8 o8Var, String str, Object[] objArr) {
        return new k9(o8Var, str, objArr);
    }

    public static <ContainingType extends o8, Type> k5 newRepeatedGeneratedExtension(ContainingType containingtype, o8 o8Var, q6 q6Var, int i16, ub ubVar, boolean z16, Class cls) {
        return new k5(containingtype, Collections.emptyList(), o8Var, new j5(q6Var, i16, ubVar, true, z16), cls);
    }

    public static <ContainingType extends o8, Type> k5 newSingularGeneratedExtension(ContainingType containingtype, Type type, o8 o8Var, q6 q6Var, int i16, ub ubVar, Class cls) {
        return new k5(containingtype, type, o8Var, new j5(q6Var, i16, ubVar, false, false), cls);
    }

    public static <T extends n5> T parseDelimitedFrom(T t16, InputStream inputStream) throws y6 {
        T t17 = (T) c(t16, inputStream, t4.a());
        b(t17);
        return t17;
    }

    public static <T extends n5> T parseFrom(T t16, ByteBuffer byteBuffer, t4 t4Var) throws y6 {
        T t17 = (T) parseFrom(t16, d0.h(byteBuffer, false), t4Var);
        b(t17);
        return t17;
    }

    public static <T extends n5> T parsePartialFrom(T t16, d0 d0Var, t4 t4Var) throws y6 {
        T t17 = (T) t16.dynamicMethod(l5.NEW_MUTABLE_INSTANCE);
        try {
            h9 h9Var = h9.f26782c;
            h9Var.getClass();
            q9 q9VarA = h9Var.a(t17.getClass());
            e0 e0Var = d0Var.f26610d;
            if (e0Var == null) {
                e0Var = new e0(d0Var);
            }
            q9VarA.h(t17, e0Var, t4Var);
            q9VarA.e(t17);
            return t17;
        } catch (IOException e16) {
            if (e16.getCause() instanceof y6) {
                throw ((y6) e16.getCause());
            }
            y6 y6Var = new y6(e16.getMessage());
            y6Var.f27355d = t17;
            throw y6Var;
        } catch (RuntimeException e17) {
            if (e17.getCause() instanceof y6) {
                throw ((y6) e17.getCause());
            }
            throw e17;
        }
    }

    public static <T extends n5> void registerDefaultInstance(Class<T> cls, T t16) {
        defaultInstanceMap.put(cls, t16);
    }

    public Object buildMessageInfo() {
        return dynamicMethod(l5.BUILD_MESSAGE_INFO);
    }

    public final <MessageType extends n5, BuilderType extends h5> BuilderType createBuilder() {
        return (BuilderType) dynamicMethod(l5.NEW_BUILDER);
    }

    public Object dynamicMethod(l5 l5Var, Object obj) {
        return dynamicMethod(l5Var, obj, null);
    }

    public abstract Object dynamicMethod(l5 l5Var, Object obj, Object obj2);

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        h9 h9Var = h9.f26782c;
        h9Var.getClass();
        return h9Var.a(getClass()).equals(this, (n5) obj);
    }

    @Override // com.google.protobuf.f
    public int getMemoizedSerializedSize() {
        return this.memoizedSerializedSize;
    }

    public final e9 getParserForType() {
        return (e9) dynamicMethod(l5.GET_PARSER);
    }

    @Override // com.google.protobuf.o8
    public int getSerializedSize() {
        if (this.memoizedSerializedSize == -1) {
            h9 h9Var = h9.f26782c;
            h9Var.getClass();
            this.memoizedSerializedSize = h9Var.a(getClass()).f(this);
        }
        return this.memoizedSerializedSize;
    }

    public int hashCode() {
        int i16 = this.memoizedHashCode;
        if (i16 != 0) {
            return i16;
        }
        h9 h9Var = h9.f26782c;
        h9Var.getClass();
        int iHashCode = h9Var.a(getClass()).hashCode(this);
        this.memoizedHashCode = iHashCode;
        return iHashCode;
    }

    @Override // com.google.protobuf.p8
    public final boolean isInitialized() {
        return isInitialized(this, true);
    }

    public void makeImmutable() {
        h9 h9Var = h9.f26782c;
        h9Var.getClass();
        h9Var.a(getClass()).e(this);
    }

    public void mergeLengthDelimitedField(int i16, y yVar) {
        if (this.unknownFields == xa.f27322f) {
            this.unknownFields = new xa();
        }
        xa xaVar = this.unknownFields;
        if (!xaVar.f27327e) {
            throw new UnsupportedOperationException();
        }
        if (i16 == 0) {
            throw new IllegalArgumentException("Zero is not a valid field number.");
        }
        xaVar.d((i16 << 3) | 2, yVar);
    }

    public final void mergeUnknownFields(xa xaVar) {
        this.unknownFields = xa.c(this.unknownFields, xaVar);
    }

    public void mergeVarintField(int i16, int i17) {
        if (this.unknownFields == xa.f27322f) {
            this.unknownFields = new xa();
        }
        xa xaVar = this.unknownFields;
        if (!xaVar.f27327e) {
            throw new UnsupportedOperationException();
        }
        if (i16 == 0) {
            throw new IllegalArgumentException("Zero is not a valid field number.");
        }
        xaVar.d((i16 << 3) | 0, Long.valueOf(i17));
    }

    public boolean parseUnknownField(int i16, d0 d0Var) {
        if ((i16 & 7) == 4) {
            return false;
        }
        if (this.unknownFields == xa.f27322f) {
            this.unknownFields = new xa();
        }
        return this.unknownFields.b(i16, d0Var);
    }

    @Override // com.google.protobuf.f
    public void setMemoizedSerializedSize(int i16) {
        this.memoizedSerializedSize = i16;
    }

    public String toString() {
        String string = super.toString();
        StringBuilder sb6 = new StringBuilder();
        sb6.append("# ");
        sb6.append(string);
        q8.c(this, sb6, 0);
        return sb6.toString();
    }

    @Override // com.google.protobuf.o8
    public void writeTo(k0 k0Var) {
        h9 h9Var = h9.f26782c;
        h9Var.getClass();
        q9 q9VarA = h9Var.a(getClass());
        l0 l0Var = k0Var.f26864a;
        if (l0Var == null) {
            l0Var = new l0(k0Var);
        }
        q9VarA.b(this, l0Var);
    }

    public static final <T extends n5> boolean isInitialized(T t16, boolean z16) {
        byte bByteValue = ((Byte) t16.dynamicMethod(l5.GET_MEMOIZED_IS_INITIALIZED)).byteValue();
        if (bByteValue == 1) {
            return true;
        }
        if (bByteValue == 0) {
            return false;
        }
        h9 h9Var = h9.f26782c;
        h9Var.getClass();
        boolean zC = h9Var.a(t16.getClass()).c(t16);
        if (z16) {
            t16.dynamicMethod(l5.SET_MEMOIZED_IS_INITIALIZED, zC ? t16 : null);
        }
        return zC;
    }

    public final <MessageType extends n5, BuilderType extends h5> BuilderType createBuilder(MessageType messagetype) {
        return (BuilderType) createBuilder().mergeFrom((n5) messagetype);
    }

    public Object dynamicMethod(l5 l5Var) {
        return dynamicMethod(l5Var, null, null);
    }

    @Override // com.google.protobuf.p8, com.google.protobuf.r8
    public final n5 getDefaultInstanceForType() {
        return (n5) dynamicMethod(l5.GET_DEFAULT_INSTANCE);
    }

    @Override // com.google.protobuf.o8, com.google.protobuf.k8
    public final h5 newBuilderForType() {
        return (h5) dynamicMethod(l5.NEW_BUILDER);
    }

    @Override // com.google.protobuf.o8, com.google.protobuf.k8
    public final h5 toBuilder() {
        h5 h5Var = (h5) dynamicMethod(l5.NEW_BUILDER);
        h5Var.mergeFrom(this);
        return h5Var;
    }

    public static u6 mutableCopy(u6 u6Var) {
        int i16 = ((l7) u6Var).f26917f;
        return ((l7) u6Var).C(i16 == 0 ? 10 : i16 * 2);
    }

    public static <T extends n5> T parseDelimitedFrom(T t16, InputStream inputStream, t4 t4Var) throws y6 {
        T t17 = (T) c(t16, inputStream, t4Var);
        b(t17);
        return t17;
    }

    public static <T extends n5> T parseFrom(T t16, ByteBuffer byteBuffer) {
        return (T) parseFrom(t16, byteBuffer, t4.a());
    }

    public static <T extends n5> T parseFrom(T t16, y yVar) throws y6 {
        T t17 = (T) parseFrom(t16, yVar, t4.a());
        b(t17);
        return t17;
    }

    public static s6 mutableCopy(s6 s6Var) {
        int i16 = ((e5) s6Var).f26676f;
        return ((e5) s6Var).C(i16 == 0 ? 10 : i16 * 2);
    }

    public static <T extends n5> T parseFrom(T t16, y yVar, t4 t4Var) throws y6 {
        d0 d0VarN = yVar.n();
        T t17 = (T) parsePartialFrom(t16, d0VarN, t4Var);
        try {
            d0VarN.a(0);
            b(t17);
            return t17;
        } catch (y6 e16) {
            e16.f27355d = t17;
            throw e16;
        }
    }

    public static o6 mutableCopy(o6 o6Var) {
        int i16 = ((j4) o6Var).f26850f;
        return ((j4) o6Var).C(i16 == 0 ? 10 : i16 * 2);
    }

    public static n6 mutableCopy(n6 n6Var) {
        int i16 = ((o) n6Var).f26959f;
        return ((o) n6Var).C(i16 == 0 ? 10 : i16 * 2);
    }

    public static <T extends n5> T parseFrom(T t16, byte[] bArr) throws y6 {
        T t17 = (T) parsePartialFrom(t16, bArr, 0, bArr.length, t4.a());
        b(t17);
        return t17;
    }

    public static <E> v6 mutableCopy(v6 v6Var) {
        int size = v6Var.size();
        return v6Var.C(size == 0 ? 10 : size * 2);
    }

    public static <T extends n5> T parseFrom(T t16, byte[] bArr, t4 t4Var) throws y6 {
        T t17 = (T) parsePartialFrom(t16, bArr, 0, bArr.length, t4Var);
        b(t17);
        return t17;
    }

    public static <T extends n5> T parsePartialFrom(T t16, byte[] bArr, int i16, int i17, t4 t4Var) throws y6 {
        T t17 = (T) t16.dynamicMethod(l5.NEW_MUTABLE_INSTANCE);
        try {
            h9 h9Var = h9.f26782c;
            h9Var.getClass();
            q9 q9VarA = h9Var.a(t17.getClass());
            q9VarA.d(t17, bArr, i16, i16 + i17, new j(t4Var));
            q9VarA.e(t17);
            if (t17.memoizedHashCode == 0) {
                return t17;
            }
            throw new RuntimeException();
        } catch (IOException e16) {
            if (e16.getCause() instanceof y6) {
                throw ((y6) e16.getCause());
            }
            y6 y6Var = new y6(e16.getMessage());
            y6Var.f27355d = t17;
            throw y6Var;
        } catch (IndexOutOfBoundsException unused) {
            y6 y6VarI = y6.i();
            y6VarI.f27355d = t17;
            throw y6VarI;
        }
    }

    public static <T extends n5> T parseFrom(T t16, InputStream inputStream) throws y6 {
        T t17 = (T) parsePartialFrom(t16, d0.g(inputStream), t4.a());
        b(t17);
        return t17;
    }

    public static <T extends n5> T parseFrom(T t16, InputStream inputStream, t4 t4Var) throws y6 {
        T t17 = (T) parsePartialFrom(t16, d0.g(inputStream), t4Var);
        b(t17);
        return t17;
    }

    public static <T extends n5> T parseFrom(T t16, d0 d0Var) {
        return (T) parseFrom(t16, d0Var, t4.a());
    }

    public static <T extends n5> T parseFrom(T t16, d0 d0Var, t4 t4Var) throws y6 {
        T t17 = (T) parsePartialFrom(t16, d0Var, t4Var);
        b(t17);
        return t17;
    }

    public static <T extends n5> T parsePartialFrom(T t16, d0 d0Var) {
        return (T) parsePartialFrom(t16, d0Var, t4.a());
    }
}
