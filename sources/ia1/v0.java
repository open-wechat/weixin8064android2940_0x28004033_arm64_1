package ia1;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Hashtable;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentLinkedQueue;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public class v0 implements ja1.a {

    /* renamed from: a */
    public final /* synthetic */ String f268864a;

    /* renamed from: b */
    public final /* synthetic */ d f268865b;

    /* renamed from: c */
    public final /* synthetic */ x0 f268866c;

    public v0(x0 x0Var, String str, d dVar) {
        this.f268866c = x0Var;
        this.f268864a = str;
        this.f268865b = dVar;
    }

    @Override // ja1.a
    public void a(JSONObject jSONObject) {
        this.f268865b.a(jSONObject);
    }

    @Override // ja1.a
    public void b(String str, String str2, String str3, int i16, long j16, Map map) {
        x0.a(this.f268866c, this.f268864a);
        ArrayList arrayList = new ArrayList();
        synchronized (this.f268866c.f268881h) {
            arrayList.addAll((Collection) ((Hashtable) this.f268866c.f268881h).get(str3));
            ((Hashtable) this.f268866c.f268881h).remove(str3);
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((d) it.next()).c(0, str2, str, i16, j16, map);
        }
        m2.j("MicroMsg.AppBrandPreloadNetworkDownload", "download success! filename %s, url %s", str, str3);
    }

    @Override // ja1.a
    public void c(String str, String str2) {
        m2.j("MicroMsg.AppBrandPreloadNetworkDownload", "download start! filename %s, url %s", str, str2);
    }

    @Override // ja1.a
    public void d(String str, String str2, String str3, int i16) {
        m2.e("MicroMsg.AppBrandPreloadNetworkDownload", "download error! filename %s, url %s", str, str2);
        ArrayList arrayList = new ArrayList();
        synchronized (this.f268866c.f268881h) {
            arrayList.addAll((Collection) ((Hashtable) this.f268866c.f268881h).get(str2));
            ((Hashtable) this.f268866c.f268881h).remove(str2);
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((d) it.next()).d(-1, str3, i16);
        }
        x0.a(this.f268866c, this.f268864a);
    }

    @Override // ja1.a
    public void e(String str) {
        this.f268866c.f268879f.remove(str);
    }

    @Override // ja1.a
    public void f(String str, String str2, int i16, long j16, long j17) {
        Iterator it = ((ConcurrentLinkedQueue) ((Hashtable) this.f268866c.f268881h).get(str2)).iterator();
        while (it.hasNext()) {
            ((d) it.next()).b(i16, j16, j17);
        }
    }
}
