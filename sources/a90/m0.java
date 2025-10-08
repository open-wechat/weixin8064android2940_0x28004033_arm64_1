package a90;

import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.z2;
import com.tencent.mm.vfs.e8;
import com.tencent.mm.vfs.r6;
import com.tencent.mm.vfs.w6;
import com.tencent.mm.vfs.x1;
import com.tencent.mm.vfs.z7;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.security.NoSuchAlgorithmException;
import java.util.HashMap;
import java.util.Iterator;
import rg0.j1;
import wq4.vk4;
import wq4.wk4;

/* loaded from: classes8.dex */
public abstract class m0 {

    /* renamed from: a, reason: collision with root package name */
    public static vk4 f1729a;

    static {
        new HashMap();
        f1729a = null;
    }

    public static wk4 a(int i16) {
        vk4 vk4Var = f1729a;
        if (vk4Var == null) {
            return null;
        }
        Iterator it = vk4Var.f412595d.iterator();
        while (it.hasNext()) {
            wk4 wk4Var = (wk4) it.next();
            if (wk4Var.f413513d == i16) {
                return wk4Var;
            }
        }
        return null;
    }

    public static String b() throws NoSuchAlgorithmException {
        if (a3.q()) {
            return j1.u().h();
        }
        int i16 = rg0.m.i();
        if (i16 == 0) {
            return null;
        }
        HashMap map = rg0.b0.f345453t;
        return z2.f184811a + rj.k.g(("mm" + i16).getBytes()) + '/';
    }

