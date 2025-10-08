package com.tencent.mm.plugin.multitalk.model;

import android.graphics.Bitmap;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes13.dex */
public final class p3 {

    /* renamed from: a */
    public ArrayList f141266a;

    /* renamed from: b */
    public volatile int f141267b;

    /* renamed from: f */
    public b3 f141271f;

    /* renamed from: g */
    public e0 f141272g;

    /* renamed from: i */
    public int f141274i;

    /* renamed from: c */
    public String f141268c = "";

    /* renamed from: d */
    public final h3 f141269d = new h3("", 0, 0, null, 14, null);

    /* renamed from: e */
    public final ConcurrentHashMap f141270e = new ConcurrentHashMap();

    /* renamed from: h */
    public boolean f141273h = true;

    /* renamed from: j */
    public String f141275j = "";

    public void a(String userName, int[] pBuffer, int i16, int i17, int i18, int i19) {
        kotlin.jvm.internal.o.g(userName, "userName");
        kotlin.jvm.internal.o.g(pBuffer, "pBuffer");
        this.f141273h = true;
        Boolean boolValueOf = Boolean.valueOf(f(userName));
        if (!(boolValueOf.booleanValue() && i16 > 0 && i17 > 0)) {
            boolValueOf = null;
        }
        if (boolValueOf != null) {
            boolValueOf.booleanValue();
            ArrayList<b0> arrayList = this.f141266a;
            if (arrayList != null) {
                for (b0 b0Var : arrayList) {
                    a0 a0VarE = b0Var.e(i19);
                    if (a0VarE != null) {
                        this.f141274i = i19;
                        h3 h3Var = this.f141269d;
                        d(h3Var, pBuffer, i16, i17);
                        h3Var.f141193c = i18;
                        h3Var.f141192b = i19;
                        Bitmap bitmap = h3Var.f141194d;
                        if (bitmap != null) {
                            zs4.b.g(new j3(b0Var, a0VarE, userName, bitmap, i18));
                        }
                    }
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:281:0x035c  */
    /* JADX WARN: Removed duplicated region for block: B:284:0x0361  */
    /* JADX WARN: Removed duplicated region for block: B:285:0x036a  */
    /* JADX WARN: Removed duplicated region for block: B:319:0x03fc  */
    /* JADX WARN: Removed duplicated region for block: B:332:0x0288 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v11, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r1v31 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void b(java.lang.String r25, byte[] r26, int r27, int r28, int r29, int r30) {
        /*
            Method dump skipped, instructions count: 1060
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.multitalk.model.p3.b(java.lang.String, byte[], int, int, int, int):void");
    }

    public void c(String userName, int[] pBuffer, int i16, int i17, int i18, int i19) {
        h3 h3Var;
        kotlin.jvm.internal.o.g(userName, "userName");
        kotlin.jvm.internal.o.g(pBuffer, "pBuffer");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = this.f141266a;
        if (arrayList2 != null) {
            Iterator it = arrayList2.iterator();
            while (it.hasNext()) {
                b0 b0Var = (b0) it.next();
                if (this.f141267b == 1 && kotlin.jvm.internal.o.b(userName, this.f141268c)) {
                    a0 a0VarA = b0.a(b0Var, 0, 1, null);
                    if (a0VarA != null) {
                        arrayList.add(a0VarA);
                    }
                } else {
                    a0 a0VarC = b0Var.c(userName);
                    if (a0VarC != null) {
                        arrayList.add(a0VarC);
                    }
                }
            }
        }
        ArrayList<a0> arrayList3 = arrayList.isEmpty() ^ true ? arrayList : null;
        if (arrayList3 != null) {
            for (a0 a0Var : arrayList3) {
                if (this.f141267b == 1 && kotlin.jvm.internal.o.b(a0Var.getF141535m(), this.f141268c)) {
                    h3Var = this.f141269d;
                } else {
                    ConcurrentHashMap concurrentHashMap = this.f141270e;
                    if (concurrentHashMap.get(a0Var.getF141535m()) == null) {
                        h3 h3Var2 = new h3(a0Var.getF141535m(), 0, 0, null, 14, null);
                        concurrentHashMap.put(a0Var.getF141535m(), h3Var2);
                        h3Var = h3Var2;
                    } else {
                        h3Var = (h3) concurrentHashMap.get(a0Var.getF141535m());
                    }
                }
                if (h3Var != null) {
                    d(h3Var, pBuffer, i16, i17);
                    h3Var.f141193c = i18;
                    h3Var.f141192b = i19;
                    Bitmap bitmap = h3Var.f141194d;
                    if (bitmap != null) {
                        zs4.b.g(new o3(arrayList3, userName, bitmap, i19, i18));
                    }
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x0021 A[Catch: all -> 0x00cc, TryCatch #1 {, blocks: (B:30:0x0009, B:32:0x000d, B:34:0x0016, B:37:0x008b, B:40:0x009b, B:42:0x009f, B:36:0x0021), top: B:50:0x0009, inners: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final synchronized void d(com.tencent.mm.plugin.multitalk.model.h3 r20, int[] r21, int r22, int r23) {
        /*
            r19 = this;
            r0 = r20
            r8 = r22
            r9 = r23
            java.lang.String r10 = "error happened in set pixel while w is "
            monitor-enter(r19)
            android.graphics.Bitmap r1 = r0.f141194d     // Catch: java.lang.Throwable -> Lcc
            if (r1 == 0) goto L21
            kotlin.jvm.internal.o.d(r1)     // Catch: java.lang.Throwable -> Lcc
            int r1 = r1.getWidth()     // Catch: java.lang.Throwable -> Lcc
            if (r1 != r8) goto L21
            android.graphics.Bitmap r1 = r0.f141194d     // Catch: java.lang.Throwable -> Lcc
            kotlin.jvm.internal.o.d(r1)     // Catch: java.lang.Throwable -> Lcc
            int r1 = r1.getHeight()     // Catch: java.lang.Throwable -> Lcc
            if (r1 == r9) goto L8b
        L21:
            android.graphics.Bitmap$Config r1 = android.graphics.Bitmap.Config.ARGB_8888     // Catch: java.lang.Throwable -> Lcc
            java.util.ArrayList r2 = new java.util.ArrayList     // Catch: java.lang.Throwable -> Lcc
            r2.<init>()     // Catch: java.lang.Throwable -> Lcc
            r2.add(r1)     // Catch: java.lang.Throwable -> Lcc
            java.lang.ThreadLocal r1 = je0.c.f279565a     // Catch: java.lang.Throwable -> Lcc
            java.lang.Integer r1 = java.lang.Integer.valueOf(r23)     // Catch: java.lang.Throwable -> Lcc
            r2.add(r1)     // Catch: java.lang.Throwable -> Lcc
            java.lang.Integer r1 = java.lang.Integer.valueOf(r22)     // Catch: java.lang.Throwable -> Lcc
            r2.add(r1)     // Catch: java.lang.Throwable -> Lcc
            java.lang.Object r1 = new java.lang.Object     // Catch: java.lang.Throwable -> Lcc
            r1.<init>()     // Catch: java.lang.Throwable -> Lcc
            java.util.Collections.reverse(r2)     // Catch: java.lang.Throwable -> Lcc
            java.lang.Object[] r12 = r2.toArray()     // Catch: java.lang.Throwable -> Lcc
            java.lang.String r13 = "com/tencent/mm/plugin/multitalk/model/VideoDisplayDataMuxer"
            java.lang.String r14 = "refreshBitmap"
            java.lang.String r15 = "(Lcom/tencent/mm/plugin/multitalk/model/VideoDisplayDataMuxer$BitmapHolder;[III)V"
            java.lang.String r16 = "android/graphics/Bitmap_EXEC_"
            java.lang.String r17 = "createBitmap"
            java.lang.String r18 = "(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;"
            r11 = r1
            ie0.a.d(r11, r12, r13, r14, r15, r16, r17, r18)     // Catch: java.lang.Throwable -> Lcc
            r3 = 0
            java.lang.Object r3 = r2.get(r3)     // Catch: java.lang.Throwable -> Lcc
            java.lang.Integer r3 = (java.lang.Integer) r3     // Catch: java.lang.Throwable -> Lcc
            int r3 = r3.intValue()     // Catch: java.lang.Throwable -> Lcc
            r4 = 1
            java.lang.Object r4 = r2.get(r4)     // Catch: java.lang.Throwable -> Lcc
            java.lang.Integer r4 = (java.lang.Integer) r4     // Catch: java.lang.Throwable -> Lcc
            int r4 = r4.intValue()     // Catch: java.lang.Throwable -> Lcc
            r5 = 2
            java.lang.Object r2 = r2.get(r5)     // Catch: java.lang.Throwable -> Lcc
            android.graphics.Bitmap$Config r2 = (android.graphics.Bitmap.Config) r2     // Catch: java.lang.Throwable -> Lcc
            android.graphics.Bitmap r2 = android.graphics.Bitmap.createBitmap(r3, r4, r2)     // Catch: java.lang.Throwable -> Lcc
            java.lang.String r13 = "com/tencent/mm/plugin/multitalk/model/VideoDisplayDataMuxer"
            java.lang.String r14 = "refreshBitmap"
            java.lang.String r15 = "(Lcom/tencent/mm/plugin/multitalk/model/VideoDisplayDataMuxer$BitmapHolder;[III)V"
            java.lang.String r16 = "android/graphics/Bitmap_EXEC_"
            java.lang.String r17 = "createBitmap"
            java.lang.String r18 = "(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;"
            r11 = r1
            r12 = r2
            ie0.a.e(r11, r12, r13, r14, r15, r16, r17, r18)     // Catch: java.lang.Throwable -> Lcc
            r0.f141194d = r2     // Catch: java.lang.Throwable -> Lcc
        L8b:
            android.graphics.Bitmap r11 = r0.f141194d     // Catch: java.lang.Throwable -> Lcc
            if (r11 == 0) goto Lca
            r2 = 0
            r4 = 0
            r5 = 0
            r0 = r11
            r1 = r21
            r3 = r22
            r6 = r22
            r7 = r23
            r0.setPixels(r1, r2, r3, r4, r5, r6, r7)     // Catch: java.lang.Exception -> L9f java.lang.Throwable -> Lcc
            goto Lca
        L9f:
            java.lang.String r0 = "VideoDisplayDataMuxer"
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> Lcc
            r1.<init>(r10)     // Catch: java.lang.Throwable -> Lcc
            r1.append(r8)     // Catch: java.lang.Throwable -> Lcc
            java.lang.String r2 = " and h is "
            r1.append(r2)     // Catch: java.lang.Throwable -> Lcc
            r1.append(r9)     // Catch: java.lang.Throwable -> Lcc
            java.lang.String r2 = " and bitmap bound is "
            r1.append(r2)     // Catch: java.lang.Throwable -> Lcc
            int r2 = r11.getWidth()     // Catch: java.lang.Throwable -> Lcc
            int r3 = r11.getHeight()     // Catch: java.lang.Throwable -> Lcc
            int r2 = r2 * r3
            r1.append(r2)     // Catch: java.lang.Throwable -> Lcc
            java.lang.String r1 = r1.toString()     // Catch: java.lang.Throwable -> Lcc
            r2 = 0
            com.tencent.mm.sdk.platformtools.m2.e(r0, r1, r2)     // Catch: java.lang.Throwable -> Lcc
        Lca:
            monitor-exit(r19)
            return
        Lcc:
            r0 = move-exception
            monitor-exit(r19)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.multitalk.model.p3.d(com.tencent.mm.plugin.multitalk.model.h3, int[], int, int):void");
    }

    public final void e(b0 targetContainer) {
        kotlin.jvm.internal.o.g(targetContainer, "targetContainer");
        ArrayList arrayList = this.f141266a;
        boolean z16 = false;
        if (arrayList != null && arrayList.contains(targetContainer)) {
            z16 = true;
        }
        if (z16) {
            return;
        }
        if (this.f141266a == null) {
            this.f141266a = new ArrayList();
        }
        ArrayList arrayList2 = this.f141266a;
        if (arrayList2 != null) {
            arrayList2.add(targetContainer);
        }
    }

    public final boolean f(String str) {
        return this.f141267b == 2 && kotlin.jvm.internal.o.b(str, this.f141268c);
    }

    public final void g(int i16, String largeHostName) {
        kotlin.jvm.internal.o.g(largeHostName, "largeHostName");
        com.tencent.mm.sdk.platformtools.m2.o("VideoDisplayDataMuxer", "setLargeTargetState " + i16, new Object[0]);
        this.f141267b = i16;
        this.f141268c = largeHostName;
    }

    public final void h(b0 targetContainer) {
        kotlin.jvm.internal.o.g(targetContainer, "targetContainer");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = this.f141266a;
        if (arrayList2 != null) {
            Iterator it = arrayList2.iterator();
            while (it.hasNext()) {
                b0 b0Var = (b0) it.next();
                if (!kotlin.jvm.internal.o.b(b0Var, targetContainer)) {
                    arrayList.add(b0Var);
                }
            }
        }
        this.f141266a = arrayList;
    }
}
