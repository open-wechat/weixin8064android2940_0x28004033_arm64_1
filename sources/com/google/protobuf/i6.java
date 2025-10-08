package com.google.protobuf;

import java.lang.reflect.Method;

/* loaded from: classes14.dex */
public final class i6 extends g6 {

    /* renamed from: f, reason: collision with root package name */
    public final Method f26809f;

    /* renamed from: g, reason: collision with root package name */
    public final Method f26810g;

    public i6(b4 b4Var, String str, Class cls, Class cls2, String str2) {
        super(b4Var, str, cls, cls2, str2);
        StringBuilder sb6 = new StringBuilder(String.valueOf(str).length() + 8);
        sb6.append("get");
        sb6.append(str);
        sb6.append("Bytes");
        this.f26809f = l6.access$1000(cls, sb6.toString(), new Class[0]);
        StringBuilder sb7 = new StringBuilder(String.valueOf(str).length() + 8);
        sb7.append("get");
        sb7.append(str);
        sb7.append("Bytes");
        l6.access$1000(cls2, sb7.toString(), new Class[0]);
        StringBuilder sb8 = new StringBuilder(String.valueOf(str).length() + 8);
        sb8.append("set");
        sb8.append(str);
        sb8.append("Bytes");
        this.f26810g = l6.access$1000(cls2, sb8.toString(), new Class[]{y.class});
    }

    @Override // com.google.protobuf.g6, com.google.protobuf.v5
    public Object a(l6 l6Var) {
        return l6.access$1100(this.f26809f, l6Var, new Object[0]);
    }

    @Override // com.google.protobuf.g6, com.google.protobuf.v5
    public void c(q5 q5Var, Object obj) {
        if (obj instanceof y) {
            l6.access$1100(this.f26810g, q5Var, new Object[]{obj});
        } else {
            super.c(q5Var, obj);
        }
    }
}
