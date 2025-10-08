package d25;

import b53.i;
import java.util.LinkedHashMap;
import jo1.l;
import kotlin.jvm.internal.o;
import l43.k;
import l43.t;
import q43.f;

/* loaded from: classes3.dex */
public final class d implements k {

    /* renamed from: a, reason: collision with root package name */
    public final l f207646a;

    public d(l analyseItem) {
        o.g(analyseItem, "analyseItem");
        this.f207646a = analyseItem;
    }

    @Override // l43.k
    public d53.c a() {
        String id6 = getId();
        l lVar = this.f207646a;
        String thumbPath = lVar.f281572c;
        o.f(thumbPath, "thumbPath");
        String filePath = lVar.f281573d;
        o.f(filePath, "filePath");
        return new d53.c(id6, thumbPath, filePath, null, 0L, false, 56, null);
    }

    @Override // l43.k
    public i d() {
        throw new oh5.k("An operation is not implemented: Not yet implemented");
    }

    @Override // l43.k
    public f e() {
        l lVar = this.f207646a;
        if (lVar.f281571b == 3) {
            String mediaId = getId();
            o.g(mediaId, "mediaId");
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            q43.l lVar2 = q43.l.f333086h;
            String thumbPath = lVar.f281572c;
            o.f(thumbPath, "thumbPath");
            linkedHashMap.put(lVar2, thumbPath);
            return new f(linkedHashMap, mediaId, null, null, null, null, 60, null).a(lVar2);
        }
        String mediaId2 = getId();
        o.g(mediaId2, "mediaId");
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        q43.l lVar3 = q43.l.f333084f;
        String filePath = lVar.f281573d;
        o.f(filePath, "filePath");
        linkedHashMap2.put(lVar3, filePath);
        return new f(linkedHashMap2, mediaId2, null, null, null, null, 60, null).a(lVar3);
    }

    @Override // l43.k
    public String f() {
        String filePath = this.f207646a.f281573d;
        o.f(filePath, "filePath");
        return filePath;
    }

    @Override // l43.k
    public String getId() {
        return String.valueOf(this.f207646a.f281575f);
    }

    @Override // l43.k
    public t getType() {
        int i16 = this.f207646a.f281571b;
        return i16 == 3 ? t.f295718f : i16 == 1 ? t.f295717e : t.f295716d;
    }
}
