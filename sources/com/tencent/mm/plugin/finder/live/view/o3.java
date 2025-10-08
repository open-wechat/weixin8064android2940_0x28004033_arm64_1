package com.tencent.mm.plugin.finder.live.view;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class o3 extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f110180d;

    /* renamed from: e */
    public final /* synthetic */ FinderLiveCameraOptBeautyPowerfulDetailsViewV2 f110181e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o3(FinderLiveCameraOptBeautyPowerfulDetailsViewV2 finderLiveCameraOptBeautyPowerfulDetailsViewV2, Continuation continuation) {
        super(2, continuation);
        this.f110181e = finderLiveCameraOptBeautyPowerfulDetailsViewV2;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new o3(this.f110181e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((o3) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f110180d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            this.f110180d = 1;
            if (kotlinx.coroutines.j1.b(5000L, this) == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        this.f110181e.A.setVisibility(4);
        return oh5.f0.f319900a;
    }
}
