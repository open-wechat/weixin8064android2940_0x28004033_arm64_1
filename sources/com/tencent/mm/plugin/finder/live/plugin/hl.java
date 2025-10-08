package com.tencent.mm.plugin.finder.live.plugin;

import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class hl extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f106895d;

    /* renamed from: e */
    public /* synthetic */ Object f106896e;

    /* renamed from: f */
    public final /* synthetic */ ll f106897f;

    /* renamed from: g */
    public final /* synthetic */ z52.h f106898g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hl(ll llVar, z52.h hVar, Continuation continuation) {
        super(2, continuation);
        this.f106897f = llVar;
        this.f106898g = hVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        hl hlVar = new hl(this.f106897f, this.f106898g, continuation);
        hlVar.f106896e = obj;
        return hlVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((hl) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:103:0x00d4, code lost:
    
        return oh5.f0.f319900a;
     */
    /* JADX WARN: Removed duplicated region for block: B:109:0x00d1 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0022 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:98:0x00b2  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r13) {
        /*
            r12 = this;
            uh5.a r0 = uh5.a.f373049d
            int r1 = r12.f106895d
            r2 = 1
            if (r1 == 0) goto L19
            if (r1 != r2) goto L11
            java.lang.Object r1 = r12.f106896e
            kotlinx.coroutines.x0 r1 = (kotlinx.coroutines.x0) r1
            kotlin.ResultKt.throwOnFailure(r13)
            goto L21
        L11:
            java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r13.<init>(r0)
            throw r13
        L19:
            kotlin.ResultKt.throwOnFailure(r13)
            java.lang.Object r13 = r12.f106896e
            kotlinx.coroutines.x0 r13 = (kotlinx.coroutines.x0) r13
            r1 = r13
        L21:
            r13 = r12
        L22:
            com.tencent.mm.plugin.finder.live.plugin.ll r3 = r13.f106897f
            java.util.concurrent.ConcurrentLinkedQueue r4 = r3.f107358v
            boolean r4 = r4.isEmpty()
            r4 = r4 ^ r2
            if (r4 == 0) goto Ld2
            boolean r4 = kotlinx.coroutines.y0.h(r1)
            if (r4 == 0) goto Ld2
            java.util.concurrent.ConcurrentLinkedQueue r4 = r3.f107358v
            java.lang.Object r4 = r4.poll()
            wq4.vo1 r4 = (wq4.vo1) r4
            if (r4 != 0) goto L3f
            goto Ld2
        L3f:
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            java.lang.String r6 = "start random gift animation, animation_id:"
            r5.<init>(r6)
            r6 = 0
            java.lang.String r7 = r4.getString(r6)
            r5.append(r7)
            java.lang.String r5 = r5.toString()
            java.lang.String r7 = "Finder.FinderLiveGiftPlayPlugin"
            r8 = 0
            com.tencent.mm.sdk.platformtools.m2.j(r7, r5, r8)
            z52.h r5 = r13.f106898g
            wq4.sf4 r5 = r5.field_multiAnimationList
            if (r5 == 0) goto L88
            java.util.LinkedList r5 = r5.getList(r6)
            if (r5 == 0) goto L88
            java.util.Iterator r5 = r5.iterator()
        L68:
            boolean r9 = r5.hasNext()
            if (r9 == 0) goto L84
            java.lang.Object r9 = r5.next()
            r10 = r9
            wq4.rf4 r10 = (wq4.rf4) r10
            java.lang.String r10 = r10.getString(r6)
            java.lang.String r11 = r4.getString(r6)
            boolean r10 = kotlin.jvm.internal.o.b(r10, r11)
            if (r10 == 0) goto L68
            goto L85
        L84:
            r9 = r8
        L85:
            wq4.rf4 r9 = (wq4.rf4) r9
            goto L89
        L88:
            r9 = r8
        L89:
            if (r9 != 0) goto L91
            java.lang.String r3 = "start random gift animation, multiAnimation null"
            com.tencent.mm.sdk.platformtools.m2.j(r7, r3, r8)
            goto L22
        L91:
            boolean r4 = r3.v0()
            if (r4 == 0) goto La5
            r4 = 2
            com.tencent.mm.protobuf.f r4 = r9.getCustom(r4)
            wq4.wf5 r4 = (wq4.wf5) r4
            if (r4 == 0) goto Lb2
            java.lang.String r4 = r4.getString(r6)
            goto Lb3
        La5:
            com.tencent.mm.protobuf.f r4 = r9.getCustom(r2)
            wq4.wf5 r4 = (wq4.wf5) r4
            if (r4 == 0) goto Lb2
            java.lang.String r4 = r4.getString(r6)
            goto Lb3
        Lb2:
            r4 = r8
        Lb3:
            com.tencent.mm.view.MMPAGView r5 = r3.f107352p
            r6 = 3
            r5.setScaleMode(r6)
            com.tencent.mm.view.MMPAGView r5 = r3.f107352p
            r5.setRepeatCount(r2)
            kotlinx.coroutines.o0 r5 = kotlinx.coroutines.p1.f293214a
            kotlinx.coroutines.f3 r5 = kotlinx.coroutines.internal.b0.f293133a
            com.tencent.mm.plugin.finder.live.plugin.gl r6 = new com.tencent.mm.plugin.finder.live.plugin.gl
            r6.<init>(r3, r4, r8)
            r13.f106896e = r1
            r13.f106895d = r2
            java.lang.Object r3 = kotlinx.coroutines.l.g(r5, r6, r13)
            if (r3 != r0) goto L22
            return r0
        Ld2:
            oh5.f0 r13 = oh5.f0.f319900a
            return r13
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.live.plugin.hl.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
