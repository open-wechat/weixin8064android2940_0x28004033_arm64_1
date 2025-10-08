package com.tencent.mm.sdk.platformtools;

import android.os.Looper;
import java.util.Vector;
import java.util.concurrent.LinkedBlockingQueue;

/* loaded from: classes8.dex */
public class m6 {

    /* renamed from: a */
    public final LinkedBlockingQueue f182340a;

    /* renamed from: b */
    public boolean f182341b;

    /* renamed from: c */
    public final int f182342c;

    /* renamed from: d */
    public final int f182343d;

    /* renamed from: e */
    public final String f182344e;

    /* renamed from: f */
    public final Object f182345f;

    /* renamed from: g */
    public final Vector f182346g;

    /* renamed from: h */
    public final q3 f182347h;

    public m6(int i16, String str, int i17) {
        this(i16, str, i17, Looper.myLooper());
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x0036  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public int a(com.tencent.mm.sdk.platformtools.k6 r8) {
        /*
            r7 = this;
            r0 = 0
            java.lang.String r1 = "QueueWorkerThread.QueueWorkerThread"
            if (r8 != 0) goto Lc
            java.lang.String r8 = "add empty thread object"
            com.tencent.mm.sdk.platformtools.m2.e(r1, r8, r0)
            r8 = -1
            return r8
        Lc:
            r2 = 0
            java.util.concurrent.LinkedBlockingQueue r3 = r7.f182340a
            java.util.concurrent.TimeUnit r4 = java.util.concurrent.TimeUnit.MILLISECONDS     // Catch: java.lang.Exception -> L3f
            r5 = 1
            boolean r8 = r3.offer(r8, r5, r4)     // Catch: java.lang.Exception -> L3f
            if (r8 != 0) goto L20
            java.lang.String r8 = "add To Queue failed"
            com.tencent.mm.sdk.platformtools.m2.e(r1, r8, r0)     // Catch: java.lang.Exception -> L3f
            r8 = -2
            return r8
        L20:
            java.util.Vector r8 = r7.f182346g
            int r1 = r8.size()
            if (r1 == 0) goto L36
            int r1 = r3.size()
            if (r1 <= 0) goto L3e
            int r8 = r8.size()
            int r1 = r7.f182342c
            if (r1 <= r8) goto L3e
        L36:
            com.tencent.mm.sdk.platformtools.l6 r8 = new com.tencent.mm.sdk.platformtools.l6
            r8.<init>(r7, r0)
            r8.start()
        L3e:
            return r2
        L3f:
            r8 = move-exception
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r4 = "add To Queue failed :"
            r3.<init>(r4)
            java.lang.String r4 = r8.getMessage()
            r3.append(r4)
            java.lang.String r3 = r3.toString()
            com.tencent.mm.sdk.platformtools.m2.e(r1, r3, r0)
            java.lang.String r0 = ""
            java.lang.Object[] r2 = new java.lang.Object[r2]
            com.tencent.mm.sdk.platformtools.m2.n(r1, r8, r0, r2)
            r8 = -3
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.sdk.platformtools.m6.a(com.tencent.mm.sdk.platformtools.k6):int");
    }

    public boolean b() {
        Vector vector = this.f182346g;
        return vector == null || vector.size() == 0;
    }

    public m6(int i16, String str, int i17, Looper looper) {
        this.f182340a = new LinkedBlockingQueue();
        this.f182341b = false;
        this.f182342c = 1;
        this.f182343d = 1;
        this.f182344e = "";
        this.f182345f = new byte[0];
        this.f182346g = new Vector();
        this.f182342c = i17;
        this.f182344e = str;
        this.f182343d = i16;
        if (looper == null && Looper.getMainLooper() != null) {
            looper = Looper.getMainLooper();
            m2.j("QueueWorkerThread.QueueWorkerThread", "looper is null use MainLooper!", null);
        }
        this.f182347h = new j6(this, looper);
    }
}
