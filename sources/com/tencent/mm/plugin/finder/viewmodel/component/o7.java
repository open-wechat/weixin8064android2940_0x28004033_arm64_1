package com.tencent.mm.plugin.finder.viewmodel.component;

import kotlin.coroutines.Continuation;

/* loaded from: classes9.dex */
public final class o7 extends vh5.l implements di5.p {

    /* renamed from: d */
    public Object f127263d;

    /* renamed from: e */
    public int f127264e;

    /* renamed from: f */
    public final /* synthetic */ t7 f127265f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o7(t7 t7Var, Continuation continuation) {
        super(2, continuation);
        this.f127265f = t7Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new o7(this.f127265f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((o7) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:60:0x00c3  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r11) {
        /*
            Method dump skipped, instructions count: 266
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.viewmodel.component.o7.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
