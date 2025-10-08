package cy0;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.LinkedHashMap;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes9.dex */
public final class u {

    /* renamed from: a, reason: collision with root package name */
    public final ConcurrentHashMap f206826a = new ConcurrentHashMap();

    /* renamed from: b, reason: collision with root package name */
    public final LinkedHashMap f206827b = new LinkedHashMap();

    public final void a(String path, int i16, String str) {
        kotlin.jvm.internal.o.g(path, "path");
        m2.j("Micro.PagTargetDispatcher", "[unregister] tag = " + str + ", path:" + path, null);
        ConcurrentHashMap concurrentHashMap = this.f206826a;
        Object obj = concurrentHashMap.get(Integer.valueOf(i16));
        oh5.o oVar = (oh5.o) obj;
        if (!kotlin.jvm.internal.o.b(oVar != null ? (String) oVar.f319915d : null, path)) {
            obj = null;
        }
        if (((oh5.o) obj) != null) {
            m2.j("Micro.PagTargetDispatcher", "[unregister] tag = " + str + ", path:" + path + ", founded", null);
        }
    }
}
