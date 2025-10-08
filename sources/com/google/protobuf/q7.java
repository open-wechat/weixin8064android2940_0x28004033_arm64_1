package com.google.protobuf;

import java.util.Collections;
import java.util.Map;
import java.util.TreeMap;

/* loaded from: classes14.dex */
public class q7 extends a {

    /* renamed from: d, reason: collision with root package name */
    public final s7 f27064d;

    /* renamed from: e, reason: collision with root package name */
    public Object f27065e;

    /* renamed from: f, reason: collision with root package name */
    public Object f27066f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f27067g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f27068h;

    public q7(s7 s7Var, Object obj, Object obj2, boolean z16, boolean z17) {
        this.f27064d = s7Var;
        this.f27065e = obj;
        this.f27066f = obj2;
        this.f27067g = z16;
        this.f27068h = z17;
    }

    @Override // com.google.protobuf.j8
    public j8 addRepeatedField(b4 b4Var, Object obj) {
        throw new RuntimeException("There is no repeated field in a map entry message.");
    }

    @Override // com.google.protobuf.n8, com.google.protobuf.j8
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public t7 build() {
        t7 t7Var = new t7(this.f27064d, this.f27065e, this.f27066f);
        if (t7Var.isInitialized()) {
            return t7Var;
        }
        throw a.newUninitializedMessageException((k8) t7Var);
    }

    @Override // com.google.protobuf.n8, com.google.protobuf.j8
    public k8 buildPartial() {
        return new t7(this.f27064d, this.f27065e, this.f27066f);
    }

    public final void c(b4 b4Var) {
        r3 r3Var = b4Var.f26531n;
        s7 s7Var = this.f27064d;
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

    public Object clone() {
        return new q7(this.f27064d, this.f27065e, this.f27066f, this.f27067g, this.f27068h);
    }

    @Override // com.google.protobuf.r8
    public Map getAllFields() {
        TreeMap treeMap = new TreeMap();
        for (b4 b4Var : this.f27064d.f27111e.n()) {
            if (hasField(b4Var)) {
                treeMap.put(b4Var, getField(b4Var));
            }
        }
        return Collections.unmodifiableMap(treeMap);
    }

    @Override // com.google.protobuf.p8, com.google.protobuf.r8
    public k8 getDefaultInstanceForType() {
        s7 s7Var = this.f27064d;
        return new t7(s7Var, s7Var.f27196b, s7Var.f27198d);
    }

    @Override // com.google.protobuf.j8, com.google.protobuf.r8
    public r3 getDescriptorForType() {
        return this.f27064d.f27111e;
    }

    @Override // com.google.protobuf.r8
    public Object getField(b4 b4Var) {
        c(b4Var);
        Object obj = b4Var.f26525e.f27179f == 1 ? this.f27065e : this.f27066f;
        return b4Var.f26530m == a4.f26473i ? b4Var.m().m(((Integer) obj).intValue()) : obj;
    }

    @Override // com.google.protobuf.r8
    public wa getUnknownFields() {
        return wa.f27267e;
    }

    @Override // com.google.protobuf.r8
    public boolean hasField(b4 b4Var) {
        c(b4Var);
        return b4Var.f26525e.f27179f == 1 ? this.f27067g : this.f27068h;
    }

    @Override // com.google.protobuf.j8
    public j8 newBuilderForField(b4 b4Var) {
        c(b4Var);
        if (b4Var.f26525e.f27179f == 2 && b4Var.f26530m.f26475d == z3.MESSAGE) {
            return ((k8) this.f27066f).newBuilderForType();
        }
        String str = b4Var.f26526f;
        StringBuilder sb6 = new StringBuilder(String.valueOf(str).length() + 32);
        sb6.append("\"");
        sb6.append(str);
        sb6.append("\" is not a message value field.");
        throw new RuntimeException(sb6.toString());
    }

    @Override // com.google.protobuf.j8
    public j8 setField(b4 b4Var, Object obj) {
        c(b4Var);
        if (b4Var.f26525e.f27179f == 1) {
            this.f27065e = obj;
            this.f27067g = true;
        } else {
            a4 a4Var = b4Var.f26530m;
            if (a4Var == a4.f26473i) {
                obj = Integer.valueOf(((y3) obj).f27343e.f26836f);
            } else if (a4Var == a4.f26471g && obj != null) {
                s7 s7Var = this.f27064d;
                if (!s7Var.f27198d.getClass().isInstance(obj)) {
                    obj = ((k8) s7Var.f27198d).toBuilder().mergeFrom((k8) obj).build();
                }
            }
            this.f27066f = obj;
            this.f27068h = true;
        }
        return this;
    }

    @Override // com.google.protobuf.j8
    public j8 setUnknownFields(wa waVar) {
        return this;
    }

    @Override // com.google.protobuf.n8, com.google.protobuf.j8
    public o8 buildPartial() {
        return new t7(this.f27064d, this.f27065e, this.f27066f);
    }

    @Override // com.google.protobuf.p8, com.google.protobuf.r8
    public o8 getDefaultInstanceForType() {
        s7 s7Var = this.f27064d;
        return new t7(s7Var, s7Var.f27196b, s7Var.f27198d);
    }
}
