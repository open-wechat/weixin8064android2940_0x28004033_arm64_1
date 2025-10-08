package j23;

import com.tencent.mm.plugin.appbrand.appstorage.t1;
import java.util.Map;

/* loaded from: classes8.dex */
public interface t {
    String a(String str);

    t1 b();

    default l23.k0 c(String path, Map map) {
        kotlin.jvm.internal.o.g(path, "path");
        return null;
    }

    String d();

    default String e() {
        return "";
    }

    void f(di5.l lVar);

    String g();

    default void release() {
    }
}
