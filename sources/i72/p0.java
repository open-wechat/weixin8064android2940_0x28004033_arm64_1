package i72;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import wq4.q42;

/* loaded from: classes.dex */
public final class p0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m82.h f267884d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.g0 f267885e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f267886f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p0(m82.h hVar, Continuation continuation, kotlin.jvm.internal.g0 g0Var, String str) {
        super(2, continuation);
        this.f267884d = hVar;
        this.f267885e = g0Var;
        this.f267886f = str;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new p0(this.f267884d, continuation, this.f267885e, this.f267886f);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        p0 p0Var = (p0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        p0Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        q42 q42Var = (q42) ((m82.i) this.f267884d).f303345b;
        Integer num = new Integer(q42Var.getInteger(1));
        if (!Boolean.valueOf(num.intValue() > 0).booleanValue()) {
            num = null;
        }
        int iIntValue = num != null ? num.intValue() : 30;
        kotlin.jvm.internal.g0 g0Var = this.f267885e;
        g0Var.f292780d = iIntValue * 1000;
        com.tencent.mm.sdk.platformtools.m2.j("AnchorMicTRTCController", "repeatNotifySEISync success, source: " + this.f267886f + " nextDelayTime: " + g0Var.f292780d + " next_regular_req_delay_time_s: " + q42Var.getInteger(1), null);
        return oh5.f0.f319900a;
    }
}
