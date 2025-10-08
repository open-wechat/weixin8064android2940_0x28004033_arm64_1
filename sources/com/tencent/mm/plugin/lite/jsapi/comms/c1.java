package com.tencent.mm.plugin.lite.jsapi.comms;

import com.tencent.mm.feature.emoji.api.o6;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class c1 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f135011d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f135012e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ d1 f135013f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c1(String str, d1 d1Var, Continuation continuation) {
        super(2, continuation);
        this.f135012e = str;
        this.f135013f = d1Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new c1(this.f135012e, this.f135013f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((c1) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) throws JSONException {
        JSONObject jSONObject;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f135011d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            o6 o6Var = (o6) bv4.n0.c(o6.class);
            if (o6Var == null) {
                jSONObject = null;
                this.f135013f.f134947f.d(jSONObject, false);
                return oh5.f0.f319900a;
            }
            String productId = this.f135012e;
            kotlin.jvm.internal.o.f(productId, "$productId");
            this.f135011d = 1;
            obj = ((com.tencent.mm.feature.emoji.r3) o6Var).ya(productId, this);
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        jSONObject = (JSONObject) obj;
        this.f135013f.f134947f.d(jSONObject, false);
        return oh5.f0.f319900a;
    }
}
