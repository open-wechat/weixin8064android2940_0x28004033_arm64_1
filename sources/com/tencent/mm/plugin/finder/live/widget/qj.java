package com.tencent.mm.plugin.finder.live.widget;

import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class qj extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f112938d;

    /* renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f112939e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f112940f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ uj f112941g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.h0 f112942h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qj(String str, uj ujVar, kotlin.jvm.internal.h0 h0Var, Continuation continuation) {
        super(2, continuation);
        this.f112940f = str;
        this.f112941g = ujVar;
        this.f112942h = h0Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        qj qjVar = new qj(this.f112940f, this.f112941g, this.f112942h, continuation);
        qjVar.f112939e = obj;
        return qjVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((qj) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x00ff  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r22) {
        /*
            Method dump skipped, instructions count: 293
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.live.widget.qj.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
