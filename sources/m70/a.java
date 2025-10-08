package m70;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlinx.coroutines.flow.g3;
import kotlinx.coroutines.flow.h3;
import kotlinx.coroutines.flow.i2;
import wk5.n0;

/* loaded from: classes4.dex */
public final class a {

    /* renamed from: a */
    public static final a f302915a = new a();

    /* renamed from: b */
    public static final Map f302916b = new LinkedHashMap();

    public final void a(String str, String str2) {
        if (str == null || str2 == null) {
            return;
        }
        m2.j("AdApkAttributionInfoManager", "apply traceid , downloadUrl=" + str + "  traceId=" + str2, null);
        ((g3) ((i2) d(str))).i(str2);
    }

    public final void b(String str, String str2) {
        if (str == null || str2 == null) {
            return;
        }
        List listB0 = n0.b0(str2, new String[]{"|"}, false, 0, 6, null);
        if (listB0.size() > 1) {
            String str3 = (String) listB0.get(1);
            m2.j("AdApkAttributionInfoManager", "apply traceid by biz , downloadUrl=" + str + "  traceId=" + str3, null);
            ((g3) ((i2) d(str))).i(str3);
        }
    }

    public final String c(String str) {
        String str2;
        if (str == null) {
            return null;
        }
        Map map = f302916b;
        synchronized (map) {
            i2 i2Var = (i2) ((LinkedHashMap) map).get(str);
            str2 = i2Var != null ? (String) ((g3) i2Var).getValue() : null;
        }
        return str2;
    }

    public final kotlinx.coroutines.flow.j d(String k16) {
        i2 i2VarA;
        kotlin.jvm.internal.o.g(k16, "k");
        Map map = f302916b;
        synchronized (map) {
            i2VarA = (i2) ((LinkedHashMap) map).get(k16);
            if (i2VarA == null) {
                i2VarA = h3.a(null);
                map.put(k16, i2VarA);
            }
        }
        return i2VarA;
    }
}
