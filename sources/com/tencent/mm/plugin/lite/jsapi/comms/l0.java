package com.tencent.mm.plugin.lite.jsapi.comms;

import com.tencent.mm.feature.emoji.api.o6;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class l0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f135101d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f135102e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ m0 f135103f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l0(String str, m0 m0Var, Continuation continuation) {
        super(2, continuation);
        this.f135102e = str;
        this.f135103f = m0Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new l0(this.f135102e, this.f135103f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((l0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) throws JSONException {
        JSONObject jSONObject;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f135101d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            o6 o6Var = (o6) bv4.n0.c(o6.class);
            if (o6Var == null) {
                jSONObject = null;
                this.f135103f.f134947f.d(jSONObject, false);
                return oh5.f0.f319900a;
            }
            String productId = this.f135102e;
            kotlin.jvm.internal.o.f(productId, "$productId");
            this.f135101d = 1;
            obj = ((com.tencent.mm.feature.emoji.r3) o6Var).Ka(productId, this);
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
        this.f135103f.f134947f.d(jSONObject, false);
        return oh5.f0.f319900a;
    }
}
