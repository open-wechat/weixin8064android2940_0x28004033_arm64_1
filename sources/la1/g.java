package la1;

import android.os.Looper;
import com.tencent.mm.plugin.appbrand.networking.c0;
import com.tencent.mm.plugin.appbrand.networking.p;
import com.tencent.mm.plugin.appbrand.t8;
import com.tencent.mm.sdk.platformtools.m2;
import e65.u;
import ge.n;
import java.util.Collection;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.o;
import kotlinx.coroutines.q;
import kotlinx.coroutines.r;
import oh5.l;
import ph5.c1;
import wq4.jd;
import wq4.lo3;

/* loaded from: classes8.dex */
public final class g implements c0 {

    /* renamed from: m, reason: collision with root package name */
    public static final a f296997m = new a(null);

    /* renamed from: n, reason: collision with root package name */
    public static final Map f296998n = c1.j(new l("/cgi-bin/mmbiz-bin/js-authorize", 1157), new l("/cgi-bin/mmbiz-bin/js-authorize-confirm", Integer.valueOf(a71.a.CTRL_INDEX)), new l("/cgi-bin/mmbiz-bin/js-operatewxdata", 1133));

    /* renamed from: d, reason: collision with root package name */
    public final n f296999d;

    /* renamed from: e, reason: collision with root package name */
    public final String f297000e;

    /* renamed from: f, reason: collision with root package name */
    public final oh5.g f297001f;

    /* renamed from: g, reason: collision with root package name */
    public final AtomicInteger f297002g;

    /* renamed from: h, reason: collision with root package name */
    public final ConcurrentHashMap f297003h;

    /* renamed from: i, reason: collision with root package name */
    public final f f297004i;

    public g(n runtime, c0 originCgiService) {
        o.g(runtime, "runtime");
        o.g(originCgiService, "originCgiService");
        this.f296999d = runtime;
        this.f297000e = "Luggage.CgiServiceImplByLibServer(" + hashCode() + ')';
        this.f297001f = oh5.h.a(new c(this));
        this.f297002g = new AtomicInteger(1);
        this.f297003h = new ConcurrentHashMap();
        this.f297004i = new f(this, Looper.getMainLooper());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Object a(g gVar, String str, com.tencent.mm.protobuf.f fVar, Class cls, Continuation continuation) {
        int andIncrement = gVar.f297002g.getAndIncrement();
        m2.j(gVar.f297000e, "sendToLibServer cgiUrl:" + str + " requestId:" + andIncrement, null);
        if (fVar instanceof lo3) {
            lo3 lo3Var = (lo3) fVar;
            if (lo3Var.getBaseRequest() == null) {
                lo3Var.setBaseRequest((jd) ((oh5.n) gVar.f297001f).getValue());
            }
        }
        r rVar = new r(uh5.f.b(continuation), 1);
        rVar.j();
        gVar.f297003h.put(new Integer(andIncrement), new b(rVar, cls));
        try {
            t8 t8VarG0 = gVar.f296999d.g0();
            if (t8VarG0 != null) {
                xd.h hVar = xd.i.f422544i;
                Object obj = f296998n.get(str);
                o.d(obj);
                hVar.a(t8VarG0, andIncrement, ((Number) obj).intValue(), fVar);
            }
        } catch (p e16) {
            Result.Companion companion = Result.INSTANCE;
            rVar.resumeWith(Result.m311constructorimpl(ResultKt.createFailure(e16)));
        }
        f fVar2 = gVar.f297004i;
        fVar2.getClass();
        o.e(Integer.valueOf(andIncrement), "null cannot be cast to non-null type kotlin.Any");
        fVar2.sendMessageDelayed(fVar2.obtainMessage(fVar2.f296995b, Integer.valueOf(andIncrement)), fVar2.f296994a);
        Object objI = rVar.i();
        uh5.a aVar = uh5.a.f373049d;
        return objI;
    }

    public final void b(int i16) {
        q qVar;
        b bVar = (b) this.f297003h.remove(Integer.valueOf(i16));
        String str = this.f297000e;
        if (bVar == null || (qVar = bVar.f296979a) == null) {
            m2.e(str, "callbackUnsupported missing continuation for requestId:" + i16, null);
        } else {
            m2.j(str, "callback 'Unsupported cgi' for requestId:" + i16, null);
            Result.Companion companion = Result.INSTANCE;
            qVar.resumeWith(Result.m311constructorimpl(ResultKt.createFailure(new p(com.tencent.mm.plugin.appbrand.networking.o.TRANSFER, -1, "Unsupported cgi", null))));
        }
    }

    public final void c() {
        this.f297004i.removeCallbacksAndMessages(null);
        ConcurrentHashMap concurrentHashMap = this.f297003h;
        Collection<b> collectionValues = concurrentHashMap.values();
        o.f(collectionValues, "<get-values>(...)");
        for (b bVar : collectionValues) {
            if (((r) bVar.f296979a).m()) {
                kotlinx.coroutines.p.a(bVar.f296979a, null, 1, null);
            }
        }
        concurrentHashMap.clear();
    }

    @Override // com.tencent.mm.plugin.appbrand.networking.c0
    public e65.d z0(String str, String str2, com.tencent.mm.protobuf.f fVar, Class cls) {
        if (!f296998n.keySet().contains(str == null ? "" : str) || fVar == null || cls == null) {
            e65.q qVar = new e65.q();
            qVar.x(null);
            return qVar;
        }
        e65.d dVarU = ((e65.q) u.d()).u(new e(this, str, fVar, cls, str2));
        o.f(dVarU, "next(...)");
        return dVarU;
    }
}
