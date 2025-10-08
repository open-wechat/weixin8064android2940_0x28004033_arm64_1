package com.tencent.mm.plugin.finder.live.plugin;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class kd0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public Object f107164d;

    /* renamed from: e, reason: collision with root package name */
    public int f107165e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ ld0 f107166f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kd0(ld0 ld0Var, Continuation continuation) {
        super(2, continuation);
        this.f107166f = ld0Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new kd0(this.f107166f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((kd0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        zk2.l lVar;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f107165e;
        ld0 ld0Var = this.f107166f;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            Object obj2 = ld0Var.f107311x;
            zk2.l lVar2 = obj2 instanceof zk2.l ? (zk2.l) obj2 : null;
            if (lVar2 != null) {
                this.f107164d = lVar2;
                this.f107165e = 1;
                if (lVar2.o(null, null, this) == aVar) {
                    return aVar;
                }
                lVar = lVar2;
            }
            com.tencent.mm.sdk.platformtools.m2.j(ld0Var.f107309v, "playAutoAnimate", null);
            return oh5.f0.f319900a;
        }
        if (i16 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        lVar = (zk2.l) this.f107164d;
        ResultKt.throwOnFailure(obj);
        lVar.q();
        com.tencent.mm.sdk.platformtools.m2.j(ld0Var.f107309v, "playAutoAnimate", null);
        return oh5.f0.f319900a;
    }
}
