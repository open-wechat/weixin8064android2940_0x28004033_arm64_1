package com.tencent.mm.plugin.finder.viewmodel.component;

import kotlin.coroutines.Continuation;

/* loaded from: classes9.dex */
public final class w8 extends vh5.l implements di5.p {

    /* renamed from: d */
    public Object f128167d;

    /* renamed from: e */
    public int f128168e;

    /* renamed from: f */
    public final /* synthetic */ b9 f128169f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w8(b9 b9Var, Continuation continuation) {
        super(2, continuation);
        this.f128169f = b9Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new w8(this.f128169f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((w8) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:60:0x00c1  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r12) {
        /*
            Method dump skipped, instructions count: 262
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.viewmodel.component.w8.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
