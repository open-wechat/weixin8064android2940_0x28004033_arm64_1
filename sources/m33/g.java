package m33;

import com.tencent.mm.sdk.platformtools.a3;
import java.util.HashMap;
import kotlin.jvm.internal.o;
import l23.a0;

/* loaded from: classes8.dex */
public class g extends f {
    @Override // m33.f, l23.d0
    public a0 q(a0 data) {
        o.g(data, "data");
        HashMap mapA = this.f302197d.a();
        mapA.putAll(r());
        if (a3.f181964e.getConfiguration().orientation == 2) {
            Object obj = mapA.get("screenWidth");
            Object obj2 = mapA.get("screenHeight");
            if (mapA.containsKey("screenWidth") && mapA.containsKey("screenHeight") && mapA.containsKey("windowWidth") && mapA.containsKey("windowHeight")) {
                mapA.put("screenWidth", obj2);
                mapA.put("screenHeight", obj);
                mapA.put("windowWidth", obj2);
                mapA.put("windowHeight", obj);
            }
        }
        return l(mapA);
    }
}
