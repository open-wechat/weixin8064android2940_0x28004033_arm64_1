package com.tencent.mm.plugin.lite.jsapi.comms;

import com.tencent.mm.feature.emoji.api.o6;
import java.util.List;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class h0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f135061d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f135062e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ List f135063f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ i0 f135064g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h0(String str, List list, i0 i0Var, Continuation continuation) {
        super(2, continuation);
        this.f135062e = str;
        this.f135063f = list;
        this.f135064g = i0Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new h0(this.f135062e, this.f135063f, this.f135064g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((h0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) throws JSONException {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f135061d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            o6 o6Var = (o6) bv4.n0.c(o6.class);
            this.f135061d = 1;
            obj = ((com.tencent.mm.feature.emoji.r3) o6Var).Ba(this.f135062e, this.f135063f, this);
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        JSONObject jSONObject = (JSONObject) obj;
        i0 i0Var = this.f135064g;
        if (jSONObject == null) {
            i0Var.f134947f.a("emoticonGetDesc:null data");
        } else {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("result", jSONObject);
            i0Var.f134947f.d(jSONObject2, false);
        }
        return oh5.f0.f319900a;
    }
}
