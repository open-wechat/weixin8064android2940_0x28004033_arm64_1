package fp2;

import di5.p;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.o;
import kotlinx.coroutines.x0;
import oh5.f0;
import org.json.JSONException;
import org.json.JSONObject;
import vh5.l;
import zk5.w;

/* loaded from: classes4.dex */
public final class g extends l implements p {

    /* renamed from: d, reason: collision with root package name */
    public int f232596d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ w f232597e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ i f232598f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(w wVar, i iVar, Continuation continuation) {
        super(2, continuation);
        this.f232597e = wVar;
        this.f232598f = iVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new g(this.f232597e, this.f232598f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((g) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) throws JSONException {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f232596d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            this.f232598f.getClass();
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("retCode", -1);
            } catch (JSONException unused) {
            }
            String string = jSONObject.toString();
            o.f(string, "toString(...)");
            this.f232596d = 1;
            if (this.f232597e.p(string, this) == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return f0.f319900a;
    }
}
