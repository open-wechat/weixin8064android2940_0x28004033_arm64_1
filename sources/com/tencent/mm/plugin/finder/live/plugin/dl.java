package com.tencent.mm.plugin.finder.live.plugin;

/* loaded from: classes3.dex */
public final class dl implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ ll f106394d;

    /* renamed from: e */
    public final /* synthetic */ z52.h f106395e;

    /* renamed from: f */
    public final /* synthetic */ kotlin.jvm.internal.h0 f106396f;

    /* renamed from: g */
    public final /* synthetic */ String f106397g;

    public dl(ll llVar, z52.h hVar, kotlin.jvm.internal.h0 h0Var, String str) {
        this.f106394d = llVar;
        this.f106395e = hVar;
        this.f106396f = h0Var;
        this.f106397g = str;
    }

    /* JADX WARN: Removed duplicated region for block: B:54:0x0044  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x004a  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void run() {
        /*
            r15 = this;
            com.tencent.mm.plugin.finder.live.plugin.ll r0 = r15.f106394d
            com.tencent.mm.view.MMPAGView r1 = r0.f107352p
            r2 = 3
            r1.setScaleMode(r2)
            com.tencent.mm.view.MMPAGView r1 = r0.f107352p
            r3 = 0
            r1.setRepeatCount(r3)
            z52.h r1 = r15.f106395e
            boolean r4 = r1.d1()
            java.lang.String r5 = ""
            r6 = 0
            kotlin.jvm.internal.h0 r7 = r15.f106396f
            if (r4 == 0) goto L4d
            wq4.r56 r4 = r1.field_switchSkinInfo
            r8 = 1
            if (r4 == 0) goto L29
            r9 = 4
            boolean r4 = r4.getBoolean(r9)
            if (r4 != r8) goto L29
            r4 = r8
            goto L2a
        L29:
            r4 = r3
        L2a:
            if (r4 == 0) goto L4d
            wq4.r56 r1 = r1.field_switchSkinInfo
            if (r1 == 0) goto L4a
            r4 = 5
            java.lang.String r4 = r1.getString(r4)
            if (r4 == 0) goto L44
            int r9 = r4.length()
            if (r9 <= 0) goto L3e
            r3 = r8
        L3e:
            if (r3 == 0) goto L41
            goto L42
        L41:
            r4 = r6
        L42:
            if (r4 != 0) goto L48
        L44:
            java.lang.String r4 = r1.getString(r2)
        L48:
            if (r4 != 0) goto L4b
        L4a:
            r4 = r5
        L4b:
            r7.f292782d = r4
        L4d:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "customText:"
            r1.<init>(r2)
            java.lang.Object r2 = r7.f292782d
            java.lang.String r2 = (java.lang.String) r2
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            java.lang.String r2 = "Finder.FinderLiveGiftPlayPlugin"
            com.tencent.mm.sdk.platformtools.m2.j(r2, r1, r6)
            pe2.d r1 = pe2.d.f326752a
            yi.j r8 = r1.c()
            java.lang.String r1 = r15.f106397g
            if (r1 != 0) goto L70
            r9 = r5
            goto L71
        L70:
            r9 = r1
        L71:
            com.tencent.mm.view.MMPAGView r10 = r0.f107352p
            java.lang.Object r3 = r7.f292782d
            r11 = r3
            java.lang.String r11 = (java.lang.String) r11
            r12 = 0
            r13 = 8
            r14 = 0
            yi.j.c(r8, r9, r10, r11, r12, r13, r14)
            com.tencent.mm.plugin.finder.live.plugin.ll.s1(r0)
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r4 = "playGiftAnimation launch timer by "
            r3.<init>(r4)
            com.tencent.mm.view.MMPAGView r0 = r0.f107352p
            long r4 = r0.c()
            r7 = 1000(0x3e8, double:4.94E-321)
            long r4 = r4 / r7
            r3.append(r4)
            java.lang.String r0 = ", pagPath:"
            r3.append(r0)
            r3.append(r1)
            java.lang.String r0 = r3.toString()
            com.tencent.mm.sdk.platformtools.m2.j(r2, r0, r6)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.live.plugin.dl.run():void");
    }
}
