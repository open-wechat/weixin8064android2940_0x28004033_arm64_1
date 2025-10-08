package i72;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class o0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m82.h f267865d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f267866e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.g0 f267867f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o0(m82.h hVar, Continuation continuation, String str, kotlin.jvm.internal.g0 g0Var) {
        super(2, continuation);
        this.f267865d = hVar;
        this.f267866e = str;
        this.f267867f = g0Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new o0(this.f267865d, continuation, this.f267866e, this.f267867f);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        o0 o0Var = (o0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        o0Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        com.tencent.mm.sdk.platformtools.m2.j("AnchorMicTRTCController", "repeatNotifySEISync source: " + this.f267866e + " fail: " + ((m82.a) ((m82.b) this.f267865d).f303333b), null);
        this.f267867f.f292780d = 30000L;
        return oh5.f0.f319900a;
    }
}
