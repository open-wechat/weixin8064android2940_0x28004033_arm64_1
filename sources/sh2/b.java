package sh2;

import java.util.HashMap;
import kotlin.jvm.internal.i;

/* loaded from: classes9.dex */
public final class b {
    public b(i iVar) {
    }

    public final c a(int i16) {
        HashMap map = c.f356464j;
        c cVar = (c) map.get(Integer.valueOf(i16));
        if (cVar == null) {
            cVar = new c(i16);
        }
        map.put(Integer.valueOf(i16), cVar);
        return cVar;
    }
}
