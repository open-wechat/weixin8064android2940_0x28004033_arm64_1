package com.google.protobuf;

import java.io.IOException;
import java.util.AbstractMap;
import java.util.Collections;
import java.util.Map;
import java.util.TreeMap;

/* loaded from: classes14.dex */
public final class t7 extends c {

    /* renamed from: d */
    public final Object f27165d;

    /* renamed from: e */
    public final Object f27166e;

    /* renamed from: f */
    public final s7 f27167f;

    /* renamed from: g */
    public volatile int f27168g = -1;

    public t7(r3 r3Var, ub ubVar, Object obj, ub ubVar2, Object obj2) {
        this.f27165d = obj;
        this.f27166e = obj2;
        this.f27167f = new s7(r3Var, this, ubVar, ubVar2);
    }

    public final void d(b4 b4Var) {
        r3 r3Var = b4Var.f26531n;
        s7 s7Var = this.f27167f;
        if (r3Var == s7Var.f27111e) {
            return;
        }
        String str = s7Var.f27111e.f27083e;
        String str2 = b4Var.f26526f;
        StringBuilder sb6 = new StringBuilder(String.valueOf(str2).length() + 42 + String.valueOf(str).length());
        sb6.append("Wrong FieldDescriptor \"");
        sb6.append(str2);
        sb6.append("\" used in message \"");
        sb6.append(str);
        throw new RuntimeException(sb6.toString());
    }

    @Override // com.google.protobuf.o8, com.google.protobuf.k8
    /* renamed from: e */
    public q7 newBuilderForType() {
        s7 s7Var = this.f27167f;
        return new q7(s7Var, s7Var.f27196b, s7Var.f27198d, false, false);
    }

    @Override // com.google.protobuf.r8
    public Map getAllFields() {
        TreeMap treeMap = new TreeMap();
        for (b4 b4Var : this.f27167f.f27111e.n()) {
            d(b4Var);
            treeMap.put(b4Var, getField(b4Var));
        }
        return Collections.unmodifiableMap(treeMap);
    }

    @Override // com.google.protobuf.p8, com.google.protobuf.r8
    public k8 getDefaultInstanceForType() {
        s7 s7Var = this.f27167f;
        return new t7(s7Var, s7Var.f27196b, s7Var.f27198d);
    }

    @Override // com.google.protobuf.r8
    public r3 getDescriptorForType() {
        return this.f27167f.f27111e;
    }

    @Override // com.google.protobuf.r8
    public Object getField(b4 b4Var) {
        d(b4Var);
        Object obj = b4Var.f26525e.f27179f == 1 ? this.f27165d : this.f27166e;
        return b4Var.f26530m == a4.f26473i ? b4Var.m().m(((Integer) obj).intValue()) : obj;
    }

    @Override // com.google.protobuf.o8
    public int getSerializedSize() {
        if (this.f27168g != -1) {
            return this.f27168g;
        }
        int iA = v7.a(this.f27167f, this.f27165d, this.f27166e);
        this.f27168g = iA;
        return iA;
    }

    @Override // com.google.protobuf.r8
    public wa getUnknownFields() {
        return wa.f27267e;
    }

    @Override // com.google.protobuf.r8
    public boolean hasField(b4 b4Var) {
        d(b4Var);
        return true;
    }

    @Override // com.google.protobuf.p8
    public boolean isInitialized() {
        if (this.f27167f.f27197c.f27213d == vb.MESSAGE) {
            return ((o8) this.f27166e).isInitialized();
        }
        return true;
    }

    @Override // com.google.protobuf.o8, com.google.protobuf.k8
    public j8 toBuilder() {
        return new q7(this.f27167f, this.f27165d, this.f27166e, true, true);
    }

    @Override // com.google.protobuf.o8
    public void writeTo(k0 k0Var) {
        v7.d(k0Var, this.f27167f, this.f27165d, this.f27166e);
    }

    @Override // com.google.protobuf.p8, com.google.protobuf.r8
    public o8 getDefaultInstanceForType() {
        s7 s7Var = this.f27167f;
        return new t7(s7Var, s7Var.f27196b, s7Var.f27198d);
    }

    @Override // com.google.protobuf.o8, com.google.protobuf.k8
    public n8 toBuilder() {
        return new q7(this.f27167f, this.f27165d, this.f27166e, true, true);
    }

    public t7(s7 s7Var, Object obj, Object obj2) {
        this.f27165d = obj;
        this.f27166e = obj2;
        this.f27167f = s7Var;
    }

    public t7(s7 s7Var, d0 d0Var, t4 t4Var, p7 p7Var) throws y6 {
        try {
            this.f27167f = s7Var;
            AbstractMap.SimpleImmutableEntry simpleImmutableEntry = (AbstractMap.SimpleImmutableEntry) v7.b(d0Var, s7Var, t4Var);
            this.f27165d = simpleImmutableEntry.getKey();
            this.f27166e = simpleImmutableEntry.getValue();
        } catch (y6 e16) {
            e16.f27355d = this;
            throw e16;
        } catch (IOException e17) {
            y6 y6Var = new y6(e17);
            y6Var.f27355d = this;
            throw y6Var;
        }
    }
}
