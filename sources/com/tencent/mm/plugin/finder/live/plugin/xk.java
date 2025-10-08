package com.tencent.mm.plugin.finder.live.plugin;

import java.util.LinkedList;
import kotlin.coroutines.Continuation;

/* loaded from: classes12.dex */
public final class xk extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public Object f109017d;

    /* renamed from: e, reason: collision with root package name */
    public Object f109018e;

    /* renamed from: f, reason: collision with root package name */
    public int f109019f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ ll f109020g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ String f109021h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ boolean f109022i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.h0 f109023m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ String f109024n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.g0 f109025o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ LinkedList f109026p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.h0 f109027q;

    /* renamed from: r, reason: collision with root package name */
    public final /* synthetic */ kotlinx.coroutines.x0 f109028r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xk(ll llVar, String str, boolean z16, kotlin.jvm.internal.h0 h0Var, String str2, kotlin.jvm.internal.g0 g0Var, LinkedList linkedList, kotlin.jvm.internal.h0 h0Var2, kotlinx.coroutines.x0 x0Var, Continuation continuation) {
        super(2, continuation);
        this.f109020g = llVar;
        this.f109021h = str;
        this.f109022i = z16;
        this.f109023m = h0Var;
        this.f109024n = str2;
        this.f109025o = g0Var;
        this.f109026p = linkedList;
        this.f109027q = h0Var2;
        this.f109028r = x0Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new xk(this.f109020g, this.f109021h, this.f109022i, this.f109023m, this.f109024n, this.f109025o, this.f109026p, this.f109027q, this.f109028r, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((xk) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0092 A[RETURN] */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r14) {
        /*
            r13 = this;
            uh5.a r0 = uh5.a.f373049d
            int r1 = r13.f109019f
            r2 = 2
            r3 = 1
            com.tencent.mm.plugin.finder.live.plugin.ll r4 = r13.f109020g
            if (r1 == 0) goto L27
            if (r1 == r3) goto L1b
            if (r1 != r2) goto L13
            kotlin.ResultKt.throwOnFailure(r14)
            goto L93
        L13:
            java.lang.IllegalStateException r14 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r14.<init>(r0)
            throw r14
        L1b:
            java.lang.Object r1 = r13.f109018e
            kotlin.jvm.internal.h0 r1 = (kotlin.jvm.internal.h0) r1
            java.lang.Object r3 = r13.f109017d
            kc2.c r3 = (kc2.c) r3
            kotlin.ResultKt.throwOnFailure(r14)
            goto L59
        L27:
            kotlin.ResultKt.throwOnFailure(r14)
            com.tencent.mm.view.MMPAGView r14 = r4.f107352p
            java.lang.String r1 = r13.f109021h
            r14.setComposition(r1)
            com.tencent.mm.view.MMPAGView r14 = r4.f107352p
            r14.d()
            boolean r14 = r13.f109022i
            if (r14 == 0) goto L5b
            kc2.c r14 = new kc2.c
            r14.<init>()
            y64.c r1 = r14.f288378a
            y64.f0 r1 = (y64.f0) r1
            r5 = 0
            r1.setLoopback(r5)
            r13.f109017d = r14
            kotlin.jvm.internal.h0 r1 = r13.f109023m
            r13.f109018e = r1
            r13.f109019f = r3
            java.lang.String r3 = r13.f109024n
            java.lang.Object r3 = r14.a(r3, r13)
            if (r3 != r0) goto L58
            return r0
        L58:
            r3 = r14
        L59:
            r1.f292782d = r3
        L5b:
            com.tencent.mm.view.MMPAGView r14 = r4.f107352p
            android.content.Context r14 = r14.getContext()
            java.lang.String r1 = "vibrator"
            java.lang.Object r10 = r14.getSystemService(r1)
            java.lang.String r14 = "Finder.FinderLiveGiftPlayPlugin"
            java.lang.String r1 = "playFundingTaskAnim ready"
            r12 = 0
            com.tencent.mm.sdk.platformtools.m2.j(r14, r1, r12)
            kotlinx.coroutines.o0 r14 = kotlinx.coroutines.p1.f293214a
            kotlinx.coroutines.f3 r14 = kotlinx.coroutines.internal.b0.f293133a
            com.tencent.mm.plugin.finder.live.plugin.wk r1 = new com.tencent.mm.plugin.finder.live.plugin.wk
            com.tencent.mm.plugin.finder.live.plugin.ll r4 = r13.f109020g
            kotlin.jvm.internal.g0 r5 = r13.f109025o
            kotlin.jvm.internal.h0 r6 = r13.f109023m
            java.util.LinkedList r7 = r13.f109026p
            kotlin.jvm.internal.h0 r8 = r13.f109027q
            kotlinx.coroutines.x0 r9 = r13.f109028r
            r11 = 0
            r3 = r1
            r3.<init>(r4, r5, r6, r7, r8, r9, r10, r11)
            r13.f109017d = r12
            r13.f109018e = r12
            r13.f109019f = r2
            java.lang.Object r14 = kotlinx.coroutines.l.g(r14, r1, r13)
            if (r14 != r0) goto L93
            return r0
        L93:
            oh5.f0 r14 = oh5.f0.f319900a
            return r14
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.live.plugin.xk.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
