package ah1;

/* loaded from: classes14.dex */
public final class q implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ v f3449d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f3450e;

    public q(v vVar, long j16) {
        this.f3449d = vVar;
        this.f3450e = j16;
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x006f  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void run() {
        /*
            r8 = this;
            ah1.v r0 = r8.f3449d
            boolean r0 = r0.f3514i
            r1 = 0
            if (r0 != 0) goto L1f
            ah1.v r0 = r8.f3449d
            java.lang.String r0 = r0.f3506a
            java.lang.String r2 = "Not initiated, getRoamDiskInfoAsync return null"
            com.tencent.mm.sdk.platformtools.m2.s(r0, r2, r1)
            ah1.v r0 = r8.f3449d
            com.tencent.wechat.aff.affroam.w0 r0 = r0.f3513h
            if (r0 == 0) goto L1e
            long r1 = r8.f3450e
            com.tencent.wechat.aff.affroam.x r3 = com.tencent.wechat.aff.affroam.x.f202628i
            r4 = -1
            r0.o(r1, r4, r3)
        L1e:
            return
        L1f:
            hh1.l r0 = hh1.l.f261626a
            kh1.v r0 = kh1.v.f289500a
            java.util.List r0 = r0.b()
            ah1.v r2 = r8.f3449d
            boolean r3 = r0.isEmpty()
            r4 = 1
            r5 = 0
            if (r3 == 0) goto L33
        L31:
            r0 = r5
            goto L5a
        L33:
            java.util.Iterator r0 = r0.iterator()
        L37:
            boolean r3 = r0.hasNext()
            if (r3 == 0) goto L31
            java.lang.Object r3 = r0.next()
            ih1.d r3 = (ih1.d) r3
            java.lang.String r3 = r3.f270026f
            ih1.d r6 = r2.f3509d
            if (r6 == 0) goto L53
            java.lang.String r6 = r6.f270026f
            boolean r3 = kotlin.jvm.internal.o.b(r3, r6)
            if (r3 == 0) goto L37
            r0 = r4
            goto L5a
        L53:
            java.lang.String r0 = "unifyDevice"
            kotlin.jvm.internal.o.o(r0)
            throw r1
        L5a:
            java.lang.String r2 = "mUDiskChannel"
            if (r0 == 0) goto L6f
            ah1.v r3 = r8.f3449d
            kh1.g r3 = r3.f3508c
            if (r3 == 0) goto L6b
            boolean r3 = r3.d()
            if (r3 == 0) goto L6f
            goto L70
        L6b:
            kotlin.jvm.internal.o.o(r2)
            throw r1
        L6f:
            r4 = r5
        L70:
            ah1.v r3 = r8.f3449d
            java.lang.String r3 = r3.f3506a
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            java.lang.String r7 = "getAllUsbStorageVolumeFromSystem, isOnline = "
            r6.<init>(r7)
            r6.append(r0)
            java.lang.String r0 = ", isRootExist="
            r6.append(r0)
            r6.append(r4)
            java.lang.String r0 = r6.toString()
            com.tencent.mm.sdk.platformtools.m2.j(r3, r0, r1)
            if (r4 != 0) goto L9e
            ah1.v r0 = r8.f3449d
            com.tencent.wechat.aff.affroam.w0 r0 = r0.f3513h
            if (r0 == 0) goto L9d
            long r1 = r8.f3450e
            com.tencent.wechat.aff.affroam.x r3 = com.tencent.wechat.aff.affroam.x.f202628i
            r4 = -2
            r0.o(r1, r4, r3)
        L9d:
            return
        L9e:
            ah1.v r0 = r8.f3449d
            kh1.g r0 = r0.f3508c
            if (r0 == 0) goto Ld4
            com.tencent.wechat.aff.affroam.x r0 = r0.k()
            ah1.v r1 = r8.f3449d
            java.lang.String r1 = r1.f3506a
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "getRoamDiskInfoAsync taskId="
            r2.<init>(r3)
            long r3 = r8.f3450e
            r2.append(r3)
            java.lang.String r3 = " Done, info(%s)"
            r2.append(r3)
            java.lang.String r2 = r2.toString()
            java.lang.Object[] r3 = new java.lang.Object[]{r0}
            com.tencent.mm.sdk.platformtools.m2.j(r1, r2, r3)
            ah1.v r1 = r8.f3449d
            com.tencent.wechat.aff.affroam.w0 r1 = r1.f3513h
            if (r1 == 0) goto Ld3
            long r2 = r8.f3450e
            r1.o(r2, r5, r0)
        Ld3:
            return
        Ld4:
            kotlin.jvm.internal.o.o(r2)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: ah1.q.run():void");
    }
}
