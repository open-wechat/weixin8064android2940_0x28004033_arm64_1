package com.tencent.mm.plugin.finder.live.viewmodel;

import android.content.Context;
import android.content.res.Resources;
import com.tencent.mm.ui.MMActivity;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import org.json.JSONException;
import wq4.k21;
import wq4.sv1;

/* loaded from: classes.dex */
public final class n4 extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f110824d;

    /* renamed from: e */
    public final /* synthetic */ w4 f110825e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n4(w4 w4Var, Continuation continuation) {
        super(2, continuation);
        this.f110825e = w4Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new n4(this.f110825e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((n4) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) throws JSONException, Resources.NotFoundException {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f110824d;
        cc2.d2 d2Var = cc2.g2.f22260l;
        w4 w4Var = this.f110825e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            Context contextB3 = w4Var.B3();
            String strE = np2.c.e(w4Var.B3());
            this.f110824d = 1;
            obj = d2Var.b(contextB3, "LivePost", strE, this);
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        k21 k21Var = (k21) obj;
        MMActivity mMActivityA3 = w4Var.A3();
        if (mMActivityA3 != null) {
            d2Var.e(mMActivityA3, k21Var != null ? (sv1) k21Var.getCustom(4) : null, ((zd2.v0) w4Var.business(zd2.v0.class)).f444132c6, false);
        }
        return oh5.f0.f319900a;
    }
}
