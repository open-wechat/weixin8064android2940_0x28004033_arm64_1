package ac2;

import ac5.n;
import bv4.n0;
import di5.p;
import java.util.LinkedHashMap;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.j1;
import kotlinx.coroutines.x0;
import oh5.f0;
import org.json.JSONArray;
import yc2.p0;

/* loaded from: classes3.dex */
public final class i extends vh5.l implements p {

    /* renamed from: d, reason: collision with root package name */
    public Object f2397d;

    /* renamed from: e, reason: collision with root package name */
    public int f2398e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ long f2399f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f2400g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ long f2401h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ long f2402i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ int f2403m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ int f2404n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ int f2405o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ JSONArray f2406p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(long j16, String str, long j17, long j18, int i16, int i17, int i18, JSONArray jSONArray, Continuation continuation) {
        super(2, continuation);
        this.f2399f = j16;
        this.f2400g = str;
        this.f2401h = j17;
        this.f2402i = j18;
        this.f2403m = i16;
        this.f2404n = i17;
        this.f2405o = i18;
        this.f2406p = jSONArray;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new i(this.f2399f, this.f2400g, this.f2401h, this.f2402i, this.f2403m, this.f2404n, this.f2405o, this.f2406p, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((i) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        ac5.d dVar;
        String string;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f2398e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            ac5.d dVarAa = ((ll2.i) ((n) n0.c(n.class))).aa(ac5.c.f2441d, ac5.a.f2435h);
            dVarAa.start();
            int i17 = xk5.a.f424571f;
            long jB = xk5.a.b(xk5.c.e(this.f2399f, xk5.d.f424575g));
            this.f2397d = dVarAa;
            this.f2398e = 1;
            if (j1.b(jB, this) == aVar) {
                return aVar;
            }
            dVar = dVarAa;
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            dVar = (ac5.d) this.f2397d;
            ResultKt.throwOnFailure(obj);
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("commentScene", this.f2400g);
        linkedHashMap.put("liveId", new Long(this.f2401h));
        linkedHashMap.put("lengthOfStay", new Long(this.f2402i));
        linkedHashMap.put("liveIndex", new Integer(this.f2403m));
        linkedHashMap.put("liveIndexV2", new Integer(this.f2404n));
        linkedHashMap.put("liveGroupIndex", new Integer(this.f2405o));
        c cVar = c.f2366a;
        linkedHashMap.put("afterLiveActivities", ph5.n0.e0(c.f2367b, "-", null, null, 0, null, null, 62, null));
        linkedHashMap.put("recordActions", this.f2406p);
        p0 p0Var = (p0) n0.c(p0.class);
        if (p0Var == null || (string = new Integer(p0Var.f434213o).toString()) == null) {
            string = "";
        }
        linkedHashMap.put("exitType", string);
        dVar.a(linkedHashMap);
        return f0.f319900a;
    }
}
