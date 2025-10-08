package com.tencent.mm.vfs;

import android.os.ParcelFileDescriptor;
import com.tencent.stubs.logger.Log;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.channels.ReadableByteChannel;
import java.nio.channels.WritableByteChannel;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* loaded from: classes10.dex */
public class g5 extends a implements p2 {

    /* renamed from: e */
    public final q2 f199639e;

    /* renamed from: f */
    public boolean f199640f;

    /* renamed from: g */
    public final /* synthetic */ RefCountedFileSystem f199641g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g5(RefCountedFileSystem refCountedFileSystem, q2 q2Var, Map map) {
        super(refCountedFileSystem, map);
        this.f199641g = refCountedFileSystem;
        this.f199640f = false;
        this.f199639e = q2Var;
        if ((q2Var.p() & 2) == 0) {
            throw new IllegalArgumentException("The wrapped filesystem must have CAP_DIRECT_ACCESS.");
        }
    }

    @Override // com.tencent.mm.vfs.p2
    public List A() {
        return Collections.singletonList(this.f199639e);
    }

    @Override // com.tencent.mm.vfs.q2
    public boolean B(String str) {
        q2 q2Var = this.f199639e;
        if (!q2Var.B(str)) {
            if (!q2Var.B(str + '\u2316')) {
                return false;
            }
        }
        return true;
    }

    @Override // com.tencent.mm.vfs.a
    public long D(String str, q2 q2Var, String str2, boolean z16) throws Throwable {
        x1 x1VarM;
        q2 q2Var2 = this.f199639e;
        if (z16 && q2Var == this && (x1VarM = m(str2)) != null && !x1VarM.f199922f) {
            long j16 = this.f199641g.f199437f;
            long j17 = x1VarM.f199919c;
            if (j17 >= j16) {
                try {
                    K(str);
                    H(str2, str);
                    if (q2Var2.B(str) && !q2Var2.e(str)) {
                        throw new IOException("Cannot delete old plain file: " + str);
                    }
                    return j17;
                } catch (IOException e16) {
                    Log.w("VFS.RefCountedFileSystem", e16, "Cannot create link, fallback to plain copy.");
                }
            }
        }
        long jI = q2Var2.i(str, q2Var, str2, z16);
        K(str);
        return jI;
    }

    @Override // com.tencent.mm.vfs.a
    public boolean E(String str, q2 q2Var, String str2) throws Throwable {
        q2 q2Var2 = this.f199639e;
        if (q2Var != this || J(str2) == null) {
            if (!q2Var2.v(str, q2Var, str2)) {
                return false;
            }
            K(str);
            return true;
        }
        K(str);
        H(str2, str);
        q2Var2.e(str);
        return K(str2);
    }

    @Override // com.tencent.mm.vfs.a
    public boolean F(String str, q2 q2Var, String str2) {
        return q2Var == this || J(str) == null;
    }

