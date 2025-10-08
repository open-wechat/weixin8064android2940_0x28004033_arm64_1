package u51;

import android.os.SystemClock;
import com.tencent.mm.plugin.appbrand.networking.w0;
import com.tencent.mm.sdk.platformtools.x8;
import java.net.InetAddress;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import kotlinx.coroutines.y0;
import org.json.JSONArray;
import org.json.JSONException;
import ph5.b1;
import ph5.q0;

/* loaded from: classes.dex */
public final class b0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public Object f369999d;

    /* renamed from: e, reason: collision with root package name */
    public Object f370000e;

    /* renamed from: f, reason: collision with root package name */
    public Object f370001f;

    /* renamed from: g, reason: collision with root package name */
    public Object f370002g;

    /* renamed from: h, reason: collision with root package name */
    public int f370003h;

    /* renamed from: i, reason: collision with root package name */
    public int f370004i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.service.c0 f370005m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ int f370006n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ c0 f370007o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ JSONArray f370008p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b0(com.tencent.mm.plugin.appbrand.service.c0 c0Var, int i16, c0 c0Var2, JSONArray jSONArray, Continuation continuation) {
        super(2, continuation);
        this.f370005m = c0Var;
        this.f370006n = i16;
        this.f370007o = c0Var2;
        this.f370008p = jSONArray;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new b0(this.f370005m, this.f370006n, this.f370007o, this.f370008p, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((b0) create((x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) throws JSONException {
        c0 c0Var;
        Object objF;
        com.tencent.mm.plugin.appbrand.service.c0 c0Var2;
        String str;
        int i16;
        f51.d dVar;
        uh5.a aVar = uh5.a.f373049d;
        int i17 = this.f370004i;
        if (i17 == 0) {
            ResultKt.throwOnFailure(obj);
            f51.d dVar2 = f51.f.f225946a;
            JSONArray domainList = this.f370008p;
            ji5.k kVarL = ji5.p.l(0, domainList.length());
            kotlin.jvm.internal.o.f(domainList, "$domainList");
            ArrayList arrayList = new ArrayList();
            Iterator it = kVarL.iterator();
            while (it.hasNext()) {
                String string = domainList.getString(((ph5.x0) it).b());
                if (string != null) {
                    arrayList.add(string);
                }
            }
            com.tencent.mm.plugin.appbrand.service.c0 c0Var3 = this.f370005m;
            this.f369999d = c0Var3;
            c0Var = this.f370007o;
            this.f370000e = c0Var;
            this.f370001f = dVar2;
            this.f370002g = "result";
            int i18 = this.f370006n;
            this.f370003h = i18;
            this.f370004i = 1;
            if (arrayList.isEmpty()) {
                objF = q0.f327432d;
            } else {
                boolean z16 = x8.f182599a;
                objF = y0.f(new w0(arrayList, SystemClock.elapsedRealtime(), null), this);
            }
            if (objF == aVar) {
                return aVar;
            }
            c0Var2 = c0Var3;
            str = "result";
            i16 = i18;
            Object obj2 = objF;
            dVar = dVar2;
            obj = obj2;
        } else {
            if (i17 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            i16 = this.f370003h;
            str = (String) this.f370002g;
            dVar = (f51.d) this.f370001f;
            c0Var = (c0) this.f370000e;
            c0Var2 = (com.tencent.mm.plugin.appbrand.service.c0) this.f369999d;
            ResultKt.throwOnFailure(obj);
        }
        Map map = (Map) obj;
        LinkedHashMap linkedHashMap = new LinkedHashMap(b1.c(map.size()));
        for (Map.Entry entry : map.entrySet()) {
            Object key = entry.getKey();
            InetAddress inetAddress = (InetAddress) entry.getValue();
            linkedHashMap.put(key, String.valueOf(inetAddress != null ? inetAddress.getHostAddress() : null));
        }
        c0Var2.a(i16, c0Var.p(null, dVar, b1.d(new oh5.l(str, linkedHashMap))));
        return oh5.f0.f319900a;
    }
}
