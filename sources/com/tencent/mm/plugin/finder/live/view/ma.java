package com.tencent.mm.plugin.finder.live.view;

import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class ma extends vh5.l implements di5.p {

    /* renamed from: d */
    public Object f110128d;

    /* renamed from: e */
    public int f110129e;

    /* renamed from: f */
    public final /* synthetic */ ab f110130f;

    /* renamed from: g */
    public final /* synthetic */ rc2.n2 f110131g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ma(ab abVar, rc2.n2 n2Var, Continuation continuation) {
        super(2, continuation);
        this.f110130f = abVar;
        this.f110131g = n2Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new ma(this.f110130f, this.f110131g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((ma) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:84:0x00fb  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r17) {
        /*
            Method dump skipped, instructions count: 278
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.live.view.ma.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
