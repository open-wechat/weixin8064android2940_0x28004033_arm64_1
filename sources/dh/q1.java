package dh;

import java.nio.CharBuffer;

/* loaded from: classes11.dex */
public abstract class q1 {
    static {
        new InheritableThreadLocal();
    }

    public static t1 a(String str, byte[] bArr) {
        p1 p1Var = new p1(str, bArr);
        try {
            try {
                p1Var.f();
                boolean z16 = false;
                while (true) {
                    if (!p1Var.b()) {
                        break;
                    }
                    p1Var.c();
                    if (p1Var.f211426f != '(') {
                        if (z16) {
                            p1Var.g();
                            break;
                        }
                    } else {
                        z16 = true;
                    }
                }
                CharBuffer charBufferD = p1Var.d(')', CharBuffer.allocate(16));
                boolean z17 = false;
                while (true) {
                    if (!p1Var.b()) {
                        break;
                    }
                    p1Var.c();
                    if (p1Var.f211426f != ' ') {
                        if (z17) {
                            p1Var.g();
                            break;
                        }
                    } else {
                        z17 = true;
                    }
                }
                CharBuffer charBufferE = p1Var.e(CharBuffer.allocate(1));
                for (int i16 = 0; i16 < 11; i16++) {
                    boolean z18 = false;
                    while (true) {
                        if (p1Var.b()) {
                            p1Var.c();
                            if (p1Var.f211426f != ' ') {
                                if (z18) {
                                    p1Var.g();
                                    break;
                                }
                            } else {
                                z18 = true;
                            }
                        }
                    }
                }
                t1 t1Var = new t1();
                t1Var.f211446a = String.valueOf(charBufferD);
                t1Var.f211447b = String.valueOf(charBufferE);
                t1Var.f211448c = b(p1Var);
                t1Var.f211449d = b(p1Var);
                t1Var.f211450e = b(p1Var);
                t1Var.f211451f = b(p1Var);
                try {
                    p1Var.a();
                } catch (Exception unused) {
                }
                return t1Var;
            } catch (Exception e16) {
                if (e16 instanceof s1) {
                    throw e16;
                }
                throw new s1("ProcStatReader error: " + e16.getClass().getName() + ", " + e16.getMessage());
            }
        } catch (Throwable th6) {
            try {
                p1Var.a();
            } catch (Exception unused2) {
            }
            throw th6;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0039, code lost:
    
        if (r5 != false) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x003b, code lost:
    
        r0 = r0 * r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0040, code lost:
    
        if (r8.b() == false) goto L33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0042, code lost:
    
        r8.c();
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0049, code lost:
    
        if (r8.f211426f != ' ') goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x004b, code lost:
    
        r7 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x004d, code lost:
    
        if (r7 == false) goto L38;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x004f, code lost:
    
        r8.g();
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0052, code lost:
    
        return r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x005a, code lost:
    
        throw new dh.o1("Couldn't read number because the file ended!");
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static long b(dh.p1 r8) {
        /*
            r0 = 1
            r2 = 0
            r4 = 1
            r5 = r4
        L6:
            boolean r6 = r8.b()
            r7 = 0
            if (r6 == 0) goto L39
            r8.c()
            char r6 = r8.f211426f
            boolean r6 = java.lang.Character.isDigit(r6)
            if (r6 == 0) goto L22
            r5 = 10
            long r2 = r2 * r5
            char r5 = r8.f211426f
            int r5 = r5 + (-48)
            long r5 = (long) r5
            long r2 = r2 + r5
            goto L2c
        L22:
            if (r5 == 0) goto L36
            char r0 = r8.f211426f
            r1 = 45
            if (r0 != r1) goto L2e
            r0 = -1
        L2c:
            r5 = r7
            goto L6
        L2e:
            dh.o1 r8 = new dh.o1
            java.lang.String r0 = "Couldn't read number!"
            r8.<init>(r0)
            throw r8
        L36:
            r8.g()
        L39:
            if (r5 != 0) goto L53
            long r0 = r0 * r2
        L3c:
            boolean r2 = r8.b()
            if (r2 == 0) goto L52
            r8.c()
            char r2 = r8.f211426f
            r3 = 32
            if (r2 != r3) goto L4d
            r7 = r4
            goto L3c
        L4d:
            if (r7 == 0) goto L3c
            r8.g()
        L52:
            return r0
        L53:
            dh.o1 r8 = new dh.o1
            java.lang.String r0 = "Couldn't read number because the file ended!"
            r8.<init>(r0)
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: dh.q1.b(dh.p1):long");
    }
}
