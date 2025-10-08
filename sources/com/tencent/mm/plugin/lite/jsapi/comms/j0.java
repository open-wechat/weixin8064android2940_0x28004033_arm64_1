package com.tencent.mm.plugin.lite.jsapi.comms;

import com.tencent.mm.feature.emoji.api.o6;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class j0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f135084d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f135085e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ k0 f135086f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j0(String str, k0 k0Var, Continuation continuation) {
        super(2, continuation);
        this.f135085e = str;
        this.f135086f = k0Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new j0(this.f135085e, this.f135086f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((j0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) throws JSONException {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f135084d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            o6 o6Var = (o6) bv4.n0.c(o6.class);
            String designerId = this.f135085e;
            kotlin.jvm.internal.o.f(designerId, "$designerId");
            this.f135084d = 1;
            obj = ((com.tencent.mm.feature.emoji.r3) o6Var).Ia(designerId, this);
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        this.f135086f.f134947f.d((JSONObject) obj, false);
        return oh5.f0.f319900a;
    }
}
