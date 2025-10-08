package jk5;

/* loaded from: classes14.dex */
public class m implements y {

    /* renamed from: d */
    public final u f280811d;

    /* renamed from: e */
    public final di5.a f280812e;

    /* renamed from: f */
    public volatile Object f280813f;

    public m(u uVar, di5.a aVar) {
        if (uVar == null) {
            a(0);
            throw null;
        }
        if (aVar == null) {
            a(1);
            throw null;
        }
        this.f280813f = s.NOT_COMPUTED;
        this.f280811d = uVar;
        this.f280812e = aVar;
    }

    public static /* synthetic */ void a(int i16) {
        String str = (i16 == 2 || i16 == 3) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i16 == 2 || i16 == 3) ? 2 : 3];
        if (i16 == 1) {
            objArr[0] = "computable";
        } else if (i16 == 2 || i16 == 3) {
            objArr[0] = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$LockBasedLazyValue";
        } else {
            objArr[0] = "storageManager";
        }
        if (i16 == 2) {
            objArr[1] = "recursionDetected";
        } else if (i16 != 3) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$LockBasedLazyValue";
        } else {
            objArr[1] = "renderDebugInformation";
        }
        if (i16 != 2 && i16 != 3) {
            objArr[2] = "<init>";
        }
        String str2 = String.format(str, objArr);
        if (i16 != 2 && i16 != 3) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    public void d(Object obj) {
    }

    public t e(boolean z16) {
        t tVarF = this.f280811d.f("in a lazy value", null);
        if (tVarF != null) {
            return tVarF;
        }
        a(2);
        throw null;
    }

    /* JADX WARN: Removed duplicated region for block: B:56:0x002f  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x003d A[Catch: all -> 0x0076, TRY_LEAVE, TryCatch #1 {all -> 0x0076, blocks: (B:47:0x0011, B:49:0x0017, B:53:0x0021, B:55:0x002c, B:57:0x0031, B:59:0x003a, B:60:0x003d, B:65:0x0053, B:67:0x0059, B:69:0x005e, B:70:0x0065, B:71:0x006e, B:72:0x006f, B:73:0x0075, B:61:0x003f), top: B:79:0x0011, inners: #0 }] */
    @Override // di5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object invoke() throws java.lang.Throwable {
        /*
            r5 = this;
            java.lang.Object r0 = r5.f280813f
            boolean r1 = r0 instanceof jk5.s
            if (r1 != 0) goto La
            tk5.x.a(r0)
            return r0
        La:
            jk5.u r0 = r5.f280811d
            jk5.z r0 = r0.f280826a
            r0.lock()
            java.lang.Object r0 = r5.f280813f     // Catch: java.lang.Throwable -> L76
            boolean r1 = r0 instanceof jk5.s     // Catch: java.lang.Throwable -> L76
            if (r1 != 0) goto L1b
            tk5.x.a(r0)     // Catch: java.lang.Throwable -> L76
            goto L4a
        L1b:
            jk5.s r1 = jk5.s.COMPUTING
            jk5.s r2 = jk5.s.RECURSION_WAS_DETECTED
            if (r0 != r1) goto L2f
            r5.f280813f = r2     // Catch: java.lang.Throwable -> L76
            r3 = 1
            jk5.t r3 = r5.e(r3)     // Catch: java.lang.Throwable -> L76
            boolean r4 = r3.f280823b     // Catch: java.lang.Throwable -> L76
            if (r4 != 0) goto L2f
            java.lang.Object r0 = r3.f280822a     // Catch: java.lang.Throwable -> L76
            goto L4a
        L2f:
            if (r0 != r2) goto L3d
            r0 = 0
            jk5.t r0 = r5.e(r0)     // Catch: java.lang.Throwable -> L76
            boolean r2 = r0.f280823b     // Catch: java.lang.Throwable -> L76
            if (r2 != 0) goto L3d
            java.lang.Object r0 = r0.f280822a     // Catch: java.lang.Throwable -> L76
            goto L4a
        L3d:
            r5.f280813f = r1     // Catch: java.lang.Throwable -> L76
            di5.a r0 = r5.f280812e     // Catch: java.lang.Throwable -> L52
            java.lang.Object r0 = r0.invoke()     // Catch: java.lang.Throwable -> L52
            r5.d(r0)     // Catch: java.lang.Throwable -> L52
            r5.f280813f = r0     // Catch: java.lang.Throwable -> L52
        L4a:
            jk5.u r1 = r5.f280811d
            jk5.z r1 = r1.f280826a
            r1.unlock()
            return r0
        L52:
            r0 = move-exception
            boolean r2 = tk5.i.a(r0)     // Catch: java.lang.Throwable -> L76
            if (r2 != 0) goto L6f
            java.lang.Object r2 = r5.f280813f     // Catch: java.lang.Throwable -> L76
            r3 = 0
            if (r2 != r1) goto L65
            tk5.w r1 = new tk5.w     // Catch: java.lang.Throwable -> L76
            r1.<init>(r0, r3)     // Catch: java.lang.Throwable -> L76
            r5.f280813f = r1     // Catch: java.lang.Throwable -> L76
        L65:
            jk5.u r1 = r5.f280811d     // Catch: java.lang.Throwable -> L76
            jk5.k r1 = r1.f280827b     // Catch: java.lang.Throwable -> L76
            jk5.j r1 = (jk5.j) r1     // Catch: java.lang.Throwable -> L76
            r1.a(r0)     // Catch: java.lang.Throwable -> L76
            throw r3     // Catch: java.lang.Throwable -> L76
        L6f:
            jk5.s r1 = jk5.s.NOT_COMPUTED     // Catch: java.lang.Throwable -> L76
            r5.f280813f = r1     // Catch: java.lang.Throwable -> L76
            java.lang.RuntimeException r0 = (java.lang.RuntimeException) r0     // Catch: java.lang.Throwable -> L76
            throw r0     // Catch: java.lang.Throwable -> L76
        L76:
            r0 = move-exception
            jk5.u r1 = r5.f280811d
            jk5.z r1 = r1.f280826a
            r1.unlock()
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: jk5.m.invoke():java.lang.Object");
    }
}
