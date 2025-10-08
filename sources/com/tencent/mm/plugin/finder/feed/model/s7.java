package com.tencent.mm.plugin.finder.feed.model;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class s7 extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f102462d;

    /* renamed from: e */
    public final /* synthetic */ u7 f102463e;

    /* renamed from: f */
    public final /* synthetic */ com.tencent.mm.plugin.finder.feed.model.internal.n0 f102464f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s7(u7 u7Var, com.tencent.mm.plugin.finder.feed.model.internal.n0 n0Var, Continuation continuation) {
        super(2, continuation);
        this.f102463e = u7Var;
        this.f102464f = n0Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new s7(this.f102463e, this.f102464f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((s7) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:69:0x004d  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r14) {
        /*
            Method dump skipped, instructions count: 222
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.feed.model.s7.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
