package com.tencent.mm.plugin.finder.live.viewmodel;

import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class y0 extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f111064d;

    /* renamed from: e */
    public /* synthetic */ Object f111065e;

    /* renamed from: f */
    public final /* synthetic */ a1 f111066f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y0(a1 a1Var, Continuation continuation) {
        super(2, continuation);
        this.f111066f = a1Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        y0 y0Var = new y0(this.f111066f, continuation);
        y0Var.f111065e = obj;
        return y0Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((y0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:50:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00c6  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r13) {
        /*
            Method dump skipped, instructions count: 217
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.live.viewmodel.y0.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
