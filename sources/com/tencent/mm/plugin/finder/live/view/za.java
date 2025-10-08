package com.tencent.mm.plugin.finder.live.view;

import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class za extends vh5.l implements di5.p {

    /* renamed from: d */
    public Object f110451d;

    /* renamed from: e */
    public int f110452e;

    /* renamed from: f */
    public final /* synthetic */ ab f110453f;

    /* renamed from: g */
    public final /* synthetic */ int f110454g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public za(ab abVar, int i16, Continuation continuation) {
        super(2, continuation);
        this.f110453f = abVar;
        this.f110454g = i16;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new za(this.f110453f, this.f110454g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((za) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:84:0x0107  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r18) {
        /*
            Method dump skipped, instructions count: 290
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.live.view.za.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
