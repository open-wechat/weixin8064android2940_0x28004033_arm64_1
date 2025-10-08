package com.tencent.mm.plugin.webview.webcompt;

import kotlin.Result;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import wq4.zr3;

/* loaded from: classes6.dex */
public final class r0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f1 f177699d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ lf0.g f177700e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ zr3 f177701f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Continuation f177702g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.h0 f177703h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.jsruntime.r f177704i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r0(f1 f1Var, lf0.g gVar, zr3 zr3Var, Continuation continuation, kotlin.jvm.internal.h0 h0Var, com.tencent.mm.plugin.appbrand.jsruntime.r rVar) {
        super(0);
        this.f177699d = f1Var;
        this.f177700e = gVar;
        this.f177701f = zr3Var;
        this.f177702g = continuation;
        this.f177703h = h0Var;
        this.f177704i = rVar;
    }

    @Override // di5.a
    public Object invoke() {
        Continuation continuation = this.f177702g;
        f1 f1Var = this.f177699d;
        try {
            continuation.resumeWith(Result.m311constructorimpl(f1.b(f1Var, this.f177700e, this.f177701f)));
        } catch (Exception e16) {
            if (e16 instanceof i0) {
                ((di5.l) this.f177703h.f292782d).invoke(e16);
            } else {
                String str = "WeixinWebCompt.onError(" + e16.getMessage() + ')';
                h0 h0Var = f1.f177608e;
                f1Var.h(this.f177704i, str);
            }
            Result.Companion companion = Result.INSTANCE;
            continuation.resumeWith(Result.m311constructorimpl(ResultKt.createFailure(e16)));
        }
        return oh5.f0.f319900a;
    }
}
