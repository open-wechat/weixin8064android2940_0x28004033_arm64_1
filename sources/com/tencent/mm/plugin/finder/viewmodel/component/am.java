package com.tencent.mm.plugin.finder.viewmodel.component;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class am extends vh5.l implements di5.p {

    /* renamed from: d */
    public Object f125762d;

    /* renamed from: e */
    public int f125763e;

    /* renamed from: f */
    public final /* synthetic */ boolean f125764f;

    /* renamed from: g */
    public final /* synthetic */ cm f125765g;

    /* renamed from: h */
    public final /* synthetic */ sf2.q6 f125766h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public am(boolean z16, cm cmVar, sf2.q6 q6Var, Continuation continuation) {
        super(2, continuation);
        this.f125764f = z16;
        this.f125765g = cmVar;
        this.f125766h = q6Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new am(this.f125764f, this.f125765g, this.f125766h, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((am) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:107:0x0138  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r17) {
        /*
            Method dump skipped, instructions count: 459
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.viewmodel.component.am.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
