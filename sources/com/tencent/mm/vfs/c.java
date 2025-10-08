package com.tencent.mm.vfs;

import com.tencent.kinda.framework.widget.tools.ConstantsKinda;
import java.util.Arrays;
import java.util.Map;
import java.util.regex.Pattern;

/* loaded from: classes10.dex */
public class c extends o8 {

    /* renamed from: f, reason: collision with root package name */
    public final byte[] f199530f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ AccessControlFileSystem f199531g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(AccessControlFileSystem accessControlFileSystem, q2 q2Var, byte[] bArr, Map map) {
        super(q2Var, accessControlFileSystem, map);
        this.f199531g = accessControlFileSystem;
        this.f199530f = bArr;
    }

    @Override // com.tencent.mm.vfs.o8, com.tencent.mm.vfs.q2
    public boolean B(String str) {
        boolean zB;
        int i16;
        byte b16 = this.f199530f[2];
        if (b16 == 3 || (b16 == 2 && !H(2, str))) {
            zB = false;
            i16 = 2;
        } else {
            zB = super.B(str);
            i16 = !zB;
        }
        if (b16 != 0) {
            I(2, i16, str);
        }
        return zB;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0017, code lost:
    
        if (H(7, r9) != false) goto L11;
     */
    @Override // com.tencent.mm.vfs.o8, com.tencent.mm.vfs.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public long D(java.lang.String r9, com.tencent.mm.vfs.q2 r10, java.lang.String r11, boolean r12) throws java.lang.Throwable {
        /*
            r8 = this;
            byte[] r0 = r8.f199530f
            r1 = 7
            r0 = r0[r1]
            if (r0 != 0) goto Lc
            long r9 = super.D(r9, r10, r11, r12)
            return r9
        Lc:
            r2 = 0
            r3 = 3
            r4 = 2
            if (r0 == r3) goto L26
            if (r0 != r4) goto L19
            boolean r0 = r8.H(r1, r9)     // Catch: java.lang.Throwable -> L2d java.io.IOException -> L2f com.tencent.mm.vfs.e -> L34
            if (r0 == 0) goto L26
        L19:
            long r6 = super.D(r9, r10, r11, r12)     // Catch: java.lang.Throwable -> L2d java.io.IOException -> L2f com.tencent.mm.vfs.e -> L34
            r1 = 7
            r0 = r8
            r3 = r9
            r4 = r10
            r5 = r11
            r0.J(r1, r2, r3, r4, r5)
            return r6
        L26:
            com.tencent.mm.vfs.e r12 = new com.tencent.mm.vfs.e     // Catch: java.lang.Throwable -> L2d java.io.IOException -> L2f com.tencent.mm.vfs.e -> L34
            r0 = 0
            r12.<init>(r0)     // Catch: java.lang.Throwable -> L2d java.io.IOException -> L2f com.tencent.mm.vfs.e -> L34
            throw r12     // Catch: java.lang.Throwable -> L2d java.io.IOException -> L2f com.tencent.mm.vfs.e -> L34
        L2d:
            r12 = move-exception
            goto L3e
        L2f:
            r12 = move-exception
            throw r12     // Catch: java.lang.Throwable -> L31
        L31:
            r12 = move-exception
            r2 = 1
            goto L3e
        L34:
            java.io.FileNotFoundException r12 = new java.io.FileNotFoundException     // Catch: java.lang.Throwable -> L3c
            java.lang.String r0 = "Access denied"
            r12.<init>(r0)     // Catch: java.lang.Throwable -> L3c
            throw r12     // Catch: java.lang.Throwable -> L3c
        L3c:
            r12 = move-exception
            r2 = r4
        L3e:
            r1 = 7
            r0 = r8
            r3 = r9
            r4 = r10
            r5 = r11
            r0.J(r1, r2, r3, r4, r5)
            throw r12
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.vfs.c.D(java.lang.String, com.tencent.mm.vfs.q2, java.lang.String, boolean):long");
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0018, code lost:
    
        if (H(8, r8) != false) goto L11;
     */
    @Override // com.tencent.mm.vfs.o8, com.tencent.mm.vfs.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean E(java.lang.String r8, com.tencent.mm.vfs.q2 r9, java.lang.String r10) throws java.lang.Throwable {
        /*
            r7 = this;
            byte[] r0 = r7.f199530f
            r1 = 8
            r0 = r0[r1]
            if (r0 != 0) goto Ld
            boolean r8 = super.E(r8, r9, r10)
            return r8
        Ld:
            r2 = 0
            r3 = 3
            r4 = 2
            if (r0 == r3) goto L28
            if (r0 != r4) goto L1a
            boolean r0 = r7.H(r1, r8)     // Catch: java.lang.Throwable -> L2f java.io.IOException -> L32 com.tencent.mm.vfs.e -> L37
            if (r0 == 0) goto L28
        L1a:
            boolean r6 = super.E(r8, r9, r10)     // Catch: java.lang.Throwable -> L2f java.io.IOException -> L32 com.tencent.mm.vfs.e -> L37
            r1 = 8
            r0 = r7
            r3 = r8
            r4 = r9
            r5 = r10
            r0.J(r1, r2, r3, r4, r5)
            return r6
        L28:
            com.tencent.mm.vfs.e r0 = new com.tencent.mm.vfs.e     // Catch: java.lang.Throwable -> L2f java.io.IOException -> L32 com.tencent.mm.vfs.e -> L37
            r1 = 0
            r0.<init>(r1)     // Catch: java.lang.Throwable -> L2f java.io.IOException -> L32 com.tencent.mm.vfs.e -> L37
            throw r0     // Catch: java.lang.Throwable -> L2f java.io.IOException -> L32 com.tencent.mm.vfs.e -> L37
        L2f:
            r0 = move-exception
        L30:
            r3 = r2
            goto L41
        L32:
            r0 = move-exception
            throw r0     // Catch: java.lang.Throwable -> L34
        L34:
            r0 = move-exception
            r2 = 1
            goto L30
        L37:
            java.io.FileNotFoundException r0 = new java.io.FileNotFoundException     // Catch: java.lang.Throwable -> L3f
            java.lang.String r1 = "Access denied"
            r0.<init>(r1)     // Catch: java.lang.Throwable -> L3f
            throw r0     // Catch: java.lang.Throwable -> L3f
        L3f:
            r0 = move-exception
            r3 = r4
        L41:
            r2 = 8
            r1 = r7
            r4 = r8
            r5 = r9
            r6 = r10
            r1.J(r2, r3, r4, r5, r6)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.vfs.c.E(java.lang.String, com.tencent.mm.vfs.q2, java.lang.String):boolean");
    }

    @Override // com.tencent.mm.vfs.o8, com.tencent.mm.vfs.a
    public boolean F(String str, q2 q2Var, String str2) {
        boolean zF;
        byte b16 = this.f199530f[9];
        int i16 = 2;
        if (b16 == 3 || (b16 == 2 && !H(9, str))) {
            zF = false;
        } else {
            zF = super.F(str, q2Var, str2);
            i16 = !zF ? 1 : 0;
        }
        int i17 = i16;
        if (b16 != 0) {
            J(9, i17, str, q2Var, str2);
        }
        return zF;
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0069  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean H(int r6, java.lang.String r7) {
        /*
            r5 = this;
            java.lang.ThreadLocal r0 = com.tencent.mm.vfs.AccessControlFileSystem.f199368m
            java.lang.Object r0 = r0.get()
            com.tencent.mm.vfs.d r0 = (com.tencent.mm.vfs.d) r0
            r1 = 0
            if (r0 == 0) goto L6d
            r2 = 1
            if (r6 < 0) goto L69
            short[] r3 = com.tencent.mm.vfs.AccessControlFileSystem.f199366h
            r4 = 10
            if (r6 < r4) goto L15
            goto L69
        L15:
            short r6 = r3[r6]
            int r3 = r0.f199574a
            int r3 = r2 << r3
            r6 = r6 & r3
            if (r6 != 0) goto L1f
            goto L69
        L1f:
            java.lang.String r6 = r0.f199576c
            boolean r3 = r7.startsWith(r6)
            if (r3 != 0) goto L28
            goto L69
        L28:
            int r3 = r7.length()
            int r4 = r6.length()
            if (r3 == r4) goto L3f
            int r6 = r6.length()
            char r6 = r7.charAt(r6)
            r7 = 47
            if (r6 == r7) goto L3f
            goto L69
        L3f:
            com.tencent.mm.vfs.q2 r6 = r0.f199575b
            boolean r7 = r5.equals(r6)
            if (r7 == 0) goto L49
        L47:
            r6 = r2
            goto L6a
        L49:
            r7 = 0
            java.lang.Iterable r6 = com.tencent.mm.vfs.e8.b(r6, r7)
            java.util.Iterator r6 = r6.iterator()
        L52:
            boolean r7 = r6.hasNext()
            if (r7 == 0) goto L69
            java.lang.Object r7 = r6.next()
            com.tencent.mm.vfs.q2 r7 = (com.tencent.mm.vfs.q2) r7
            boolean r0 = r7 instanceof com.tencent.mm.vfs.c
            if (r0 == 0) goto L52
            boolean r7 = r7.equals(r5)
            if (r7 == 0) goto L52
            goto L47
        L69:
            r6 = r1
        L6a:
            if (r6 == 0) goto L6d
            r1 = r2
        L6d:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.vfs.c.H(int, java.lang.String):boolean");
    }

    public void I(int i16, int i17, String str) {
        G(0, "op", Integer.valueOf(i16), "result", Integer.valueOf(i17), ConstantsKinda.INTENT_LITEAPP_PATH, str);
    }

    public void J(int i16, int i17, String str, q2 q2Var, String str2) {
        G(0, "op", Integer.valueOf(i16), "result", Integer.valueOf(i17), ConstantsKinda.INTENT_LITEAPP_PATH, str, "targetFS", q2Var, "targetPath", str2);
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0016, code lost:
    
        if (H(0, r5) != false) goto L11;
     */
    @Override // com.tencent.mm.vfs.o8, com.tencent.mm.vfs.q2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.io.InputStream a(java.lang.String r5) throws java.lang.Throwable {
        /*
            r4 = this;
            byte[] r0 = r4.f199530f
            r1 = 0
            r0 = r0[r1]
            if (r0 != 0) goto Lc
            java.io.InputStream r5 = super.a(r5)
            return r5
        Lc:
            r2 = 3
            r3 = 2
            if (r0 == r2) goto L20
            if (r0 != r3) goto L18
            boolean r0 = r4.H(r1, r5)     // Catch: java.lang.Throwable -> L27 java.io.FileNotFoundException -> L2a com.tencent.mm.vfs.e -> L2f
            if (r0 == 0) goto L20
        L18:
            java.io.InputStream r0 = super.a(r5)     // Catch: java.lang.Throwable -> L27 java.io.FileNotFoundException -> L2a com.tencent.mm.vfs.e -> L2f
            r4.I(r1, r1, r5)
            return r0
        L20:
            com.tencent.mm.vfs.e r0 = new com.tencent.mm.vfs.e     // Catch: java.lang.Throwable -> L27 java.io.FileNotFoundException -> L2a com.tencent.mm.vfs.e -> L2f
            r2 = 0
            r0.<init>(r2)     // Catch: java.lang.Throwable -> L27 java.io.FileNotFoundException -> L2a com.tencent.mm.vfs.e -> L2f
            throw r0     // Catch: java.lang.Throwable -> L27 java.io.FileNotFoundException -> L2a com.tencent.mm.vfs.e -> L2f
        L27:
            r0 = move-exception
            r3 = r1
            goto L38
        L2a:
            r0 = move-exception
            throw r0     // Catch: java.lang.Throwable -> L2c
        L2c:
            r0 = move-exception
            r3 = 1
            goto L38
        L2f:
            java.io.FileNotFoundException r0 = new java.io.FileNotFoundException     // Catch: java.lang.Throwable -> L37
            java.lang.String r2 = "Access denied"
            r0.<init>(r2)     // Catch: java.lang.Throwable -> L37
            throw r0     // Catch: java.lang.Throwable -> L37
        L37:
            r0 = move-exception
        L38:
            r4.I(r1, r3, r5)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.vfs.c.a(java.lang.String):java.io.InputStream");
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0017, code lost:
    
        if (H(1, r6) != false) goto L11;
     */
    @Override // com.tencent.mm.vfs.o8, com.tencent.mm.vfs.q2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.io.OutputStream c(java.lang.String r6, boolean r7) throws java.lang.Throwable {
        /*
            r5 = this;
            byte[] r0 = r5.f199530f
            r1 = 1
            r0 = r0[r1]
            if (r0 != 0) goto Lc
            java.io.OutputStream r6 = super.c(r6, r7)
            return r6
        Lc:
            r2 = 3
            r3 = 2
            r4 = 0
            if (r0 == r2) goto L21
            if (r0 != r3) goto L19
            boolean r0 = r5.H(r1, r6)     // Catch: java.lang.Throwable -> L28 java.io.FileNotFoundException -> L2b com.tencent.mm.vfs.e -> L30
            if (r0 == 0) goto L21
        L19:
            java.io.OutputStream r7 = super.c(r6, r7)     // Catch: java.lang.Throwable -> L28 java.io.FileNotFoundException -> L2b com.tencent.mm.vfs.e -> L30
            r5.I(r1, r4, r6)
            return r7
        L21:
            com.tencent.mm.vfs.e r7 = new com.tencent.mm.vfs.e     // Catch: java.lang.Throwable -> L28 java.io.FileNotFoundException -> L2b com.tencent.mm.vfs.e -> L30
            r0 = 0
            r7.<init>(r0)     // Catch: java.lang.Throwable -> L28 java.io.FileNotFoundException -> L2b com.tencent.mm.vfs.e -> L30
            throw r7     // Catch: java.lang.Throwable -> L28 java.io.FileNotFoundException -> L2b com.tencent.mm.vfs.e -> L30
        L28:
            r7 = move-exception
            r3 = r4
            goto L39
        L2b:
            r7 = move-exception
            throw r7     // Catch: java.lang.Throwable -> L2d
        L2d:
            r7 = move-exception
            r3 = r1
            goto L39
        L30:
            java.io.FileNotFoundException r7 = new java.io.FileNotFoundException     // Catch: java.lang.Throwable -> L38
            java.lang.String r0 = "Access denied"
            r7.<init>(r0)     // Catch: java.lang.Throwable -> L38
            throw r7     // Catch: java.lang.Throwable -> L38
        L38:
            r7 = move-exception
        L39:
            r5.I(r1, r3, r6)
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.vfs.c.c(java.lang.String, boolean):java.io.OutputStream");
    }

    @Override // com.tencent.mm.vfs.o8, com.tencent.mm.vfs.q2
    public boolean d(String str, boolean z16) {
        boolean zD;
        byte b16 = this.f199530f[3];
        int i16 = 2;
        if (b16 == 3 || (b16 == 2 && !H(3, str))) {
            zD = false;
        } else {
            zD = super.d(str, z16);
            i16 = !zD;
        }
        if (b16 != 0) {
            I(3, i16, str);
        }
        return zD;
    }

    @Override // com.tencent.mm.vfs.o8, com.tencent.mm.vfs.q2
    public boolean e(String str) {
        boolean z16;
        byte b16 = this.f199530f[3];
        int i16 = 2;
        if (b16 == 3 || (b16 == 2 && !H(3, str))) {
            z16 = false;
        } else {
            boolean zE = super.e(str);
            z16 = zE;
            i16 = !zE;
        }
        if (b16 != 0) {
            I(3, i16, str);
        }
        return z16;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return this.f199804e.equals(cVar.f199804e) && Arrays.equals(this.f199530f, cVar.f199530f);
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0017, code lost:
    
        if (H(1, r6) != false) goto L11;
     */
    @Override // com.tencent.mm.vfs.o8, com.tencent.mm.vfs.a, com.tencent.mm.vfs.q2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.nio.channels.WritableByteChannel h(java.lang.String r6, boolean r7) throws java.lang.Throwable {
        /*
            r5 = this;
            byte[] r0 = r5.f199530f
            r1 = 1
            r0 = r0[r1]
            if (r0 != 0) goto Lc
            java.nio.channels.WritableByteChannel r6 = super.h(r6, r7)
            return r6
        Lc:
            r2 = 3
            r3 = 2
            r4 = 0
            if (r0 == r2) goto L21
            if (r0 != r3) goto L19
            boolean r0 = r5.H(r1, r6)     // Catch: java.lang.Throwable -> L28 java.io.FileNotFoundException -> L2b com.tencent.mm.vfs.e -> L30
            if (r0 == 0) goto L21
        L19:
            java.nio.channels.WritableByteChannel r7 = super.h(r6, r7)     // Catch: java.lang.Throwable -> L28 java.io.FileNotFoundException -> L2b com.tencent.mm.vfs.e -> L30
            r5.I(r1, r4, r6)
            return r7
        L21:
            com.tencent.mm.vfs.e r7 = new com.tencent.mm.vfs.e     // Catch: java.lang.Throwable -> L28 java.io.FileNotFoundException -> L2b com.tencent.mm.vfs.e -> L30
            r0 = 0
            r7.<init>(r0)     // Catch: java.lang.Throwable -> L28 java.io.FileNotFoundException -> L2b com.tencent.mm.vfs.e -> L30
            throw r7     // Catch: java.lang.Throwable -> L28 java.io.FileNotFoundException -> L2b com.tencent.mm.vfs.e -> L30
        L28:
            r7 = move-exception
            r3 = r4
            goto L39
        L2b:
            r7 = move-exception
            throw r7     // Catch: java.lang.Throwable -> L2d
        L2d:
            r7 = move-exception
            r3 = r1
            goto L39
        L30:
            java.io.FileNotFoundException r7 = new java.io.FileNotFoundException     // Catch: java.lang.Throwable -> L38
            java.lang.String r0 = "Access denied"
            r7.<init>(r0)     // Catch: java.lang.Throwable -> L38
            throw r7     // Catch: java.lang.Throwable -> L38
        L38:
            r7 = move-exception
        L39:
            r5.I(r1, r3, r6)
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.vfs.c.h(java.lang.String, boolean):java.nio.channels.WritableByteChannel");
    }

    public int hashCode() {
        int iHashCode = c.class.hashCode();
        Object[] objArr = {this.f199804e, this.f199530f};
        Pattern pattern = e8.f199603a;
        return iHashCode ^ Arrays.deepHashCode(objArr);
    }

    @Override // com.tencent.mm.vfs.o8, com.tencent.mm.vfs.q2
    public Iterable list(String str) {
        Iterable list;
        byte b16 = this.f199530f[4];
        int i16 = 2;
        if (b16 == 3 || (b16 == 2 && !H(4, str))) {
            list = null;
        } else {
            list = super.list(str);
            i16 = list != null ? 0 : 1;
        }
        if (b16 != 0) {
            I(4, i16, str);
        }
        return list;
    }

    @Override // com.tencent.mm.vfs.o8, com.tencent.mm.vfs.q2
    public x1 m(String str) {
        x1 x1VarM;
        int i16;
        byte b16 = this.f199530f[2];
        if (b16 == 3 || (b16 == 2 && !H(2, str))) {
            x1VarM = null;
            i16 = 2;
        } else {
            x1VarM = super.m(str);
            i16 = x1VarM != null ? 0 : 1;
        }
        if (b16 != 0) {
            I(2, i16, str);
        }
        return x1VarM;
    }

    @Override // com.tencent.mm.vfs.o8, com.tencent.mm.vfs.q2
    public boolean o(String str, long j16) {
        return super.o(str, j16);
    }

    @Override // com.tencent.mm.vfs.o8, com.tencent.mm.vfs.q2
    public boolean t(String str) {
        boolean zT;
        byte b16 = this.f199530f[5];
        int i16 = 2;
        if (b16 == 3 || (b16 == 2 && !H(5, str))) {
            zT = false;
        } else {
            zT = super.t(str);
            i16 = !zT;
        }
        if (b16 != 0) {
            I(5, i16, str);
        }
        return zT;
    }

    @Override // com.tencent.mm.vfs.a
    public String toString() {
        int i16 = AccessControlFileSystem.f199367i;
        StringBuilder sb6 = new StringBuilder(i16);
        for (int i17 = 0; i17 < i16; i17++) {
            sb6.append(AccessControlFileSystem.f199369n[this.f199530f[i17]]);
        }
        return String.format("ac(%s) <- %s", sb6.toString(), this.f199804e);
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0016, code lost:
    
        if (H(0, r5) != false) goto L11;
     */
    @Override // com.tencent.mm.vfs.o8, com.tencent.mm.vfs.a, com.tencent.mm.vfs.q2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.nio.channels.ReadableByteChannel u(java.lang.String r5) throws java.lang.Throwable {
        /*
            r4 = this;
            byte[] r0 = r4.f199530f
            r1 = 0
            r0 = r0[r1]
            if (r0 != 0) goto Lc
            java.nio.channels.ReadableByteChannel r5 = super.u(r5)
            return r5
        Lc:
            r2 = 3
            r3 = 2
            if (r0 == r2) goto L20
            if (r0 != r3) goto L18
            boolean r0 = r4.H(r1, r5)     // Catch: java.lang.Throwable -> L27 java.io.FileNotFoundException -> L2a com.tencent.mm.vfs.e -> L2f
            if (r0 == 0) goto L20
        L18:
            java.nio.channels.ReadableByteChannel r0 = super.u(r5)     // Catch: java.lang.Throwable -> L27 java.io.FileNotFoundException -> L2a com.tencent.mm.vfs.e -> L2f
            r4.I(r1, r1, r5)
            return r0
        L20:
            com.tencent.mm.vfs.e r0 = new com.tencent.mm.vfs.e     // Catch: java.lang.Throwable -> L27 java.io.FileNotFoundException -> L2a com.tencent.mm.vfs.e -> L2f
            r2 = 0
            r0.<init>(r2)     // Catch: java.lang.Throwable -> L27 java.io.FileNotFoundException -> L2a com.tencent.mm.vfs.e -> L2f
            throw r0     // Catch: java.lang.Throwable -> L27 java.io.FileNotFoundException -> L2a com.tencent.mm.vfs.e -> L2f
        L27:
            r0 = move-exception
            r3 = r1
            goto L38
        L2a:
            r0 = move-exception
            throw r0     // Catch: java.lang.Throwable -> L2c
        L2c:
            r0 = move-exception
            r3 = 1
            goto L38
        L2f:
            java.io.FileNotFoundException r0 = new java.io.FileNotFoundException     // Catch: java.lang.Throwable -> L37
            java.lang.String r2 = "Access denied"
            r0.<init>(r2)     // Catch: java.lang.Throwable -> L37
            throw r0     // Catch: java.lang.Throwable -> L37
        L37:
            r0 = move-exception
        L38:
            r4.I(r1, r3, r5)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.vfs.c.u(java.lang.String):java.nio.channels.ReadableByteChannel");
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x001d, code lost:
    
        if (H(r0 ? 1 : 0, r6) != false) goto L11;
     */
    @Override // com.tencent.mm.vfs.o8, com.tencent.mm.vfs.a, com.tencent.mm.vfs.q2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public android.os.ParcelFileDescriptor w(java.lang.String r6, java.lang.String r7) throws java.lang.Throwable {
        /*
            r5 = this;
            java.lang.String r0 = "w"
            boolean r0 = r7.contains(r0)
            byte[] r1 = r5.f199530f
            r1 = r1[r0]
            if (r1 != 0) goto L12
            android.os.ParcelFileDescriptor r6 = super.w(r6, r7)
            return r6
        L12:
            r2 = 3
            r3 = 2
            r4 = 0
            if (r1 == r2) goto L27
            if (r1 != r3) goto L1f
            boolean r1 = r5.H(r0, r6)     // Catch: java.lang.Throwable -> L2e java.io.FileNotFoundException -> L31 com.tencent.mm.vfs.e -> L36
            if (r1 == 0) goto L27
        L1f:
            android.os.ParcelFileDescriptor r7 = super.w(r6, r7)     // Catch: java.lang.Throwable -> L2e java.io.FileNotFoundException -> L31 com.tencent.mm.vfs.e -> L36
            r5.I(r0, r4, r6)
            return r7
        L27:
            com.tencent.mm.vfs.e r7 = new com.tencent.mm.vfs.e     // Catch: java.lang.Throwable -> L2e java.io.FileNotFoundException -> L31 com.tencent.mm.vfs.e -> L36
            r1 = 0
            r7.<init>(r1)     // Catch: java.lang.Throwable -> L2e java.io.FileNotFoundException -> L31 com.tencent.mm.vfs.e -> L36
            throw r7     // Catch: java.lang.Throwable -> L2e java.io.FileNotFoundException -> L31 com.tencent.mm.vfs.e -> L36
        L2e:
            r7 = move-exception
            r3 = r4
            goto L3f
        L31:
            r7 = move-exception
            throw r7     // Catch: java.lang.Throwable -> L33
        L33:
            r7 = move-exception
            r3 = 1
            goto L3f
        L36:
            java.io.FileNotFoundException r7 = new java.io.FileNotFoundException     // Catch: java.lang.Throwable -> L3e
            java.lang.String r1 = "Access denied"
            r7.<init>(r1)     // Catch: java.lang.Throwable -> L3e
            throw r7     // Catch: java.lang.Throwable -> L3e
        L3e:
            r7 = move-exception
        L3f:
            r5.I(r0, r3, r6)
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.vfs.c.w(java.lang.String, java.lang.String):android.os.ParcelFileDescriptor");
    }

    @Override // com.tencent.mm.vfs.q2
    public FileSystem x() {
        return this.f199531g;
    }

    @Override // com.tencent.mm.vfs.o8, com.tencent.mm.vfs.q2
    public Iterable y(String str) {
        Iterable iterableY;
        byte b16 = this.f199530f[4];
        int i16 = 2;
        if (b16 == 3 || (b16 == 2 && !H(4, str))) {
            iterableY = null;
        } else {
            iterableY = super.y(str);
            i16 = iterableY != null ? 0 : 1;
        }
        if (b16 != 0) {
            I(4, i16, str);
        }
        return iterableY;
    }

    @Override // com.tencent.mm.vfs.o8, com.tencent.mm.vfs.q2
    public String z(String str, boolean z16) {
        String strZ;
        byte b16 = this.f199530f[6];
        int i16 = 2;
        if (b16 == 3 || (b16 == 2 && !H(6, str))) {
            strZ = null;
        } else {
            strZ = super.z(str, z16);
            i16 = strZ != null ? 0 : 1;
        }
        if (b16 != 0) {
            G(0, "op", 6, "result", Integer.valueOf(i16), ConstantsKinda.INTENT_LITEAPP_PATH, str, "forWrite", Boolean.valueOf(z16));
        }
        return strZ;
    }
}
