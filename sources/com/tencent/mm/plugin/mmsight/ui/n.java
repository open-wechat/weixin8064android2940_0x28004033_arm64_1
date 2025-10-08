package com.tencent.mm.plugin.mmsight.ui;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes13.dex */
public final class n extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ q f140573d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(q qVar, Continuation continuation) {
        super(2, continuation);
        this.f140573d = qVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new n(this.f140573d, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((n) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        a aVar2 = this.f140573d.f140606k;
        if (aVar2 == null) {
            return null;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImproveMMSightCircularProgressBar", "onAnimationEnd", null);
        b2 b2Var = ((d) aVar2).f140509a.f140338m;
        if (b2Var != null) {
            b2Var.a(true);
        }
        return oh5.f0.f319900a;
    }
}
