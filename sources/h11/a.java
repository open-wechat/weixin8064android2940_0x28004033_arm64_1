package h11;

import bv4.w;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.o;
import v01.m;

@cv4.b
/* loaded from: classes6.dex */
public final class a extends w implements m {

    /* renamed from: d, reason: collision with root package name */
    public int f257960d;

    /* renamed from: e, reason: collision with root package name */
    public final ConcurrentHashMap f257961e = new ConcurrentHashMap();

    /* renamed from: f, reason: collision with root package name */
    public final ConcurrentHashMap f257962f = new ConcurrentHashMap();

    public void aa(String appid) throws Exception {
        o.g(appid, "appid");
        m2.j("MicroMsg.AppBrandXNetSessionMgr", "release appid:".concat(appid), null);
        Iterator it = this.f257962f.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            if (o.b(entry.getValue(), appid)) {
                m2.j("MicroMsg.AppBrandXNetSessionMgr", "key is " + ((Number) entry.getKey()).intValue() + ", value is " + ((String) entry.getValue()), null);
                v01.o oVar = (v01.o) this.f257961e.get(entry.getKey());
                if (oVar != null) {
                    oVar.close();
                }
                it.remove();
            }
        }
    }
}
