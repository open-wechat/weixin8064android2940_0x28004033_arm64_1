package com.tencent.mm.storage;

/* loaded from: classes12.dex */
public final class s8 {
    public s8(kotlin.jvm.internal.i iVar) {
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r8v3, types: [java.util.List] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object a(kotlin.coroutines.Continuation r14) {
        /*
            Method dump skipped, instructions count: 568
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.storage.s8.a(kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final com.tencent.wechat.mm.biz.c1 b(yt.e eVar, h65.b bVar, yt.j3 j3Var) {
        int i16;
        r53.i3 i3Var = (r53.i3) rg0.j1.s(r53.i3.class);
        com.tencent.wechat.mm.biz.c1 c1Var = new com.tencent.wechat.mm.biz.c1();
        boolean zB4 = d3.b4(eVar.f439253a.l1());
        int i17 = 2;
        p3 p3Var = eVar.f439253a;
        if (zB4) {
            o8[] o8VarArr = o8.f183670d;
            i16 = 2;
        } else if (p3Var.l1().equals("filehelper")) {
            o8[] o8VarArr2 = o8.f183670d;
            i16 = 1;
        } else if (p3Var.l1().equals("notification_messages")) {
            o8[] o8VarArr3 = o8.f183670d;
            i16 = 3;
        } else if (p3Var.l1().equals("appbrandcustomerservicemsg")) {
            o8[] o8VarArr4 = o8.f183670d;
            i16 = 6;
        } else if (p3Var.l1().equals("appbrand_notify_message")) {
            o8[] o8VarArr5 = o8.f183670d;
            i16 = 7;
        } else if (p3Var.l1().equals("opencustomerservicemsg")) {
            o8[] o8VarArr6 = o8.f183670d;
            i16 = 8;
        } else if (d3.H3(p3Var.l1())) {
            o8[] o8VarArr7 = o8.f183670d;
            i16 = 9;
        } else if (p3Var.l1().equals("gh_25d9ac85a4bc")) {
            o8[] o8VarArr8 = o8.f183670d;
            i16 = 10;
        } else if (p3Var.l1().equals("service_officialaccounts")) {
            o8[] o8VarArr9 = o8.f183670d;
            i16 = 11;
        } else if (d3.E4(p3Var.l1())) {
            o8[] o8VarArr10 = o8.f183670d;
            i16 = 102;
        } else if (((com.tencent.mm.plugin.messenger.foundation.u1) i3Var).fa().n(p3Var.l1(), true).p2()) {
            o8[] o8VarArr11 = o8.f183670d;
            i16 = 103;
        } else {
            o8[] o8VarArr12 = o8.f183670d;
            i16 = 101;
        }
        c1Var.f203088d = i16;
        p3Var.getClass();
        c1Var.f203089e = s53.a.b(p3Var, 4, 0L) != 0 ? 1 : 0;
        c1Var.f203090f = (int) (p3Var.F0() / 1000);
        int i18 = eVar.f439254b;
        c1Var.f203091g = i18;
        if (j3Var == yt.j3.f439271e) {
            i17 = 1;
        } else if (j3Var != yt.j3.f439272f) {
            i17 = 0;
        }
        c1Var.f203092h = i17;
        c1Var.f203093i = 0;
        Object objA = bVar.a(0);
        kotlin.jvm.internal.o.f(objA, "$1(...)");
        int iIntValue = ((Number) objA).intValue();
        Object objA2 = bVar.a(1);
        kotlin.jvm.internal.o.f(objA2, "$2(...)");
        if (iIntValue <= i18 && i18 <= ((Number) objA2).intValue()) {
            c1Var.f203093i = 1;
        } else {
            c1Var.f203093i = 0;
        }
        return c1Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object c(kotlin.coroutines.Continuation r6) {
        /*
            r5 = this;
            boolean r0 = r6 instanceof com.tencent.mm.storage.r8
            if (r0 == 0) goto L13
            r0 = r6
            com.tencent.mm.storage.r8 r0 = (com.tencent.mm.storage.r8) r0
            int r1 = r0.f183763f
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f183763f = r1
            goto L18
        L13:
            com.tencent.mm.storage.r8 r0 = new com.tencent.mm.storage.r8
            r0.<init>(r5, r6)
        L18:
            java.lang.Object r6 = r0.f183761d
            uh5.a r1 = uh5.a.f373049d
            int r2 = r0.f183763f
            r3 = 1
            if (r2 == 0) goto L2f
            if (r2 != r3) goto L27
            kotlin.ResultKt.throwOnFailure(r6)
            goto L3b
        L27:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r0)
            throw r6
        L2f:
            kotlin.ResultKt.throwOnFailure(r6)
            r0.f183763f = r3
            java.lang.Object r6 = r5.a(r0)
            if (r6 != r1) goto L3b
            return r1
        L3b:
            com.tencent.wechat.mm.biz.b1 r6 = (com.tencent.wechat.mm.biz.b1) r6
            wq4.lk r0 = new wq4.lk
            r0.<init>()
            if (r6 == 0) goto L47
            int r1 = r6.f203066n
            goto L48
        L47:
            r1 = 0
        L48:
            r0.f404113d = r1
            java.util.LinkedList r1 = new java.util.LinkedList
            r1.<init>()
            if (r6 == 0) goto L86
            java.util.LinkedList r6 = r6.f203069q
            if (r6 == 0) goto L86
            java.util.Iterator r6 = r6.iterator()
        L59:
            boolean r2 = r6.hasNext()
            if (r2 == 0) goto L86
            java.lang.Object r2 = r6.next()
            com.tencent.wechat.mm.biz.c1 r2 = (com.tencent.wechat.mm.biz.c1) r2
            wq4.io5 r3 = new wq4.io5
            r3.<init>()
            int r4 = r2.f203088d
            r3.f401771d = r4
            int r4 = r2.f203089e
            r3.f401772e = r4
            int r4 = r2.f203090f
            r3.f401773f = r4
            int r4 = r2.f203091g
            r3.f401774g = r4
            int r4 = r2.f203092h
            r3.f401775h = r4
            int r2 = r2.f203093i
            r3.f401776i = r2
            r1.add(r3)
            goto L59
        L86:
            r0.f404116g = r1
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.storage.s8.c(kotlin.coroutines.Continuation):java.lang.Object");
    }
}
