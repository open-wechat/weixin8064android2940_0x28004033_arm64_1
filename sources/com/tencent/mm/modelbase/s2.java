package com.tencent.mm.modelbase;

/* loaded from: classes10.dex */
public class s2 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f66694d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f66695e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f66696f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f66697g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ byte[] f66698h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ String f66699i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ t2 f66700m;

    public s2(t2 t2Var, int i16, int i17, int i18, int i19, byte[] bArr, String str) {
        this.f66700m = t2Var;
        this.f66694d = i16;
        this.f66695e = i17;
        this.f66696f = i18;
        this.f66697g = i19;
        this.f66698h = bArr;
        this.f66699i = str;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x006f  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void run() {
        /*
            r17 = this;
            r0 = r17
            com.tencent.mm.modelbase.t2 r1 = r0.f66700m
            boolean r2 = r1.f66706g
            int r3 = r0.f66694d
            java.lang.String r4 = "MicroMsg.RemoteOnGYNetEnd"
            if (r2 == 0) goto L1a
            java.lang.Integer r1 = java.lang.Integer.valueOf(r3)
            java.lang.Object[] r1 = new java.lang.Object[]{r1}
            java.lang.String r2 = "netId:%d has been canceled"
            com.tencent.mm.sdk.platformtools.m2.s(r4, r2, r1)
            return
        L1a:
            r2 = 10016(0x2720, float:1.4035E-41)
            int r5 = yy0.o1.f440467q
            if (r2 != r5) goto L6f
            java.lang.String r2 = yy0.o1.f440469s
            boolean r2 = com.tencent.mm.sdk.platformtools.x8.K0(r2)
            if (r2 != 0) goto L6f
            java.lang.String r2 = yy0.o1.f440469s
            java.lang.Object[] r2 = new java.lang.Object[]{r2}
            java.lang.String r5 = "onGYNetEnd DK TEST SET : %s "
            com.tencent.mm.sdk.platformtools.m2.j(r4, r5, r2)
            java.lang.String r2 = yy0.o1.f440469s
            java.lang.String r5 = ","
            java.lang.String[] r2 = r2.split(r5)
            if (r2 == 0) goto L6f
            int r5 = r2.length
            r6 = 3
            if (r5 != r6) goto L6f
            r5 = 0
            r6 = r2[r5]
            r7 = -1
            int r6 = com.tencent.mm.sdk.platformtools.x8.O(r6, r7)
            com.tencent.mm.modelbase.n1 r7 = r1.f66707h
            int r7 = r7.getType()
            if (r6 != r7) goto L6f
            r6 = 1
            r6 = r2[r6]
            int r6 = com.tencent.mm.sdk.platformtools.x8.O(r6, r5)
            r7 = 2
            r2 = r2[r7]
            int r2 = com.tencent.mm.sdk.platformtools.x8.O(r2, r5)
            r5 = 999(0x3e7, float:1.4E-42)
            if (r6 != r5) goto L73
            java.lang.String r1 = yy0.o1.f440469s
            java.lang.Object[] r1 = new java.lang.Object[]{r1}
            java.lang.String r2 = "onGYNetEnd DK TEST SET syncservice : %s  NOT  CALLBACK !!!"
            com.tencent.mm.sdk.platformtools.m2.s(r4, r2, r1)
            return
        L6f:
            int r6 = r0.f66695e
            int r2 = r0.f66696f
        L73:
            r10 = r2
            r9 = r6
            java.lang.Integer r11 = java.lang.Integer.valueOf(r3)
            int r2 = r0.f66697g
            java.lang.Integer r12 = java.lang.Integer.valueOf(r2)
            java.lang.Integer r13 = java.lang.Integer.valueOf(r9)
            java.lang.Integer r14 = java.lang.Integer.valueOf(r10)
            boolean r2 = r1.f66706g
            java.lang.Boolean r15 = java.lang.Boolean.valueOf(r2)
            com.tencent.mm.modelbase.n1 r2 = r1.f66707h
            int r2 = r2.hashCode()
            java.lang.Integer r16 = java.lang.Integer.valueOf(r2)
            java.lang.Object[] r2 = new java.lang.Object[]{r11, r12, r13, r14, r15, r16}
            java.lang.String r3 = "onGYNetEnd after post to worker netId:%d, sceneType:%s errType:%d, errCode:%d, isCancel:%b, hashcode:%d"
            com.tencent.mm.sdk.platformtools.m2.j(r4, r3, r2)
            byte[] r2 = r0.f66698h
            boolean r2 = com.tencent.mm.modelbase.t2.c(r1, r2)
            if (r2 != 0) goto Lb5
            com.tencent.mm.network.l0 r7 = r1.f66704e
            int r8 = r0.f66694d
            java.lang.String r11 = r0.f66699i
            com.tencent.mm.network.v0 r12 = r1.f66703d
            byte[] r13 = r0.f66698h
            r7.onGYNetEnd(r8, r9, r10, r11, r12, r13)
        Lb5:
            com.tencent.mm.modelbase.n1 r2 = r1.f66707h
            boolean r2 = r2.needCheckCallback()
            if (r2 == 0) goto Lde
            com.tencent.mm.modelbase.n1 r2 = r1.f66707h
            boolean r2 = r2.hasCallBackToQueue()
            if (r2 != 0) goto Lde
            com.tencent.mm.modelbase.n1 r1 = r1.f66707h
            int r1 = r1.getType()
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            java.lang.Object[] r1 = new java.lang.Object[]{r1}
            java.lang.String r2 = "the netscene hasn't call callback to onSceneEnd, type:%d"
            com.tencent.mm.sdk.platformtools.m2.e(r4, r2, r1)
            com.tencent.mm.sdk.platformtools.m2.b()
            java.lang.String r1 = com.tencent.mm.sdk.platformtools.z.f182616a
        Lde:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.modelbase.s2.run():void");
    }
}
