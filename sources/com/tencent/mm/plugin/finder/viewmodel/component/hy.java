package com.tencent.mm.plugin.finder.viewmodel.component;

import com.tencent.mm.R;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes8.dex */
public final class hy extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f126595d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ qy f126596e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ t21.h f126597f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hy(qy qyVar, t21.h hVar, Continuation continuation) {
        super(2, continuation);
        this.f126596e = qyVar;
        this.f126597f = hVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new hy(this.f126596e, this.f126597f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((hy) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        kotlinx.coroutines.q2 q2Var;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f126595d;
        boolean z16 = true;
        qy qyVar = this.f126596e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            kotlinx.coroutines.q2 q2Var2 = qyVar.A;
            if ((q2Var2 != null && ((kotlinx.coroutines.a) q2Var2).a()) && (q2Var = qyVar.A) != null) {
                this.f126595d = 1;
                if (((kotlinx.coroutines.b3) q2Var).S(this) == aVar) {
                    return aVar;
                }
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        String strJ3 = qyVar.J3(qyVar.f127557y);
        if (strJ3 != null && strJ3.length() != 0) {
            z16 = false;
        }
        oh5.f0 f0Var = oh5.f0.f319900a;
        if (z16) {
            com.tencent.mm.sdk.platformtools.m2.e("FinderProjectionScreenUIC", "videoUrl is nullOrNil!!, return", null);
            tw4.u7.makeText(qyVar.getContext(), R.string.d8b, 0).show();
            return f0Var;
        }
        t21.h hVar = this.f126597f;
        qyVar.f127555w = hVar;
        qyVar.f127556x = qyVar.f127557y;
        if (hVar != null) {
            hVar.e(new yx(qyVar, strJ3));
        }
        com.tencent.mm.sdk.platformtools.m2.j("FinderProjectionScreenUIC", "selectDevice: " + qyVar.f127555w, null);
        qyVar.B = null;
        return f0Var;
    }
}
