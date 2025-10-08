package com.tencent.mm.plugin.finder.live.widget;

import kotlin.coroutines.Continuation;
import wq4.th1;

/* loaded from: classes.dex */
public final class lz extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderLiveVisitorFinderDetailWidget f112456d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f112457e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ th1 f112458f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ kotlinx.coroutines.x0 f112459g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ di5.l f112460h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ di5.a f112461i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lz(FinderLiveVisitorFinderDetailWidget finderLiveVisitorFinderDetailWidget, int i16, th1 th1Var, kotlinx.coroutines.x0 x0Var, di5.l lVar, di5.a aVar, Continuation continuation) {
        super(2, continuation);
        this.f112456d = finderLiveVisitorFinderDetailWidget;
        this.f112457e = i16;
        this.f112458f = th1Var;
        this.f112459g = x0Var;
        this.f112460h = lVar;
        this.f112461i = aVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new lz(this.f112456d, this.f112457e, this.f112458f, this.f112459g, this.f112460h, this.f112461i, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        lz lzVar = (lz) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        lzVar.invokeSuspend(f0Var);
        return f0Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0034  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0037  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r21) {
        /*
            r20 = this;
            r0 = r20
            uh5.a r1 = uh5.a.f373049d
            kotlin.ResultKt.throwOnFailure(r21)
            int r1 = com.tencent.mm.plugin.finder.live.widget.FinderLiveVisitorFinderDetailWidget.f111189p
            com.tencent.mm.plugin.finder.live.widget.FinderLiveVisitorFinderDetailWidget r1 = r0.f112456d
            r1.getClass()
            r1 = 1
            int r2 = r0.f112457e
            if (r2 == r1) goto L37
            r1 = 2
            if (r2 == r1) goto L34
            r1 = 3
            if (r2 == r1) goto L31
            r1 = 5
            if (r2 == r1) goto L2e
            r1 = 7
            if (r2 == r1) goto L2b
            r1 = 10
            if (r2 == r1) goto L37
            r1 = 11
            if (r2 == r1) goto L28
            goto L34
        L28:
            r1 = 19
            goto L39
        L2b:
            r1 = 20
            goto L39
        L2e:
            r1 = 21
            goto L39
        L31:
            r1 = 18
            goto L39
        L34:
            r1 = 16
            goto L39
        L37:
            r1 = 17
        L39:
            r10 = r1
            java.lang.Class<pp2.f5> r1 = pp2.f5.class
            bv4.m r1 = bv4.n0.c(r1)
            pp2.f5 r1 = (pp2.f5) r1
            r2 = 0
            wq4.th1 r3 = r0.f112458f
            com.tencent.mm.protobuf.f r2 = r3.getCustom(r2)
            com.tencent.mm.protocal.protobuf.FinderContact r2 = (com.tencent.mm.protocal.protobuf.FinderContact) r2
            if (r2 == 0) goto L52
            java.lang.String r2 = r2.getUsername()
            goto L53
        L52:
            r2 = 0
        L53:
            r3 = r2
            r9 = 4
            com.tencent.mm.plugin.finder.live.widget.iz r6 = new com.tencent.mm.plugin.finder.live.widget.iz
            com.tencent.mm.plugin.finder.live.widget.FinderLiveVisitorFinderDetailWidget r2 = r0.f112456d
            wq4.th1 r13 = r0.f112458f
            kotlinx.coroutines.x0 r4 = r0.f112459g
            di5.l r15 = r0.f112460h
            di5.a r5 = r0.f112461i
            r11 = r6
            r12 = r2
            r14 = r4
            r16 = r5
            r11.<init>(r12, r13, r14, r15, r16)
            com.tencent.mm.plugin.finder.live.widget.kz r7 = new com.tencent.mm.plugin.finder.live.widget.kz
            r7.<init>(r4, r2, r5)
            dz0.w6 r1 = (dz0.w6) r1
            r1.getClass()
            com.tencent.mm.plugin.finder.assist.p8 r2 = com.tencent.mm.plugin.finder.assist.p8.f96987a
            r4 = 0
            r5 = 0
            r8 = 0
            r11 = 0
            r12 = 288(0x120, float:4.04E-43)
            r13 = 0
            wq4.mj6 r16 = com.tencent.mm.plugin.finder.assist.p8.e(r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13)
            if (r16 == 0) goto La5
            kotlinx.coroutines.x0 r1 = r0.f112459g
            com.tencent.mm.plugin.finder.live.widget.FinderLiveVisitorFinderDetailWidget r15 = r0.f112456d
            di5.l r2 = r0.f112460h
            di5.a r3 = r0.f112461i
            kotlinx.coroutines.o0 r4 = kotlinx.coroutines.p1.f293214a
            kotlinx.coroutines.f3 r4 = kotlinx.coroutines.internal.b0.f293133a
            r5 = 0
            com.tencent.mm.plugin.finder.live.widget.gz r6 = new com.tencent.mm.plugin.finder.live.widget.gz
            r19 = 0
            r14 = r6
            r17 = r2
            r18 = r3
            r14.<init>(r15, r16, r17, r18, r19)
            r7 = 2
            r8 = 0
            r2 = r4
            r3 = r5
            r4 = r6
            r5 = r7
            r6 = r8
            kotlinx.coroutines.l.d(r1, r2, r3, r4, r5, r6)
        La5:
            oh5.f0 r1 = oh5.f0.f319900a
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.live.widget.lz.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
