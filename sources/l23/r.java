package l23;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes8.dex */
public final class r {

    /* renamed from: a */
    public final ConcurrentHashMap f295350a = new ConcurrentHashMap();

    public final void a(int i16, Object view) {
        kotlin.jvm.internal.o.g(view, "view");
        StringBuilder sb6 = new StringBuilder("addView viewId:");
        sb6.append(i16);
        sb6.append(", view:");
        sb6.append(view);
        sb6.append(", size:");
        ConcurrentHashMap concurrentHashMap = this.f295350a;
        sb6.append(concurrentHashMap.size());
        m2.j("MBDynamicBizContext", sb6.toString(), null);
        concurrentHashMap.put(Integer.valueOf(i16), view);
    }

    public final void b(int i16) {
        m2.j("MBDynamicBizContext", "removeView," + i16, null);
        this.f295350a.remove(Integer.valueOf(i16));
    }
}
