package com.google.protobuf;

/* loaded from: classes14.dex */
public class n7 implements m8 {

    /* renamed from: a, reason: collision with root package name */
    public final m8[] f26954a;

    public n7(m8... m8VarArr) {
        this.f26954a = m8VarArr;
    }

    @Override // com.google.protobuf.m8
    public l8 a(Class cls) {
        for (m8 m8Var : this.f26954a) {
            if (m8Var.b(cls)) {
                return m8Var.a(cls);
            }
        }
        String name = cls.getName();
        throw new UnsupportedOperationException(name.length() != 0 ? "No factory is available for message type: ".concat(name) : new String("No factory is available for message type: "));
    }

    @Override // com.google.protobuf.m8
    public boolean b(Class cls) {
        for (m8 m8Var : this.f26954a) {
            if (m8Var.b(cls)) {
                return true;
            }
        }
        return false;
    }
}
