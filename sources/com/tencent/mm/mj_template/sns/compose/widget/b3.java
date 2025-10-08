package com.tencent.mm.mj_template.sns.compose.widget;

/* loaded from: classes6.dex */
public final class b3 extends kotlin.jvm.internal.q implements di5.r {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ androidx.paging.compose.e f65754d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ c1 f65755e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ di5.p f65756f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ di5.p f65757g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b3(androidx.paging.compose.e eVar, c1 c1Var, di5.p pVar, di5.p pVar2) {
        super(4);
        this.f65754d = eVar;
        this.f65755e = c1Var;
        this.f65756f = pVar;
        this.f65757g = pVar2;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x003d  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00aa  */
    @Override // di5.r
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object E(java.lang.Object r11, java.lang.Object r12, java.lang.Object r13, java.lang.Object r14) throws android.content.res.Resources.NotFoundException {
        /*
            r10 = this;
            b1.x r11 = (b1.x) r11
            java.lang.Number r12 = (java.lang.Number) r12
            int r12 = r12.intValue()
            j1.o r13 = (j1.o) r13
            java.lang.Number r14 = (java.lang.Number) r14
            int r14 = r14.intValue()
            java.lang.String r0 = "$this$items"
            kotlin.jvm.internal.o.g(r11, r0)
            r11 = r14 & 112(0x70, float:1.57E-43)
            if (r11 != 0) goto L28
            r11 = r13
            j1.y0 r11 = (j1.y0) r11
            boolean r11 = r11.c(r12)
            if (r11 == 0) goto L25
            r11 = 32
            goto L27
        L25:
            r11 = 16
        L27:
            r14 = r14 | r11
        L28:
            r11 = r14 & 721(0x2d1, float:1.01E-42)
            r14 = 144(0x90, float:2.02E-43)
            if (r11 != r14) goto L3d
            r11 = r13
            j1.y0 r11 = (j1.y0) r11
            boolean r14 = r11.v()
            if (r14 != 0) goto L38
            goto L3d
        L38:
            r11.O()
            goto Lbe
        L3d:
            java.lang.Object r11 = j1.e1.f275590a
            androidx.paging.compose.e r11 = r10.f65754d
            java.lang.Object r11 = r11.b(r12)
            r0 = r11
            com.tencent.mm.mj_template.sns.compose.widget.l5 r0 = (com.tencent.mm.mj_template.sns.compose.widget.l5) r0
            if (r0 != 0) goto L4b
            goto Lbe
        L4b:
            com.tencent.mm.mj_template.sns.compose.widget.c1 r11 = r10.f65755e
            float r1 = r11.b()
            com.tencent.mm.mj_template.sns.compose.widget.w2 r3 = new com.tencent.mm.mj_template.sns.compose.widget.w2
            r3.<init>(r11)
            com.tencent.mm.mj_template.sns.compose.widget.x2 r5 = new com.tencent.mm.mj_template.sns.compose.widget.x2
            r5.<init>(r11)
            com.tencent.mm.mj_template.sns.compose.widget.y2 r6 = new com.tencent.mm.mj_template.sns.compose.widget.y2
            r6.<init>(r11)
            r7 = r13
            j1.y0 r7 = (j1.y0) r7
            r11 = -500843170(0xffffffffe225bd5e, float:-7.643395E20)
            r7.U(r11)
            di5.p r11 = r10.f65756f
            boolean r13 = r7.e(r11)
            boolean r14 = r7.c(r12)
            r13 = r13 | r14
            java.lang.Object r14 = r7.y()
            java.lang.Object r2 = j1.n.f275719a
            if (r13 != 0) goto L80
            int r13 = j1.o.f275753a
            if (r14 != r2) goto L88
        L80:
            com.tencent.mm.mj_template.sns.compose.widget.z2 r14 = new com.tencent.mm.mj_template.sns.compose.widget.z2
            r14.<init>(r11, r12)
            r7.g0(r14)
        L88:
            r11 = r14
            di5.l r11 = (di5.l) r11
            r13 = 0
            r7.o(r13)
            r14 = -500843019(0xffffffffe225bdf5, float:-7.6435015E20)
            r7.U(r14)
            di5.p r14 = r10.f65757g
            boolean r4 = r7.e(r14)
            boolean r8 = r7.c(r12)
            r4 = r4 | r8
            java.lang.Object r8 = r7.y()
            if (r4 != 0) goto Laa
            int r4 = j1.o.f275753a
            if (r8 != r2) goto Lb2
        Laa:
            com.tencent.mm.mj_template.sns.compose.widget.a3 r8 = new com.tencent.mm.mj_template.sns.compose.widget.a3
            r8.<init>(r14, r12)
            r7.g0(r8)
        Lb2:
            r4 = r8
            di5.l r4 = (di5.l) r4
            r7.o(r13)
            r8 = 0
            r9 = 0
            r2 = r11
            com.tencent.mm.mj_template.sns.compose.widget.p4.k(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9)
        Lbe:
            oh5.f0 r11 = oh5.f0.f319900a
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.mj_template.sns.compose.widget.b3.E(java.lang.Object, java.lang.Object, java.lang.Object, java.lang.Object):java.lang.Object");
    }
}
