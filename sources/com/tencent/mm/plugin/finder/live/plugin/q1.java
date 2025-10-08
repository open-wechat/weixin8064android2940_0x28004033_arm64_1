package com.tencent.mm.plugin.finder.live.plugin;

import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class q1 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f107911d;

    /* renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f107912e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ l3 f107913f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q1(l3 l3Var, Continuation continuation) {
        super(2, continuation);
        this.f107913f = l3Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        q1 q1Var = new q1(this.f107913f, continuation);
        q1Var.f107912e = obj;
        return q1Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((q1) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x00c3  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r26) {
        /*
            Method dump skipped, instructions count: 223
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.live.plugin.q1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
