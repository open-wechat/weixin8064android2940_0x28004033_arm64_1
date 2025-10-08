package mg3;

import java.util.Map;
import ph5.c1;

/* loaded from: classes2.dex */
public final class f implements tq1.a {

    /* renamed from: a */
    public final /* synthetic */ com.tencent.mm.plugin.finder.feed.model.c f304889a;

    /* renamed from: b */
    public final /* synthetic */ g f304890b;

    public f(com.tencent.mm.plugin.finder.feed.model.c cVar, g gVar) {
        this.f304889a = cVar;
        this.f304890b = gVar;
    }

    @Override // tq1.a
    public final Map b(String str) {
        com.tencent.mm.plugin.finder.feed.model.c cVar = this.f304889a;
        oh5.l lVar = new oh5.l("action_listen_id_type", Integer.valueOf(cVar.f101869d));
        g gVar = this.f304890b;
        return c1.j(lVar, new oh5.l("action_category_type", gVar.f304894g), new oh5.l("action_listen_id", cVar.f101870e), new oh5.l("action_category_id", cVar.f101871f), new oh5.l("action_base_listen_id", cVar.f101872g), new oh5.l("action_singer_finder_uin", gVar.f304893f), new oh5.l("action_listen_id_finder_feed", cVar.f101873h), new oh5.l("bizusername", gVar.f304892e));
    }
}
