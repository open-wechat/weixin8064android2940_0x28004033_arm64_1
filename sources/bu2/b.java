package bu2;

import java.util.Map;

/* loaded from: classes9.dex */
public class b implements du2.f {

    /* renamed from: a */
    public final /* synthetic */ Map f18021a;

    /* renamed from: b */
    public final /* synthetic */ du2.f f18022b;

    public b(d dVar, Map map, du2.f fVar) {
        this.f18021a = map;
        this.f18022b = fVar;
    }

    @Override // du2.f
    public void a(Map map) {
        Map map2 = this.f18021a;
        if (map != null) {
            map2.putAll(map);
        }
        this.f18022b.a(map2);
    }
}
