package t91;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public final class w extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f362709d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ z f362710e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ x0 f362711f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f362712g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ String f362713h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ JSONObject f362714i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w(z zVar, x0 x0Var, String str, String str2, JSONObject jSONObject, Continuation continuation) {
        super(2, continuation);
        this.f362710e = zVar;
        this.f362711f = x0Var;
        this.f362712g = str;
        this.f362713h = str2;
        this.f362714i = jSONObject;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new w(this.f362710e, this.f362711f, this.f362712g, this.f362713h, this.f362714i, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((w) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) throws JSONException {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f362709d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            this.f362709d = 1;
            obj = this.f362710e.b(this);
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        oh5.f0 f0Var = oh5.f0.f319900a;
        if (!zBooleanValue) {
            return f0Var;
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("appId", this.f362712g);
        jSONObject.put("envVersion", this.f362713h);
        JSONObject jSONObject2 = this.f362714i;
        if (jSONObject2 == null) {
            jSONObject2 = new JSONObject();
        }
        jSONObject.put("config", jSONObject2);
        String string = jSONObject.toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        this.f362711f.d0("onWxConfigReady", string);
        return f0Var;
    }
}
