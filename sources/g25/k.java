package g25;

import java.util.LinkedHashMap;
import kotlin.jvm.internal.o;
import l43.t;
import q43.l;

/* loaded from: classes3.dex */
public final class k implements l43.k {

    /* renamed from: a, reason: collision with root package name */
    public final String f235323a;

    /* renamed from: b, reason: collision with root package name */
    public final q43.f f235324b;

    public k(String path) {
        o.g(path, "path");
        this.f235323a = path;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        l lVar = l.f333084f;
        linkedHashMap.put(lVar, path);
        this.f235324b = new q43.f(linkedHashMap, path, null, null, null, null, 60, null).a(lVar);
    }

    @Override // l43.k
    public d53.c a() {
        return null;
    }

    @Override // l43.k
    public b53.i d() {
        return new b53.i(this.f235323a, null, null, 6, null);
    }

    @Override // l43.k
    public q43.f e() {
        return this.f235324b;
    }

    @Override // l43.k
    public String f() {
        return this.f235323a;
    }

    @Override // l43.k
    public String getId() {
        return this.f235323a;
    }

    @Override // l43.k
    public t getType() {
        return t.f295717e;
    }
}
