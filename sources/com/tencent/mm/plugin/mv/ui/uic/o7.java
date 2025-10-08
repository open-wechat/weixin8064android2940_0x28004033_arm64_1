package com.tencent.mm.plugin.mv.ui.uic;

import com.tencent.mm.ui.v9;
import wq4.i72;

/* loaded from: classes9.dex */
public final class o7 implements v9 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ xa3.u f142531d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ q7 f142532e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ i72 f142533f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f142534g;

    public o7(xa3.u uVar, q7 q7Var, i72 i72Var, int i16) {
        this.f142531d = uVar;
        this.f142532e = q7Var;
        this.f142533f = i72Var;
        this.f142534g = i16;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0027  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0038  */
    @Override // com.tencent.mm.ui.qc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void mmOnActivityResult(int r12, int r13, android.content.Intent r14) {
        /*
            r11 = this;
            r0 = 1
            if (r12 != r0) goto Lb4
            r12 = -1
            if (r13 != r12) goto Lb4
            java.lang.String r12 = "musicMv"
            xa3.u r13 = r11.f142531d
            kotlin.jvm.internal.o.g(r13, r12)
            com.tencent.mm.protocal.protobuf.FinderObject r12 = r13.f421980q
            r1 = 0
            r2 = 0
            r3 = 0
            if (r12 == 0) goto L27
            long r5 = r12.getId()
            int r5 = (r5 > r3 ? 1 : (r5 == r3 ? 0 : -1))
            if (r5 == 0) goto L20
            r5 = r0
            goto L21
        L20:
            r5 = r2
        L21:
            if (r5 == 0) goto L24
            goto L25
        L24:
            r12 = r1
        L25:
            if (r12 != 0) goto L39
        L27:
            com.tencent.mm.protocal.protobuf.FinderObject r12 = r13.f421983t
            if (r12 == 0) goto L38
            long r5 = r12.getId()
            int r13 = (r5 > r3 ? 1 : (r5 == r3 ? 0 : -1))
            if (r13 == 0) goto L34
            goto L35
        L34:
            r0 = r2
        L35:
            if (r0 == 0) goto L38
            goto L39
        L38:
            r12 = r1
        L39:
            if (r12 == 0) goto Lb4
            wq4.i72 r5 = r11.f142533f
            xa3.u r6 = r11.f142531d
            int r10 = r11.f142534g
            java.util.LinkedList r13 = new java.util.LinkedList
            r13.<init>()
            android.util.Pair r0 = new android.util.Pair
            long r3 = r12.getId()
            java.lang.String r3 = ah0.v.t(r3)
            java.lang.String r4 = r12.getObjectNonceId()
            java.lang.String r7 = ""
            if (r4 != 0) goto L59
            r4 = r7
        L59:
            r0.<init>(r3, r4)
            r13.add(r0)
            java.lang.Class<pp2.i9> r0 = pp2.i9.class
            bv4.m r0 = bv4.n0.c(r0)
            pp2.i9 r0 = (pp2.i9) r0
            dz0.a8 r0 = (dz0.a8) r0
            r0.Ra(r13, r2)
            java.lang.StringBuilder r13 = new java.lang.StringBuilder
            java.lang.String r0 = "share mv success "
            r13.<init>(r0)
            long r2 = r12.getId()
            java.lang.String r0 = ah0.v.t(r2)
            r13.append(r0)
            r0 = 32
            r13.append(r0)
            java.lang.String r12 = r12.getObjectNonceId()
            if (r12 != 0) goto L8b
            goto L8c
        L8b:
            r7 = r12
        L8c:
            r13.append(r7)
            java.lang.String r12 = r13.toString()
            java.lang.String r13 = "MicroMsg.Mv.MusicMvShareUIC"
            com.tencent.mm.sdk.platformtools.m2.j(r13, r12, r1)
            java.lang.String r12 = "SendMsgUsernames"
            java.util.ArrayList r12 = r14.getStringArrayListExtra(r12)
            java.lang.String r13 = ";"
            java.lang.String r9 = com.tencent.mm.sdk.platformtools.x8.c1(r12, r13)
            xa3.j0 r3 = xa3.j0.f421921a
            com.tencent.mm.plugin.mv.ui.uic.q7 r12 = r11.f142532e
            android.app.Activity r4 = r12.getContext()
            r7 = 2
            r8 = 2
            kotlin.jvm.internal.o.d(r9)
            r3.m(r4, r5, r6, r7, r8, r9, r10)
        Lb4:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.mv.ui.uic.o7.mmOnActivityResult(int, int, android.content.Intent):void");
    }
}
