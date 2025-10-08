package com.tencent.mm.plugin.finder.profile.uic;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class ch extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f116666d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ FinderProfileTabUIC f116667e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ch(FinderProfileTabUIC finderProfileTabUIC, Continuation continuation) {
        super(2, continuation);
        this.f116667e = finderProfileTabUIC;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new ch(this.f116667e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((ch) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x00d9  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r13) {
        /*
            Method dump skipped, instructions count: 250
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.profile.uic.ch.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
