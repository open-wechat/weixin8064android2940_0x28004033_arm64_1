package com.tencent.mm.plugin.finder.live.viewmodel;

import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class i7 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f110696d;

    /* renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f110697e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ w7 f110698f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i7(w7 w7Var, Continuation continuation) {
        super(2, continuation);
        this.f110698f = w7Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        i7 i7Var = new i7(this.f110698f, continuation);
        i7Var.f110697e = obj;
        return i7Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((i7) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00c6  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r13) {
        /*
            Method dump skipped, instructions count: 217
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.live.viewmodel.i7.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
