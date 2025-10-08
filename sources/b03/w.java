package b03;

import android.content.Context;
import bv4.n0;
import com.tencent.mm.plugin.finder.assist.r7;
import dz0.w6;
import java.util.HashMap;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;
import org.json.JSONException;
import org.json.JSONObject;
import pp2.f5;

/* loaded from: classes.dex */
public final class w extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f10572d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Context f10573e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ JSONObject f10574f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ x f10575g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w(Context context, JSONObject jSONObject, x xVar, Continuation continuation) {
        super(2, continuation);
        this.f10573e = context;
        this.f10574f = jSONObject;
        this.f10575g = xVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new w(this.f10573e, this.f10574f, this.f10575g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((w) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) throws JSONException {
        String string;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f10572d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            f5 f5Var = (f5) n0.c(f5.class);
            Context context = this.f10573e;
            kotlin.jvm.internal.o.f(context, "$context");
            JSONObject jSONObject = this.f10574f;
            if (jSONObject == null || (string = jSONObject.toString()) == null) {
                string = "";
            }
            this.f10572d = 1;
            ((w6) f5Var).getClass();
            obj = r7.f97042a.w(context, string, this);
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        HashMap map = new HashMap();
        map.put(oa.b.METHOD, (String) obj);
        this.f10575g.f134947f.c(map);
        return f0.f319900a;
    }
}
