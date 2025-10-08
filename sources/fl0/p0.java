package fl0;

import java.lang.reflect.InvocationHandler;

/* loaded from: classes11.dex */
public final class p0 implements InvocationHandler {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ u0 f231138a;

    public p0(u0 u0Var) {
        this.f231138a = u0Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x007b  */
    @Override // java.lang.reflect.InvocationHandler
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object invoke(java.lang.Object r7, java.lang.reflect.Method r8, java.lang.Object[] r9) throws android.os.RemoteException {
        /*
            r6 = this;
            java.lang.String r7 = "method"
            kotlin.jvm.internal.o.g(r8, r7)
            java.lang.String r7 = "args"
            kotlin.jvm.internal.o.g(r9, r7)
            java.lang.String r7 = r8.getName()
            java.lang.String r8 = "onTransactStarted"
            boolean r8 = kotlin.jvm.internal.o.b(r7, r8)
            fl0.u0 r0 = r6.f231138a
            r1 = 0
            r2 = 1
            r3 = 0
            if (r8 == 0) goto L86
            int r7 = r9.length
            r8 = 2
            if (r7 < r8) goto L7b
            r7 = r9[r3]
            boolean r4 = r7 instanceof android.os.IBinder
            if (r4 == 0) goto L7b
            r4 = r9[r2]
            boolean r4 = r4 instanceof java.lang.Integer
            if (r4 == 0) goto L7b
            java.lang.String r4 = "null cannot be cast to non-null type android.os.IBinder"
            kotlin.jvm.internal.o.e(r7, r4)
            android.os.IBinder r7 = (android.os.IBinder) r7
            java.lang.String r7 = r7.getInterfaceDescriptor()
            fl0.u1 r4 = fl0.u1.f231191a
            fl0.m0 r5 = new fl0.m0
            r5.<init>(r7)
            fl0.u1.a(r4, r5)
            if (r7 == 0) goto L44
            r4 = r2
            goto L45
        L44:
            r4 = r3
        L45:
            if (r4 == 0) goto Lb1
            int r4 = r7.length()
            if (r4 <= 0) goto L4f
            r4 = r2
            goto L50
        L4f:
            r4 = r3
        L50:
            if (r4 == 0) goto Lb1
            oh5.g r4 = fl0.u1.f231195e
            java.lang.Object r4 = r4.getValue()
            java.lang.String r4 = (java.lang.String) r4
            java.lang.String r5 = "<get-pkgName>(...)"
            kotlin.jvm.internal.o.f(r4, r5)
            boolean r8 = wk5.i0.x(r7, r4, r3, r8, r1)
            if (r8 != 0) goto Lb1
            r8 = r9[r2]
            java.lang.String r9 = "null cannot be cast to non-null type kotlin.Int"
            kotlin.jvm.internal.o.e(r8, r9)
            java.lang.Integer r8 = (java.lang.Integer) r8
            int r8 = r8.intValue()
            java.lang.String r8 = java.lang.String.valueOf(r8)
            fl0.d1 r7 = fl0.u0.b(r0, r7, r8)
            return r7
        L7b:
            fl0.u1 r7 = fl0.u1.f231191a
            fl0.n0 r8 = new fl0.n0
            r8.<init>(r9)
            fl0.u1.a(r7, r8)
            goto Lb1
        L86:
            java.lang.String r8 = "onTransactEnded"
            boolean r7 = kotlin.jvm.internal.o.b(r7, r8)
            if (r7 == 0) goto Lb1
            fl0.u1 r7 = fl0.u1.f231191a
            fl0.o0 r8 = new fl0.o0
            r8.<init>(r9)
            fl0.u1.a(r7, r8)
            int r7 = r9.length
            if (r7 != 0) goto L9d
            r7 = r2
            goto L9e
        L9d:
            r7 = r3
        L9e:
            r7 = r7 ^ r2
            if (r7 == 0) goto Lb1
            r7 = r9[r3]
            boolean r8 = r7 instanceof fl0.d1
            if (r8 == 0) goto Lb1
            java.lang.String r8 = "null cannot be cast to non-null type com.tencent.mm.matrix.battery.BinderTracker.PendingTimer"
            kotlin.jvm.internal.o.e(r7, r8)
            fl0.d1 r7 = (fl0.d1) r7
            fl0.u0.a(r0, r7)
        Lb1:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: fl0.p0.invoke(java.lang.Object, java.lang.reflect.Method, java.lang.Object[]):java.lang.Object");
    }
}
