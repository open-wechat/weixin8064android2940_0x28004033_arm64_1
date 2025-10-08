package m33;

import com.tencent.mm.sdk.platformtools.a3;
import java.util.HashMap;
import kotlin.jvm.internal.o;
import l23.a0;

/* loaded from: classes8.dex */
public class e extends d {
    @Override // m33.d, l23.b0
    public void s(a0 data) {
        o.g(data, "data");
        HashMap mapA = this.f302196e.a();
        mapA.putAll(t());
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
        r().invoke(l(mapA));
    }
}
