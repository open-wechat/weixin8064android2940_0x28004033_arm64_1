package aj2;

import java.util.concurrent.ConcurrentHashMap;
import oh5.n;

/* loaded from: classes2.dex */
public final class c {
    public c(kotlin.jvm.internal.i iVar) {
    }

    public final synchronized e a(int i16, boolean z16) {
        e eVar;
        String str = "8755+" + i16;
        oh5.g gVar = e.f3983d;
        eVar = (e) ((ConcurrentHashMap) ((n) gVar).getValue()).get(str);
        if (eVar == null && z16) {
            eVar = new e(str);
            ((ConcurrentHashMap) ((n) gVar).getValue()).put(str, eVar);
        }
        return eVar;
    }
}
