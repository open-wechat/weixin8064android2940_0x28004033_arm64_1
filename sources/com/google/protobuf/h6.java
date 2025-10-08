package com.google.protobuf;

import java.lang.reflect.Method;

/* loaded from: classes14.dex */
public final class h6 extends g6 {

    /* renamed from: f, reason: collision with root package name */
    public final Method f26780f;

    /* renamed from: g, reason: collision with root package name */
    public final Method f26781g;

    public h6(b4 b4Var, String str, Class cls, Class cls2, String str2) {
        super(b4Var, str, cls, cls2, str2);
        this.f26780f = l6.access$1000(this.f26751a, "newBuilder", new Class[0]);
        StringBuilder sb6 = new StringBuilder(String.valueOf(str).length() + 10);
        sb6.append("get");
        sb6.append(str);
        sb6.append("Builder");
        this.f26781g = l6.access$1000(cls2, sb6.toString(), new Class[0]);
    }

    @Override // com.google.protobuf.g6, com.google.protobuf.v5
    public void c(q5 q5Var, Object obj) {
        if (!this.f26751a.isInstance(obj)) {
            obj = ((j8) l6.access$1100(this.f26780f, null, new Object[0])).mergeFrom((k8) obj).buildPartial();
        }
        super.c(q5Var, obj);
    }

    @Override // com.google.protobuf.g6, com.google.protobuf.v5
    public j8 l(q5 q5Var) {
        return (j8) l6.access$1100(this.f26781g, q5Var, new Object[0]);
    }

    @Override // com.google.protobuf.g6, com.google.protobuf.v5
    public j8 newBuilder() {
        return (j8) l6.access$1100(this.f26780f, null, new Object[0]);
    }
}
