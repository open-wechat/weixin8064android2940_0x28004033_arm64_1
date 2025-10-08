package e25;

import b53.i;
import is.h;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.o;
import l43.t;
import q43.l;
import rs.f;
import wq4.zk0;

/* loaded from: classes3.dex */
public final class d extends c {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(zk0 favData, long j16, String str, f fVar) {
        super(favData, j16, str, fVar);
        o.g(favData, "favData");
    }

    @Override // l43.k
    public d53.c a() {
        return new d53.c(getId(), h(), f(), null, this.f218074a.f416120y * 1000, false, 40, null);
    }

    @Override // l43.k
    public i d() {
        return null;
    }

    @Override // l43.k
    public q43.f e() {
        String mediaId = getId();
        o.g(mediaId, "mediaId");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        l lVar = l.f333084f;
        linkedHashMap.put(lVar, h());
        return new q43.f(linkedHashMap, mediaId, null, null, null, null, 60, null).a(lVar);
    }

    @Override // e25.c
    public h g() {
        return c(gt.b.f255611d, h());
    }

    @Override // l43.k
    public t getType() {
        return t.f295718f;
    }

    @Override // e25.c
    public h i() {
        return c(gt.b.f255612e, f());
    }
}
