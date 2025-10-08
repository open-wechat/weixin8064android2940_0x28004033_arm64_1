package ia1;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.z2;
import com.tencent.tmassistantsdk.openSDK.QQDownloader.AssistantStore;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Hashtable;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentLinkedQueue;
import javax.net.ssl.SSLContext;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public class x0 {

    /* renamed from: b, reason: collision with root package name */
    public final String f268875b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f268876c;

    /* renamed from: d, reason: collision with root package name */
    public SSLContext f268877d;

    /* renamed from: e, reason: collision with root package name */
    public String f268878e;

    /* renamed from: g, reason: collision with root package name */
    public final com.tencent.mm.plugin.appbrand.jsapi.l f268880g;

    /* renamed from: f, reason: collision with root package name */
    public final ArrayList f268879f = new ArrayList();

    /* renamed from: j, reason: collision with root package name */
    public final ArrayList f268883j = new ArrayList();

    /* renamed from: k, reason: collision with root package name */
    public final ConcurrentLinkedQueue f268884k = new ConcurrentLinkedQueue();

    /* renamed from: a, reason: collision with root package name */
    public int f268874a = Integer.MAX_VALUE;

    /* renamed from: h, reason: collision with root package name */
    public final Map f268881h = new Hashtable(10);

    /* renamed from: i, reason: collision with root package name */
    public final Map f268882i = new HashMap();

    public x0(com.tencent.mm.plugin.appbrand.jsapi.l lVar, boolean z16) {
        this.f268876c = false;
        this.f268880g = lVar;
        this.f268876c = z16;
        String strD = vj0.b.D();
        this.f268875b = (strD.endsWith("/") ? strD : strD.concat("/")) + "networkfiles/";
    }

    public static void a(x0 x0Var, String str) {
        if (str == null) {
            x0Var.getClass();
            return;
        }
        synchronized (x0Var.f268883j) {
            Iterator it = x0Var.f268883j.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                ja1.f fVar = (ja1.f) it.next();
                if (str.equals(fVar.f278808v)) {
                    x0Var.f268883j.remove(fVar);
                    break;
                }
            }
            if (x0Var.f268883j.size() < x0Var.f268874a && x0Var.f268884k.peek() != null) {
                ja1.f fVar2 = (ja1.f) x0Var.f268884k.poll();
                x0Var.f268883j.add(fVar2);
                ot4.d.b(fVar2, "appbrand_preload_download_thread");
            }
        }
    }

    public void b(JSONObject jSONObject, int i16, Map map, ArrayList arrayList, int i17, d dVar, String str, String str2) {
        String strOptString = jSONObject.optString("url");
        m2.j("MicroMsg.AppBrandPreloadNetworkDownload", "predownload taskId:%s url:%s", str, strOptString);
        synchronized (this.f268882i) {
            w0 w0Var = (w0) ((HashMap) this.f268882i).get(strOptString);
            if (w0Var != null) {
                m2.j("MicroMsg.AppBrandPreloadNetworkDownload", "already downloaded return cached file:%s url:%s", w0Var.f268869a, strOptString);
                dVar.c(0, w0Var.f268870b, w0Var.f268869a, w0Var.f268871c, w0Var.f268872d, null);
                ((HashMap) this.f268882i).remove(strOptString);
                return;
            }
            String str3 = this.f268875b + z2.a(strOptString) + "temp";
            synchronized (this.f268881h) {
                if (((Hashtable) this.f268881h).get(strOptString) != null) {
                    ConcurrentLinkedQueue concurrentLinkedQueue = (ConcurrentLinkedQueue) ((Hashtable) this.f268881h).get(strOptString);
                    concurrentLinkedQueue.offer(dVar);
                    m2.j("MicroMsg.AppBrandPreloadNetworkDownload", "predownload the same task is working url:%s,size:%d", strOptString, Integer.valueOf(concurrentLinkedQueue.size()));
                    return;
                }
                ConcurrentLinkedQueue concurrentLinkedQueue2 = new ConcurrentLinkedQueue();
                concurrentLinkedQueue2.offer(dVar);
                ((Hashtable) this.f268881h).put(strOptString, concurrentLinkedQueue2);
                ja1.f fVar = new ja1.f(this.f268880g, strOptString, str3, jSONObject.optString(AssistantStore.DownloadInfos.DownloadInfoColumns.FILEPATH), this.f268878e, this.f268876c, jSONObject.optBoolean("enableHttp2", false), jSONObject.optBoolean("enableQuic", false), jSONObject.optBoolean("enableCache", false), jSONObject.optBoolean("enableProfile", true), new v0(this, str, dVar));
                fVar.f278802p = map;
                fVar.f278803q = i16;
                fVar.f278796g = true;
                fVar.f278805s = arrayList;
                fVar.f278806t = 1048576 * i17;
                fVar.f278804r = this.f268877d;
                fVar.f278808v = str;
                fVar.f278811y = str2;
                synchronized (this.f268883j) {
                    if (this.f268883j.size() < this.f268874a) {
                        this.f268883j.add(fVar);
                        ot4.d.b(fVar, "appbrand_predownload_thread");
                    } else {
                        synchronized (this.f268884k) {
                            this.f268884k.add(fVar);
                        }
                    }
                }
            }
        }
    }
}
