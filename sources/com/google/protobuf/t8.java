package com.google.protobuf;

/* loaded from: classes14.dex */
public class t8 implements v8 {

    /* renamed from: a, reason: collision with root package name */
    public final b5 f27169a;

    public t8(b5 b5Var) {
        this.f27169a = b5Var;
    }

    @Override // com.google.protobuf.v8
    public p4 a(q4 q4Var, r3 r3Var, int i16) {
        q4Var.getClass();
        s.e.a(q4Var.f27063d.get(new o4(r3Var, i16)));
        return null;
    }

    @Override // com.google.protobuf.v8
    public v8 addRepeatedField(b4 b4Var, Object obj) {
        this.f27169a.a(b4Var, obj);
        return this;
    }

    @Override // com.google.protobuf.v8
    public zb b(b4 b4Var) {
        return b4Var.s() ? zb.f27426e : zb.f27425d;
    }

    @Override // com.google.protobuf.v8
    public Object c(d0 d0Var, t4 t4Var, b4 b4Var, k8 k8Var) {
        k8 k8Var2;
        j8 j8VarNewBuilderForType = k8Var.newBuilderForType();
        if (!b4Var.l1() && (k8Var2 = (k8) this.f27169a.j(b4Var)) != null) {
            j8VarNewBuilderForType.mergeFrom(k8Var2);
        }
        d0Var.w(j8VarNewBuilderForType, t4Var);
        return j8VarNewBuilderForType.buildPartial();
    }

    @Override // com.google.protobuf.v8
    public u8 d() {
        return u8.EXTENSION_SET;
    }

    @Override // com.google.protobuf.v8
    public Object e(d0 d0Var, t4 t4Var, b4 b4Var, k8 k8Var) {
        k8 k8Var2;
        j8 j8VarNewBuilderForType = k8Var.newBuilderForType();
        if (!b4Var.l1() && (k8Var2 = (k8) this.f27169a.j(b4Var)) != null) {
            j8VarNewBuilderForType.mergeFrom(k8Var2);
        }
        d0Var.s(b4Var.f26525e.f27179f, j8VarNewBuilderForType, t4Var);
        return j8VarNewBuilderForType.buildPartial();
    }

    @Override // com.google.protobuf.v8
    public v8 setField(b4 b4Var, Object obj) {
        this.f27169a.v(b4Var, obj);
        return this;
    }
}
