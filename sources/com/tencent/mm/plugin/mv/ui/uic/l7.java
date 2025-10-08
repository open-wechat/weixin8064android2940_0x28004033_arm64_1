package com.tencent.mm.plugin.mv.ui.uic;

import com.tencent.mm.ui.v9;
import wq4.i72;

/* loaded from: classes9.dex */
public final class l7 implements v9 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ xa3.u f142465d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ q7 f142466e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f142467f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ i72 f142468g;

    public l7(xa3.u uVar, q7 q7Var, String str, i72 i72Var) {
        this.f142465d = uVar;
        this.f142466e = q7Var;
        this.f142467f = str;
        this.f142468g = i72Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x002d  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x003e  */
    @Override // com.tencent.mm.ui.qc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void mmOnActivityResult(int r18, int r19, android.content.Intent r20) {
        /*
            r17 = this;
            r0 = r17
            r1 = 1
            r2 = r18
            if (r2 != r1) goto Le4
            r2 = -1
            r3 = r19
            if (r3 != r2) goto Le4
            java.lang.String r2 = "musicMv"
            xa3.u r3 = r0.f142465d
            kotlin.jvm.internal.o.g(r3, r2)
            com.tencent.mm.protocal.protobuf.FinderObject r2 = r3.f421980q
            r4 = 0
            r5 = 0
            r6 = 0
            if (r2 == 0) goto L2d
            long r8 = r2.getId()
            int r8 = (r8 > r6 ? 1 : (r8 == r6 ? 0 : -1))
            if (r8 == 0) goto L26
            r8 = r1
            goto L27
        L26:
            r8 = r5
        L27:
            if (r8 == 0) goto L2a
            goto L2b
        L2a:
            r2 = r4
        L2b:
            if (r2 != 0) goto L3f
        L2d:
            com.tencent.mm.protocal.protobuf.FinderObject r2 = r3.f421983t
            if (r2 == 0) goto L3e
            long r8 = r2.getId()
            int r3 = (r8 > r6 ? 1 : (r8 == r6 ? 0 : -1))
            if (r3 == 0) goto L3a
            goto L3b
        L3a:
            r1 = r5
        L3b:
            if (r1 == 0) goto L3e
            goto L3f
        L3e:
            r2 = r4
        L3f:
            if (r2 == 0) goto Le4
            wq4.i72 r8 = r0.f142468g
            xa3.u r9 = r0.f142465d
            java.util.LinkedList r1 = new java.util.LinkedList
            r1.<init>()
            android.util.Pair r3 = new android.util.Pair
            long r6 = r2.getId()
            java.lang.String r6 = ah0.v.t(r6)
            java.lang.String r7 = r2.getObjectNonceId()
            java.lang.String r10 = ""
            if (r7 != 0) goto L5d
            r7 = r10
        L5d:
            r3.<init>(r6, r7)
            r1.add(r3)
            java.lang.Class<pp2.i9> r3 = pp2.i9.class
            bv4.m r3 = bv4.n0.c(r3)
            pp2.i9 r3 = (pp2.i9) r3
            dz0.a8 r3 = (dz0.a8) r3
            r3.Ra(r1, r5)
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r3 = "share mv success "
            r1.<init>(r3)
            long r5 = r2.getId()
            java.lang.String r3 = ah0.v.t(r5)
            r1.append(r3)
            r3 = 32
            r1.append(r3)
            java.lang.String r2 = r2.getObjectNonceId()
            if (r2 != 0) goto L8f
            goto L90
        L8f:
            r10 = r2
        L90:
            r1.append(r10)
            java.lang.String r1 = r1.toString()
            java.lang.String r2 = "MicroMsg.Mv.MusicMvShareUIC"
            com.tencent.mm.sdk.platformtools.m2.j(r2, r1, r4)
            com.tencent.mm.plugin.mv.ui.uic.q7 r1 = r0.f142466e
            com.tencent.mm.plugin.mv.ui.uic.g8 r10 = r1.f142573d
            java.lang.String r2 = r0.f142467f
            if (r10 == 0) goto Lb8
            long r11 = java.lang.System.currentTimeMillis()
            java.lang.String r3 = "toUser"
            kotlin.jvm.internal.o.g(r2, r3)
            r13 = 3
            java.lang.String r14 = "2"
            r15 = 10
            r16 = r2
            r10.a(r11, r13, r14, r15, r16)
        Lb8:
            java.lang.String r3 = "SendMsgUsernames"
            r4 = r20
            java.util.ArrayList r3 = r4.getStringArrayListExtra(r3)
            java.lang.String r4 = ";"
            java.lang.String r12 = com.tencent.mm.sdk.platformtools.x8.c1(r3, r4)
            java.lang.Class<com.tencent.mm.plugin.messenger.foundation.PluginMessengerFoundation> r3 = com.tencent.mm.plugin.messenger.foundation.PluginMessengerFoundation.class
            bv4.m r3 = bv4.n0.c(r3)
            com.tencent.mm.plugin.messenger.foundation.PluginMessengerFoundation r3 = (com.tencent.mm.plugin.messenger.foundation.PluginMessengerFoundation) r3
            wu4.j r3 = r3.da()
            r3.g(r2)
            xa3.j0 r6 = xa3.j0.f421921a
            android.app.Activity r7 = r1.getContext()
            r10 = 2
            r11 = 2
            kotlin.jvm.internal.o.d(r12)
            r13 = 2
            r6.m(r7, r8, r9, r10, r11, r12, r13)
        Le4:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.mv.ui.uic.l7.mmOnActivityResult(int, int, android.content.Intent):void");
    }
}
