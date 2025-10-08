package fe2;

import com.tencent.mm.plugin.finder.live.controller.base.LiveRoomControllerStore;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import wq4.hq1;

/* loaded from: classes3.dex */
public final class s extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f228308d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ l5 f228309e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s(l5 l5Var, Continuation continuation) {
        super(2, continuation);
        this.f228309e = l5Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new s(this.f228309e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((s) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        xd2.m data;
        LiveRoomControllerStore liveRoomControllerStore;
        k72.r0 r0Var;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f228308d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            l5 l5Var = this.f228309e;
            td2.c cVar = l5Var.f389183c;
            if (cVar != null && (data = cVar.getData()) != null && (liveRoomControllerStore = data.f422692f) != null && (r0Var = (k72.r0) liveRoomControllerStore.controller(k72.r0.class)) != null) {
                hq1 hq1Var = new hq1();
                hq1Var.f400959d = ((zd2.v0) l5Var.c(zd2.v0.class)).k5();
                this.f228308d = 1;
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
