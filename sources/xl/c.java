package xl;

import com.tencent.mm.sdk.platformtools.d4;
import com.tencent.mm.sdk.platformtools.e4;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes9.dex */
public abstract class c {

    /* renamed from: c, reason: collision with root package name */
    public static final Map f424582c = new HashMap();

    /* renamed from: d, reason: collision with root package name */
    public static final e4 f424583d;

    /* renamed from: a, reason: collision with root package name */
    public boolean f424584a = false;

    /* renamed from: b, reason: collision with root package name */
    public boolean f424585b = false;

    static {
        e4 e4Var = new e4("KaraCleanCache", (d4) new a(), false);
        f424583d = e4Var;
        e4Var.setLogging(false);
    }

    public Object a(String str, b bVar) {
        Object data;
        if (!this.f424585b) {
            this.f424584a = x8.O(qy1.d.g().j("clicfg_plugin_cara_data_cache", "1", false, true), 1) != 0;
            this.f424585b = true;
        }
        if (!this.f424584a) {
            return bVar.getData();
        }
        Map map = f424582c;
        synchronized (map) {
            Class<?> cls = getClass();
            if (((HashMap) map).get(cls) == null) {
                ((HashMap) map).put(cls, new HashMap());
            }
            Map map2 = (Map) ((HashMap) map).get(cls);
            data = map2.get(str);
            if (data == null) {
                data = bVar.getData();
                map2.put(str, data);
            }
        }
        e4 e4Var = f424583d;
        if (e4Var.e()) {
            e4Var.c(1200000L, 1200000L);
        }
        return data;
    }
}
