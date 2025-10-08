package com.tencent.mm.plugin.finder.live.widget;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import wq4.a72;

/* loaded from: classes.dex */
public final class cq extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f111471d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ dq f111472e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cq(dq dqVar, Continuation continuation) {
        super(2, continuation);
        this.f111472e = dqVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new cq(this.f111472e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((cq) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        a72 a72Var;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f111471d;
        dq dqVar = this.f111472e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            this.f111471d = 1;
            obj = dqVar.R3(false, this);
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        oh5.l lVar = (oh5.l) obj;
        if (lVar != null && (a72Var = (a72) lVar.f319907d) != null) {
            ((kotlinx.coroutines.flow.g3) ((zd2.z0) dqVar.getStore().business(zd2.z0.class)).f444367n).i(a72Var);
            if (com.tencent.mm.sdk.platformtools.x8.K0(a72Var.getString(3)) && com.tencent.mm.sdk.platformtools.x8.K0(a72Var.getString(2))) {
                ((kotlinx.coroutines.flow.g3) ((zd2.z0) dqVar.getStore().business(zd2.z0.class)).f444367n).i(null);
            }
        }
        return oh5.f0.f319900a;
    }
}
