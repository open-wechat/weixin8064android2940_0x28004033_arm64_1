package f25;

import b53.i;
import com.eclipsesource.mmv8.Platform;
import com.tencent.mm.autogen.events.FavoriteOperationEvent;
import dl.ba;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.o;
import l43.k;
import l43.t;
import q43.f;
import q43.l;
import vz1.o1;
import wq4.zk0;

/* loaded from: classes3.dex */
public final class c implements k {

    /* renamed from: a */
    public final zk0 f225741a;

    public c(zk0 favData) {
        o.g(favData, "favData");
        this.f225741a = favData;
    }

    @Override // l43.k
    public d53.c a() {
        return new d53.c(getId(), c(), f(), null, 0L, false, 56, null);
    }

    public final String c() {
        String strU;
        t type = getType();
        t tVar = t.f295718f;
        zk0 zk0Var = this.f225741a;
        if (type != tVar) {
            return (getType() != t.f295717e || zk0Var == null || (strU = o1.U(zk0Var)) == null) ? "" : strU;
        }
        FavoriteOperationEvent favoriteOperationEvent = new FavoriteOperationEvent();
        ba baVar = favoriteOperationEvent.f51591g;
        baVar.f212390a = 2;
        baVar.f212395f = zk0Var;
        favoriteOperationEvent.e();
        String thumbPath = favoriteOperationEvent.f51592h.f212475d;
        o.f(thumbPath, "thumbPath");
        return thumbPath;
    }

    @Override // l43.k
    public i d() {
        return null;
    }

    @Override // l43.k
    public f e() {
        if (getType() == t.f295718f) {
            String mediaId = getId();
            o.g(mediaId, "mediaId");
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            l lVar = l.f333084f;
            linkedHashMap.put(lVar, c());
            linkedHashMap.put(l.f333086h, c());
            return new f(linkedHashMap, mediaId, null, null, null, null, 60, null).a(lVar);
        }
        if (getType() != t.f295717e) {
            return null;
        }
        String mediaId2 = getId();
        o.g(mediaId2, "mediaId");
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        l lVar2 = l.f333084f;
        linkedHashMap2.put(lVar2, f());
        linkedHashMap2.put(l.f333086h, c());
        return new f(linkedHashMap2, mediaId2, null, null, null, null, 60, null).a(lVar2);
    }

    @Override // l43.k
    public String f() {
        String strX;
        t type = getType();
        t tVar = t.f295718f;
        zk0 zk0Var = this.f225741a;
        if (type != tVar) {
            return (getType() != t.f295717e || (strX = o1.x(zk0Var)) == null) ? "" : strX;
        }
        FavoriteOperationEvent favoriteOperationEvent = new FavoriteOperationEvent();
        ba baVar = favoriteOperationEvent.f51591g;
        baVar.f212390a = 2;
        baVar.f212395f = zk0Var;
        favoriteOperationEvent.e();
        String path = favoriteOperationEvent.f51592h.f212474c;
        o.f(path, "path");
        return path;
    }

    @Override // l43.k
    public String getId() {
        zk0 zk0Var = this.f225741a;
        if (zk0Var.f416086h2 != null) {
            return "fav_uuid@" + zk0Var.f416086h2;
        }
        if (zk0Var.T == null) {
            return Platform.UNKNOWN;
        }
        return "fav_data_id@" + zk0Var.T;
    }

    @Override // l43.k
    public t getType() {
        int i16 = this.f225741a.I;
        return i16 == 4 ? t.f295718f : i16 == 2 ? t.f295717e : t.f295716d;
    }
}
