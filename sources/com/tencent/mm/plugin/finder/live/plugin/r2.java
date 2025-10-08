package com.tencent.mm.plugin.finder.live.plugin;

import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class r2 extends vh5.l implements di5.p {

    /* renamed from: d */
    public Object f108044d;

    /* renamed from: e */
    public Object f108045e;

    /* renamed from: f */
    public int f108046f;

    /* renamed from: g */
    public final /* synthetic */ l3 f108047g;

    /* renamed from: h */
    public final /* synthetic */ di5.a f108048h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r2(l3 l3Var, di5.a aVar, Continuation continuation) {
        super(2, continuation);
        this.f108047g = l3Var;
        this.f108048h = aVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new r2(this.f108047g, this.f108048h, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((r2) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:64:0x00b5  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r17) {
        /*
            Method dump skipped, instructions count: 211
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.live.plugin.r2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
