package com.tencent.matrix.mallctl;

import ie0.a;
import java.util.ArrayList;
import java.util.Collections;
import vi.j;

/* loaded from: classes11.dex */
public class MallCtl {

    /* renamed from: a, reason: collision with root package name */
    public static final boolean f34326a;

    static {
        try {
            ArrayList arrayList = new ArrayList();
            arrayList.add("matrix-mallctl");
            Object obj = new Object();
            Collections.reverse(arrayList);
            a.d(obj, arrayList.toArray(), "com/tencent/matrix/mallctl/MallCtl", "<clinit>", "()V", "java/lang/System_EXEC_", "loadLibrary", "(Ljava/lang/String;)V");
            System.loadLibrary((String) arrayList.get(0));
            a.f(obj, "com/tencent/matrix/mallctl/MallCtl", "<clinit>", "()V", "java/lang/System_EXEC_", "loadLibrary", "(Ljava/lang/String;)V");
            initNative();
            f34326a = true;
        } catch (Throwable th6) {
            j.d("Matrix.JeCtl", th6, "", new Object[0]);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0027 A[Catch: all -> 0x007d, TryCatch #4 {all -> 0x007d, blocks: (B:8:0x0021, B:10:0x0027, B:12:0x0031, B:14:0x0047, B:17:0x004f, B:25:0x0069, B:26:0x0074, B:22:0x005b), top: B:49:0x0021, inners: #3 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static synchronized void a(mh.b r12) {
        /*
            java.lang.Class<com.tencent.matrix.mallctl.MallCtl> r0 = com.tencent.matrix.mallctl.MallCtl.class
            monitor-enter(r0)
            if (r12 != 0) goto La
            mh.a r12 = new mh.a     // Catch: java.lang.Throwable -> L94
            r12.<init>()     // Catch: java.lang.Throwable -> L94
        La:
            java.lang.String r1 = "^([0-9a-f]+)-([0-9a-f]+)\\s+([rwxps-]{4})\\s+[0-9a-f]+\\s+[0-9a-f]+:[0-9a-f]+\\s+\\d+\\s*(.*)$"
            java.util.regex.Pattern r1 = java.util.regex.Pattern.compile(r1)     // Catch: java.lang.Throwable -> L94
            java.io.BufferedReader r2 = new java.io.BufferedReader     // Catch: java.io.IOException -> L87 java.lang.Throwable -> L94
            java.io.InputStreamReader r3 = new java.io.InputStreamReader     // Catch: java.io.IOException -> L87 java.lang.Throwable -> L94
            java.io.FileInputStream r4 = new java.io.FileInputStream     // Catch: java.io.IOException -> L87 java.lang.Throwable -> L94
            java.lang.String r5 = "/proc/self/maps"
            r4.<init>(r5)     // Catch: java.io.IOException -> L87 java.lang.Throwable -> L94
            r3.<init>(r4)     // Catch: java.io.IOException -> L87 java.lang.Throwable -> L94
            r2.<init>(r3)     // Catch: java.io.IOException -> L87 java.lang.Throwable -> L94
            java.lang.String r3 = r2.readLine()     // Catch: java.lang.Throwable -> L7d
        L25:
            if (r3 == 0) goto L79
            java.util.regex.Matcher r3 = r1.matcher(r3)     // Catch: java.lang.Throwable -> L7d
            boolean r4 = r3.find()     // Catch: java.lang.Throwable -> L7d
            if (r4 == 0) goto L74
            r4 = 1
            java.lang.String r4 = r3.group(r4)     // Catch: java.lang.Throwable -> L7d
            r5 = 2
            java.lang.String r5 = r3.group(r5)     // Catch: java.lang.Throwable -> L7d
            r6 = 3
            java.lang.String r6 = r3.group(r6)     // Catch: java.lang.Throwable -> L7d
            r7 = 4
            java.lang.String r3 = r3.group(r7)     // Catch: java.lang.Throwable -> L7d
            if (r3 == 0) goto L4d
            boolean r7 = r3.isEmpty()     // Catch: java.lang.Throwable -> L7d
            if (r7 == 0) goto L4f
        L4d:
            java.lang.String r3 = "[no-name]"
        L4f:
            boolean r7 = r12.a(r3, r6)     // Catch: java.lang.Throwable -> L7d
            if (r7 == 0) goto L74
            if (r4 == 0) goto L74
            if (r5 == 0) goto L74
            r7 = 16
            long r8 = java.lang.Long.parseLong(r4, r7)     // Catch: java.lang.Throwable -> L68
            long r10 = java.lang.Long.parseLong(r5, r7)     // Catch: java.lang.Throwable -> L68
            long r10 = r10 - r8
            flushReadOnlyFilePagesNative(r8, r10)     // Catch: java.lang.Throwable -> L68
            goto L74
        L68:
            r7 = move-exception
            java.lang.String r8 = "Matrix.JeCtl"
            java.lang.String r9 = "%s-%s %s %s"
            java.lang.Object[] r3 = new java.lang.Object[]{r4, r5, r6, r3}     // Catch: java.lang.Throwable -> L7d
            vi.j.d(r8, r7, r9, r3)     // Catch: java.lang.Throwable -> L7d
        L74:
            java.lang.String r3 = r2.readLine()     // Catch: java.lang.Throwable -> L7d
            goto L25
        L79:
            r2.close()     // Catch: java.io.IOException -> L87 java.lang.Throwable -> L94
            goto L92
        L7d:
            r12 = move-exception
            r2.close()     // Catch: java.lang.Throwable -> L82
            goto L86
        L82:
            r1 = move-exception
            r12.addSuppressed(r1)     // Catch: java.io.IOException -> L87 java.lang.Throwable -> L94
        L86:
            throw r12     // Catch: java.io.IOException -> L87 java.lang.Throwable -> L94
        L87:
            r12 = move-exception
            java.lang.String r1 = "Matrix.JeCtl"
            java.lang.String r2 = ""
            r3 = 0
            java.lang.Object[] r3 = new java.lang.Object[r3]     // Catch: java.lang.Throwable -> L94
            vi.j.d(r1, r12, r2, r3)     // Catch: java.lang.Throwable -> L94
        L92:
            monitor-exit(r0)
            return
        L94:
            r12 = move-exception
            monitor-exit(r0)
            throw r12
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.matrix.mallctl.MallCtl.a(mh.b):void");
    }

    public static synchronized boolean b(boolean z16) {
        try {
        } catch (Throwable th6) {
            j.d("Matrix.JeCtl", th6, "set retain failed", new Object[0]);
            return false;
        }
        return setRetainNative(z16);
    }

    public static synchronized String c() {
        if (f34326a) {
            return getVersionNative();
        }
        j.b("Matrix.JeCtl", "JeCtl init failed! check if so exists", new Object[0]);
        return "VER_UNKNOWN";
    }

    public static synchronized int d() {
        try {
        } catch (Throwable th6) {
            j.d("Matrix.JeCtl", th6, "mallopt failed", new Object[0]);
            return -2;
        }
        return malloptNative();
    }

    private static native int flushReadOnlyFilePagesNative(long j16, long j17);

    private static native String getVersionNative();

    private static native void initNative();

    private static native int malloptNative();

    private static native boolean setRetainNative(boolean z16);
}
