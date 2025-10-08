package jr0;

/* loaded from: classes6.dex */
public final /* synthetic */ class t5 extends kotlin.jvm.internal.m implements di5.p {
    public t5(Object obj) {
        super(2, obj, z7.class, "onReceiveAudioFrame", "onReceiveAudioFrame([BI)V", 0);
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x00b0  */
    @Override // di5.p
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object invoke(java.lang.Object r13, java.lang.Object r14) {
        /*
            r12 = this;
            byte[] r13 = (byte[]) r13
            java.lang.Number r14 = (java.lang.Number) r14
            int r14 = r14.intValue()
            java.lang.String r0 = "p0"
            kotlin.jvm.internal.o.g(r13, r0)
            java.lang.Object r0 = r12.receiver
            jr0.z7 r0 = (jr0.z7) r0
            jr0.v r1 = r0.f283111s
            int r1 = r1.ordinal()
            if (r1 == 0) goto Lb0
            r2 = 1
            if (r1 == r2) goto Lb0
            switch(r1) {
                case 14: goto Lb0;
                case 15: goto Lb0;
                case 16: goto Lb0;
                default: goto L20;
            }
        L20:
            si3.s0 r1 = r0.f283100l1
            if (r1 != 0) goto L26
            goto Lb9
        L26:
            jr0.a8 r3 = r0.f283106p1
            r3.a(r14)
            jr0.a8 r3 = r0.f283106p1
            java.util.ArrayList r4 = r3.f282444a
            int r5 = r3.f282445b
            int r6 = r5 + 1
            r3.f282445b = r6
            int r3 = r4.size()
            int r5 = r5 % r3
            java.lang.Object r3 = r4.get(r5)
            java.lang.String r4 = "get(...)"
            kotlin.jvm.internal.o.f(r3, r4)
            r11 = r3
            java.nio.ByteBuffer r11 = (java.nio.ByteBuffer) r11
            r11.clear()
            r3 = 0
            r11.put(r13, r3, r14)
            r11.position(r3)
            si3.a r13 = r1.f356627a
            int r3 = r13.f356516b
            int r14 = r14 / r3
            int r9 = r14 / 2
            int r14 = r13.f356515a
            int r13 = r13.f356517c
            int r13 = r13 * r14
            int r13 = r13 * r3
            int r13 = r13 / 1000
            long r13 = (long) r14
            r3 = 1411200000(0x541d3400, double:6.972254394E-315)
            long r3 = r3 / r13
            com.tencent.maas.model.time.MJTime r13 = r0.f283108q1
            if (r13 != 0) goto L71
            long r13 = android.os.SystemClock.elapsedRealtimeNanos()
            com.tencent.maas.model.time.MJTime r13 = com.tencent.maas.model.time.MJTime.fromNanoseconds(r13)
            goto L7c
        L71:
            com.tencent.maas.model.time.MJTime r14 = new com.tencent.maas.model.time.MJTime
            long r5 = (long) r9
            long r5 = r5 * r3
            r14.<init>(r5)
            com.tencent.maas.model.time.MJTime r13 = r13.add(r14)
        L7c:
            r0.f283108q1 = r13
            com.tencent.maas.model.time.MJTimeRange r10 = new com.tencent.maas.model.time.MJTimeRange
            com.tencent.maas.model.time.MJTime r13 = r0.f283108q1
            si3.a r14 = r1.f356627a
            int r14 = r14.f356517c
            long r3 = (long) r14
            r5 = 1000000(0xf4240, double:4.940656E-318)
            long r3 = r3 * r5
            com.tencent.maas.model.time.MJTime r14 = com.tencent.maas.model.time.MJTime.fromNanoseconds(r3)
            r10.<init>(r13, r14)
            com.tencent.maas.camerafun.MJAudioFrame r13 = new com.tencent.maas.camerafun.MJAudioFrame
            qf.b r6 = qf.b.I16
            si3.a r14 = r1.f356627a
            int r7 = r14.f356515a
            int r14 = r14.f356516b
            if (r14 != r2) goto La1
            qf.a r14 = qf.a.Mono
            goto La3
        La1:
            qf.a r14 = qf.a.Stereo
        La3:
            r8 = r14
            r5 = r13
            r5.<init>(r6, r7, r8, r9, r10, r11)
            zj0.p0 r14 = r0.H
            if (r14 == 0) goto Lb9
            r14.C0(r13)
            goto Lb9
        Lb0:
            java.lang.String r13 = "MicroMsg.ShootComposingCorePlugin"
            java.lang.String r14 = "onReceiveAudioFrame >> isRelease"
            r0 = 0
            com.tencent.mm.sdk.platformtools.m2.e(r13, r14, r0)
        Lb9:
            oh5.f0 r13 = oh5.f0.f319900a
            return r13
        */
        throw new UnsupportedOperationException("Method not decompiled: jr0.t5.invoke(java.lang.Object, java.lang.Object):java.lang.Object");
    }
}