    public static synchronized boolean c(int i16, long j16, int i17) {
        if (j16 <= 0 || i17 <= 0) {
            m2.s("MicroMsg.SecInfoReporterImpl", "bad interval: %s, %s", Long.valueOf(j16), Integer.valueOf(i17));
            return false;
        }
        if (f1729a == null) {
            d();
        }
        wk4 wk4VarA = a(i16);
        if (wk4VarA == null) {
            wk4VarA = new wk4();
            wk4VarA.f413513d = i16;
            wk4VarA.f413514e = 0L;
            f1729a.f412595d.add(wk4VarA);
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j17 = wk4VarA.f413514e;
        if (jCurrentTimeMillis >= j17 && jCurrentTimeMillis / j16 == j17 / j16) {
            int i18 = wk4VarA.f413515f;
            if (i18 >= i17) {
                return false;
            }
            wk4VarA.f413514e = jCurrentTimeMillis;
            wk4VarA.f413515f = i18 + 1;
            g();
            return true;
        }
        wk4VarA.f413514e = jCurrentTimeMillis;
        wk4VarA.f413515f = 1;
        g();
        return true;
    }

    public static synchronized void d() {
        if (f1729a != null) {
            return;
        }
        try {
            f1729a = f();
        } catch (l0 unused) {
            f1729a = e();
        } catch (Exception e16) {
            f1729a = new vk4();
            m2.e("MicroMsg.SecInfoReporterImpl", "normsg stat load failed, use default. %s", e16);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00c1 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v4, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r2v5 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static synchronized wq4.vk4 e() {
        /*
            java.lang.Class<a90.m0> r0 = a90.m0.class
            monitor-enter(r0)
            wq4.vk4 r1 = new wq4.vk4     // Catch: java.lang.Throwable -> Lc5
            r1.<init>()     // Catch: java.lang.Throwable -> Lc5
            java.lang.String r2 = b()     // Catch: java.lang.Throwable -> Lc5
            if (r2 != 0) goto L10
            monitor-exit(r0)
            return r1
        L10:
            xc3.r r3 = xc3.r.INSTANCE     // Catch: java.lang.Throwable -> Lc5
            java.lang.String r4 = "!#?'8/f((6(1$\u001f2*>(s826"
            java.lang.String r3 = r3.r6(r4)     // Catch: java.lang.Throwable -> Lc5
            com.tencent.mm.vfs.z7 r2 = com.tencent.mm.vfs.z7.a(r2)     // Catch: java.lang.Throwable -> Lc5
            r4 = 0
            boolean r5 = r3.isEmpty()     // Catch: java.lang.Throwable -> Lc5
            java.lang.String r6 = r2.f199965f     // Catch: java.lang.Throwable -> Lc5
            if (r5 != 0) goto L3d
            java.lang.StringBuilder r5 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> Lc5
            r5.<init>()     // Catch: java.lang.Throwable -> Lc5
            r5.append(r6)     // Catch: java.lang.Throwable -> Lc5
            r6 = 47
            r5.append(r6)     // Catch: java.lang.Throwable -> Lc5
            r5.append(r3)     // Catch: java.lang.Throwable -> Lc5
            java.lang.String r3 = r5.toString()     // Catch: java.lang.Throwable -> Lc5
            java.lang.String r6 = com.tencent.mm.vfs.e8.k(r3, r4, r4)     // Catch: java.lang.Throwable -> Lc5
        L3d:
            r8 = r6
            com.tencent.mm.vfs.z7 r3 = new com.tencent.mm.vfs.z7     // Catch: java.lang.Throwable -> Lc5
            java.lang.String r6 = r2.f199963d     // Catch: java.lang.Throwable -> Lc5
            java.lang.String r7 = r2.f199964e     // Catch: java.lang.Throwable -> Lc5
            java.lang.String r9 = r2.f199966g     // Catch: java.lang.Throwable -> Lc5
            java.lang.String r10 = r2.f199967h     // Catch: java.lang.Throwable -> Lc5
            r5 = r3
            r5.<init>(r6, r7, r8, r9, r10)     // Catch: java.lang.Throwable -> Lc5
            r2 = 0
            java.io.DataInputStream r5 = new java.io.DataInputStream     // Catch: java.lang.Throwable -> La8 java.lang.Exception -> Laa
            com.tencent.mm.vfs.b3 r6 = com.tencent.mm.vfs.a3.f199467a     // Catch: java.lang.Throwable -> La8 java.lang.Exception -> Laa
            com.tencent.mm.vfs.z2 r6 = r6.o(r3, r2)     // Catch: java.lang.Throwable -> La8 java.lang.Exception -> Laa
            java.io.InputStream r3 = com.tencent.mm.vfs.w6.E(r3, r6)     // Catch: java.lang.Throwable -> La8 java.lang.Exception -> Laa
            r5.<init>(r3)     // Catch: java.lang.Throwable -> La8 java.lang.Exception -> Laa
            short r3 = r5.readShort()     // Catch: java.lang.Exception -> La6 java.lang.Throwable -> Lbd
            r6 = -774(0xfffffffffffffcfa, float:NaN)
            if (r3 != r6) goto L9e
            r5.readShort()     // Catch: java.lang.Exception -> La6 java.lang.Throwable -> Lbd
            int r3 = r5.readInt()     // Catch: java.lang.Exception -> La6 java.lang.Throwable -> Lbd
            if (r3 < 0) goto L96
        L6d:
            if (r4 >= r3) goto L8b
            int r6 = r5.readInt()     // Catch: java.lang.Exception -> La6 java.lang.Throwable -> Lbd
            long r7 = r5.readLong()     // Catch: java.lang.Exception -> La6 java.lang.Throwable -> Lbd
            wq4.wk4 r9 = new wq4.wk4     // Catch: java.lang.Exception -> La6 java.lang.Throwable -> Lbd
            r9.<init>()     // Catch: java.lang.Exception -> La6 java.lang.Throwable -> Lbd
            r9.f413513d = r6     // Catch: java.lang.Exception -> La6 java.lang.Throwable -> Lbd
            r9.f413514e = r7     // Catch: java.lang.Exception -> La6 java.lang.Throwable -> Lbd
            r6 = 1
            r9.f413515f = r6     // Catch: java.lang.Exception -> La6 java.lang.Throwable -> Lbd
            java.util.LinkedList r6 = r1.f412595d     // Catch: java.lang.Exception -> La6 java.lang.Throwable -> Lbd
            r6.add(r9)     // Catch: java.lang.Exception -> La6 java.lang.Throwable -> Lbd
            int r4 = r4 + 1
            goto L6d
        L8b:
            java.lang.String r3 = "MicroMsg.SecInfoReporterImpl"
            java.lang.String r4 = "normsg stat load done."
            com.tencent.mm.sdk.platformtools.m2.j(r3, r4, r2)     // Catch: java.lang.Exception -> La6 java.lang.Throwable -> Lbd
        L92:
            r5.close()     // Catch: java.lang.Exception -> Lbb java.lang.Throwable -> Lc5
            goto Lbb
        L96:
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException     // Catch: java.lang.Exception -> La6 java.lang.Throwable -> Lbd
            java.lang.String r3 = "bad pair count."
            r2.<init>(r3)     // Catch: java.lang.Exception -> La6 java.lang.Throwable -> Lbd
            throw r2     // Catch: java.lang.Exception -> La6 java.lang.Throwable -> Lbd
        L9e:
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException     // Catch: java.lang.Exception -> La6 java.lang.Throwable -> Lbd
            java.lang.String r3 = "bad magic."
            r2.<init>(r3)     // Catch: java.lang.Exception -> La6 java.lang.Throwable -> Lbd
            throw r2     // Catch: java.lang.Exception -> La6 java.lang.Throwable -> Lbd
        La6:
            r2 = move-exception
            goto Lad
        La8:
            r1 = move-exception
            goto Lbf
        Laa:
            r3 = move-exception
            r5 = r2
            r2 = r3
        Lad:
            java.lang.String r3 = "MicroMsg.SecInfoReporterImpl"
            java.lang.String r4 = "normsg stat load failed, use default."
            java.lang.Object[] r2 = new java.lang.Object[]{r2}     // Catch: java.lang.Throwable -> Lbd
            com.tencent.mm.sdk.platformtools.m2.e(r3, r4, r2)     // Catch: java.lang.Throwable -> Lbd
            if (r5 == 0) goto Lbb
            goto L92
        Lbb:
            monitor-exit(r0)
            return r1
        Lbd:
            r1 = move-exception
            r2 = r5
        Lbf:
            if (r2 == 0) goto Lc4
            r2.close()     // Catch: java.lang.Exception -> Lc4 java.lang.Throwable -> Lc5
        Lc4:
            throw r1     // Catch: java.lang.Throwable -> Lc5
        Lc5:
            r1 = move-exception
            monitor-exit(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: a90.m0.e():wq4.vk4");
    }

    public static synchronized vk4 f() {
        x1 x1VarM;
        vk4 vk4Var = new vk4();
        String strB = b();
        if (strB == null) {
            return vk4Var;
        }
        String strR6 = xc3.r.INSTANCE.r6("!#?'8/f((6(1$\u001f2*>(s826");
        z7 z7VarA = z7.a(strB);
        boolean zIsEmpty = strR6.isEmpty();
        String strK = z7VarA.f199965f;
        if (!zIsEmpty) {
            strK = e8.k(strK + '/' + strR6, false, false);
        }
        z7 z7Var = new z7(z7VarA.f199963d, z7VarA.f199964e, strK, z7VarA.f199966g, z7VarA.f199967h);
        DataInputStream dataInputStream = null;
        com.tencent.mm.vfs.z2 z2VarO = com.tencent.mm.vfs.a3.f199467a.o(z7Var, null);
        long j16 = 0;
        if (z2VarO.a() && (x1VarM = z2VarO.f199952a.m(z2VarO.f199953b)) != null) {
            j16 = x1VarM.f199919c;
        }
        int i16 = (int) j16;
        if (i16 == 0) {
            return vk4Var;
        }
        byte[] bArr = new byte[i16];
        try {
            try {
                DataInputStream dataInputStream2 = new DataInputStream(w6.E(z7Var, com.tencent.mm.vfs.a3.f199467a.o(z7Var, z2VarO)));
                try {
                    dataInputStream2.read(bArr);
                    try {
                        dataInputStream2.close();
                    } catch (Exception unused) {
                    }
                    try {
                        vk4Var.parseFrom(bArr);
                        m2.j("MicroMsg.SecInfoReporterImpl", "normsg stat load done.", null);
                        return vk4Var;
                    } catch (Exception unused2) {
                        throw new l0();
                    }
                } catch (Exception e16) {
                    e = e16;
                    dataInputStream = dataInputStream2;
                    m2.e("MicroMsg.SecInfoReporterImpl", "normsg stat load failed, use default. %s", e);
                    if (dataInputStream != null) {
                        try {
                            dataInputStream.close();
                        } catch (Exception unused3) {
                        }
                    }
                    return vk4Var;
                } catch (Throwable th6) {
                    th = th6;
                    dataInputStream = dataInputStream2;
                    if (dataInputStream != null) {
                        try {
                            dataInputStream.close();
                        } catch (Exception unused4) {
                        }
                    }
                    throw th;
                }
            } catch (Throwable th7) {
                th = th7;
            }
        } catch (Exception e17) {
            e = e17;
        }
    }

    public static synchronized void g() {
        Throwable th6;
        DataOutputStream dataOutputStream;
        String strB = b();
        if (strB == null) {
            m2.e("MicroMsg.SecInfoReporterImpl", "normsg cache path is null.", null);
            return;
        }
        r6 r6Var = new r6(strB, xc3.r.INSTANCE.r6("!#?'8/f((6(1$\u001f2*>(s826"));
        if (!r6Var.m()) {
            r6Var.r().H();
        }
        try {
            dataOutputStream = new DataOutputStream(w6.I(r6Var));
        } catch (Exception unused) {
            dataOutputStream = null;
        } catch (Throwable th7) {
            th6 = th7;
            dataOutputStream = null;
        }
        try {
            try {
                vk4 vk4Var = f1729a;
                if (vk4Var != null) {
                    dataOutputStream.write(vk4Var.toByteArray());
                }
                m2.j("MicroMsg.SecInfoReporterImpl", "normsg stat save done.", null);
            } catch (Exception unused2) {
                m2.e("MicroMsg.SecInfoReporterImpl", "normsg stat save failed.", null);
                if (dataOutputStream != null) {
                    dataOutputStream.close();
                }
            }
            try {
                dataOutputStream.close();
            } catch (Exception unused3) {
            }
        } catch (Throwable th8) {
            th6 = th8;
            if (dataOutputStream != null) {
                try {
                    dataOutputStream.close();
                } catch (Exception unused4) {
                }
            }
            throw th6;
        }
    }
}
