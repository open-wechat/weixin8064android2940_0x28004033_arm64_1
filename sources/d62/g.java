package d62;

import bv4.n0;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;
import org.json.JSONObject;
import wq4.kg1;
import xb5.v;
import yc2.p0;
import zd2.e0;

/* loaded from: classes3.dex */
public final class g extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f208363d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ h f208364e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f208365f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(h hVar, String str, Continuation continuation) {
        super(2, continuation);
        this.f208364e = hVar;
        this.f208365f = str;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new g(this.f208364e, this.f208365f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((g) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f208363d;
        h hVar = this.f208364e;
        String boxId = this.f208365f;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            e0 e0Var = (e0) hVar.P0(e0.class);
            this.f208363d = 1;
            if (e0Var.I3(boxId, true, this) == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        e0 e0Var2 = (e0) hVar.P0(e0.class);
        kotlin.jvm.internal.o.g(boxId, "boxId");
        kg1 kg1Var = new kg1();
        int i17 = v.f422314a;
        kg1Var.set(0, 1);
        kg1Var.set(1, boxId);
        e0Var2.A3(kg1Var);
        kotlin.jvm.internal.o.g(boxId, "boxId");
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("event_type", 1);
            jSONObject.put("group_box_number", boxId);
            ((p0) n0.c(p0.class)).vb(jSONObject);
        } catch (Throwable unused) {
        }
        return f0.f319900a;
    }
}
