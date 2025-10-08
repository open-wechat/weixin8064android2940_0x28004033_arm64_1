package com.google.protobuf;

import java.io.IOException;
import java.io.InputStream;
import java.io.Serializable;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* loaded from: classes14.dex */
public abstract class l6 extends c implements Serializable {
    protected static boolean alwaysUseFieldBuilders = false;
    private static final long serialVersionUID = 1;
    protected wa unknownFields;

    public l6() {
        this.unknownFields = wa.f27267e;
    }

    public static Method access$1000(Class cls, String str, Class[] clsArr) {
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

    public static Object access$1100(Method method, Object obj, Object[] objArr) {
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

    public static m4 access$500(n4 n4Var) {
        n4Var.getClass();
        throw new IllegalArgumentException("Expected non-lite extension.");
    }

    public static boolean canUseUnsafe() {
        return ib.f26823f && ib.f26822e;
    }

    public static int computeStringSize(int i16, Object obj) {
        return obj instanceof String ? k0.p(i16) + k0.o((String) obj) : k0.c(i16, (y) obj);
    }

    public static int computeStringSizeNoTag(Object obj) {
        return obj instanceof String ? k0.o((String) obj) : k0.d((y) obj);
    }

    public static void e(k0 k0Var, Map map, t7 t7Var, int i16) {
        for (Map.Entry entry : map.entrySet()) {
            q7 q7VarNewBuilderForType = t7Var.newBuilderForType();
            q7VarNewBuilderForType.f27065e = entry.getKey();
            q7VarNewBuilderForType.f27067g = true;
            q7VarNewBuilderForType.f27066f = entry.getValue();
            q7VarNewBuilderForType.f27068h = true;
            k0Var.J(i16, q7VarNewBuilderForType.build());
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

    public static void enableAlwaysUseFieldBuildersForTesting() {
        setAlwaysUseFieldBuildersForTesting(true);
    }

    public static t6 mutableCopy(t6 t6Var) {
        int i16 = ((m6) t6Var).f26945f;
        return ((m6) t6Var).C(i16 == 0 ? 10 : i16 * 2);
    }

    public static n6 newBooleanList() {
        return new o();
    }

    public static o6 newDoubleList() {
        return new j4();
    }

    public static s6 newFloatList() {
        return new e5();
    }

    public static t6 newIntList() {
        return new m6();
    }

    public static u6 newLongList() {
        return new l7();
    }

    public static <M extends k8> M parseDelimitedWithIOException(e9 e9Var, InputStream inputStream) throws IOException {
        try {
            return (M) e9Var.parseDelimitedFrom(inputStream);
        } catch (y6 e16) {
            throw e16.j();
        }
    }

    public static <M extends k8> M parseWithIOException(e9 e9Var, InputStream inputStream) throws IOException {
        try {
            return (M) e9Var.parseFrom(inputStream);
        } catch (y6 e16) {
            throw e16.j();
        }
    }

    public static <V> void serializeBooleanMapTo(k0 k0Var, d8 d8Var, t7 t7Var, int i16) {
        Map mapE = d8Var.e();
        k0Var.getClass();
        e(k0Var, mapE, t7Var, i16);
    }

    public static <V> void serializeIntegerMapTo(k0 k0Var, d8 d8Var, t7 t7Var, int i16) {
        Map mapE = d8Var.e();
        k0Var.getClass();
        e(k0Var, mapE, t7Var, i16);
    }

    public static <V> void serializeLongMapTo(k0 k0Var, d8 d8Var, t7 t7Var, int i16) {
        Map mapE = d8Var.e();
        k0Var.getClass();
        e(k0Var, mapE, t7Var, i16);
    }

    public static <V> void serializeStringMapTo(k0 k0Var, d8 d8Var, t7 t7Var, int i16) {
        Map mapE = d8Var.e();
        k0Var.getClass();
        e(k0Var, mapE, t7Var, i16);
    }

    public static void setAlwaysUseFieldBuildersForTesting(boolean z16) {
        alwaysUseFieldBuilders = z16;
    }

    public static void writeString(k0 k0Var, int i16, Object obj) {
        if (obj instanceof String) {
            k0Var.O(i16, (String) obj);
        } else {
            k0Var.z(i16, (y) obj);
        }
    }

    public static void writeStringNoTag(k0 k0Var, Object obj) {
        if (obj instanceof String) {
            k0Var.P((String) obj);
        } else {
            k0Var.A((y) obj);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:56:0x0060  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.util.Map d(boolean r7) {
        /*
            r6 = this;
            java.util.TreeMap r0 = new java.util.TreeMap
            r0.<init>()
            com.google.protobuf.j6 r1 = r6.internalGetFieldAccessorTable()
            com.google.protobuf.r3 r1 = r1.f26856a
            java.util.List r1 = r1.n()
            r2 = 0
        L10:
            int r3 = r1.size()
            if (r2 >= r3) goto L6a
            java.lang.Object r3 = r1.get(r2)
            com.google.protobuf.b4 r3 = (com.google.protobuf.b4) r3
            com.google.protobuf.g4 r4 = r3.f26533p
            if (r4 == 0) goto L31
            int r3 = r4.f26748i
            int r3 = r3 + (-1)
            int r2 = r2 + r3
            boolean r3 = r6.hasOneof(r4)
            if (r3 != 0) goto L2c
            goto L67
        L2c:
            com.google.protobuf.b4 r3 = r6.getOneofFieldDescriptor(r4)
            goto L4e
        L31:
            boolean r4 = r3.l1()
            if (r4 == 0) goto L47
            java.lang.Object r4 = r6.getField(r3)
            java.util.List r4 = (java.util.List) r4
            boolean r5 = r4.isEmpty()
            if (r5 != 0) goto L67
            r0.put(r3, r4)
            goto L67
        L47:
            boolean r4 = r6.hasField(r3)
            if (r4 != 0) goto L4e
            goto L67
        L4e:
            if (r7 == 0) goto L60
            com.google.protobuf.a4 r4 = r3.f26530m
            com.google.protobuf.z3 r4 = r4.f26475d
            com.google.protobuf.z3 r5 = com.google.protobuf.z3.STRING
            if (r4 != r5) goto L60
            java.lang.Object r4 = r6.getFieldRaw(r3)
            r0.put(r3, r4)
            goto L67
        L60:
            java.lang.Object r4 = r6.getField(r3)
            r0.put(r3, r4)
        L67:
            int r2 = r2 + 1
            goto L10
        L6a:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.protobuf.l6.d(boolean):java.util.Map");
    }

    @Override // com.google.protobuf.r8
    public Map<b4, Object> getAllFields() {
        return Collections.unmodifiableMap(d(false));
    }

    public Map<b4, Object> getAllFieldsRaw() {
        return Collections.unmodifiableMap(d(true));
    }

    @Override // com.google.protobuf.r8
    public r3 getDescriptorForType() {
        return internalGetFieldAccessorTable().f26856a;
    }

    @Override // com.google.protobuf.r8
    public Object getField(b4 b4Var) {
        return j6.b(internalGetFieldAccessorTable(), b4Var).m(this);
    }

    public Object getFieldRaw(b4 b4Var) {
        return j6.b(internalGetFieldAccessorTable(), b4Var).a(this);
    }

    public b4 getOneofFieldDescriptor(g4 g4Var) {
        x5 x5VarA = j6.a(internalGetFieldAccessorTable(), g4Var);
        b4 b4Var = x5VarA.f27299e;
        if (b4Var != null) {
            if (!hasField(b4Var)) {
                b4Var = null;
            }
            return b4Var;
        }
        int number = ((p6) access$1100(x5VarA.f27296b, this, new Object[0])).getNumber();
        if (number > 0) {
            return x5VarA.f27295a.m(number);
        }
        return null;
    }

    public Object getRepeatedField(b4 b4Var, int i16) {
        return j6.b(internalGetFieldAccessorTable(), b4Var).o(this, i16);
    }

    public int getRepeatedFieldCount(b4 b4Var) {
        return j6.b(internalGetFieldAccessorTable(), b4Var).b(this);
    }

    @Override // com.google.protobuf.o8
    public int getSerializedSize() {
        int i16 = this.memoizedSize;
        if (i16 != -1) {
            return i16;
        }
        Map<b4, Object> allFieldsRaw = getAllFieldsRaw();
        boolean z16 = getDescriptorForType().q().f26842f;
        int iP = 0;
        for (Map.Entry<b4, Object> entry : allFieldsRaw.entrySet()) {
            b4 key = entry.getKey();
            Object value = entry.getValue();
            iP += (z16 && key.o() && key.f26530m == a4.f26471g && !key.l1()) ? (k0.p(1) * 2) + k0.q(2, key.f26525e.f27179f) + k0.n(3, (k8) value) : b5.h(key, value);
        }
        wa unknownFields = getUnknownFields();
        int iA = iP + (z16 ? unknownFields.a() : unknownFields.getSerializedSize());
        this.memoizedSize = iA;
        return iA;
    }

    @Override // com.google.protobuf.r8
    public boolean hasField(b4 b4Var) {
        return j6.b(internalGetFieldAccessorTable(), b4Var).e(this);
    }

    public boolean hasOneof(g4 g4Var) {
        x5 x5VarA = j6.a(internalGetFieldAccessorTable(), g4Var);
        b4 b4Var = x5VarA.f27299e;
        if (b4Var != null) {
            return hasField(b4Var);
        }
        return ((p6) access$1100(x5VarA.f27296b, this, new Object[0])).getNumber() != 0;
    }

    public abstract j6 internalGetFieldAccessorTable();

    public d8 internalGetMapField(int i16) {
        String name = getClass().getName();
        throw new RuntimeException(name.length() != 0 ? "No map fields found in ".concat(name) : new String("No map fields found in "));
    }

    @Override // com.google.protobuf.p8
    public boolean isInitialized() {
        for (b4 b4Var : getDescriptorForType().n()) {
            if (b4Var.r() && !hasField(b4Var)) {
                return false;
            }
            if (b4Var.f26530m.f26475d == z3.MESSAGE) {
                if (b4Var.l1()) {
                    Iterator it = ((List) getField(b4Var)).iterator();
                    while (it.hasNext()) {
                        if (!((k8) it.next()).isInitialized()) {
                            return false;
                        }
                    }
                } else if (hasField(b4Var) && !((k8) getField(b4Var)).isInitialized()) {
                    return false;
                }
            }
        }
        return true;
    }

    public void makeExtensionsImmutable() {
    }

    public void mergeFromAndMakeImmutableInternal(d0 d0Var, t4 t4Var) throws y6 {
        h9 h9Var = h9.f26782c;
        h9Var.getClass();
        q9 q9VarA = h9Var.a(getClass());
        try {
            e0 e0Var = d0Var.f26610d;
            if (e0Var == null) {
                e0Var = new e0(d0Var);
            }
            q9VarA.h(this, e0Var, t4Var);
            q9VarA.e(this);
        } catch (y6 e16) {
            e16.f27355d = this;
            throw e16;
        } catch (IOException e17) {
            y6 y6Var = new y6(e17);
            y6Var.f27355d = this;
            throw y6Var;
        }
    }

    @Override // com.google.protobuf.c
    public j8 newBuilderForType(b bVar) {
        return newBuilderForType((r5) new o5(this, bVar));
    }

    public abstract j8 newBuilderForType(r5 r5Var);

    public abstract Object newInstance(k6 k6Var);

    public boolean parseUnknownField(d0 d0Var, sa saVar, t4 t4Var, int i16) {
        d0Var.getClass();
        return saVar.e(i16, d0Var);
    }

    public boolean parseUnknownFieldProto3(d0 d0Var, sa saVar, t4 t4Var, int i16) {
        return parseUnknownField(d0Var, saVar, t4Var, i16);
    }

    public Object writeReplace() {
        return new m5(this);
    }

    @Override // com.google.protobuf.o8
    public void writeTo(k0 k0Var) {
        Map<b4, Object> allFieldsRaw = getAllFieldsRaw();
        boolean z16 = getDescriptorForType().q().f26842f;
        for (Map.Entry<b4, Object> entry : allFieldsRaw.entrySet()) {
            b4 key = entry.getKey();
            Object value = entry.getValue();
            if (z16 && key.o() && key.f26530m == a4.f26471g && !key.l1()) {
                k0Var.M(key.f26525e.f27179f, (k8) value);
            } else {
                b5.y(key, value, k0Var);
            }
        }
        wa unknownFields = getUnknownFields();
        if (z16) {
            unknownFields.c(k0Var);
        } else {
            unknownFields.writeTo(k0Var);
        }
    }

    public static <M extends k8> M parseDelimitedWithIOException(e9 e9Var, InputStream inputStream, t4 t4Var) throws IOException {
        try {
            return (M) e9Var.parseDelimitedFrom(inputStream, t4Var);
        } catch (y6 e16) {
            throw e16.j();
        }
    }

    public static <M extends k8> M parseWithIOException(e9 e9Var, InputStream inputStream, t4 t4Var) throws IOException {
        try {
            return (M) e9Var.parseFrom(inputStream, t4Var);
        } catch (y6 e16) {
            throw e16.j();
        }
    }

    public l6(q5 q5Var) {
        this.unknownFields = q5Var.getUnknownFields();
    }

    public static u6 mutableCopy(u6 u6Var) {
        int i16 = ((l7) u6Var).f26917f;
        return ((l7) u6Var).C(i16 == 0 ? 10 : i16 * 2);
    }

    public static <M extends k8> M parseWithIOException(e9 e9Var, d0 d0Var) throws IOException {
        try {
            return (M) e9Var.parseFrom(d0Var);
        } catch (y6 e16) {
            throw e16.j();
        }
    }

    public static s6 mutableCopy(s6 s6Var) {
        int i16 = ((e5) s6Var).f26676f;
        return ((e5) s6Var).C(i16 == 0 ? 10 : i16 * 2);
    }

    public static <M extends k8> M parseWithIOException(e9 e9Var, d0 d0Var, t4 t4Var) throws IOException {
        try {
            return (M) e9Var.parseFrom(d0Var, t4Var);
        } catch (y6 e16) {
            throw e16.j();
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
}
