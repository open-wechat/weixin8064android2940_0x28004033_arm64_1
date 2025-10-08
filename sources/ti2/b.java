package ti2;

import com.tencent.mm.plugin.finder.playlist.a2;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.protocal.protobuf.FinderObject;
import java.util.Map;
import oh5.l;
import ph5.c1;
import wq4.al2;
import wq4.ss0;
import wq4.zd2;

/* loaded from: classes2.dex */
public final class b implements tq1.a {

    /* renamed from: a */
    public final /* synthetic */ al2 f364753a;

    /* renamed from: b */
    public final /* synthetic */ a2 f364754b;

    /* renamed from: c */
    public final /* synthetic */ c f364755c;

    public b(al2 al2Var, a2 a2Var, c cVar) {
        this.f364753a = al2Var;
        this.f364754b = a2Var;
        this.f364755c = cVar;
    }

    @Override // tq1.a
    public final Map b(String str) {
        String string;
        FinderObject feedObject;
        zd2 object_extend;
        ss0 ss0Var;
        FinderItem feedObject2;
        FinderObject feedObject3;
        zd2 object_extend2;
        ss0 ss0Var2;
        String string2;
        l[] lVarArr = new l[8];
        String str2 = "";
        al2 al2Var = this.f364753a;
        if (al2Var == null || (string = al2Var.getString(2)) == null) {
            string = "";
        }
        lVarArr[0] = new l("finder_tab_context_id", string);
        if (al2Var != null && (string2 = al2Var.getString(1)) != null) {
            str2 = string2;
        }
        lVarArr[1] = new l("finder_context_id", str2);
        lVarArr[2] = new l("comment_scene", Integer.valueOf(al2Var != null ? al2Var.getInteger(5) : 0));
        a2 a2Var = this.f364754b;
        lVarArr[3] = new l("collection_id", Long.valueOf(a2Var.f115354f));
        c cVar = this.f364755c;
        a2 a2Var2 = cVar.f364757f;
        Integer numValueOf = null;
        lVarArr[4] = new l("feedid", a2Var2 != null ? Long.valueOf(a2Var2.f115353e) : null);
        a2 a2Var3 = cVar.f364757f;
        lVarArr[5] = new l("feed_episode", (a2Var3 == null || (feedObject2 = a2Var3.getFeedObject()) == null || (feedObject3 = feedObject2.getFeedObject()) == null || (object_extend2 = feedObject3.getObject_extend()) == null || (ss0Var2 = (ss0) object_extend2.getCustom(0)) == null) ? null : Integer.valueOf(ss0Var2.getInteger(6)));
        lVarArr[6] = new l("click_feedid", Long.valueOf(a2Var.getItemId()));
        FinderItem feedObject4 = a2Var.getFeedObject();
        if (feedObject4 != null && (feedObject = feedObject4.getFeedObject()) != null && (object_extend = feedObject.getObject_extend()) != null && (ss0Var = (ss0) object_extend.getCustom(0)) != null) {
            numValueOf = Integer.valueOf(ss0Var.getInteger(6));
        }
        lVarArr[7] = new l("click_feed_episode", numValueOf);
        return c1.j(lVarArr);
    }
}
