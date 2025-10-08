package com.tencent.mm.plugin.finder.live.view;

import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class ya extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m82.h f110418d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ab f110419e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f110420f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ya(m82.h hVar, Continuation continuation, ab abVar, int i16) {
        super(2, continuation);
        this.f110418d = hVar;
        this.f110419e = abVar;
        this.f110420f = i16;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new ya(this.f110418d, continuation, this.f110419e, this.f110420f);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        ya yaVar = (ya) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        yaVar.invokeSuspend(f0Var);
        return f0Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00e3  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r12) {
        /*
            Method dump skipped, instructions count: 358
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.live.view.ya.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
