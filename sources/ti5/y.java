package ti5;

/* loaded from: classes14.dex */
public final class y extends r {
    public static /* synthetic */ void b(int i16) {
        Object[] objArr = new Object[3];
        if (i16 == 1) {
            objArr[0] = "from";
        } else if (i16 == 2) {
            objArr[0] = "whatDeclaration";
        } else if (i16 != 3) {
            objArr[0] = "what";
        } else {
            objArr[0] = "fromClass";
        }
        objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/DescriptorVisibilities$3";
        if (i16 == 2 || i16 == 3) {
            objArr[2] = "doesReceiverFitForProtectedVisibility";
        } else {
            objArr[2] = "isVisible";
        }
        throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x006d  */
    @Override // ti5.g0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean a(ek5.g r7, ti5.q r8, ti5.m r9, boolean r10) {
        /*
            r6 = this;
            r0 = 0
            r1 = 0
            if (r8 == 0) goto L83
            r2 = 1
            if (r9 == 0) goto L7f
            java.lang.Class<ti5.g> r3 = ti5.g.class
            ti5.m r4 = wj5.i.i(r8, r3)
            ti5.g r4 = (ti5.g) r4
            ti5.m r9 = wj5.i.j(r9, r3, r1)
            ti5.g r9 = (ti5.g) r9
            if (r9 != 0) goto L18
            return r1
        L18:
            if (r4 == 0) goto L2f
            boolean r5 = wj5.i.m(r4)
            if (r5 == 0) goto L2f
            ti5.m r4 = wj5.i.i(r4, r3)
            ti5.g r4 = (ti5.g) r4
            if (r4 == 0) goto L2f
            boolean r4 = wj5.i.s(r9, r4)
            if (r4 == 0) goto L2f
            return r2
        L2f:
            ti5.q r4 = wj5.i.w(r8)
            ti5.m r3 = wj5.i.i(r4, r3)
            ti5.g r3 = (ti5.g) r3
            if (r3 != 0) goto L3c
            return r1
        L3c:
            boolean r3 = wj5.i.s(r9, r3)
            if (r3 == 0) goto L76
            if (r4 == 0) goto L71
            ek5.g r0 = ti5.f0.f364877m
            if (r7 != r0) goto L49
            goto L6e
        L49:
            boolean r0 = r4 instanceof ti5.d
            if (r0 != 0) goto L4e
            goto L6d
        L4e:
            boolean r0 = r4 instanceof ti5.l
            if (r0 == 0) goto L53
            goto L6d
        L53:
            ek5.g r0 = ti5.f0.f364876l
            if (r7 != r0) goto L58
            goto L6d
        L58:
            ek5.g r0 = ti5.f0.f364875k
            if (r7 == r0) goto L6e
            if (r7 != 0) goto L5f
            goto L6e
        L5f:
            kk5.o0 r0 = r7.getType()
            boolean r3 = wj5.i.t(r0, r9)
            if (r3 != 0) goto L6d
            r0.z0()
            goto L6e
        L6d:
            r1 = r2
        L6e:
            if (r1 == 0) goto L76
            return r2
        L71:
            r7 = 2
            b(r7)
            throw r0
        L76:
            ti5.m r9 = r9.e()
            boolean r7 = r6.a(r7, r8, r9, r10)
            return r7
        L7f:
            b(r2)
            throw r0
        L83:
            b(r1)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: ti5.y.a(ek5.g, ti5.q, ti5.m, boolean):boolean");
    }
}
