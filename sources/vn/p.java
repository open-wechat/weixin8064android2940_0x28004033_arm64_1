package vn;

import com.tencent.mm.sdk.platformtools.m2;
import java.io.BufferedInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.ObjectInputStream;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes8.dex */
public final class p {

    /* renamed from: d, reason: collision with root package name */
    public static p f384883d;

    /* renamed from: a, reason: collision with root package name */
    public Map f384884a;

    /* renamed from: b, reason: collision with root package name */
    public final String f384885b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f384886c;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r12v10, types: [java.io.IOException, java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r12v11 */
    /* JADX WARN: Type inference failed for: r12v17 */
    /* JADX WARN: Type inference failed for: r12v18, types: [java.io.IOException, java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r12v20 */
    /* JADX WARN: Type inference failed for: r12v21 */
    /* JADX WARN: Type inference failed for: r12v22 */
    /* JADX WARN: Type inference failed for: r12v23 */
    /* JADX WARN: Type inference failed for: r12v24 */
    /* JADX WARN: Type inference failed for: r12v4 */
    /* JADX WARN: Type inference failed for: r12v9 */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v11 */
    /* JADX WARN: Type inference failed for: r1v4, types: [java.lang.Object[]] */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r1v6, types: [java.lang.Object[]] */
    /* JADX WARN: Type inference failed for: r1v8 */
    /* JADX WARN: Type inference failed for: r1v9 */
    public p(String e16) throws Throwable {
        ObjectInputStream objectInputStream;
        Exception e17;
        BufferedInputStream bufferedInputStream;
        File file;
        this.f384885b = "";
        ?? r16 = 0;
        r16 = 0;
        i = 0;
        r16 = 0;
        r16 = 0;
        int i16 = 0;
        this.f384886c = false;
        this.f384885b = e16;
        InputStream inputStream = null;
        try {
            try {
                file = new File((String) e16);
                if (!file.exists()) {
                    this.f384886c = true;
                    file.createNewFile();
                }
            } catch (Exception e18) {
                objectInputStream = null;
                e17 = e18;
                bufferedInputStream = null;
            } catch (Throwable th6) {
                th = th6;
                objectInputStream = null;
            }
            if (file.length() == 0) {
                this.f384886c = true;
                this.f384884a = new HashMap();
                return;
            }
            bufferedInputStream = new BufferedInputStream(new FileInputStream(file));
            try {
                objectInputStream = new ObjectInputStream(bufferedInputStream);
            } catch (Exception e19) {
                objectInputStream = null;
                e17 = e19;
            } catch (Throwable th7) {
                inputStream = bufferedInputStream;
                th = th7;
                objectInputStream = null;
                if (inputStream != null) {
                    try {
                        inputStream.close();
                    } catch (IOException e26) {
                        m2.n("MicroMsg.CompatibleFileStorage", e26, "", new Object[i16]);
                    }
                }
                if (objectInputStream == null) {
                    throw th;
                }
                try {
                    objectInputStream.close();
                    throw th;
                } catch (IOException e27) {
                    m2.n("MicroMsg.CompatibleFileStorage", e27, "", new Object[i16]);
                    throw th;
                }
            }
            try {
                this.f384884a = (Map) objectInputStream.readObject();
                objectInputStream.close();
                bufferedInputStream.close();
                try {
                    bufferedInputStream.close();
                    e16 = bufferedInputStream;
                } catch (IOException e28) {
                    m2.n("MicroMsg.CompatibleFileStorage", e28, "", new Object[0]);
                    e16 = e28;
                }
                try {
                    objectInputStream.close();
                } catch (IOException e29) {
                    e16 = e29;
                    r16 = new Object[0];
                    m2.n("MicroMsg.CompatibleFileStorage", e16, "", r16);
                }
            } catch (Exception e36) {
                e17 = e36;
                this.f384884a = new HashMap();
                m2.n("MicroMsg.CompatibleFileStorage", e17, "", new Object[0]);
                e16 = bufferedInputStream;
                if (bufferedInputStream != null) {
                    try {
                        bufferedInputStream.close();
                        e16 = bufferedInputStream;
                    } catch (IOException e37) {
                        m2.n("MicroMsg.CompatibleFileStorage", e37, "", new Object[0]);
                        e16 = e37;
                    }
                }
                if (objectInputStream != null) {
                    try {
                        objectInputStream.close();
                    } catch (IOException e38) {
                        e16 = e38;
                        r16 = new Object[0];
                        m2.n("MicroMsg.CompatibleFileStorage", e16, "", r16);
                    }
                }
            }
        } catch (Throwable th8) {
            inputStream = e16;
            th = th8;
            i16 = r16;
        }
    }

    public static synchronized p a() {
        if (f384883d == null) {
            f384883d = new p(vj0.b.e() + "CompatibleInfo.cfg");
        }
        return f384883d;
    }

    public synchronized void b(int i16, Object obj) {
        this.f384884a.put(Integer.valueOf(i16), obj);
        c();
    }

    /* JADX WARN: Removed duplicated region for block: B:47:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0094 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0082 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:74:? A[Catch: all -> 0x0086, SYNTHETIC, TRY_LEAVE, TryCatch #3 {, blocks: (B:7:0x0022, B:11:0x0030, B:14:0x0035, B:10:0x0027, B:28:0x005f, B:33:0x006f, B:36:0x0074, B:31:0x0064, B:41:0x0082, B:48:0x0094, B:52:0x00a2, B:51:0x0099, B:46:0x0089), top: B:59:0x0003, inners: #1, #2, #4, #7, #8, #10 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final synchronized void c() {
        /*
            r8 = this;
            monitor-enter(r8)
            r0 = 0
            r1 = 0
            java.io.BufferedOutputStream r2 = new java.io.BufferedOutputStream     // Catch: java.lang.Throwable -> L4b java.io.IOException -> L50
            java.io.FileOutputStream r3 = new java.io.FileOutputStream     // Catch: java.lang.Throwable -> L4b java.io.IOException -> L50
            java.lang.String r4 = r8.f384885b     // Catch: java.lang.Throwable -> L4b java.io.IOException -> L50
            r3.<init>(r4)     // Catch: java.lang.Throwable -> L4b java.io.IOException -> L50
            r2.<init>(r3)     // Catch: java.lang.Throwable -> L4b java.io.IOException -> L50
            java.io.ObjectOutputStream r3 = new java.io.ObjectOutputStream     // Catch: java.lang.Throwable -> L41 java.io.IOException -> L46
            r3.<init>(r2)     // Catch: java.lang.Throwable -> L41 java.io.IOException -> L46
            java.util.Map r1 = r8.f384884a     // Catch: java.io.IOException -> L3f java.lang.Throwable -> L7f
            r3.writeObject(r1)     // Catch: java.io.IOException -> L3f java.lang.Throwable -> L7f
            r3.close()     // Catch: java.io.IOException -> L3f java.lang.Throwable -> L7f
            r2.flush()     // Catch: java.io.IOException -> L3f java.lang.Throwable -> L7f
            r2.close()     // Catch: java.io.IOException -> L3f java.lang.Throwable -> L7f
            r2.close()     // Catch: java.io.IOException -> L26 java.lang.Throwable -> L86
            goto L30
        L26:
            r1 = move-exception
            java.lang.String r2 = "MicroMsg.CompatibleFileStorage"
            java.lang.String r4 = ""
            java.lang.Object[] r5 = new java.lang.Object[r0]     // Catch: java.lang.Throwable -> L86
            com.tencent.mm.sdk.platformtools.m2.n(r2, r1, r4, r5)     // Catch: java.lang.Throwable -> L86
        L30:
            r3.close()     // Catch: java.io.IOException -> L34 java.lang.Throwable -> L86
            goto L7d
        L34:
            r1 = move-exception
            java.lang.String r2 = "MicroMsg.CompatibleFileStorage"
            java.lang.String r3 = ""
            java.lang.Object[] r0 = new java.lang.Object[r0]     // Catch: java.lang.Throwable -> L86
            com.tencent.mm.sdk.platformtools.m2.n(r2, r1, r3, r0)     // Catch: java.lang.Throwable -> L86
            goto L7d
        L3f:
            r1 = move-exception
            goto L54
        L41:
            r3 = move-exception
            r7 = r3
            r3 = r1
            r1 = r7
            goto L80
        L46:
            r3 = move-exception
            r7 = r3
            r3 = r1
            r1 = r7
            goto L54
        L4b:
            r2 = move-exception
            r3 = r1
            r1 = r2
            r2 = r3
            goto L80
        L50:
            r2 = move-exception
            r3 = r1
            r1 = r2
            r2 = r3
        L54:
            java.lang.String r4 = "MicroMsg.CompatibleFileStorage"
            java.lang.String r5 = ""
            java.lang.Object[] r6 = new java.lang.Object[r0]     // Catch: java.lang.Throwable -> L7f
            com.tencent.mm.sdk.platformtools.m2.n(r4, r1, r5, r6)     // Catch: java.lang.Throwable -> L7f
            if (r2 == 0) goto L6d
            r2.close()     // Catch: java.io.IOException -> L63 java.lang.Throwable -> L86
            goto L6d
        L63:
            r1 = move-exception
            java.lang.String r2 = "MicroMsg.CompatibleFileStorage"
            java.lang.String r4 = ""
            java.lang.Object[] r5 = new java.lang.Object[r0]     // Catch: java.lang.Throwable -> L86
            com.tencent.mm.sdk.platformtools.m2.n(r2, r1, r4, r5)     // Catch: java.lang.Throwable -> L86
        L6d:
            if (r3 == 0) goto L7d
            r3.close()     // Catch: java.io.IOException -> L73 java.lang.Throwable -> L86
            goto L7d
        L73:
            r1 = move-exception
            java.lang.String r2 = "MicroMsg.CompatibleFileStorage"
            java.lang.String r3 = ""
            java.lang.Object[] r0 = new java.lang.Object[r0]     // Catch: java.lang.Throwable -> L86
            com.tencent.mm.sdk.platformtools.m2.n(r2, r1, r3, r0)     // Catch: java.lang.Throwable -> L86
        L7d:
            monitor-exit(r8)
            return
        L7f:
            r1 = move-exception
        L80:
            if (r2 == 0) goto L92
            r2.close()     // Catch: java.lang.Throwable -> L86 java.io.IOException -> L88
            goto L92
        L86:
            r0 = move-exception
            goto La3
        L88:
            r2 = move-exception
            java.lang.String r4 = "MicroMsg.CompatibleFileStorage"
            java.lang.String r5 = ""
            java.lang.Object[] r6 = new java.lang.Object[r0]     // Catch: java.lang.Throwable -> L86
            com.tencent.mm.sdk.platformtools.m2.n(r4, r2, r5, r6)     // Catch: java.lang.Throwable -> L86
        L92:
            if (r3 == 0) goto La2
            r3.close()     // Catch: java.lang.Throwable -> L86 java.io.IOException -> L98
            goto La2
        L98:
            r2 = move-exception
            java.lang.String r3 = "MicroMsg.CompatibleFileStorage"
            java.lang.String r4 = ""
            java.lang.Object[] r0 = new java.lang.Object[r0]     // Catch: java.lang.Throwable -> L86
            com.tencent.mm.sdk.platformtools.m2.n(r3, r2, r4, r0)     // Catch: java.lang.Throwable -> L86
        La2:
            throw r1     // Catch: java.lang.Throwable -> L86
        La3:
            monitor-exit(r8)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: vn.p.c():void");
    }
}
