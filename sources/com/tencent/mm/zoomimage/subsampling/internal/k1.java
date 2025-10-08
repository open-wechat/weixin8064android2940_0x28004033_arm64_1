package com.tencent.mm.zoomimage.subsampling.internal;

import kotlin.coroutines.Continuation;

/* loaded from: classes14.dex */
public final class k1 extends vh5.l implements di5.p {

    /* renamed from: d */
    public Object f201599d;

    /* renamed from: e */
    public int f201600e;

    /* renamed from: f */
    public /* synthetic */ Object f201601f;

    /* renamed from: g */
    public final /* synthetic */ v1 f201602g;

    /* renamed from: h */
    public final /* synthetic */ va5.m f201603h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k1(v1 v1Var, va5.m mVar, Continuation continuation) {
        super(2, continuation);
        this.f201602g = v1Var;
        this.f201603h = mVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        k1 k1Var = new k1(this.f201602g, this.f201603h, continuation);
        k1Var.f201601f = obj;
        return k1Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((k1) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:94:0x01b8  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r17) {
        /*
            Method dump skipped, instructions count: 530
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.zoomimage.subsampling.internal.k1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
