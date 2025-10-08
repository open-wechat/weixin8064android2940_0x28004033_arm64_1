package ma1;

import android.webkit.JavascriptInterface;
import com.tencent.mm.plugin.appbrand.jsruntime.t;
import com.tencent.mm.plugin.appbrand.t8;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import rd5.t0;

/* loaded from: classes8.dex */
public class i implements na1.g, na1.b {

    /* renamed from: a */
    public final t8 f303678a;

    /* renamed from: b */
    public final t f303679b;

    /* renamed from: c */
    public final na1.f f303680c;

    /* renamed from: d */
    public final Map f303681d;

    /* renamed from: e */
    public final j f303682e;

    public i(t8 t8Var, t tVar, na1.f fVar) {
        Objects.requireNonNull(t8Var);
        this.f303678a = t8Var;
        Objects.requireNonNull(tVar);
        this.f303679b = tVar;
        Objects.requireNonNull(fVar);
        this.f303680c = fVar;
        j jVar = new j();
        qa1.a aVar = new qa1.a(this, t8Var);
        Map map = jVar.f303683a;
        ((HashMap) map).put(1, aVar);
        ((HashMap) map).put(2, new qa1.g(this, t8Var));
        ((HashMap) map).put(3, new qa1.e(this, t8Var));
        this.f303682e = jVar;
        this.f303681d = new ConcurrentHashMap();
    }

    @JavascriptInterface
    public String jsGetEnvType() {
        return this.f303680c.toString();
    }

    @JavascriptInterface
    public void listen(int i16, int i17) {
        boolean z16;
        na1.h hVar = (na1.h) ((HashMap) this.f303682e.f303683a).get(Integer.valueOf(i16));
        if (hVar == null) {
            m2.e("MicroMsg.NodeJavaBroker", "listen listenerProxy null", null);
            return;
        }
        synchronized (hVar) {
            z16 = !(hVar.f309534c.size() <= 0);
            hVar.f309534c.put(i17, 1);
        }
        if (!z16) {
            hVar.b();
        }
        ((ConcurrentHashMap) this.f303681d).put(Integer.valueOf(i17), Integer.valueOf(i16));
    }

    @JavascriptInterface
    public void req(int i16, String str, int i17) {
        na1.a aVar = (na1.a) ((HashMap) f.f303672a).get(Integer.valueOf(i16));
        if (!(aVar instanceof na1.c)) {
            throw new IllegalStateException("req asynchronously, but target cmd not async!");
        }
        na1.c cVar = (na1.c) aVar;
        h hVar = new h(this, i17, cVar, str);
        cVar.getClass();
        ((t0) t0.f344539d).g(hVar);
    }

    @JavascriptInterface
    public String reqSync(int i16, String str) {
        na1.a aVar = (na1.a) ((HashMap) f.f303672a).get(Integer.valueOf(i16));
        if (!(aVar instanceof na1.e)) {
            throw new IllegalStateException("req synchronously, but target cmd not sync!");
        }
        na1.e eVar = (na1.e) aVar;
        na1.d dVar = new na1.d(this.f303678a);
        eVar.getClass();
        try {
            return eVar.b(new lf0.g(str), dVar);
        } catch (lf0.f unused) {
            return dVar.b(2);
        }
    }

    @JavascriptInterface
    public void unListen(int i16) {
        Integer num = (Integer) ((ConcurrentHashMap) this.f303681d).get(Integer.valueOf(i16));
        if (num == null) {
            return;
        }
        na1.h hVar = (na1.h) ((HashMap) this.f303682e.f303683a).get(Integer.valueOf(num.intValue()));
        if (hVar == null) {
            m2.e("MicroMsg.NodeJavaBroker", "unListen listenerProxy null", null);
            return;
        }
        synchronized (hVar) {
            int iIndexOfKey = hVar.f309534c.indexOfKey(i16);
            if (iIndexOfKey >= 0) {
                hVar.f309534c.removeAt(iIndexOfKey);
            }
            if (hVar.f309534c.size() <= 0) {
                hVar.a();
            }
        }
        ((ConcurrentHashMap) this.f303681d).remove(Integer.valueOf(i16));
    }
}
