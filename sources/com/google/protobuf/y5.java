package com.google.protobuf;

import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes14.dex */
public final class y5 extends b6 {

    /* renamed from: c, reason: collision with root package name */
    public final x3 f27347c;

    /* renamed from: d, reason: collision with root package name */
    public final Method f27348d;

    /* renamed from: e, reason: collision with root package name */
    public final Method f27349e;

    /* renamed from: f, reason: collision with root package name */
    public final boolean f27350f;

    /* renamed from: g, reason: collision with root package name */
    public final Method f27351g;

    /* renamed from: h, reason: collision with root package name */
    public final Method f27352h;

    /* renamed from: i, reason: collision with root package name */
    public final Method f27353i;

    /* renamed from: j, reason: collision with root package name */
    public final Method f27354j;

    public y5(b4 b4Var, String str, Class cls, Class cls2) {
        super(b4Var, str, cls, cls2);
        this.f27347c = b4Var.m();
        this.f27348d = l6.access$1000(this.f26540a, "valueOf", new Class[]{y3.class});
        this.f27349e = l6.access$1000(this.f26540a, "getValueDescriptor", new Class[0]);
        boolean z16 = b4Var.f26527g.m() == c4.PROTO3;
        this.f27350f = z16;
        if (z16) {
            StringBuilder sb6 = new StringBuilder(String.valueOf(str).length() + 8);
            sb6.append("get");
            sb6.append(str);
            sb6.append("Value");
            String string = sb6.toString();
            Class cls3 = Integer.TYPE;
            this.f27351g = l6.access$1000(cls, string, new Class[]{cls3});
            StringBuilder sb7 = new StringBuilder(String.valueOf(str).length() + 8);
            sb7.append("get");
            sb7.append(str);
            sb7.append("Value");
            this.f27352h = l6.access$1000(cls2, sb7.toString(), new Class[]{cls3});
            StringBuilder sb8 = new StringBuilder(String.valueOf(str).length() + 8);
            sb8.append("set");
            sb8.append(str);
            sb8.append("Value");
            this.f27353i = l6.access$1000(cls2, sb8.toString(), new Class[]{cls3, cls3});
            StringBuilder sb9 = new StringBuilder(String.valueOf(str).length() + 8);
            sb9.append("add");
            sb9.append(str);
            sb9.append("Value");
            this.f27354j = l6.access$1000(cls2, sb9.toString(), new Class[]{cls3});
        }
    }

    @Override // com.google.protobuf.b6, com.google.protobuf.v5
    public void d(q5 q5Var, Object obj) {
        if (this.f27350f) {
            l6.access$1100(this.f27354j, q5Var, new Object[]{Integer.valueOf(((y3) obj).f27343e.f26836f)});
        } else {
            super.d(q5Var, l6.access$1100(this.f27348d, null, new Object[]{obj}));
        }
    }

    @Override // com.google.protobuf.b6, com.google.protobuf.v5
    public void f(q5 q5Var, int i16, Object obj) {
        if (this.f27350f) {
            l6.access$1100(this.f27353i, q5Var, new Object[]{Integer.valueOf(i16), Integer.valueOf(((y3) obj).f27343e.f26836f)});
        } else {
            super.f(q5Var, i16, l6.access$1100(this.f27348d, null, new Object[]{obj}));
        }
    }

    @Override // com.google.protobuf.b6, com.google.protobuf.v5
    public Object g(q5 q5Var, int i16) {
        if (!this.f27350f) {
            return l6.access$1100(this.f27349e, super.g(q5Var, i16), new Object[0]);
        }
        return this.f27347c.m(((Integer) l6.access$1100(this.f27352h, q5Var, new Object[]{Integer.valueOf(i16)})).intValue());
    }

    @Override // com.google.protobuf.b6, com.google.protobuf.v5
    public Object m(l6 l6Var) {
        ArrayList arrayList = new ArrayList();
        int iB = b(l6Var);
        for (int i16 = 0; i16 < iB; i16++) {
            arrayList.add(o(l6Var, i16));
        }
        return Collections.unmodifiableList(arrayList);
    }

    @Override // com.google.protobuf.b6, com.google.protobuf.v5
    public Object n(q5 q5Var) {
        ArrayList arrayList = new ArrayList();
        int iJ = j(q5Var);
        for (int i16 = 0; i16 < iJ; i16++) {
            arrayList.add(g(q5Var, i16));
        }
        return Collections.unmodifiableList(arrayList);
    }

    @Override // com.google.protobuf.b6, com.google.protobuf.v5
    public Object o(l6 l6Var, int i16) {
        if (!this.f27350f) {
            return l6.access$1100(this.f27349e, super.o(l6Var, i16), new Object[0]);
        }
        return this.f27347c.m(((Integer) l6.access$1100(this.f27351g, l6Var, new Object[]{Integer.valueOf(i16)})).intValue());
    }
}
