package y62;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class i9 extends vh5.l implements di5.p {

    /* renamed from: d */
    public final /* synthetic */ l9 f430897d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i9(l9 l9Var, Continuation continuation) {
        super(2, continuation);
        this.f430897d = l9Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new i9(this.f430897d, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        i9 i9Var = (i9) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        i9Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        md2.k4 k4Var = md2.k4.f304092a;
        l9 l9Var = this.f430897d;
        boolean zI1 = k4Var.I1(l9Var.getStore().getLiveRoomData());
        com.tencent.mm.sdk.platformtools.m2.j("LiveAnchorDataPanelController", "onLiveMsg: isStartPolling=" + l9Var.f431172m + ", isDataPanelEnable=" + zI1, null);
        if (!l9Var.f431172m) {
            l9.N3(l9Var, "onLiveMsg");
        } else if (!zI1) {
            l9Var.R3("onLiveMsgDisable");
        }
        return oh5.f0.f319900a;
    }
}