    /* JADX WARN: Removed duplicated region for block: B:159:0x0184 A[Catch: all -> 0x01a3, TryCatch #2 {all -> 0x01a3, blocks: (B:155:0x0164, B:157:0x016e, B:159:0x0184, B:161:0x018e, B:162:0x01a2), top: B:168:0x0164 }] */
    /* JADX WARN: Removed duplicated region for block: B:168:0x0164 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void H(java.lang.String r20, java.lang.String r21) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 458
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.vfs.g5.H(java.lang.String, java.lang.String):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x0035  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final com.tencent.mm.vfs.x1 I(java.lang.String r18, com.tencent.mm.vfs.x1 r19) throws java.lang.Throwable {
        /*
            r17 = this;
            r0 = r19
            java.lang.String r11 = r17.J(r18)
            r1 = 0
            if (r11 == 0) goto L5e
            boolean r2 = r11.isEmpty()
            if (r2 == 0) goto L10
            goto L5e
        L10:
            java.lang.String r2 = com.tencent.mm.vfs.RefCountedFileSystem.c(r11)
            r15 = r17
            com.tencent.mm.vfs.q2 r3 = r15.f199639e
            com.tencent.mm.vfs.x1 r2 = r3.m(r2)
            if (r2 != 0) goto L1f
            return r1
        L1f:
            java.lang.String r1 = com.tencent.mm.vfs.RefCountedFileSystem.e(r11)
            com.tencent.mm.vfs.x1 r1 = r3.m(r1)
            r3 = 1
            if (r1 == 0) goto L35
            r4 = 0
            long r6 = r1.f199919c
            int r1 = (r6 > r4 ? 1 : (r6 == r4 ? 0 : -1))
            if (r1 == 0) goto L35
            int r1 = (int) r6
            r12 = r1
            goto L36
        L35:
            r12 = r3
        L36:
            java.lang.String r1 = r0.f199918b
            int r4 = r1.length()
            int r4 = r4 - r3
            r3 = 0
            java.lang.String r3 = r1.substring(r3, r4)
            com.tencent.mm.vfs.k5 r16 = new com.tencent.mm.vfs.k5
            long r4 = r2.f199919c
            long r13 = r2.f199920d
            r6 = 4096(0x1000, double:2.0237E-320)
            long r6 = r6 + r13
            long r8 = (long) r12
            long r6 = r6 / r8
            long r0 = r0.f199920d
            long r6 = r6 + r0
            long r8 = r2.f199921e
            boolean r10 = r2.f199922f
            r0 = r16
            r1 = r17
            r2 = r18
            r0.<init>(r1, r2, r3, r4, r6, r8, r10, r11, r12, r13)
            return r16
        L5e:
            r15 = r17
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.vfs.g5.I(java.lang.String, com.tencent.mm.vfs.x1):com.tencent.mm.vfs.x1");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v4, types: [java.io.Closeable] */
    public final String J(String str) throws Throwable {
        i5 i5Var;
        q2 q2Var = this.f199639e;
        String strZ = q2Var.z(str + '\u2316', true);
        ?? r16 = 0;
        try {
            if (strZ == null) {
                return null;
            }
            try {
                i5Var = new i5(strZ, false);
                try {
                    byte[] bArr = new byte[64];
                    int i16 = 0;
                    while (i16 < 64) {
                        int i17 = i5Var.f199683d.read(bArr, i16, 64 - i16);
                        if (i17 == -1) {
                            break;
                        }
                        i16 += i17;
                    }
                    String str2 = i16 > 0 ? new String(bArr, 0, i16) : null;
                    e8.c(i5Var);
                    return str2;
                } catch (FileNotFoundException unused) {
                    e8.c(i5Var);
                    return null;
                } catch (IOException e16) {
                    e = e16;
                    Log.w("VFS.RefCountedFileSystem", e, "Cannot read link file: " + str);
                    e8.c(i5Var);
                    return null;
                }
            } catch (FileNotFoundException unused2) {
                i5Var = null;
            } catch (IOException e17) {
                e = e17;
                i5Var = null;
            } catch (Throwable th6) {
                th = th6;
                e8.c(r16);
                throw th;
            }
        } catch (Throwable th7) {
            th = th7;
            r16 = q2Var;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:57:0x0053  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean K(java.lang.String r8) throws java.lang.Throwable {
        /*
            r7 = this;
            java.lang.String r0 = r7.J(r8)
            r1 = 0
            if (r0 != 0) goto L8
            return r1
        L8:
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            r2.append(r8)
            r8 = 8982(0x2316, float:1.2586E-41)
            r2.append(r8)
            java.lang.String r8 = r2.toString()
            com.tencent.mm.vfs.q2 r2 = r7.f199639e
            boolean r8 = r2.e(r8)
            if (r8 != 0) goto L22
            return r1
        L22:
            java.lang.String r8 = ".ref/maintenance"
            r2.e(r8)
            java.lang.String r8 = com.tencent.mm.vfs.RefCountedFileSystem.e(r0)
            r3 = 1
            java.lang.String r4 = r2.z(r8, r3)
            if (r4 == 0) goto L5d
            r5 = 0
            com.tencent.mm.vfs.j5 r6 = new com.tencent.mm.vfs.j5     // Catch: java.lang.Throwable -> L49 java.io.IOException -> L4e
            r6.<init>(r4)     // Catch: java.lang.Throwable -> L49 java.io.IOException -> L4e
            r4 = -1
            int r4 = r6.a(r4)     // Catch: java.lang.Throwable -> L44 java.io.IOException -> L47
            if (r4 != 0) goto L40
            r1 = r3
        L40:
            com.tencent.mm.vfs.e8.c(r6)
            goto L51
        L44:
            r8 = move-exception
            r5 = r6
            goto L4a
        L47:
            r5 = r6
            goto L4e
        L49:
            r8 = move-exception
        L4a:
            com.tencent.mm.vfs.e8.c(r5)
            throw r8
        L4e:
            com.tencent.mm.vfs.e8.c(r5)
        L51:
            if (r1 == 0) goto L5d
            r2.e(r8)
            java.lang.String r8 = com.tencent.mm.vfs.RefCountedFileSystem.c(r0)
            r2.e(r8)
        L5d:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.vfs.g5.K(java.lang.String):boolean");
    }

    @Override // com.tencent.mm.vfs.q2
    public InputStream a(String str) throws Throwable {
        q2 q2Var = this.f199639e;
        try {
            return q2Var.a(str);
        } catch (FileNotFoundException e16) {
            String strJ = J(str);
            if (strJ != null) {
                return q2Var.a(RefCountedFileSystem.c(strJ));
            }
            throw e16;
        }
    }

    @Override // com.tencent.mm.vfs.q2
    public OutputStream c(String str, boolean z16) throws Throwable {
        if (RefCountedFileSystem.d(str)) {
            throw new FileNotFoundException("Internal path referenced: ".concat(str));
        }
        if (z16 && J(str) != null) {
            throw new RuntimeException("Appending a reference counting file is not supported!");
        }
        OutputStream outputStreamC = this.f199639e.c(str, z16);
        K(str);
        return outputStreamC;
    }

    @Override // com.tencent.mm.vfs.q2
    public boolean d(String str, boolean z16) {
        boolean zB;
        if (RefCountedFileSystem.d(str)) {
            return false;
        }
        q2 q2Var = this.f199639e;
        if (!z16) {
            return q2Var.d(str, false);
        }
        Iterable iterableO = e8.o(this, str, true, null);
        if (iterableO != null) {
            Iterator it = ((j65.b) iterableO).iterator();
            zB = true;
            while (it.hasNext()) {
                zB &= ((x1) it.next()).b(false);
            }
        } else {
            zB = true;
        }
        return q2Var.d(str, false) && zB;
    }

    @Override // com.tencent.mm.vfs.q2
    public boolean e(String str) throws Throwable {
        if (RefCountedFileSystem.d(str)) {
            return false;
        }
        return this.f199639e.e(str) | K(str);
    }

    public boolean equals(Object obj) {
        if (obj instanceof g5) {
            if (this.f199639e.equals(((g5) obj).f199639e)) {
                return true;
            }
        }
        return false;
    }

    @Override // com.tencent.mm.vfs.q2
    public o2 g(String str) {
        return this.f199639e.g(str);
    }

    @Override // com.tencent.mm.vfs.a, com.tencent.mm.vfs.q2
    public WritableByteChannel h(String str, boolean z16) throws Throwable {
        if (RefCountedFileSystem.d(str)) {
            throw new FileNotFoundException("Internal path referenced: ".concat(str));
        }
        if (z16 && J(str) != null) {
            throw new RuntimeException("Appending a reference counting file is not supported!");
        }
        WritableByteChannel writableByteChannelH = this.f199639e.h(str, z16);
        if (!z16) {
            K(str);
        }
        return writableByteChannelH;
    }

    public int hashCode() {
        return RefCountedFileSystem.class.hashCode() ^ this.f199639e.hashCode();
    }

    @Override // com.tencent.mm.vfs.q2
    public Iterable list(String str) {
        String strK = e8.k(str, true, true);
        if (RefCountedFileSystem.d(strK)) {
            return null;
        }
        boolean zIsEmpty = strK.isEmpty();
        Iterable list = this.f199639e.list(strK);
        if (list == null) {
            return null;
        }
        return new j65.l(list, new d5(this, zIsEmpty), null, false);
    }

    @Override // com.tencent.mm.vfs.q2
    public x1 m(String str) {
        q2 q2Var = this.f199639e;
        x1 x1VarM = q2Var.m(str);
        if (x1VarM != null) {
            return new x1(this, x1VarM.f199917a, x1VarM.f199918b, x1VarM.f199919c, x1VarM.f199920d, x1VarM.f199921e, x1VarM.f199922f);
        }
        x1 x1VarM2 = q2Var.m(str + '\u2316');
        if (x1VarM2 == null) {
            return null;
        }
        return I(str, x1VarM2);
    }

    @Override // com.tencent.mm.vfs.q2
    public boolean o(String str, long j16) throws Throwable {
        if (RefCountedFileSystem.d(str)) {
            return false;
        }
        String strJ = J(str);
        q2 q2Var = this.f199639e;
        return q2Var.o(str, j16) | (strJ != null ? q2Var.o(RefCountedFileSystem.c(strJ), j16) : false);
    }

    @Override // com.tencent.mm.vfs.q2
    public int p() {
        return this.f199639e.p();
    }

    /* JADX WARN: Removed duplicated region for block: B:252:0x023a A[Catch: all -> 0x027a, TryCatch #5 {all -> 0x027a, blocks: (B:168:0x007d, B:172:0x0089, B:173:0x00a7, B:175:0x00ad, B:178:0x00bc, B:180:0x00c2, B:183:0x00d0, B:186:0x00e2, B:188:0x00ea, B:189:0x00f2, B:190:0x00f8, B:192:0x0100, B:195:0x0109, B:196:0x0110, B:198:0x0116, B:201:0x012d, B:202:0x013b, B:204:0x0143, B:206:0x0148, B:208:0x014f, B:211:0x0166, B:215:0x0192, B:217:0x0198, B:220:0x01c1, B:221:0x01cd, B:223:0x01d3, B:227:0x01f6, B:252:0x023a, B:241:0x0224, B:246:0x022d, B:247:0x0230, B:249:0x0232, B:254:0x0244), top: B:265:0x007d }] */
    @Override // com.tencent.mm.vfs.a, com.tencent.mm.vfs.q2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void r(android.os.CancellationSignal r19) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 639
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.vfs.g5.r(android.os.CancellationSignal):void");
    }

    @Override // com.tencent.mm.vfs.q2
    public boolean t(String str) {
        if (RefCountedFileSystem.d(str)) {
            return false;
        }
        return this.f199639e.t(str);
    }

    @Override // com.tencent.mm.vfs.a
    public String toString() {
        return "refCount <- " + this.f199639e;
    }

    @Override // com.tencent.mm.vfs.a, com.tencent.mm.vfs.q2
    public ReadableByteChannel u(String str) throws Throwable {
        q2 q2Var = this.f199639e;
        try {
            return q2Var.u(str);
        } catch (FileNotFoundException e16) {
            String strJ = J(str);
            if (strJ != null) {
                return q2Var.u(RefCountedFileSystem.c(strJ));
            }
            throw e16;
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // com.tencent.mm.vfs.a, com.tencent.mm.vfs.q2
    public ParcelFileDescriptor w(String str, String str2) throws Throwable {
        if (RefCountedFileSystem.d(str) && str2.contains("w")) {
            throw new FileNotFoundException("Internal path referenced: ".concat(str));
        }
        str2.getClass();
        char c16 = '\uffff';
        switch (str2.hashCode()) {
            case 114:
                if (str2.equals("r")) {
                    c16 = 0;
                    break;
                }
                break;
            case 3653:
                if (str2.equals("rw")) {
                    c16 = 1;
                    break;
                }
                break;
            case 3786:
                if (str2.equals("wa")) {
                    c16 = 2;
                    break;
                }
                break;
        }
        q2 q2Var = this.f199639e;
        switch (c16) {
            case 0:
                try {
                    return q2Var.w(str, str2);
                } catch (FileNotFoundException e16) {
                    String strJ = J(str);
                    if (strJ != null) {
                        return q2Var.w(RefCountedFileSystem.c(strJ), str2);
                    }
                    throw e16;
                }
            case 1:
            case 2:
                if (J(str) == null) {
                    return q2Var.w(str, str2);
                }
                throw new RuntimeException("Appending a reference counting file is not supported!");
            default:
                ParcelFileDescriptor parcelFileDescriptorW = q2Var.w(str, str2);
                K(str);
                return parcelFileDescriptorW;
        }
    }

    @Override // com.tencent.mm.vfs.q2
    public FileSystem x() {
        return this.f199641g;
    }

    @Override // com.tencent.mm.vfs.q2
    public Iterable y(String str) {
        String strK = e8.k(str, true, true);
        if (RefCountedFileSystem.d(strK)) {
            return null;
        }
        boolean zIsEmpty = strK.isEmpty();
        Iterable iterableY = this.f199639e.y(strK);
        if (iterableY == null) {
            return null;
        }
        return new j65.l(iterableY, new e5(this, zIsEmpty), null, false);
    }

    @Override // com.tencent.mm.vfs.q2
    public String z(String str, boolean z16) {
        String strJ;
        q2 q2Var = this.f199639e;
        String strZ = q2Var.z(str, z16);
        return (q2Var.B(str) || (strJ = J(str)) == null) ? strZ : q2Var.z(RefCountedFileSystem.c(strJ), z16);
    }
}
