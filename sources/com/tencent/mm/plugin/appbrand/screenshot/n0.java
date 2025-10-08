package com.tencent.mm.plugin.appbrand.screenshot;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.e1;

/* loaded from: classes7.dex */
public final class n0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f83394d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ e1 f83395e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f83396f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f83397g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n0(e1 e1Var, String str, String str2, Continuation continuation) {
        super(2, continuation);
        this.f83395e = e1Var;
        this.f83396f = str;
        this.f83397g = str2;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new n0(this.f83395e, this.f83396f, this.f83397g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((n0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f83394d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            this.f83394d = 1;
            if (this.f83395e.f(this) == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        df0.a.c(new RecordScreenshotTakeReactor$ScreenshotMoveInfo(this.f83396f, this.f83397g), m0.f83393d, null, 4, null);
        return oh5.f0.f319900a;
    }
}
