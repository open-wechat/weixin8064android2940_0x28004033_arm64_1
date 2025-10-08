package jm2;

import com.tencent.mm.autogen.events.FeedUpdateEvent;
import com.tencent.mm.plugin.finder.convert.od;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.sdk.platformtools.m2;
import dl.ka;
import java.util.LinkedHashMap;
import java.util.Map;
import wq4.al2;
import wq4.lx0;
import wq4.wp3;

/* loaded from: classes2.dex */
public final class m0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderItem f281144d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f281145e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f281146f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ al2 f281147g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ boolean f281148h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ d1 f281149i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m0(FinderItem finderItem, int i16, int i17, al2 al2Var, boolean z16, d1 d1Var) {
        super(1);
        this.f281144d = finderItem;
        this.f281145e = i16;
        this.f281146f = i17;
        this.f281147g = al2Var;
        this.f281148h = z16;
        this.f281149i = d1Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        wp3 wp3Var;
        com.tencent.mm.modelbase.f cgiBack = (com.tencent.mm.modelbase.f) obj;
        kotlin.jvm.internal.o.g(cgiBack, "cgiBack");
        int i16 = cgiBack.f66520a;
        boolean z16 = this.f281148h;
        FinderItem finderItem = this.f281144d;
        if (i16 == 0 && cgiBack.f66521b == 0) {
            StringBuilder sb6 = new StringBuilder("modFavStatus success with id ");
            sb6.append((Object) oh5.x.a(finderItem.getId()));
            sb6.append(" favFlag:");
            sb6.append(finderItem.getFavFlag());
            sb6.append(" favCount ");
            sb6.append(finderItem.getFavCount());
            sb6.append(' ');
            sb6.append(this.f281145e);
            sb6.append(' ');
            int i17 = this.f281146f;
            sb6.append(i17);
            m2.j("Finder.InteractActionMgr", sb6.toString(), null);
            com.tencent.mm.protobuf.f fVar = cgiBack.f66523d;
            lx0 lx0Var = fVar instanceof lx0 ? (lx0) fVar : null;
            if (lx0Var != null && (wp3Var = (wp3) lx0Var.getCustom(1)) != null) {
                FeedUpdateEvent feedUpdateEvent = new FeedUpdateEvent();
                long id6 = finderItem.getId();
                ka kaVar = feedUpdateEvent.f51600g;
                kaVar.f213389a = id6;
                kaVar.f213392d = 0;
                kaVar.f213390b = 5;
                kaVar.f213399k = wp3Var.getInteger(0);
                String string = wp3Var.getString(1);
                if (string == null) {
                    string = "";
                }
                kaVar.f213400l = string;
                feedUpdateEvent.e();
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            Map mapB = od.N.b(finderItem);
            if (mapB != null) {
                linkedHashMap.putAll(mapB);
            }
            Map mapB2 = fk2.x1.f230685a.b(this.f281147g, null);
            if (mapB2 != null) {
                linkedHashMap.putAll(mapB2);
            }
            linkedHashMap.put("is_action_fav", z16 ? 1 : Float.valueOf(0.0f));
            linkedHashMap.put("is_long_video", 0);
            linkedHashMap.put("old_fav_count", Integer.valueOf(i17));
            linkedHashMap.put("cur_fav_count", Integer.valueOf(finderItem.getFavCount()));
            ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).hc("feed_fav_real_click", null, linkedHashMap, 24617);
        } else {
            m2.j("Finder.InteractActionMgr", "modFavStatus cgi fail " + ((Object) oh5.x.a(finderItem.getId())) + ' ' + cgiBack.f66520a + ' ' + cgiBack.f66521b + ' ' + cgiBack.f66522c, null);
            this.f281149i.d(finderItem, z16 ^ true);
        }
        return oh5.f0.f319900a;
    }
}
