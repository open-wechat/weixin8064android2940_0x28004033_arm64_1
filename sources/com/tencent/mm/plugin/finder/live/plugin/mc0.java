package com.tencent.mm.plugin.finder.live.plugin;

import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class mc0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public Object f107427d;

    /* renamed from: e, reason: collision with root package name */
    public int f107428e;

    /* renamed from: f, reason: collision with root package name */
    public /* synthetic */ Object f107429f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ kotlinx.coroutines.e1 f107430g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ uc0 f107431h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mc0(kotlinx.coroutines.e1 e1Var, uc0 uc0Var, Continuation continuation) {
        super(2, continuation);
        this.f107430g = e1Var;
        this.f107431h = uc0Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        mc0 mc0Var = new mc0(this.f107430g, this.f107431h, continuation);
        mc0Var.f107429f = obj;
        return mc0Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((mc0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0075 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0076  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r14) {
        /*
            Method dump skipped, instructions count: 279
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.live.plugin.mc0.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
