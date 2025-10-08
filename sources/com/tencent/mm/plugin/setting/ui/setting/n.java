package com.tencent.mm.plugin.setting.ui.setting;

import kotlin.coroutines.Continuation;

/* loaded from: classes9.dex */
public final class n extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ w80.a2 f151832d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ v f151833e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(w80.a2 a2Var, v vVar, Continuation continuation) {
        super(2, continuation);
        this.f151832d = a2Var;
        this.f151833e = vVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new n(this.f151832d, this.f151833e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) throws Throwable {
        n nVar = (n) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        nVar.invokeSuspend(f0Var);
        return f0Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0026  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r18) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 399
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.setting.ui.setting.n.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
