package ia1;

import java.util.ArrayList;
import java.util.Hashtable;
import java.util.Iterator;
import java.util.Map;
import javax.net.ssl.SSLContext;

/* loaded from: classes8.dex */
public final class f implements w {

    /* renamed from: b */
    public final int f268739b;

    /* renamed from: c */
    public final String f268740c;

    /* renamed from: d */
    public final boolean f268741d;

    /* renamed from: e */
    public final SSLContext f268742e;

    /* renamed from: f */
    public final String f268743f;

    /* renamed from: h */
    public final com.tencent.mm.plugin.appbrand.jsapi.l f268745h;

    /* renamed from: i */
    public final Map f268746i;

    /* renamed from: g */
    public final ArrayList f268744g = new ArrayList();

    /* renamed from: j */
    public final ArrayList f268747j = new ArrayList();

    public f(com.tencent.mm.plugin.appbrand.jsapi.l lVar, boolean z16) {
        this.f268741d = false;
        this.f268745h = lVar;
        a aVar = (a) lVar.b(a.class);
        this.f268739b = aVar.f268703p;
        this.f268743f = aVar.B;
        this.f268742e = j0.p(aVar);
        this.f268746i = new Hashtable(10);
        this.f268741d = z16;
        String strD = vj0.b.D();
        this.f268740c = (strD.endsWith("/") ? strD : strD.concat("/")) + "networkfiles/";
    }

    public final void a(String str) {
        if (str == null) {
            return;
        }
        synchronized (this.f268747j) {
            Iterator it = this.f268747j.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                ja1.f fVar = (ja1.f) it.next();
                if (str.equals(fVar.f278808v)) {
                    this.f268747j.remove(fVar);
                    break;
                }
            }
        }
    }

    @Override // ia1.w
    public void release() {
        synchronized (this.f268747j) {
            Iterator it = this.f268747j.iterator();
            while (it.hasNext()) {
                ((ja1.f) it.next()).f278796g = false;
            }
            this.f268747j.clear();
        }
    }
}
