package com.tencent.mm.plugin.finder.live.wish.view;

import com.tencent.mm.view.recyclerview.MaxHeightWxRecyclerView;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;

/* loaded from: classes.dex */
public final class u extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public Object f113877d;

    /* renamed from: e, reason: collision with root package name */
    public int f113878e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ w f113879f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ MaxHeightWxRecyclerView f113880g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ xb5.t f113881h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u(w wVar, MaxHeightWxRecyclerView maxHeightWxRecyclerView, xb5.t tVar, Continuation continuation) {
        super(2, continuation);
        this.f113879f = wVar;
        this.f113880g = maxHeightWxRecyclerView;
        this.f113881h = tVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new u(this.f113879f, this.f113880g, this.f113881h, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((u) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x00b7  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r13) {
        /*
            r12 = this;
            uh5.a r0 = uh5.a.f373049d
            int r1 = r12.f113878e
            com.tencent.mm.plugin.finder.live.wish.view.w r2 = r12.f113879f
            r3 = 3
            r4 = 2
            r5 = 1
            if (r1 == 0) goto L2f
            if (r1 == r5) goto L2b
            if (r1 == r4) goto L22
            if (r1 != r3) goto L1a
            java.lang.Object r0 = r12.f113877d
            m82.h r0 = (m82.h) r0
            kotlin.ResultKt.throwOnFailure(r13)
            goto Ld0
        L1a:
            java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r13.<init>(r0)
            throw r13
        L22:
            java.lang.Object r1 = r12.f113877d
            m82.h r1 = (m82.h) r1
            kotlin.ResultKt.throwOnFailure(r13)
            goto Lb3
        L2b:
            kotlin.ResultKt.throwOnFailure(r13)
            goto L8b
        L2f:
            kotlin.ResultKt.throwOnFailure(r13)
            r2.getClass()
            wq4.bm1 r13 = new wq4.bm1
            r13.<init>()
            com.tencent.mm.plugin.finder.live.view.k0 r1 = qb2.nc.f334687d
            if (r1 == 0) goto L4c
            java.lang.Class<zd2.v0> r6 = zd2.v0.class
            androidx.lifecycle.c1 r1 = r1.business(r6)
            zd2.v0 r1 = (zd2.v0) r1
            if (r1 == 0) goto L4c
            java.lang.String r1 = r1.f444185n
            if (r1 != 0) goto L4e
        L4c:
            java.lang.String r1 = ""
        L4e:
            r13.set(r5, r1)
            com.tencent.mm.modelbase.l r1 = new com.tencent.mm.modelbase.l
            r1.<init>()
            r6 = 8687(0x21ef, float:1.2173E-41)
            r1.f66577d = r6
            java.lang.String r6 = "/cgi-bin/micromsg-bin/finderlivegetgiftwallinfo"
            r1.f66576c = r6
            r1.f66574a = r13
            wq4.cm1 r13 = new wq4.cm1
            r13.<init>()
            r1.f66575b = r13
            com.tencent.mm.modelbase.o r13 = r1.a()
            java.lang.Class<pp2.b5> r1 = pp2.b5.class
            bv4.m r1 = bv4.n0.c(r1)
            pp2.b5 r1 = (pp2.b5) r1
            q42.e r1 = (q42.e) r1
            com.tencent.mm.modelbase.i r1 = r1.aa()
            r1.k(r13)
            qp2.j r1 = (qp2.j) r1
            kotlinx.coroutines.o0 r13 = kotlinx.coroutines.p1.f293214a
            kotlinx.coroutines.f3 r13 = kotlinx.coroutines.internal.b0.f293133a
            r12.f113878e = r5
            java.lang.Object r13 = m82.g.a(r1, r13, r12)
            if (r13 != r0) goto L8b
            return r0
        L8b:
            r1 = r13
            m82.h r1 = (m82.h) r1
            com.tencent.mm.plugin.finder.live.wish.view.w r8 = r12.f113879f
            com.tencent.mm.view.recyclerview.MaxHeightWxRecyclerView r9 = r12.f113880g
            xb5.t r10 = r12.f113881h
            boolean r13 = r1 instanceof m82.i
            if (r13 == 0) goto Lb3
            th5.l r13 = r1.f303344a
            if (r13 != 0) goto La0
            th5.l r13 = r12.getContext()
        La0:
            com.tencent.mm.plugin.finder.live.wish.view.t r11 = new com.tencent.mm.plugin.finder.live.wish.view.t
            r7 = 0
            r5 = r11
            r6 = r1
            r5.<init>(r6, r7, r8, r9, r10)
            r12.f113877d = r1
            r12.f113878e = r4
            java.lang.Object r13 = kotlinx.coroutines.l.g(r13, r11, r12)
            if (r13 != r0) goto Lb3
            return r0
        Lb3:
            boolean r13 = r1 instanceof m82.b
            if (r13 == 0) goto Ld0
            th5.l r13 = r1.f303344a
            if (r13 != 0) goto Lbf
            th5.l r13 = r12.getContext()
        Lbf:
            com.tencent.mm.plugin.finder.live.wish.view.s r4 = new com.tencent.mm.plugin.finder.live.wish.view.s
            r5 = 0
            r4.<init>(r1, r5, r2)
            r12.f113877d = r1
            r12.f113878e = r3
            java.lang.Object r13 = kotlinx.coroutines.l.g(r13, r4, r12)
            if (r13 != r0) goto Ld0
            return r0
        Ld0:
            oh5.f0 r13 = oh5.f0.f319900a
            return r13
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.live.wish.view.u.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
