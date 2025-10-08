package com.tencent.mm.plugin.fav.ui;

import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class z7 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f95965d;

    /* renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f95966e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f95967f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f95968g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ p8 f95969h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f95970i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ int f95971m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z7(String str, String str2, p8 p8Var, int i16, int i17, Continuation continuation) {
        super(2, continuation);
        this.f95967f = str;
        this.f95968g = str2;
        this.f95969h = p8Var;
        this.f95970i = i16;
        this.f95971m = i17;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        z7 z7Var = new z7(this.f95967f, this.f95968g, this.f95969h, this.f95970i, this.f95971m, continuation);
        z7Var.f95966e = obj;
        return z7Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((z7) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x00c7 A[RETURN] */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r13) {
        /*
            r12 = this;
            uh5.a r0 = uh5.a.f373049d
            int r1 = r12.f95965d
            oh5.f0 r2 = oh5.f0.f319900a
            java.lang.String r3 = r12.f95968g
            r4 = 2
            r5 = 1
            if (r1 == 0) goto L22
            if (r1 == r5) goto L1d
            if (r1 != r4) goto L15
            kotlin.ResultKt.throwOnFailure(r13)
            goto Lc8
        L15:
            java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r13.<init>(r0)
            throw r13
        L1d:
            kotlin.ResultKt.throwOnFailure(r13)
            goto L9b
        L22:
            kotlin.ResultKt.throwOnFailure(r13)
            java.lang.Object r13 = r12.f95966e
            kotlinx.coroutines.x0 r13 = (kotlinx.coroutines.x0) r13
            java.lang.StringBuilder r13 = new java.lang.StringBuilder
            java.lang.String r1 = "[editTag] start, current thread = "
            r13.<init>(r1)
            java.lang.Thread r1 = java.lang.Thread.currentThread()
            java.lang.String r1 = r1.getName()
            r13.append(r1)
            java.lang.String r13 = r13.toString()
            int r1 = uk.b.f373543a
            java.lang.String r1 = "MicroMsg.FavTopMenu"
            r6 = 0
            com.tencent.mm.sdk.platformtools.m2.j(r1, r13, r6)
            a02.b r13 = a02.b.f63a
            java.lang.String r7 = r12.f95967f
            a02.a r13 = r13.f(r7)
            java.util.ArrayList r8 = new java.util.ArrayList
            r8.<init>()
            if (r13 == 0) goto L65
            wq4.uc5 r1 = new wq4.uc5
            r1.<init>()
            int r13 = r13.field_id
            r1.f411542d = r13
            r1.f411543e = r3
            r8.add(r1)
            goto L7b
        L65:
            java.lang.StringBuilder r13 = new java.lang.StringBuilder
            java.lang.String r9 = "[editTag] name = "
            r13.<init>(r9)
            r13.append(r7)
            java.lang.String r7 = ", can not find id"
            r13.append(r7)
            java.lang.String r13 = r13.toString()
            com.tencent.mm.sdk.platformtools.m2.e(r1, r13, r6)
        L7b:
            boolean r13 = r8.isEmpty()
            r13 = r13 ^ r5
            if (r13 == 0) goto Lc8
            java.lang.Class<vz1.g4> r13 = vz1.g4.class
            bv4.m r13 = bv4.n0.c(r13)
            vz1.g4 r13 = (vz1.g4) r13
            com.tencent.mm.plugin.fav.o r13 = (com.tencent.mm.plugin.fav.o) r13
            vz1.a4 r13 = r13.vb()
            r12.f95965d = r5
            a02.l r13 = (a02.l) r13
            java.lang.Object r13 = r13.M3(r8, r12)
            if (r13 != r0) goto L9b
            return r0
        L9b:
            java.lang.Boolean r13 = (java.lang.Boolean) r13
            boolean r13 = r13.booleanValue()
            a02.b r1 = a02.b.f63a
            a02.a r8 = r1.f(r3)
            if (r13 == 0) goto Lc8
            if (r8 != 0) goto Lac
            goto Lc8
        Lac:
            kotlinx.coroutines.o0 r13 = kotlinx.coroutines.p1.f293214a
            kotlinx.coroutines.f3 r13 = kotlinx.coroutines.internal.b0.f293133a
            com.tencent.mm.plugin.fav.ui.y7 r1 = new com.tencent.mm.plugin.fav.ui.y7
            com.tencent.mm.plugin.fav.ui.p8 r6 = r12.f95969h
            int r7 = r12.f95970i
            java.lang.String r9 = r12.f95968g
            int r10 = r12.f95971m
            r11 = 0
            r5 = r1
            r5.<init>(r6, r7, r8, r9, r10, r11)
            r12.f95965d = r4
            java.lang.Object r13 = kotlinx.coroutines.l.g(r13, r1, r12)
            if (r13 != r0) goto Lc8
            return r0
        Lc8:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.fav.ui.z7.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
