package jk5;

import java.util.concurrent.ConcurrentMap;

/* loaded from: classes14.dex */
public class q implements w {

    /* renamed from: d, reason: collision with root package name */
    public final u f280815d;

    /* renamed from: e, reason: collision with root package name */
    public final ConcurrentMap f280816e;

    /* renamed from: f, reason: collision with root package name */
    public final di5.l f280817f;

    public q(u uVar, ConcurrentMap concurrentMap, di5.l lVar) {
        if (uVar == null) {
            a(0);
            throw null;
        }
        if (concurrentMap == null) {
            a(1);
            throw null;
        }
        if (lVar == null) {
            a(2);
            throw null;
        }
        this.f280815d = uVar;
        this.f280816e = concurrentMap;
        this.f280817f = lVar;
    }

    public static /* synthetic */ void a(int i16) {
        String str = (i16 == 3 || i16 == 4) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i16 == 3 || i16 == 4) ? 2 : 3];
        if (i16 == 1) {
            objArr[0] = "map";
        } else if (i16 == 2) {
            objArr[0] = "compute";
        } else if (i16 == 3 || i16 == 4) {
            objArr[0] = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$MapBasedMemoizedFunction";
        } else {
            objArr[0] = "storageManager";
        }
        if (i16 == 3) {
            objArr[1] = "recursionDetected";
        } else if (i16 != 4) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$MapBasedMemoizedFunction";
        } else {
            objArr[1] = "raceCondition";
        }
        if (i16 != 3 && i16 != 4) {
            objArr[2] = "<init>";
        }
        String str2 = String.format(str, objArr);
        if (i16 != 3 && i16 != 4) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    public final AssertionError d(Object obj, Object obj2) {
        AssertionError assertionError = new AssertionError("Inconsistent key detected. " + s.COMPUTING + " is expected, was: " + obj2 + ", most probably race condition detected on input " + obj + " under " + this.f280815d);
        u.g(assertionError);
        return assertionError;
    }

    public final AssertionError e(Object obj, Object obj2) {
        AssertionError assertionError = new AssertionError("Race condition detected on input " + obj + ". Old value is " + obj2 + " under " + this.f280815d);
        u.g(assertionError);
        return assertionError;
    }

    public final AssertionError f(Object obj, Throwable th6) {
        AssertionError assertionError = new AssertionError("Unable to remove " + obj + " under " + this.f280815d, th6);
        u.g(assertionError);
        return assertionError;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x003f A[Catch: all -> 0x00c2, TryCatch #0 {all -> 0x00c2, blocks: (B:10:0x001f, B:13:0x002a, B:15:0x0030, B:17:0x0034, B:19:0x0039, B:20:0x003c, B:22:0x003f, B:24:0x0045, B:26:0x0049, B:27:0x004c, B:28:0x004f, B:30:0x0052, B:51:0x007f, B:55:0x008b, B:56:0x008f, B:57:0x0090, B:58:0x0092, B:64:0x009d, B:66:0x00a8, B:67:0x00ac, B:68:0x00ad, B:69:0x00b2, B:71:0x00b6, B:72:0x00bb, B:74:0x00bd, B:75:0x00c1, B:60:0x0094, B:61:0x0098, B:53:0x0085, B:70:0x00b3), top: B:79:0x001f, inners: #1, #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0050  */
    @Override // di5.l
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object invoke(java.lang.Object r12) throws java.lang.Throwable {
        /*
            r11 = this;
            java.util.concurrent.ConcurrentMap r0 = r11.f280816e
            java.lang.Object r1 = r0.get(r12)
            jk5.s r2 = jk5.s.COMPUTING
            java.lang.Object r3 = tk5.x.f365350a
            r4 = 0
            if (r1 == 0) goto L16
            if (r1 == r2) goto L16
            tk5.x.a(r1)
            if (r1 != r3) goto L15
            r1 = r4
        L15:
            return r1
        L16:
            jk5.u r1 = r11.f280815d
            jk5.z r5 = r1.f280826a
            jk5.z r6 = r1.f280826a
            r5.lock()
            java.lang.Object r5 = r0.get(r12)     // Catch: java.lang.Throwable -> Lc2
            jk5.s r7 = jk5.s.RECURSION_WAS_DETECTED
            r8 = 3
            java.lang.String r9 = ""
            if (r5 != r2) goto L3d
            jk5.t r5 = r1.f(r9, r12)     // Catch: java.lang.Throwable -> Lc2
            if (r5 == 0) goto L39
            boolean r10 = r5.f280823b     // Catch: java.lang.Throwable -> Lc2
            if (r10 != 0) goto L37
            java.lang.Object r12 = r5.f280822a     // Catch: java.lang.Throwable -> Lc2
            goto L5a
        L37:
            r5 = r7
            goto L3d
        L39:
            a(r8)     // Catch: java.lang.Throwable -> Lc2
            throw r4     // Catch: java.lang.Throwable -> Lc2
        L3d:
            if (r5 != r7) goto L50
            jk5.t r7 = r1.f(r9, r12)     // Catch: java.lang.Throwable -> Lc2
            if (r7 == 0) goto L4c
            boolean r8 = r7.f280823b     // Catch: java.lang.Throwable -> Lc2
            if (r8 != 0) goto L50
            java.lang.Object r12 = r7.f280822a     // Catch: java.lang.Throwable -> Lc2
            goto L5a
        L4c:
            a(r8)     // Catch: java.lang.Throwable -> Lc2
            throw r4     // Catch: java.lang.Throwable -> Lc2
        L50:
            if (r5 == 0) goto L5e
            tk5.x.a(r5)     // Catch: java.lang.Throwable -> Lc2
            if (r5 != r3) goto L58
            goto L59
        L58:
            r4 = r5
        L59:
            r12 = r4
        L5a:
            r6.unlock()
            return r12
        L5e:
            r0.put(r12, r2)     // Catch: java.lang.Throwable -> L7c
            di5.l r5 = r11.f280817f     // Catch: java.lang.Throwable -> L7c
            java.lang.Object r5 = r5.invoke(r12)     // Catch: java.lang.Throwable -> L7c
            if (r5 != 0) goto L6a
            goto L6b
        L6a:
            r3 = r5
        L6b:
            java.lang.Object r3 = r0.put(r12, r3)     // Catch: java.lang.Throwable -> L7c
            if (r3 != r2) goto L75
            r6.unlock()
            return r5
        L75:
            java.lang.AssertionError r3 = r11.e(r12, r3)     // Catch: java.lang.Throwable -> L7c
            throw r3     // Catch: java.lang.Throwable -> L7a
        L7a:
            r5 = move-exception
            goto L7f
        L7c:
            r3 = move-exception
            r5 = r3
            r3 = r4
        L7f:
            boolean r7 = tk5.i.a(r5)     // Catch: java.lang.Throwable -> Lc2
            if (r7 == 0) goto L99
            java.lang.Object r0 = r0.remove(r12)     // Catch: java.lang.Throwable -> L93
            if (r0 == r2) goto L90
            java.lang.AssertionError r12 = r11.d(r12, r0)     // Catch: java.lang.Throwable -> Lc2
            throw r12     // Catch: java.lang.Throwable -> Lc2
        L90:
            java.lang.RuntimeException r5 = (java.lang.RuntimeException) r5     // Catch: java.lang.Throwable -> Lc2
            throw r5     // Catch: java.lang.Throwable -> Lc2
        L93:
            r0 = move-exception
            java.lang.AssertionError r12 = r11.f(r12, r0)     // Catch: java.lang.Throwable -> Lc2
            throw r12     // Catch: java.lang.Throwable -> Lc2
        L99:
            jk5.k r1 = r1.f280827b
            if (r5 == r3) goto Lb3
            tk5.w r3 = new tk5.w     // Catch: java.lang.Throwable -> Lc2
            r3.<init>(r5, r4)     // Catch: java.lang.Throwable -> Lc2
            java.lang.Object r0 = r0.put(r12, r3)     // Catch: java.lang.Throwable -> Lc2
            if (r0 == r2) goto Lad
            java.lang.AssertionError r12 = r11.e(r12, r0)     // Catch: java.lang.Throwable -> Lc2
            throw r12     // Catch: java.lang.Throwable -> Lc2
        Lad:
            jk5.j r1 = (jk5.j) r1     // Catch: java.lang.Throwable -> Lc2
            r1.a(r5)     // Catch: java.lang.Throwable -> Lc2
            throw r4     // Catch: java.lang.Throwable -> Lc2
        Lb3:
            r0.remove(r12)     // Catch: java.lang.Throwable -> Lbc
            jk5.j r1 = (jk5.j) r1     // Catch: java.lang.Throwable -> Lc2
            r1.a(r5)     // Catch: java.lang.Throwable -> Lc2
            throw r4     // Catch: java.lang.Throwable -> Lc2
        Lbc:
            r0 = move-exception
            java.lang.AssertionError r12 = r11.f(r12, r0)     // Catch: java.lang.Throwable -> Lc2
            throw r12     // Catch: java.lang.Throwable -> Lc2
        Lc2:
            r12 = move-exception
            r6.unlock()
            throw r12
        */
        throw new UnsupportedOperationException("Method not decompiled: jk5.q.invoke(java.lang.Object):java.lang.Object");
    }
}
