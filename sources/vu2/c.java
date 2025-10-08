package vu2;

import com.tencent.mm.sdk.platformtools.d4;
import com.tencent.mm.sdk.platformtools.e4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes6.dex */
public class c {

    /* renamed from: b */
    public static c f386196b;

    /* renamed from: a */
    public final Map f386197a = new ConcurrentHashMap();

    public static c b() {
        if (f386196b == null) {
            f386196b = new c();
        }
        return f386196b;
    }

    public void a(String str, b bVar) {
        synchronized (this) {
            if (x8.K0(str)) {
                return;
            }
            if (((ConcurrentHashMap) this.f386197a).containsKey(str)) {
                m2.j("MicroMsg.GameAutoRunController", "taskId:%s exists in the queue", str);
                return;
            }
            m2.j("MicroMsg.GameAutoRunController", "add taskId:%s to the queue", str);
            e4 e4Var = new e4(str, (d4) new a(this, str, bVar), false);
            e4Var.c(60000L, 60000L);
            ((ConcurrentHashMap) this.f386197a).put(str, e4Var);
        }
    }
}
