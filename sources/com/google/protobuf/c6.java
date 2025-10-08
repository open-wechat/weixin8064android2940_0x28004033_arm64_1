package com.google.protobuf;

import java.lang.reflect.Method;

/* loaded from: classes14.dex */
public final class c6 extends b6 {

    /* renamed from: c, reason: collision with root package name */
    public final Method f26598c;

    /* renamed from: d, reason: collision with root package name */
    public final Method f26599d;

    public c6(b4 b4Var, String str, Class cls, Class cls2) {
        super(b4Var, str, cls, cls2);
        this.f26598c = l6.access$1000(this.f26540a, "newBuilder", new Class[0]);
        StringBuilder sb6 = new StringBuilder(String.valueOf(str).length() + 10);
        sb6.append("get");
        sb6.append(str);
        sb6.append("Builder");
        this.f26599d = l6.access$1000(cls2, sb6.toString(), new Class[]{Integer.TYPE});
    }

    @Override // com.google.protobuf.b6, com.google.protobuf.v5
    public void d(q5 q5Var, Object obj) {
        super.d(q5Var, p(obj));
    }

    @Override // com.google.protobuf.b6, com.google.protobuf.v5
    public void f(q5 q5Var, int i16, Object obj) {
        super.f(q5Var, i16, p(obj));
    }

    @Override // com.google.protobuf.b6, com.google.protobuf.v5
    public j8 i(q5 q5Var, int i16) {
        return (j8) l6.access$1100(this.f26599d, q5Var, new Object[]{Integer.valueOf(i16)});
    }

    @Override // com.google.protobuf.b6, com.google.protobuf.v5
    public j8 newBuilder() {
        return (j8) l6.access$1100(this.f26598c, null, new Object[0]);
    }

    public final Object p(Object obj) {
        if (this.f26540a.isInstance(obj)) {
            return obj;
        }
        return ((j8) l6.access$1100(this.f26598c, null, new Object[0])).mergeFrom((k8) obj).build();
    }
}
