package w51;

import com.tencent.mm.autogen.events.AppBrandNetWorkReqHeaderReceivedEvent;
import com.tencent.mm.plugin.appbrand.jsapi.l;
import com.tencent.mm.sdk.platformtools.m2;
import dl.u;
import ia1.h1;
import ia1.n;
import ia1.q;
import ia1.s;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentSkipListSet;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public class b implements n {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ WeakReference f389020a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ long f389021b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f389022c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l f389023d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ a f389024e;

    public b(a aVar, WeakReference weakReference, long j16, String str, l lVar) {
        this.f389024e = aVar;
        this.f389020a = weakReference;
        this.f389021b = j16;
        this.f389022c = str;
        this.f389023d = lVar;
    }

    public void a(JSONObject jSONObject, int i16) {
        l lVar;
        if (jSONObject == null || (lVar = (l) this.f389020a.get()) == null) {
            return;
        }
        boolean zOptBoolean = jSONObject.optBoolean("__AppBrandRemoteDebugRequestHeader__");
        String str = this.f389022c;
        if (zOptBoolean) {
            if (((ia1.a) lVar.b(ia1.a.class)).F) {
                jSONObject.remove("__AppBrandRemoteDebugRequestHeader__");
                AppBrandNetWorkReqHeaderReceivedEvent appBrandNetWorkReqHeaderReceivedEvent = new AppBrandNetWorkReqHeaderReceivedEvent();
                u uVar = appBrandNetWorkReqHeaderReceivedEvent.f51327g;
                uVar.f214190a = "request";
                uVar.f214192c = jSONObject;
                uVar.f214191b = str;
                appBrandNetWorkReqHeaderReceivedEvent.e();
                return;
            }
            return;
        }
        HashMap map = new HashMap();
        map.put("requestTaskId", str);
        map.put("state", "headersReceived");
        map.put("header", jSONObject);
        map.put("statusCode", Integer.valueOf(i16));
        c cVar = new c();
        String string = new JSONObject(map).toString();
        cVar.p(lVar);
        cVar.r(string);
        cVar.n(this.f389024e.f389017h.a(str));
    }

    public void b(String str, String str2, int i16, Map map) {
        l lVar = (l) this.f389020a.get();
        Object[] objArr = new Object[3];
        objArr[0] = Long.valueOf(System.currentTimeMillis() - this.f389021b);
        objArr[1] = Integer.valueOf(str2 != null ? str2.length() : 0);
        String str3 = this.f389022c;
        objArr[2] = str3;
        m2.j("MicroMsg.BaseCreateRequestTask", "onRequestResult, time: %d, data size: %d,requestTaskId %s", objArr);
        if (lVar == null) {
            return;
        }
        if ("fail".equals(str)) {
            m2.e("MicroMsg.BaseCreateRequestTask", "onRequestResult taskId[%s] reason[%s] data[%s] errno[%d]", str3, str, str2, Integer.valueOf(i16));
        }
        q qVarA = s.f268854a.a(lVar);
        if (qVarA != null && ((ConcurrentSkipListSet) qVarA.f268810c).contains(str3)) {
            m2.e("MicroMsg.BaseCreateRequestTask", "request abort %s", str3);
            return;
        }
        this.f389024e.b(lVar, this.f389022c, str2, i16, map);
        h1 h1Var = (h1) uc.f.d(h1.class, true);
        lVar.getAppId();
        h1Var.getClass();
    }

    public void c(String str, String str2, int i16, long j16, long j17) {
        HashMap map = new HashMap();
        String str3 = this.f389022c;
        map.put("requestTaskId", str3);
        map.put("state", "progressUpdate");
        map.put("progress", Integer.valueOf(i16));
        map.put("totalBytesWritten", Long.valueOf(j16));
        map.put("totalBytesExpectedToWrite", Long.valueOf(j17));
        c cVar = new c();
        String string = new JSONObject(map).toString();
        cVar.p(this.f389023d);
        cVar.r(string);
        cVar.n(this.f389024e.f389017h.a(str3));
    }
}
