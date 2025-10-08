package com.google.protobuf;

import java.lang.reflect.Method;

/* loaded from: classes14.dex */
public final class d6 extends g6 {

    /* renamed from: f, reason: collision with root package name */
    public final x3 f26634f;

    /* renamed from: g, reason: collision with root package name */
    public final Method f26635g;

    /* renamed from: h, reason: collision with root package name */
    public final Method f26636h;

    /* renamed from: i, reason: collision with root package name */
    public final boolean f26637i;

    /* renamed from: j, reason: collision with root package name */
    public final Method f26638j;

    /* renamed from: k, reason: collision with root package name */
    public final Method f26639k;

    /* renamed from: l, reason: collision with root package name */
    public final Method f26640l;

    public d6(b4 b4Var, String str, Class cls, Class cls2, String str2) {
        super(b4Var, str, cls, cls2, str2);
        this.f26634f = b4Var.m();
        this.f26635g = l6.access$1000(this.f26751a, "valueOf", new Class[]{y3.class});
        this.f26636h = l6.access$1000(this.f26751a, "getValueDescriptor", new Class[0]);
        boolean z16 = b4Var.f26527g.m() == c4.PROTO3;
        this.f26637i = z16;
        if (z16) {
            StringBuilder sb6 = new StringBuilder(String.valueOf(str).length() + 8);
            sb6.append("get");
            sb6.append(str);
            sb6.append("Value");
            this.f26638j = l6.access$1000(cls, sb6.toString(), new Class[0]);
            StringBuilder sb7 = new StringBuilder(String.valueOf(str).length() + 8);
            sb7.append("get");
            sb7.append(str);
            sb7.append("Value");
            this.f26639k = l6.access$1000(cls2, sb7.toString(), new Class[0]);
            StringBuilder sb8 = new StringBuilder(String.valueOf(str).length() + 8);
            sb8.append("set");
            sb8.append(str);
            sb8.append("Value");
            this.f26640l = l6.access$1000(cls2, sb8.toString(), new Class[]{Integer.TYPE});
        }
    }

    @Override // com.google.protobuf.g6, com.google.protobuf.v5
    public void c(q5 q5Var, Object obj) {
        if (this.f26637i) {
            l6.access$1100(this.f26640l, q5Var, new Object[]{Integer.valueOf(((y3) obj).f27343e.f26836f)});
        } else {
            super.c(q5Var, l6.access$1100(this.f26635g, null, new Object[]{obj}));
        }
    }

    @Override // com.google.protobuf.g6, com.google.protobuf.v5
    public Object m(l6 l6Var) {
        if (this.f26637i) {
            return this.f26634f.m(((Integer) l6.access$1100(this.f26638j, l6Var, new Object[0])).intValue());
        }
        return l6.access$1100(this.f26636h, super.m(l6Var), new Object[0]);
    }

    @Override // com.google.protobuf.g6, com.google.protobuf.v5
    public Object n(q5 q5Var) {
        if (this.f26637i) {
            return this.f26634f.m(((Integer) l6.access$1100(this.f26639k, q5Var, new Object[0])).intValue());
        }
        return l6.access$1100(this.f26636h, super.n(q5Var), new Object[0]);
    }
}
