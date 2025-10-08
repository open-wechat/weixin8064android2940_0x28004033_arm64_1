package an5;

import java.lang.reflect.Method;

/* loaded from: classes8.dex */
public abstract class a {

    /* renamed from: a, reason: collision with root package name */
    public static final Object f4731a = new Object();

    /* renamed from: b, reason: collision with root package name */
    public static final String[] f4732b = {"getCause", "getNextException", "getTargetException", "getException", "getSourceException", "getRootCause", "getCausedByException", "getNested", "getLinkedException", "getNestedException", "getLinkedCause", "getThrowable"};

    /* renamed from: c, reason: collision with root package name */
    public static final Method f4733c;

    /* renamed from: d, reason: collision with root package name */
    public static /* synthetic */ Class f4734d;

    static {
        Method method = null;
        try {
            Class clsA = f4734d;
            if (clsA == null) {
                clsA = a("java.lang.Throwable");
                f4734d = clsA;
            }
            method = clsA.getMethod("getCause", null);
        } catch (Exception unused) {
        }
        f4733c = method;
        try {
            Class clsA2 = f4734d;
            if (clsA2 == null) {
                clsA2 = a("java.lang.Throwable");
                f4734d = clsA2;
            }
            Class<?>[] clsArr = new Class[1];
            Class<?> clsA3 = f4734d;
            if (clsA3 == null) {
                clsA3 = a("java.lang.Throwable");
                f4734d = clsA3;
            }
            clsArr[0] = clsA3;
            clsA2.getMethod("initCause", clsArr);
        } catch (Exception unused2) {
        }
    }

    public static /* synthetic */ Class a(String str) {
        try {
            return Class.forName(str);
        } catch (ClassNotFoundException e16) {
            throw new NoClassDefFoundError(e16.getMessage());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0071 A[EDGE_INSN: B:72:0x0071->B:45:0x0071 BREAK  A[LOOP:0: B:26:0x0038->B:44:0x006e], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:75:0x006e A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.lang.Throwable b(java.lang.Throwable r5, java.lang.String[] r6) throws java.lang.NoSuchFieldException, java.lang.NoSuchMethodException, java.lang.SecurityException {
        /*
            r0 = 0
            if (r5 != 0) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof an5.b
            if (r1 == 0) goto L10
            r1 = r5
            an5.b r1 = (an5.b) r1
            an5.d r1 = (an5.d) r1
            java.lang.Throwable r1 = r1.f4737e
            goto L29
        L10:
            boolean r1 = r5 instanceof java.sql.SQLException
            if (r1 == 0) goto L1c
            r1 = r5
            java.sql.SQLException r1 = (java.sql.SQLException) r1
            java.sql.SQLException r1 = r1.getNextException()
            goto L29
        L1c:
            boolean r1 = r5 instanceof java.lang.reflect.InvocationTargetException
            if (r1 == 0) goto L28
            r1 = r5
            java.lang.reflect.InvocationTargetException r1 = (java.lang.reflect.InvocationTargetException) r1
            java.lang.Throwable r1 = r1.getTargetException()
            goto L29
        L28:
            r1 = r0
        L29:
            if (r1 != 0) goto L9f
            if (r6 != 0) goto L37
            java.lang.Object r2 = an5.a.f4731a
            monitor-enter(r2)
            java.lang.String[] r6 = an5.a.f4732b     // Catch: java.lang.Throwable -> L34
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L34
            goto L37
        L34:
            r5 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L34
            throw r5
        L37:
            r2 = 0
        L38:
            int r3 = r6.length
            if (r2 >= r3) goto L71
            r3 = r6[r2]
            if (r3 == 0) goto L6e
            java.lang.Class r1 = r5.getClass()     // Catch: java.lang.Throwable -> L48
            java.lang.reflect.Method r1 = r1.getMethod(r3, r0)     // Catch: java.lang.Throwable -> L48
            goto L49
        L48:
            r1 = r0
        L49:
            if (r1 == 0) goto L6a
            java.lang.Class r3 = an5.a.f4734d
            if (r3 != 0) goto L57
            java.lang.String r3 = "java.lang.Throwable"
            java.lang.Class r3 = a(r3)
            an5.a.f4734d = r3
        L57:
            java.lang.Class r4 = r1.getReturnType()
            boolean r3 = r3.isAssignableFrom(r4)
            if (r3 == 0) goto L6a
            java.lang.Object[] r3 = ym5.a.f437860a     // Catch: java.lang.Throwable -> L6a
            java.lang.Object r1 = r1.invoke(r5, r3)     // Catch: java.lang.Throwable -> L6a
            java.lang.Throwable r1 = (java.lang.Throwable) r1     // Catch: java.lang.Throwable -> L6a
            goto L6b
        L6a:
            r1 = r0
        L6b:
            if (r1 == 0) goto L6e
            goto L71
        L6e:
            int r2 = r2 + 1
            goto L38
        L71:
            if (r1 != 0) goto L9f
            java.lang.String r6 = "detail"
            java.lang.Class r1 = r5.getClass()     // Catch: java.lang.Throwable -> L7e
            java.lang.reflect.Field r6 = r1.getField(r6)     // Catch: java.lang.Throwable -> L7e
            goto L7f
        L7e:
            r6 = r0
        L7f:
            if (r6 == 0) goto L9e
            java.lang.Class r1 = an5.a.f4734d
            if (r1 != 0) goto L8d
            java.lang.String r1 = "java.lang.Throwable"
            java.lang.Class r1 = a(r1)
            an5.a.f4734d = r1
        L8d:
            java.lang.Class r2 = r6.getType()
            boolean r1 = r1.isAssignableFrom(r2)
            if (r1 == 0) goto L9e
            java.lang.Object r5 = r6.get(r5)     // Catch: java.lang.Throwable -> L9e
            java.lang.Throwable r5 = (java.lang.Throwable) r5     // Catch: java.lang.Throwable -> L9e
            r0 = r5
        L9e:
            r1 = r0
        L9f:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: an5.a.b(java.lang.Throwable, java.lang.String[]):java.lang.Throwable");
    }
}
