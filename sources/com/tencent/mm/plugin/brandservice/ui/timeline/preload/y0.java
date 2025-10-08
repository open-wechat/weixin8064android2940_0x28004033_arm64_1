package com.tencent.mm.plugin.brandservice.ui.timeline.preload;

import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class y0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f89102d;

    /* renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f89103e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ long f89104f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f89105g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f89106h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y0(long j16, String str, Continuation continuation, int i16) {
        super(2, continuation);
        this.f89104f = j16;
        this.f89105g = str;
        this.f89106h = i16;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        y0 y0Var = new y0(this.f89104f, this.f89105g, continuation, this.f89106h);
        y0Var.f89103e = obj;
        return y0Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((y0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:69:0x01b8  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r15) {
        /*
            Method dump skipped, instructions count: 795
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.brandservice.ui.timeline.preload.y0.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
