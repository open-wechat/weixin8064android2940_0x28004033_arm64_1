package com.tencent.mm.plugin.finder.live.widget;

import android.content.Context;
import com.tencent.mm.ui.MMActivity;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class te extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f113207d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ue f113208e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public te(ue ueVar, Continuation continuation) {
        super(2, continuation);
        this.f113208e = ueVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new te(this.f113208e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((te) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        ld2.v0 v0Var;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f113207d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            ue ueVar = this.f113208e;
            com.tencent.mm.plugin.finder.live.plugin.i basePlugin = ueVar.getBasePlugin();
            if (basePlugin != null && (v0Var = (ld2.v0) basePlugin.T0(ld2.v0.class)) != null) {
                Context context = ueVar.getContext();
                MMActivity mMActivity = context instanceof MMActivity ? (MMActivity) context : null;
                this.f113207d = 1;
                obj = v0Var.Q3(mMActivity, this);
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
