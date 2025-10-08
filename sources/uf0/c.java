package uf0;

import com.tencent.mm.sdk.platformtools.d4;
import com.tencent.mm.sdk.platformtools.e4;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.HashMap;
import java.util.Map;
import qy1.d;

/* loaded from: classes9.dex */
public abstract class c {

    /* renamed from: c */
    public static final Map f372611c = new HashMap();

    /* renamed from: d */
    public static final e4 f372612d;

    /* renamed from: a */
    public boolean f372613a = false;

    /* renamed from: b */
    public boolean f372614b = false;

    static {
        e4 e4Var = new e4("KaraCleanCache", (d4) new a(), false);
        f372612d = e4Var;
        e4Var.setLogging(false);
    }

    public Object a(String str, b bVar) {
        Object data;
        if (!this.f372614b) {
            this.f372613a = x8.O(d.g().j("clicfg_plugin_kara_data_cache", "1", false, true), 1) != 0;
            this.f372614b = true;
        }
        if (!this.f372613a) {
            return bVar.getData();
        }
        Map map = f372611c;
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
        e4 e4Var = f372612d;
        if (e4Var.e()) {
            e4Var.c(1200000L, 1200000L);
        }
        return data;
    }
}
