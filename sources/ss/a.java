package ss;

import com.tencent.mm.sdk.platformtools.x8;
import java.util.LinkedHashMap;

/* loaded from: classes7.dex */
public final class a {
    public a(kotlin.jvm.internal.i iVar) {
    }

    public final int a(qs.j params, String key) {
        kotlin.jvm.internal.o.g(params, "params");
        kotlin.jvm.internal.o.g(key, "key");
        Object obj = ((LinkedHashMap) params.f339438g).get(key);
        if (obj == null) {
            obj = "0";
        }
        return x8.N(obj, 0);
    }
}
