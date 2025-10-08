package ia1;

import com.tencent.mm.autogen.events.AppBrandNetWorkReqHeaderReceivedEvent;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public class b0 implements ka1.f {

    /* renamed from: a */
    public final /* synthetic */ String f268719a;

    /* renamed from: b */
    public final /* synthetic */ c0 f268720b;

    /* renamed from: c */
    public final /* synthetic */ e0 f268721c;

    public b0(e0 e0Var, String str, c0 c0Var) {
        this.f268721c = e0Var;
        this.f268719a = str;
        this.f268720b = c0Var;
    }

    public void a(String str, String str2, String str3, int i16) {
        this.f268721c.b(this.f268719a);
        ((x51.a) this.f268720b).a(-1, str3, i16);
    }

    public void b(String str) {
        this.f268721c.f268734h.remove(str);
    }

    public void c(String str, String str2, String str3, int i16, long j16, Map map) {
        this.f268721c.b(this.f268719a);
        x51.a aVar = (x51.a) this.f268720b;
        Integer numValueOf = Integer.valueOf(i16);
        String str4 = aVar.f420044b;
        m2.j("MicroMsg.BaseCreateUploadTask", "onUploadResultWithCode uploadTaskId:%s, filePath:%s, result:%s, errMsg:%d, statusCode %d", str4, aVar.f420045c, str3, 0, numValueOf);
        HashMap map2 = new HashMap();
        map2.put("data", str3);
        map2.put("statusCode", Integer.valueOf(i16));
        map2.put("uploadTaskId", str4);
        map2.put("state", oa.b.SUCCESS);
        JSONObject jSONObject = aVar.f420043a;
        if (jSONObject != null) {
            map2.put("header", jSONObject);
        }
        String string = new JSONObject(map2).toString();
        x51.b bVar = new x51.b();
        bVar.p(aVar.f420046d);
        bVar.r(string);
        x51.c cVar = aVar.f420047e;
        bVar.n(cVar.f420050f.a(str4));
        cVar.f420050f.b(str4);
    }

    public void d(JSONObject jSONObject) {
        x51.a aVar = (x51.a) this.f268720b;
        aVar.getClass();
        if (jSONObject == null) {
            return;
        }
        boolean zOptBoolean = jSONObject.optBoolean("__AppBrandRemoteDebugRequestHeader__");
        com.tencent.mm.plugin.appbrand.jsapi.l lVar = aVar.f420046d;
        String str = aVar.f420044b;
        if (zOptBoolean) {
            if (((a) lVar.b(a.class)).F) {
                jSONObject.remove("__AppBrandRemoteDebugRequestHeader__");
                AppBrandNetWorkReqHeaderReceivedEvent appBrandNetWorkReqHeaderReceivedEvent = new AppBrandNetWorkReqHeaderReceivedEvent();
                dl.u uVar = appBrandNetWorkReqHeaderReceivedEvent.f51327g;
                uVar.f214190a = "upload";
                uVar.f214192c = jSONObject;
                uVar.f214191b = str;
                appBrandNetWorkReqHeaderReceivedEvent.e();
                return;
            }
            return;
        }
        aVar.f420043a = jSONObject;
        HashMap map = new HashMap();
        map.put("uploadTaskId", str);
        map.put("state", "headersReceived");
        map.put("header", aVar.f420043a);
        String string = new JSONObject(map).toString();
        x51.b bVar = new x51.b();
        bVar.p(lVar);
        bVar.r(string);
        bVar.n(aVar.f420047e.f420050f.a(str));
    }

    public void e(String str, String str2, int i16, long j16, long j17) {
        x51.a aVar = (x51.a) this.f268720b;
        aVar.getClass();
        HashMap map = new HashMap();
        String str3 = aVar.f420044b;
        map.put("uploadTaskId", str3);
        map.put("state", "progressUpdate");
        map.put("progress", Integer.valueOf(i16));
        map.put("totalBytesSent", Long.valueOf(j16));
        map.put("totalBytesExpectedToSend", Long.valueOf(j17));
        String string = new JSONObject(map).toString();
        x51.b bVar = new x51.b();
        bVar.p(aVar.f420046d);
        bVar.r(string);
        bVar.n(aVar.f420047e.f420050f.a(str3));
    }
}
