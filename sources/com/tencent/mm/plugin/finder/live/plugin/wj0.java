package com.tencent.mm.plugin.finder.live.plugin;

import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class wj0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public Object f108884d;

    /* renamed from: e, reason: collision with root package name */
    public int f108885e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ mk0 f108886f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ boolean f108887g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wj0(mk0 mk0Var, boolean z16, Continuation continuation) {
        super(2, continuation);
        this.f108886f = mk0Var;
        this.f108887g = z16;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new wj0(this.f108886f, this.f108887g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((wj0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x00ed  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r13) {
        /*
            Method dump skipped, instructions count: 264
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.live.plugin.wj0.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
