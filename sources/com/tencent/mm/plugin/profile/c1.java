package com.tencent.mm.plugin.profile;

import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicInteger;
import wq4.t4;

/* loaded from: classes.dex */
public final class c1 implements pv0.g {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f144589a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ AtomicInteger f144590b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f144591c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ t4 f144592d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ CopyOnWriteArrayList f144593e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ di5.l f144594f;

    public c1(String str, AtomicInteger atomicInteger, String str2, t4 t4Var, CopyOnWriteArrayList copyOnWriteArrayList, di5.l lVar) {
        this.f144589a = str;
        this.f144590b = atomicInteger;
        this.f144591c = str2;
        this.f144592d = t4Var;
        this.f144593e = copyOnWriteArrayList;
        this.f144594f = lVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0066  */
    @Override // pv0.g
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void a(boolean r14, int r15) {
        /*
            r13 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "download "
            r0.<init>(r1)
            r0.append(r15)
            java.lang.String r15 = " at "
            r0.append(r15)
            java.lang.String r15 = r13.f144589a
            r0.append(r15)
            java.lang.String r15 = ", succeed: "
            r0.append(r15)
            r0.append(r14)
            java.lang.String r15 = ", downloading: "
            r0.append(r15)
            java.util.concurrent.atomic.AtomicInteger r15 = r13.f144590b
            int r1 = r15.get()
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            java.lang.String r1 = "MicroMsg.ProfileUtilsKt"
            r2 = 0
            com.tencent.mm.sdk.platformtools.m2.j(r1, r0, r2)
            java.util.concurrent.CopyOnWriteArrayList r0 = r13.f144593e
            if (r14 == 0) goto L69
            java.lang.String r5 = r13.f144591c
            if (r5 == 0) goto L63
            wq4.t4 r14 = r13.f144592d
            if (r14 != 0) goto L41
            goto L63
        L41:
            pv0.o r3 = pv0.o.h()
            if (r3 == 0) goto L4f
            java.lang.String r4 = r14.f410450d
            java.lang.String r3 = r3.e(r5, r4)
            r4 = r3
            goto L50
        L4f:
            r4 = r2
        L50:
            if (r4 != 0) goto L53
            goto L63
        L53:
            rf3.h r12 = new rf3.h
            java.lang.String r6 = r14.f410450d
            java.lang.String r7 = r14.f410451e
            r8 = 0
            r9 = 0
            r10 = 48
            r11 = 0
            r3 = r12
            r3.<init>(r4, r5, r6, r7, r8, r9, r10, r11)
            goto L64
        L63:
            r12 = r2
        L64:
            if (r12 == 0) goto L69
            r0.add(r12)
        L69:
            int r14 = r15.decrementAndGet()
            if (r14 > 0) goto L85
            java.lang.StringBuilder r14 = new java.lang.StringBuilder
            java.lang.String r15 = "onSuccess with download finished, "
            r14.<init>(r15)
            r14.append(r0)
            java.lang.String r14 = r14.toString()
            com.tencent.mm.sdk.platformtools.m2.j(r1, r14, r2)
            di5.l r14 = r13.f144594f
            r14.invoke(r0)
        L85:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.profile.c1.a(boolean, int):void");
    }
}
