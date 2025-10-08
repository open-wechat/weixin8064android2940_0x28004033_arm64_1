package bw;

/* loaded from: classes.dex */
public final class q implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ d0 f18521d;

    public q(d0 d0Var) {
        this.f18521d = d0Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x00b3 A[Catch: all -> 0x00e4, TryCatch #0 {all -> 0x00e4, blocks: (B:8:0x003b, B:10:0x0046, B:11:0x004d, B:13:0x0069, B:14:0x0081, B:16:0x0088, B:18:0x00a5, B:25:0x00dd, B:24:0x00b3, B:26:0x00e0), top: B:31:0x003b }] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void run() {
        /*
            r16 = this;
            java.lang.String r1 = "MicroMsg.ChatBotRoutineService"
            java.lang.String r0 = "start updateChatBotFromServer!"
            r2 = 0
            com.tencent.mm.sdk.platformtools.m2.j(r1, r0, r2)
            r3 = r16
            bw.d0 r0 = r3.f18521d
            r0.getClass()
            java.lang.String r0 = "SP_CHAT_BOT_AUTO_GET_CONTACT"
            java.lang.String r4 = "skip due to time limit, pre:"
            java.lang.Class<iw1.e0> r5 = iw1.e0.class
            bv4.m r5 = bv4.n0.c(r5)
            iw1.e0 r5 = (iw1.e0) r5
            iw1.c0 r6 = iw1.c0.clicfg_update_chatbot_username_list_android
            oy1.e r5 = (oy1.e) r5
            java.lang.String r7 = ""
            r8 = 1
            java.lang.String r5 = r5.Fa(r6, r7, r8)
            kotlin.jvm.internal.o.d(r5)
            int r6 = r5.length()
            if (r6 != 0) goto L31
            r6 = r8
            goto L32
        L31:
            r6 = 0
        L32:
            if (r6 == 0) goto L3b
            java.lang.String r0 = "skip due to usernameListJsonStr is empty"
            com.tencent.mm.sdk.platformtools.m2.j(r1, r0, r2)
            goto Leb
        L3b:
            org.json.JSONArray r6 = new org.json.JSONArray     // Catch: java.lang.Throwable -> Le4
            r6.<init>(r5)     // Catch: java.lang.Throwable -> Le4
            int r5 = r6.length()     // Catch: java.lang.Throwable -> Le4
            if (r5 > 0) goto L4d
            java.lang.String r0 = "skip due to updateUsernameList is empty"
            com.tencent.mm.sdk.platformtools.m2.j(r1, r0, r2)     // Catch: java.lang.Throwable -> Le4
            goto Leb
        L4d:
            java.lang.String r5 = com.tencent.mm.sdk.platformtools.a3.e()     // Catch: java.lang.Throwable -> Le4
            com.tencent.mm.sdk.platformtools.r4 r5 = com.tencent.mm.sdk.platformtools.r4.H(r5)     // Catch: java.lang.Throwable -> Le4
            long r10 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Throwable -> Le4
            r12 = 0
            long r12 = r5.getLong(r0, r12)     // Catch: java.lang.Throwable -> Le4
            long r14 = r10 - r12
            r9 = 86400000(0x5265c00, float:7.82218E-36)
            long r8 = (long) r9     // Catch: java.lang.Throwable -> Le4
            int r8 = (r14 > r8 ? 1 : (r14 == r8 ? 0 : -1))
            if (r8 >= 0) goto L81
            java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> Le4
            r0.<init>(r4)     // Catch: java.lang.Throwable -> Le4
            r0.append(r12)     // Catch: java.lang.Throwable -> Le4
            java.lang.String r4 = ", now:"
            r0.append(r4)     // Catch: java.lang.Throwable -> Le4
            r0.append(r10)     // Catch: java.lang.Throwable -> Le4
            java.lang.String r0 = r0.toString()     // Catch: java.lang.Throwable -> Le4
            com.tencent.mm.sdk.platformtools.m2.j(r1, r0, r2)     // Catch: java.lang.Throwable -> Le4
            goto Leb
        L81:
            int r4 = r6.length()     // Catch: java.lang.Throwable -> Le4
            r8 = 0
        L86:
            if (r8 >= r4) goto Le0
            java.lang.String r9 = r6.getString(r8)     // Catch: java.lang.Throwable -> Le4
            java.lang.Class<r53.i3> r12 = r53.i3.class
            wg0.a r12 = rg0.j1.s(r12)     // Catch: java.lang.Throwable -> Le4
            r53.i3 r12 = (r53.i3) r12     // Catch: java.lang.Throwable -> Le4
            com.tencent.mm.plugin.messenger.foundation.u1 r12 = (com.tencent.mm.plugin.messenger.foundation.u1) r12     // Catch: java.lang.Throwable -> Le4
            com.tencent.mm.storage.o3 r12 = r12.fa()     // Catch: java.lang.Throwable -> Le4
            r13 = 1
            com.tencent.mm.storage.d3 r12 = r12.n(r9, r13)     // Catch: java.lang.Throwable -> Le4
            boolean r14 = r12.u2()     // Catch: java.lang.Throwable -> Le4
            if (r14 != 0) goto Lb3
            int r12 = r12.getType()     // Catch: java.lang.Throwable -> Le4
            r12 = r12 & 2
            if (r12 == 0) goto Laf
            r12 = r13
            goto Lb0
        Laf:
            r12 = 0
        Lb0:
            if (r12 != 0) goto Lb3
            goto Ldd
        Lb3:
            java.lang.StringBuilder r12 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> Le4
            r12.<init>()     // Catch: java.lang.Throwable -> Le4
            java.lang.String r14 = "try to get contact for:"
            r12.append(r14)     // Catch: java.lang.Throwable -> Le4
            r12.append(r9)     // Catch: java.lang.Throwable -> Le4
            java.lang.String r12 = r12.toString()     // Catch: java.lang.Throwable -> Le4
            com.tencent.mm.sdk.platformtools.m2.j(r1, r12, r2)     // Catch: java.lang.Throwable -> Le4
            java.lang.Class<vr.z1> r12 = vr.z1.class
            bv4.m r12 = bv4.n0.c(r12)     // Catch: java.lang.Throwable -> Le4
            vr.z1 r12 = (vr.z1) r12     // Catch: java.lang.Throwable -> Le4
            su0.p r12 = (su0.p) r12     // Catch: java.lang.Throwable -> Le4
            nt0.z7 r12 = r12.aa()     // Catch: java.lang.Throwable -> Le4
            bw.c0 r14 = bw.c0.f18457a     // Catch: java.lang.Throwable -> Le4
            nt0.w6 r12 = (nt0.w6) r12     // Catch: java.lang.Throwable -> Le4
            r12.a(r9, r2, r14)     // Catch: java.lang.Throwable -> Le4
        Ldd:
            int r8 = r8 + 1
            goto L86
        Le0:
            r5.putLong(r0, r10)     // Catch: java.lang.Throwable -> Le4
            goto Leb
        Le4:
            r0 = move-exception
            r2 = 0
            java.lang.Object[] r2 = new java.lang.Object[r2]
            com.tencent.mm.sdk.platformtools.m2.n(r1, r0, r7, r2)
        Leb:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: bw.q.run():void");
    }
}
