package com.tencent.mm.plugin.sns.model;

/* loaded from: classes2.dex */
public final class n6 {

    /* renamed from: a, reason: collision with root package name */
    public static final n6 f154757a = new n6();

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0022  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object a(int r17, long r18, kotlin.coroutines.Continuation r20) {
        /*
            r16 = this;
            r0 = r17
            r1 = r18
            r3 = r20
            java.lang.String r4 = "doRequestSnsStarAction"
            java.lang.String r5 = "com.tencent.mm.plugin.sns.model.SnsStarCgiHelper"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r4, r5)
            boolean r6 = r3 instanceof com.tencent.mm.plugin.sns.model.l6
            if (r6 == 0) goto L22
            r6 = r3
            com.tencent.mm.plugin.sns.model.l6 r6 = (com.tencent.mm.plugin.sns.model.l6) r6
            int r7 = r6.f154675f
            r8 = -2147483648(0xffffffff80000000, float:-0.0)
            r9 = r7 & r8
            if (r9 == 0) goto L22
            int r7 = r7 - r8
            r6.f154675f = r7
            r7 = r16
            goto L29
        L22:
            com.tencent.mm.plugin.sns.model.l6 r6 = new com.tencent.mm.plugin.sns.model.l6
            r7 = r16
            r6.<init>(r7, r3)
        L29:
            r12 = r6
            java.lang.Object r3 = r12.f154673d
            uh5.a r6 = uh5.a.f373049d
            int r8 = r12.f154675f
            java.lang.String r15 = "MicroMsg.SnsStarCgiHelper"
            r9 = 1
            r14 = 0
            if (r8 == 0) goto L4b
            if (r8 != r9) goto L40
            kotlin.ResultKt.throwOnFailure(r3)     // Catch: ch0.j -> L3d
            r1 = r14
            goto Lab
        L3d:
            r0 = move-exception
            r1 = r14
            goto Lb0
        L40:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r4, r5)
            throw r0
        L4b:
            kotlin.ResultKt.throwOnFailure(r3)
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r8 = "doRequestSnsStarAction >> "
            r3.<init>(r8)
            r3.append(r0)
            java.lang.String r8 = ", "
            r3.append(r8)
            r3.append(r1)
            java.lang.String r3 = r3.toString()
            com.tencent.mm.sdk.platformtools.m2.j(r15, r3, r14)
            com.tencent.mm.modelbase.i r8 = new com.tencent.mm.modelbase.i     // Catch: ch0.j -> L3d
            r8.<init>()     // Catch: ch0.j -> L3d
            wq4.lx5 r3 = new wq4.lx5     // Catch: ch0.j -> L3d
            r3.<init>()     // Catch: ch0.j -> L3d
            r3.f404498e = r0     // Catch: ch0.j -> L3d
            r3.f404497d = r1     // Catch: ch0.j -> L3d
            com.tencent.mm.modelbase.l r0 = new com.tencent.mm.modelbase.l     // Catch: ch0.j -> L3d
            r0.<init>()     // Catch: ch0.j -> L3d
            r0.f66574a = r3     // Catch: ch0.j -> L3d
            wq4.mx5 r1 = new wq4.mx5     // Catch: ch0.j -> L3d
            r1.<init>()     // Catch: ch0.j -> L3d
            r0.f66575b = r1     // Catch: ch0.j -> L3d
            r1 = 11969(0x2ec1, float:1.6772E-41)
            r0.f66577d = r1     // Catch: ch0.j -> L3d
            java.lang.String r1 = "/cgi-bin/micromsg-bin/mmsnsstickyontop"
            r0.f66576c = r1     // Catch: ch0.j -> L3d
            r1 = 0
            r0.f66578e = r1     // Catch: ch0.j -> L3d
            r0.f66579f = r1     // Catch: ch0.j -> L3d
            com.tencent.mm.modelbase.o r0 = r0.a()     // Catch: ch0.j -> L3d
            r8.k(r0)     // Catch: ch0.j -> L3d
            r0 = 0
            r11 = 0
            r13 = 3
            r2 = 0
            r12.f154675f = r9     // Catch: ch0.j -> L3d
            r9 = r0
            r1 = r14
            r14 = r2
            java.lang.Object r3 = ch0.h.a(r8, r9, r11, r12, r13, r14)     // Catch: ch0.j -> Laf
            if (r3 != r6) goto Lab
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r4, r5)
            return r6
        Lab:
            r14 = r3
            wq4.mx5 r14 = (wq4.mx5) r14     // Catch: ch0.j -> Laf
            goto Lc2
        Laf:
            r0 = move-exception
        Lb0:
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "doRequestSnsStarAction error >> "
            r2.<init>(r3)
            r2.append(r0)
            java.lang.String r0 = r2.toString()
            com.tencent.mm.sdk.platformtools.m2.e(r15, r0, r1)
            r14 = r1
        Lc2:
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r4, r5)
            return r14
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.sns.model.n6.a(int, long, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0022  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object b(java.lang.String r17, long r18, kotlin.coroutines.Continuation r20) {
        /*
            r16 = this;
            r0 = r17
            r1 = r18
            r3 = r20
            java.lang.String r4 = "doRequestSnsStarList"
            java.lang.String r5 = "com.tencent.mm.plugin.sns.model.SnsStarCgiHelper"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r4, r5)
            boolean r6 = r3 instanceof com.tencent.mm.plugin.sns.model.m6
            if (r6 == 0) goto L22
            r6 = r3
            com.tencent.mm.plugin.sns.model.m6 r6 = (com.tencent.mm.plugin.sns.model.m6) r6
            int r7 = r6.f154721f
            r8 = -2147483648(0xffffffff80000000, float:-0.0)
            r9 = r7 & r8
            if (r9 == 0) goto L22
            int r7 = r7 - r8
            r6.f154721f = r7
            r7 = r16
            goto L29
        L22:
            com.tencent.mm.plugin.sns.model.m6 r6 = new com.tencent.mm.plugin.sns.model.m6
            r7 = r16
            r6.<init>(r7, r3)
        L29:
            r12 = r6
            java.lang.Object r3 = r12.f154719d
            uh5.a r6 = uh5.a.f373049d
            int r8 = r12.f154721f
            java.lang.String r15 = "MicroMsg.SnsStarCgiHelper"
            r9 = 1
            r14 = 0
            if (r8 == 0) goto L4b
            if (r8 != r9) goto L40
            kotlin.ResultKt.throwOnFailure(r3)     // Catch: ch0.j -> L3d
            r1 = r14
            goto Lab
        L3d:
            r0 = move-exception
            r1 = r14
            goto Lb0
        L40:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r4, r5)
            throw r0
        L4b:
            kotlin.ResultKt.throwOnFailure(r3)
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r8 = "doRequestSnsStarList >> "
            r3.<init>(r8)
            r3.append(r0)
            java.lang.String r8 = ", "
            r3.append(r8)
            r3.append(r1)
            java.lang.String r3 = r3.toString()
            com.tencent.mm.sdk.platformtools.m2.j(r15, r3, r14)
            com.tencent.mm.modelbase.i r8 = new com.tencent.mm.modelbase.i     // Catch: ch0.j -> L3d
            r8.<init>()     // Catch: ch0.j -> L3d
            wq4.ay5 r3 = new wq4.ay5     // Catch: ch0.j -> L3d
            r3.<init>()     // Catch: ch0.j -> L3d
            r3.f395170e = r1     // Catch: ch0.j -> L3d
            r3.f395169d = r0     // Catch: ch0.j -> L3d
            com.tencent.mm.modelbase.l r0 = new com.tencent.mm.modelbase.l     // Catch: ch0.j -> L3d
            r0.<init>()     // Catch: ch0.j -> L3d
            r0.f66574a = r3     // Catch: ch0.j -> L3d
            wq4.by5 r1 = new wq4.by5     // Catch: ch0.j -> L3d
            r1.<init>()     // Catch: ch0.j -> L3d
            r0.f66575b = r1     // Catch: ch0.j -> L3d
            r1 = 7678(0x1dfe, float:1.0759E-41)
            r0.f66577d = r1     // Catch: ch0.j -> L3d
            java.lang.String r1 = "/cgi-bin/micromsg-bin/mmsnstoplist"
            r0.f66576c = r1     // Catch: ch0.j -> L3d
            r1 = 0
            r0.f66578e = r1     // Catch: ch0.j -> L3d
            r0.f66579f = r1     // Catch: ch0.j -> L3d
            com.tencent.mm.modelbase.o r0 = r0.a()     // Catch: ch0.j -> L3d
            r8.k(r0)     // Catch: ch0.j -> L3d
            r0 = 0
            r11 = 0
            r13 = 3
            r2 = 0
            r12.f154721f = r9     // Catch: ch0.j -> L3d
            r9 = r0
            r1 = r14
            r14 = r2
            java.lang.Object r3 = ch0.h.a(r8, r9, r11, r12, r13, r14)     // Catch: ch0.j -> Laf
            if (r3 != r6) goto Lab
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r4, r5)
            return r6
        Lab:
            r14 = r3
            wq4.by5 r14 = (wq4.by5) r14     // Catch: ch0.j -> Laf
            goto Lc2
        Laf:
            r0 = move-exception
        Lb0:
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "doRequestSnsStarList error >> "
            r2.<init>(r3)
            r2.append(r0)
            java.lang.String r0 = r2.toString()
            com.tencent.mm.sdk.platformtools.m2.e(r15, r0, r1)
            r14 = r1
        Lc2:
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r4, r5)
            return r14
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.sns.model.n6.b(java.lang.String, long, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
