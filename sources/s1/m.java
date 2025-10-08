package s1;

import j1.z1;
import java.util.Map;

/* loaded from: classes10.dex */
public final class m implements z1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ l f351399a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p f351400b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f351401c;

    public m(l lVar, p pVar, Object obj) {
        this.f351399a = lVar;
        this.f351400b = pVar;
        this.f351401c = obj;
    }

    @Override // j1.z1
    public void dispose() {
        p pVar = this.f351400b;
        Map map = pVar.f351410a;
        l lVar = this.f351399a;
        lVar.getClass();
        kotlin.jvm.internal.o.g(map, "map");
        if (lVar.f351397b) {
            map.put(lVar.f351396a, ((u) lVar.f351398c).a());
        }
        pVar.f351411b.remove(this.f351401c);
    }
}
