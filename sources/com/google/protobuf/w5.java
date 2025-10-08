package com.google.protobuf;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes14.dex */
public class w5 implements v5 {

    /* renamed from: a, reason: collision with root package name */
    public final b4 f27262a;

    /* renamed from: b, reason: collision with root package name */
    public final k8 f27263b;

    public w5(b4 b4Var, String str, Class cls, Class cls2) {
        this.f27262a = b4Var;
        this.f27263b = ((x7) ((l6) l6.access$1100(l6.access$1000(cls, "getDefaultInstance", new Class[0]), null, new Object[0])).internalGetMapField(b4Var.f26525e.f27179f).f26645e).f27300a;
    }

    @Override // com.google.protobuf.v5
    public Object a(l6 l6Var) {
        return m(l6Var);
    }

    @Override // com.google.protobuf.v5
    public int b(l6 l6Var) {
        return l6Var.internalGetMapField(this.f27262a.f26525e.f27179f).d().size();
    }

    @Override // com.google.protobuf.v5
    public void c(q5 q5Var, Object obj) {
        k(q5Var);
        Iterator it = ((List) obj).iterator();
        while (it.hasNext()) {
            d(q5Var, it.next());
        }
    }

    @Override // com.google.protobuf.v5
    public void d(q5 q5Var, Object obj) {
        q5Var.internalGetMutableMapField(this.f27262a.f26525e.f27179f).f().add(p((k8) obj));
    }

    @Override // com.google.protobuf.v5
    public boolean e(l6 l6Var) {
        throw new UnsupportedOperationException("hasField() is not supported for repeated fields.");
    }

    @Override // com.google.protobuf.v5
    public void f(q5 q5Var, int i16, Object obj) {
        q5Var.internalGetMutableMapField(this.f27262a.f26525e.f27179f).f().set(i16, p((k8) obj));
    }

    @Override // com.google.protobuf.v5
    public Object g(q5 q5Var, int i16) {
        return q5Var.internalGetMapField(this.f27262a.f26525e.f27179f).d().get(i16);
    }

    @Override // com.google.protobuf.v5
    public boolean h(q5 q5Var) {
        throw new UnsupportedOperationException("hasField() is not supported for repeated fields.");
    }

    @Override // com.google.protobuf.v5
    public j8 i(q5 q5Var, int i16) {
        throw new UnsupportedOperationException("Nested builder not supported for map fields.");
    }

    @Override // com.google.protobuf.v5
    public int j(q5 q5Var) {
        return q5Var.internalGetMapField(this.f27262a.f26525e.f27179f).d().size();
    }

    @Override // com.google.protobuf.v5
    public void k(q5 q5Var) {
        q5Var.internalGetMutableMapField(this.f27262a.f26525e.f27179f).f().clear();
    }

    @Override // com.google.protobuf.v5
    public j8 l(q5 q5Var) {
        throw new UnsupportedOperationException("Nested builder not supported for map fields.");
    }

    @Override // com.google.protobuf.v5
    public Object m(l6 l6Var) {
        ArrayList arrayList = new ArrayList();
        for (int i16 = 0; i16 < b(l6Var); i16++) {
            arrayList.add(o(l6Var, i16));
        }
        return Collections.unmodifiableList(arrayList);
    }

    @Override // com.google.protobuf.v5
    public Object n(q5 q5Var) {
        ArrayList arrayList = new ArrayList();
        for (int i16 = 0; i16 < j(q5Var); i16++) {
            arrayList.add(g(q5Var, i16));
        }
        return Collections.unmodifiableList(arrayList);
    }

    @Override // com.google.protobuf.v5
    public j8 newBuilder() {
        return ((t7) this.f27263b).newBuilderForType();
    }

    @Override // com.google.protobuf.v5
    public Object o(l6 l6Var, int i16) {
        return l6Var.internalGetMapField(this.f27262a.f26525e.f27179f).d().get(i16);
    }

    public final k8 p(k8 k8Var) {
        if (k8Var == null) {
            return null;
        }
        k8 k8Var2 = this.f27263b;
        if (k8Var2.getClass().isInstance(k8Var)) {
            return k8Var;
        }
        t7 t7Var = (t7) k8Var2;
        return new q7(t7Var.f27167f, t7Var.f27165d, t7Var.f27166e, true, true).mergeFrom(k8Var).build();
    }
}
