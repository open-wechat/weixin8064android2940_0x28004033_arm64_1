package com.tencent.mm.plugin.mv.ui.uic;

import com.tencent.mm.ui.v9;
import wq4.i72;

/* loaded from: classes9.dex */
public final class n7 implements v9 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ q7 f142517d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ xa3.u f142518e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ i72 f142519f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f142520g;

    public n7(q7 q7Var, xa3.u uVar, i72 i72Var, int i16) {
        this.f142517d = q7Var;
        this.f142518e = uVar;
        this.f142519f = i72Var;
        this.f142520g = i16;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0044  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0055  */
    @Override // com.tencent.mm.ui.qc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void mmOnActivityResult(int r11, int r12, android.content.Intent r13) {
        /*
            r10 = this;
            r13 = 2
            if (r13 != r11) goto Lc2
            r11 = -1
            if (r12 != r11) goto Lc2
            com.tencent.mm.plugin.mv.ui.uic.q7 r11 = r10.f142517d
            android.app.Activity r12 = r11.getContext()
            android.app.Activity r13 = r11.getContext()
            android.content.res.Resources r13 = r13.getResources()
            r0 = 2131776404(0x7f105394, float:1.918428E38)
            java.lang.String r13 = r13.getString(r0)
            r0 = 0
            android.widget.Toast r12 = co.a.makeText(r12, r13, r0)
            r12.show()
            java.lang.String r12 = "musicMv"
            xa3.u r13 = r10.f142518e
            kotlin.jvm.internal.o.g(r13, r12)
            com.tencent.mm.protocal.protobuf.FinderObject r12 = r13.f421980q
            r1 = 0
            r2 = 1
            r3 = 0
            if (r12 == 0) goto L44
            long r5 = r12.getId()
            int r5 = (r5 > r3 ? 1 : (r5 == r3 ? 0 : -1))
            if (r5 == 0) goto L3d
            r5 = r2
            goto L3e
        L3d:
            r5 = r0
        L3e:
            if (r5 == 0) goto L41
            goto L42
        L41:
            r12 = r1
        L42:
            if (r12 != 0) goto L56
        L44:
            com.tencent.mm.protocal.protobuf.FinderObject r12 = r13.f421983t
            if (r12 == 0) goto L55
            long r5 = r12.getId()
            int r13 = (r5 > r3 ? 1 : (r5 == r3 ? 0 : -1))
            if (r13 == 0) goto L51
            goto L52
        L51:
            r2 = r0
        L52:
            if (r2 == 0) goto L55
            goto L56
        L55:
            r12 = r1
        L56:
            if (r12 == 0) goto Lc2
            wq4.i72 r4 = r10.f142519f
            xa3.u r5 = r10.f142518e
            int r9 = r10.f142520g
            java.util.LinkedList r13 = new java.util.LinkedList
            r13.<init>()
            android.util.Pair r2 = new android.util.Pair
            long r6 = r12.getId()
            java.lang.String r3 = ah0.v.t(r6)
            java.lang.String r6 = r12.getObjectNonceId()
            java.lang.String r7 = ""
            if (r6 != 0) goto L76
            r6 = r7
        L76:
            r2.<init>(r3, r6)
            r13.add(r2)
            java.lang.Class<pp2.i9> r2 = pp2.i9.class
            bv4.m r2 = bv4.n0.c(r2)
            pp2.i9 r2 = (pp2.i9) r2
            dz0.a8 r2 = (dz0.a8) r2
            r2.Ra(r13, r0)
            java.lang.StringBuilder r13 = new java.lang.StringBuilder
            java.lang.String r0 = "share mv to sns success "
            r13.<init>(r0)
            long r2 = r12.getId()
            java.lang.String r0 = ah0.v.t(r2)
            r13.append(r0)
            r0 = 32
            r13.append(r0)
            java.lang.String r12 = r12.getObjectNonceId()
            if (r12 != 0) goto La8
            goto La9
        La8:
            r7 = r12
        La9:
            r13.append(r7)
            java.lang.String r12 = r13.toString()
            java.lang.String r13 = "MicroMsg.Mv.MusicMvShareUIC"
            com.tencent.mm.sdk.platformtools.m2.j(r13, r12, r1)
            xa3.j0 r2 = xa3.j0.f421921a
            android.app.Activity r3 = r11.getContext()
            r6 = 2
            r7 = 1
            java.lang.String r8 = ""
            r2.m(r3, r4, r5, r6, r7, r8, r9)
        Lc2:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.mv.ui.uic.n7.mmOnActivityResult(int, int, android.content.Intent):void");
    }
}
