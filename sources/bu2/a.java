package bu2;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Map;
import nt0.kc;

/* loaded from: classes9.dex */
public class a implements du2.f {

    /* renamed from: a */
    public final /* synthetic */ du2.f f18014a;

    /* renamed from: b */
    public final /* synthetic */ d f18015b;

    public a(d dVar, du2.f fVar) {
        this.f18015b = dVar;
        this.f18014a = fVar;
    }

    @Override // du2.f
    public void a(Map map) {
        if (map == null) {
            map = new HashMap();
        }
        du2.f fVar = this.f18014a;
        if (fVar != null) {
            fVar.a(map);
        }
        Collection collectionValues = map.values();
        d dVar = this.f18015b;
        dVar.getClass();
        if (collectionValues == null || collectionValues.size() == 0) {
            return;
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        Iterator it = collectionValues.iterator();
        while (it.hasNext()) {
            hu2.e eVar = (hu2.e) ((du2.h) it.next());
            if (kc.c() - eVar.field_updateTime >= 86400000) {
                linkedHashSet.add(eVar.field_userName);
            }
        }
        m2.j("GameChatRoom.ChatRoomContactService", "contact need update, size: %d", Integer.valueOf(linkedHashSet.size()));
        dVar.ga(new ArrayList(linkedHashSet), null);
    }
}
