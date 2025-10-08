package com.tencent.mm.plugin.finder.live.widget;

import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class x40 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public Object f113615d;

    /* renamed from: e, reason: collision with root package name */
    public Object f113616e;

    /* renamed from: f, reason: collision with root package name */
    public int f113617f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ g50 f113618g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x40(g50 g50Var, Continuation continuation) {
        super(2, continuation);
        this.f113618g = g50Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new x40(this.f113618g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((x40) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x0124  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0161 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:82:0x02be  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r26) {
        /*
            Method dump skipped, instructions count: 1772
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.live.widget.x40.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
