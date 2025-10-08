package hw2;

import java.util.HashMap;
import java.util.Map;

/* loaded from: classes7.dex */
public final class r implements dw2.x {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ HashMap f265429a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ dw2.x f265430b;

    public r(HashMap map, dw2.x xVar) {
        this.f265429a = map;
        this.f265430b = xVar;
    }

    @Override // dw2.x
    public final void a(Map map) {
        HashMap map2 = this.f265429a;
        map2.putAll(map);
        this.f265430b.a(map2);
    }
}
