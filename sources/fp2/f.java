package fp2;

import com.tencent.mm.sdk.platformtools.m2;
import di5.p;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.o;
import kotlinx.coroutines.x0;
import oh5.f0;
import org.json.JSONObject;
import vh5.l;
import zk5.w;

/* loaded from: classes4.dex */
public final class f extends l implements p {

    /* renamed from: d, reason: collision with root package name */
    public int f232593d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ JSONObject f232594e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ w f232595f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(JSONObject jSONObject, w wVar, Continuation continuation) {
        super(2, continuation);
        this.f232594e = jSONObject;
        this.f232595f = wVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new f(this.f232594e, this.f232595f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((f) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f232593d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            StringBuilder sb6 = new StringBuilder("result=");
            JSONObject jSONObject = this.f232594e;
            sb6.append(jSONObject.toString(4));
            m2.j("Finder.WebSearchService", sb6.toString(), null);
            String string = jSONObject.toString();
            o.f(string, "toString(...)");
            this.f232593d = 1;
            if (this.f232595f.p(string, this) == aVar) {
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
