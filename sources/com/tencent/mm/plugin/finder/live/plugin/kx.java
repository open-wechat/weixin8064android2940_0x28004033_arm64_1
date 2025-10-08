package com.tencent.mm.plugin.finder.live.plugin;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import org.json.JSONException;

/* loaded from: classes3.dex */
public final class kx extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f107240d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ mx f107241e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kx(mx mxVar, Continuation continuation) {
        super(2, continuation);
        this.f107241e = mxVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new kx(this.f107241e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((kx) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) throws JSONException {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f107240d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            this.f107240d = 1;
            if (kotlinx.coroutines.j1.b(2000L, this) == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        mx mxVar = this.f107241e;
        if (mxVar.u0() == 8) {
            ec2.r.b(ec2.r.f220444a, 1, null, null, 6, null);
        }
        mxVar.s1();
        ci ciVar = (ci) mxVar.W0(ci.class);
        if (ciVar != null) {
            ciVar.K0(8);
        }
        y62.ct ctVar = (y62.ct) mxVar.T0(y62.ct.class);
        if (ctVar != null) {
            ctVar.R3(mxVar);
        }
        return oh5.f0.f319900a;
    }
}
