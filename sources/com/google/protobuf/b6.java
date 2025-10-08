package com.google.protobuf;

import java.util.Iterator;
import java.util.List;

/* loaded from: classes14.dex */
public class b6 implements v5 {

    /* renamed from: a, reason: collision with root package name */
    public final Class f26540a;

    /* renamed from: b, reason: collision with root package name */
    public final z5 f26541b;

    public b6(b4 b4Var, String str, Class cls, Class cls2) {
        a6 a6Var = new a6(b4Var, str, cls, cls2);
        this.f26540a = a6Var.f26478c.getReturnType();
        this.f26541b = a6Var;
    }

    @Override // com.google.protobuf.v5
    public Object a(l6 l6Var) {
        return m(l6Var);
    }

    @Override // com.google.protobuf.v5
    public int b(l6 l6Var) {
        return ((Integer) l6.access$1100(((a6) this.f26541b).f26482g, l6Var, new Object[0])).intValue();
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
        l6.access$1100(((a6) this.f26541b).f26481f, q5Var, new Object[]{obj});
    }

    @Override // com.google.protobuf.v5
    public boolean e(l6 l6Var) {
        throw new UnsupportedOperationException("hasField() called on a repeated field.");
    }

    @Override // com.google.protobuf.v5
    public void f(q5 q5Var, int i16, Object obj) {
        a6 a6Var = (a6) this.f26541b;
        l6.access$1100(a6Var.f26480e, q5Var, new Object[]{Integer.valueOf(i16), obj});
    }

    @Override // com.google.protobuf.v5
    public Object g(q5 q5Var, int i16) {
        a6 a6Var = (a6) this.f26541b;
        return l6.access$1100(a6Var.f26479d, q5Var, new Object[]{Integer.valueOf(i16)});
    }

    @Override // com.google.protobuf.v5
    public boolean h(q5 q5Var) {
        throw new UnsupportedOperationException("hasField() called on a repeated field.");
    }

    @Override // com.google.protobuf.v5
    public j8 i(q5 q5Var, int i16) {
        throw new UnsupportedOperationException("getRepeatedFieldBuilder() called on a non-Message type.");
    }

    @Override // com.google.protobuf.v5
    public int j(q5 q5Var) {
        return ((Integer) l6.access$1100(((a6) this.f26541b).f26483h, q5Var, new Object[0])).intValue();
    }

    @Override // com.google.protobuf.v5
    public void k(q5 q5Var) {
        l6.access$1100(((a6) this.f26541b).f26484i, q5Var, new Object[0]);
    }

    @Override // com.google.protobuf.v5
    public j8 l(q5 q5Var) {
        throw new UnsupportedOperationException("getFieldBuilder() called on a non-Message type.");
    }

    @Override // com.google.protobuf.v5
    public Object m(l6 l6Var) {
        return l6.access$1100(((a6) this.f26541b).f26476a, l6Var, new Object[0]);
    }

    @Override // com.google.protobuf.v5
    public Object n(q5 q5Var) {
        return l6.access$1100(((a6) this.f26541b).f26477b, q5Var, new Object[0]);
    }

    @Override // com.google.protobuf.v5
    public j8 newBuilder() {
        throw new UnsupportedOperationException("newBuilderForField() called on a non-Message type.");
    }

    @Override // com.google.protobuf.v5
    public Object o(l6 l6Var, int i16) {
        a6 a6Var = (a6) this.f26541b;
        return l6.access$1100(a6Var.f26478c, l6Var, new Object[]{Integer.valueOf(i16)});
    }
}
