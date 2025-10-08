package n25;

import android.content.Context;
import com.tencent.mm.storage.i8;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import org.json.JSONException;
import org.json.JSONObject;
import ox.o1;
import v52.z2;
import wq4.ln2;

/* loaded from: classes3.dex */
public final class s extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f308515d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ i8 f308516e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Context f308517f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ ux4.g f308518g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ ln2 f308519h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s(i8 i8Var, Context context, ux4.g gVar, ln2 ln2Var, Continuation continuation) {
        super(2, continuation);
        this.f308516e = i8Var;
        this.f308517f = context;
        this.f308518g = gVar;
        this.f308519h = ln2Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new s(this.f308516e, this.f308517f, this.f308518g, this.f308519h, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((s) create((x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) throws JSONException {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f308515d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            i8 i8Var = this.f308516e;
            if (i8Var != null) {
                o1 o1Var = (o1) bv4.n0.c(o1.class);
                Context context = this.f308517f;
                kotlin.jvm.internal.o.f(context, "$context");
                ux4.g gVar = this.f308518g;
                String string = gVar.getString(gVar.f25376d + 1);
                this.f308515d = 1;
                if (((nx.l) o1Var).Na(context, string, i8Var, this) == aVar) {
                    return aVar;
                }
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        z2 z2Var = z2.f378770a;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("finderusername", this.f308519h.getString(0));
        String string2 = jSONObject.toString();
        kotlin.jvm.internal.o.f(string2, "toString(...)");
        z2Var.a("click_shopwindow_shard_card", string2);
        return oh5.f0.f319900a;
    }
}
