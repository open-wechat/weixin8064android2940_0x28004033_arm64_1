package ac2;

import ac5.n;
import bv4.n0;
import c70.h3;
import com.tencent.mm.feature.performance.c2;
import com.tencent.mm.plugin.performance.watchdogs.b0;
import com.tencent.mm.sdk.platformtools.m2;
import di5.p;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.j1;
import kotlinx.coroutines.x0;
import oh5.f0;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import yc2.p0;

/* loaded from: classes3.dex */
public final class g extends vh5.l implements p {

    /* renamed from: d, reason: collision with root package name */
    public int f2374d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f2375e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ long f2376f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ long f2377g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ float f2378h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ String f2379i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ JSONArray f2380m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ String f2381n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ int f2382o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ int f2383p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ int f2384q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(long j16, long j17, long j18, float f16, String str, JSONArray jSONArray, String str2, int i16, int i17, int i18, Continuation continuation) {
        super(2, continuation);
        this.f2375e = j16;
        this.f2376f = j17;
        this.f2377g = j18;
        this.f2378h = f16;
        this.f2379i = str;
        this.f2380m = jSONArray;
        this.f2381n = str2;
        this.f2382o = i16;
        this.f2383p = i17;
        this.f2384q = i18;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new g(this.f2375e, this.f2376f, this.f2377g, this.f2378h, this.f2379i, this.f2380m, this.f2381n, this.f2382o, this.f2383p, this.f2384q, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((g) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) throws JSONException {
        String string;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f2374d;
        long j16 = this.f2375e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            int i17 = xk5.a.f424571f;
            long jB = xk5.a.b(xk5.c.e(j16, xk5.d.f424575g));
            this.f2374d = 1;
            if (j1.b(jB, this) == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        ((c2) ((h3) n0.c(h3.class))).getClass();
        float f16 = b0.A.g().f19904y / 1024.0f;
        m2.j("FinderLivePerformanceReportTools", "#recordExitLive exit" + j16 + "SecondsMemoryPss=" + f16, null);
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("liveId", this.f2376f);
        jSONObject.put("lengthOfStay", this.f2377g);
        jSONObject.put("exitMomentMemoryPss", new Float(this.f2378h));
        c cVar = c.f2366a;
        jSONObject.put("afterLiveActivities", ph5.n0.e0(c.f2367b, "-", null, null, 0, null, null, 62, null));
        jSONObject.put("commentScene", this.f2379i);
        jSONObject.put("recordActions", this.f2380m);
        p0 p0Var = (p0) n0.c(p0.class);
        if (p0Var == null || (string = new Integer(p0Var.f434213o).toString()) == null) {
            string = "";
        }
        jSONObject.put("exitType", string);
        jSONObject.put(this.f2381n, new Float(f16));
        jSONObject.put("liveIndex", this.f2382o);
        jSONObject.put("liveIndexV2", this.f2383p);
        jSONObject.put("liveGroupIndex", this.f2384q);
        ((ll2.i) ((n) n0.c(n.class))).da(ac5.a.f2433f, jSONObject);
        return f0.f319900a;
    }
}
