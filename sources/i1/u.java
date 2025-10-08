package i1;

import java.util.LinkedHashMap;
import java.util.Map;

/* loaded from: classes12.dex */
public final class u {

    /* renamed from: a, reason: collision with root package name */
    public final Map f266162a = new LinkedHashMap();

    /* renamed from: b, reason: collision with root package name */
    public final Map f266163b = new LinkedHashMap();

    public final void a(b indicationInstance) {
        kotlin.jvm.internal.o.g(indicationInstance, "indicationInstance");
        Map map = this.f266162a;
        v vVar = (v) ((LinkedHashMap) map).get(indicationInstance);
        if (vVar != null) {
        }
        map.remove(indicationInstance);
    }
}
