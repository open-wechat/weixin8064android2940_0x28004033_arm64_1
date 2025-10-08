package u55;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes9.dex */
public class c {

    /* renamed from: b, reason: collision with root package name */
    public static final c f370179b = new c();

    /* renamed from: a, reason: collision with root package name */
    public final Map f370180a = new HashMap();

    public void a(b bVar, a aVar) {
        if (aVar != null) {
            aVar.f370173a = bVar.name();
            ((HashMap) this.f370180a).put(bVar, aVar);
            m2.j("HeavyUserLabelerCenter", "register %s %d", aVar.f370173a, Integer.valueOf(aVar.hashCode()));
        }
    }
}
