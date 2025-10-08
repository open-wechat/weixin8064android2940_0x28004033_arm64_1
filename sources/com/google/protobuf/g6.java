package com.google.protobuf;

/* loaded from: classes14.dex */
public class g6 implements v5 {

    /* renamed from: a, reason: collision with root package name */
    public final Class f26751a;

    /* renamed from: b, reason: collision with root package name */
    public final b4 f26752b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f26753c;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f26754d;

    /* renamed from: e, reason: collision with root package name */
    public final e6 f26755e;

    /* JADX WARN: Removed duplicated region for block: B:12:0x001d  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0053 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0060  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public g6(com.google.protobuf.b4 r12, java.lang.String r13, java.lang.Class r14, java.lang.Class r15, java.lang.String r16) {
        /*
            r11 = this;
            r0 = r11
            r9 = r12
            r11.<init>()
            com.google.protobuf.g4 r1 = r9.f26533p
            r2 = 1
            r3 = 0
            if (r1 == 0) goto L1d
            com.google.protobuf.b4[] r1 = r1.f26749m
            int r4 = r1.length
            if (r4 != r2) goto L18
            r1 = r1[r3]
            boolean r1 = r1.f26529i
            if (r1 == 0) goto L18
            r1 = r2
            goto L19
        L18:
            r1 = r3
        L19:
            if (r1 != 0) goto L1d
            r7 = r2
            goto L1e
        L1d:
            r7 = r3
        L1e:
            r0.f26753c = r7
            com.google.protobuf.d4 r1 = r9.f26527g
            com.google.protobuf.c4 r4 = r1.m()
            com.google.protobuf.c4 r5 = com.google.protobuf.c4.PROTO2
            if (r4 == r5) goto L60
            boolean r4 = r9.f26529i
            if (r4 != 0) goto L50
            com.google.protobuf.c4 r1 = r1.m()
            if (r1 != r5) goto L4e
            com.google.protobuf.u1 r1 = r9.f26525e
            int r1 = r1.f27180g
            com.google.protobuf.s1 r1 = com.google.protobuf.s1.a(r1)
            if (r1 != 0) goto L40
            com.google.protobuf.s1 r1 = com.google.protobuf.s1.LABEL_OPTIONAL
        L40:
            com.google.protobuf.s1 r4 = com.google.protobuf.s1.LABEL_OPTIONAL
            if (r1 != r4) goto L46
            r1 = r2
            goto L47
        L46:
            r1 = r3
        L47:
            if (r1 == 0) goto L4e
            com.google.protobuf.g4 r1 = r9.f26533p
            if (r1 != 0) goto L4e
            goto L50
        L4e:
            r1 = r3
            goto L51
        L50:
            r1 = r2
        L51:
            if (r1 != 0) goto L60
            if (r7 != 0) goto L5e
            com.google.protobuf.a4 r1 = r9.f26530m
            com.google.protobuf.z3 r1 = r1.f26475d
            com.google.protobuf.z3 r4 = com.google.protobuf.z3.MESSAGE
            if (r1 != r4) goto L5e
            goto L60
        L5e:
            r8 = r3
            goto L61
        L60:
            r8 = r2
        L61:
            r0.f26754d = r8
            com.google.protobuf.f6 r10 = new com.google.protobuf.f6
            r1 = r10
            r2 = r12
            r3 = r13
            r4 = r14
            r5 = r15
            r6 = r16
            r1.<init>(r2, r3, r4, r5, r6, r7, r8)
            r0.f26752b = r9
            java.lang.reflect.Method r1 = r10.f26694a
            java.lang.Class r1 = r1.getReturnType()
            r0.f26751a = r1
            r0.f26755e = r10
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.protobuf.g6.<init>(com.google.protobuf.b4, java.lang.String, java.lang.Class, java.lang.Class, java.lang.String):void");
    }

    @Override // com.google.protobuf.v5
    public Object a(l6 l6Var) {
        return m(l6Var);
    }

    @Override // com.google.protobuf.v5
    public int b(l6 l6Var) {
        throw new UnsupportedOperationException("getRepeatedFieldSize() called on a singular field.");
    }

    @Override // com.google.protobuf.v5
    public void c(q5 q5Var, Object obj) {
        l6.access$1100(((f6) this.f26755e).f26696c, q5Var, new Object[]{obj});
    }

    @Override // com.google.protobuf.v5
    public void d(q5 q5Var, Object obj) {
        throw new UnsupportedOperationException("addRepeatedField() called on a singular field.");
    }

    @Override // com.google.protobuf.v5
    public boolean e(l6 l6Var) {
        boolean z16 = this.f26754d;
        e6 e6Var = this.f26755e;
        if (z16) {
            return ((Boolean) l6.access$1100(((f6) e6Var).f26697d, l6Var, new Object[0])).booleanValue();
        }
        boolean z17 = this.f26753c;
        b4 b4Var = this.f26752b;
        if (z17) {
            return ((p6) l6.access$1100(((f6) e6Var).f26700g, l6Var, new Object[0])).getNumber() == b4Var.f26525e.f27179f;
        }
        return !m(l6Var).equals(b4Var.l());
    }

    @Override // com.google.protobuf.v5
    public void f(q5 q5Var, int i16, Object obj) {
        throw new UnsupportedOperationException("setRepeatedField() called on a singular field.");
    }

    @Override // com.google.protobuf.v5
    public Object g(q5 q5Var, int i16) {
        throw new UnsupportedOperationException("getRepeatedField() called on a singular field.");
    }

    @Override // com.google.protobuf.v5
    public boolean h(q5 q5Var) {
        boolean z16 = this.f26754d;
        e6 e6Var = this.f26755e;
        if (z16) {
            return ((Boolean) l6.access$1100(((f6) e6Var).f26698e, q5Var, new Object[0])).booleanValue();
        }
        boolean z17 = this.f26753c;
        b4 b4Var = this.f26752b;
        if (z17) {
            return ((p6) l6.access$1100(((f6) e6Var).f26701h, q5Var, new Object[0])).getNumber() == b4Var.f26525e.f27179f;
        }
        return !n(q5Var).equals(b4Var.l());
    }

    @Override // com.google.protobuf.v5
    public j8 i(q5 q5Var, int i16) {
        throw new UnsupportedOperationException("getRepeatedFieldBuilder() called on a non-Message type.");
    }

    @Override // com.google.protobuf.v5
    public int j(q5 q5Var) {
        throw new UnsupportedOperationException("getRepeatedFieldSize() called on a singular field.");
    }

    @Override // com.google.protobuf.v5
    public void k(q5 q5Var) {
        l6.access$1100(((f6) this.f26755e).f26699f, q5Var, new Object[0]);
    }

    @Override // com.google.protobuf.v5
    public j8 l(q5 q5Var) {
        throw new UnsupportedOperationException("getFieldBuilder() called on a non-Message type.");
    }

    @Override // com.google.protobuf.v5
    public Object m(l6 l6Var) {
        return l6.access$1100(((f6) this.f26755e).f26694a, l6Var, new Object[0]);
    }

    @Override // com.google.protobuf.v5
    public Object n(q5 q5Var) {
        return l6.access$1100(((f6) this.f26755e).f26695b, q5Var, new Object[0]);
    }

    @Override // com.google.protobuf.v5
    public j8 newBuilder() {
        throw new UnsupportedOperationException("newBuilderForField() called on a non-Message type.");
    }

    @Override // com.google.protobuf.v5
    public Object o(l6 l6Var, int i16) {
        throw new UnsupportedOperationException("getRepeatedField() called on a singular field.");
    }
}
