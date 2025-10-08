package com.tencent.mm.plugin.gif;

import com.tencent.mm.sdk.platformtools.y1;
import com.tencent.mm.vfs.w6;
import java.lang.ref.WeakReference;

/* loaded from: classes10.dex */
public class d {

    /* renamed from: c */
    public static d f133661c;

    /* renamed from: a */
    public final rj.j f133662a = new mn0.i(10);

    /* renamed from: b */
    public final rj.j f133663b = new mn0.i(10, new c(this));

    public static synchronized d c() {
        if (f133661c == null) {
            synchronized (d.class) {
                if (f133661c == null) {
                    f133661c = new d();
                }
            }
        }
        return f133661c;
    }

    public b a(String str, String str2) {
        rj.j jVar = this.f133663b;
        b uVar = ((on0.f) jVar).get(str) != null ? (b) ((WeakReference) ((on0.f) jVar).get(str)).get() : null;
        if (uVar == null) {
            System.currentTimeMillis();
            uVar = y1.g(str2) ? new u(w6.O(str2, 0, (int) w6.l(str2))) : new k(str2);
            System.currentTimeMillis();
            ((on0.f) jVar).put(str, new WeakReference(uVar));
        }
        return uVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x0045  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public com.tencent.mm.plugin.gif.b b(java.lang.String r4, byte[] r5) {
        /*
            r3 = this;
            r0 = 0
            if (r5 != 0) goto L4
            return r0
        L4:
            rj.j r1 = r3.f133663b
            r2 = r1
            on0.f r2 = (on0.f) r2
            java.lang.Object r2 = r2.get(r4)
            if (r2 == 0) goto L1e
            r0 = r1
            on0.f r0 = (on0.f) r0
            java.lang.Object r0 = r0.get(r4)
            java.lang.ref.WeakReference r0 = (java.lang.ref.WeakReference) r0
            java.lang.Object r0 = r0.get()
            com.tencent.mm.plugin.gif.b r0 = (com.tencent.mm.plugin.gif.b) r0
        L1e:
            if (r0 != 0) goto L55
            boolean r0 = com.tencent.mm.sdk.platformtools.y1.h(r5)
            if (r0 == 0) goto L45
            java.lang.Class<qt1.s> r0 = qt1.s.class
            bv4.m r0 = bv4.n0.c(r0)
            qt1.s r0 = (qt1.s) r0
            gz.g r0 = (gz.g) r0
            uo4.a r0 = r0.aa()
            cu1.h r0 = (cu1.h) r0
            r0.getClass()
            boolean r0 = bq.z.b()
            if (r0 == 0) goto L45
            com.tencent.mm.plugin.gif.u r0 = new com.tencent.mm.plugin.gif.u
            r0.<init>(r5)
            goto L4b
        L45:
            com.tencent.mm.plugin.gif.k r0 = new com.tencent.mm.plugin.gif.k
            r2 = 0
            r0.<init>(r5, r2)
        L4b:
            java.lang.ref.WeakReference r5 = new java.lang.ref.WeakReference
            r5.<init>(r0)
            on0.f r1 = (on0.f) r1
            r1.put(r4, r5)
        L55:
            boolean r4 = r0.isRunning()
            if (r4 != 0) goto L5e
            r0.c()
        L5e:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.gif.d.b(java.lang.String, byte[]):com.tencent.mm.plugin.gif.b");
    }
}
