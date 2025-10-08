package com.tencent.mm.plugin.finder.live.widget;

import java.util.LinkedList;
import kotlin.coroutines.Continuation;

/* loaded from: classes12.dex */
public final class kj extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public Object f112313d;

    /* renamed from: e, reason: collision with root package name */
    public Object f112314e;

    /* renamed from: f, reason: collision with root package name */
    public int f112315f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ uj f112316g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ String f112317h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ boolean f112318i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.h0 f112319m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ String f112320n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.g0 f112321o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ LinkedList f112322p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.h0 f112323q;

    /* renamed from: r, reason: collision with root package name */
    public final /* synthetic */ kotlinx.coroutines.x0 f112324r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kj(uj ujVar, String str, boolean z16, kotlin.jvm.internal.h0 h0Var, String str2, kotlin.jvm.internal.g0 g0Var, LinkedList linkedList, kotlin.jvm.internal.h0 h0Var2, kotlinx.coroutines.x0 x0Var, Continuation continuation) {
        super(2, continuation);
        this.f112316g = ujVar;
        this.f112317h = str;
        this.f112318i = z16;
        this.f112319m = h0Var;
        this.f112320n = str2;
        this.f112321o = g0Var;
        this.f112322p = linkedList;
        this.f112323q = h0Var2;
        this.f112324r = x0Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new kj(this.f112316g, this.f112317h, this.f112318i, this.f112319m, this.f112320n, this.f112321o, this.f112322p, this.f112323q, this.f112324r, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((kj) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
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
            int r1 = r13.f112315f
            r2 = 2
            r3 = 1
            com.tencent.mm.plugin.finder.live.widget.uj r4 = r13.f112316g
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
            java.lang.Object r1 = r13.f112314e
            kotlin.jvm.internal.h0 r1 = (kotlin.jvm.internal.h0) r1
            java.lang.Object r3 = r13.f112313d
            kc2.c r3 = (kc2.c) r3
            kotlin.ResultKt.throwOnFailure(r14)
            goto L59
        L27:
            kotlin.ResultKt.throwOnFailure(r14)
            com.tencent.mm.view.MMPAGView r14 = r4.f113318a
            java.lang.String r1 = r13.f112317h
            r14.setComposition(r1)
            com.tencent.mm.view.MMPAGView r14 = r4.f113318a
            r14.d()
            boolean r14 = r13.f112318i
            if (r14 == 0) goto L5b
            kc2.c r14 = new kc2.c
            r14.<init>()
            y64.c r1 = r14.f288378a
            y64.f0 r1 = (y64.f0) r1
            r5 = 0
            r1.setLoopback(r5)
            r13.f112313d = r14
            kotlin.jvm.internal.h0 r1 = r13.f112319m
            r13.f112314e = r1
            r13.f112315f = r3
            java.lang.String r3 = r13.f112320n
            java.lang.Object r3 = r14.a(r3, r13)
            if (r3 != r0) goto L58
            return r0
        L58:
            r3 = r14
        L59:
            r1.f292782d = r3
        L5b:
            com.tencent.mm.view.MMPAGView r14 = r4.f113318a
            android.content.Context r14 = r14.getContext()
            java.lang.String r1 = "vibrator"
            java.lang.Object r10 = r14.getSystemService(r1)
            java.lang.String r14 = "FinderLiveGiftPlayPagWidget"
            java.lang.String r1 = "playFundingTaskAnim ready"
            r12 = 0
            com.tencent.mm.sdk.platformtools.m2.j(r14, r1, r12)
            kotlinx.coroutines.o0 r14 = kotlinx.coroutines.p1.f293214a
            kotlinx.coroutines.f3 r14 = kotlinx.coroutines.internal.b0.f293133a
            com.tencent.mm.plugin.finder.live.widget.jj r1 = new com.tencent.mm.plugin.finder.live.widget.jj
            com.tencent.mm.plugin.finder.live.widget.uj r4 = r13.f112316g
            kotlin.jvm.internal.g0 r5 = r13.f112321o
            kotlin.jvm.internal.h0 r6 = r13.f112319m
            java.util.LinkedList r7 = r13.f112322p
            kotlin.jvm.internal.h0 r8 = r13.f112323q
            kotlinx.coroutines.x0 r9 = r13.f112324r
            r11 = 0
            r3 = r1
            r3.<init>(r4, r5, r6, r7, r8, r9, r10, r11)
            r13.f112313d = r12
            r13.f112314e = r12
            r13.f112315f = r2
            java.lang.Object r14 = kotlinx.coroutines.l.g(r14, r1, r13)
            if (r14 != r0) goto L93
            return r0
        L93:
            oh5.f0 r14 = oh5.f0.f319900a
            return r14
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.live.widget.kj.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
