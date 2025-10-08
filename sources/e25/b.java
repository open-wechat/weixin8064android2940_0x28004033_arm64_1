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
public final class b extends c {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(zk0 favData, long j16, String str, f fVar) {
        super(favData, j16, str, fVar);
        o.g(favData, "favData");
    }

    @Override // l43.k
    public d53.c a() {
        return null;
    }

    @Override // l43.k
    public i d() {
        String strF = f();
        zk0 zk0Var = this.f218074a;
        String str = zk0Var.f416107s;
        if (str == null) {
            str = "";
        }
        String str2 = zk0Var.f416111u;
        return new i(strF, str, str2 != null ? str2 : "");
    }

    @Override // l43.k
    public q43.f e() {
        String mediaId = getId();
        o.g(mediaId, "mediaId");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        l lVar = l.f333084f;
        linkedHashMap.put(lVar, f());
        linkedHashMap.put(l.f333086h, h());
        return new q43.f(linkedHashMap, mediaId, null, null, null, null, 60, null).a(lVar);
    }

    @Override // e25.c
    public h g() {
        return c(gt.b.f255612e, f());
    }

    @Override // l43.k
    public t getType() {
        return t.f295717e;
    }

    @Override // e25.c
    public h i() {
        return null;
    }
}
