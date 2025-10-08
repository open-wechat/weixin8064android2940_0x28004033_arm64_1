package ti1;

/* loaded from: classes11.dex */
public final class m0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ q0 f364716d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f364717e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ long f364718f;

    public m0(q0 q0Var, long j16, long j17) {
        this.f364716d = q0Var;
        this.f364717e = j16;
        this.f364718f = j17;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0084  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void run() throws java.lang.Throwable {
        /*
            r9 = this;
            ti1.q0 r0 = r9.f364716d
            r0.getClass()
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "voip-handle-"
            r1.<init>(r2)
            long r2 = r9.f364717e
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            com.tencent.mm.sdk.platformtools.r4 r4 = r0.fa()
            r5 = 0
            long r7 = r4.getLong(r1, r5)
            int r1 = (r7 > r5 ? 1 : (r7 == r5 ? 0 : -1))
            java.lang.String r4 = "MicroMsg.proc.LightPushServiceImpl"
            r5 = 0
            if (r1 > 0) goto L88
            com.tencent.mm.plugin.zero.api.ILightPushService$VoipInviteInfo r1 = new com.tencent.mm.plugin.zero.api.ILightPushService$VoipInviteInfo
            r1.<init>()
            r1.f178408e = r2
            long r6 = r9.f364718f
            r1.f178409f = r6
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            java.lang.String r7 = "voipInviteInspect store last voipInviteInfo: "
            r6.<init>(r7)
            long r7 = r1.f178408e
            r6.append(r7)
            java.lang.String r6 = r6.toString()
            com.tencent.mm.sdk.platformtools.m2.j(r4, r6, r5)
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r6 = "voip-invite-"
            r4.<init>(r6)
            r4.append(r2)
            java.lang.String r2 = r4.toString()
            com.tencent.mm.sdk.platformtools.r4 r0 = r0.fa()
            r3 = 0
            android.os.Parcel r4 = android.os.Parcel.obtain()     // Catch: java.lang.Throwable -> L6c java.lang.Exception -> L6e
            r1.writeToParcel(r4, r3)     // Catch: java.lang.Throwable -> L67 java.lang.Exception -> L6a
            byte[] r1 = r4.marshall()     // Catch: java.lang.Throwable -> L67 java.lang.Exception -> L6a
            r5 = r1
            goto L7b
        L67:
            r0 = move-exception
            r5 = r4
            goto L82
        L6a:
            r1 = move-exception
            goto L70
        L6c:
            r0 = move-exception
            goto L82
        L6e:
            r1 = move-exception
            r4 = r5
        L70:
            java.lang.String r6 = "MicroMsg.proc.ILightPushService"
            java.lang.String r7 = "encode err"
            java.lang.Object[] r3 = new java.lang.Object[r3]     // Catch: java.lang.Throwable -> L67
            com.tencent.mm.sdk.platformtools.m2.n(r6, r1, r7, r3)     // Catch: java.lang.Throwable -> L67
            if (r4 == 0) goto L7e
        L7b:
            r4.recycle()
        L7e:
            r0.D(r2, r5)
            goto La2
        L82:
            if (r5 == 0) goto L87
            r5.recycle()
        L87:
            throw r0
        L88:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "voipInviteInspect store skip: "
            r0.<init>(r1)
            r0.append(r2)
            java.lang.String r1 = ", handled at "
            r0.append(r1)
            r0.append(r7)
            java.lang.String r0 = r0.toString()
            com.tencent.mm.sdk.platformtools.m2.j(r4, r0, r5)
        La2:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: ti1.m0.run():void");
    }
}
