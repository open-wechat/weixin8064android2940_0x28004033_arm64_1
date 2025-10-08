package com.tencent.mm.plugin.finder.live.widget;

import android.content.Context;
import com.tencent.mm.ui.MMActivity;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class zh extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f113799d;

    /* renamed from: e */
    public final /* synthetic */ di f113800e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zh(di diVar, Continuation continuation) {
        super(2, continuation);
        this.f113800e = diVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new zh(this.f113800e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((zh) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        ld2.v0 v0Var;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f113799d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            di diVar = this.f113800e;
            diVar.b();
            com.tencent.mm.plugin.finder.live.plugin.i basePlugin = diVar.getBasePlugin();
            if (basePlugin != null && (v0Var = (ld2.v0) basePlugin.T0(ld2.v0.class)) != null) {
                Context context = diVar.getContext();
                MMActivity mMActivity = context instanceof MMActivity ? (MMActivity) context : null;
                this.f113799d = 1;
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
