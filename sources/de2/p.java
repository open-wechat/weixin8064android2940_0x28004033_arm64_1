package de2;

import com.tencent.mm.plugin.finder.live.controller.base.LiveRoomControllerStore;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import wq4.hq1;

/* loaded from: classes3.dex */
public final class p extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f210491d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ k4 f210492e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f210493f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(k4 k4Var, String str, Continuation continuation) {
        super(2, continuation);
        this.f210492e = k4Var;
        this.f210493f = str;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new p(this.f210492e, this.f210493f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((p) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        xd2.m data;
        LiveRoomControllerStore liveRoomControllerStore;
        k72.r0 r0Var;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f210491d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            td2.a aVar2 = this.f210492e.f389172c;
            if (aVar2 != null && (data = aVar2.getData()) != null && (liveRoomControllerStore = data.f422692f) != null && (r0Var = (k72.r0) liveRoomControllerStore.controller(k72.r0.class)) != null) {
                hq1 hq1Var = new hq1();
                hq1Var.f400959d = this.f210493f;
                this.f210491d = 1;
                obj = r0Var.O3(12, hq1Var, false, this);
                if (obj == aVar) {
                    return aVar;
                }
            }
            return oh5.f0.f319900a;
        }
        if (i16 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        return oh5.f0.f319900a;
    }
}
