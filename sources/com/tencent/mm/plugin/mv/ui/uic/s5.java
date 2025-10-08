package com.tencent.mm.plugin.mv.ui.uic;

import kotlin.coroutines.Continuation;

/* loaded from: classes10.dex */
public final class s5 extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f142624d;

    /* renamed from: e */
    public final /* synthetic */ z5 f142625e;

    /* renamed from: f */
    public final /* synthetic */ xa3.q f142626f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s5(z5 z5Var, xa3.q qVar, Continuation continuation) {
        super(2, continuation);
        this.f142625e = z5Var;
        this.f142626f = qVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new s5(this.f142625e, this.f142626f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((s5) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:130:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x0105  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r19) {
        /*
            Method dump skipped, instructions count: 727
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.mv.ui.uic.s5.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
