package jm2;

import com.tencent.mm.autogen.events.FeedUpdateEvent;
import com.tencent.mm.plugin.finder.convert.od;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.sdk.platformtools.m2;
import dl.ka;
import java.util.LinkedHashMap;
import java.util.Map;
import wq4.al2;
import wq4.f81;
import wq4.wp3;

/* loaded from: classes2.dex */
public final class v0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderItem f281203d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f281204e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f281205f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ al2 f281206g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ boolean f281207h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ boolean f281208i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ d1 f281209m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v0(FinderItem finderItem, int i16, int i17, al2 al2Var, boolean z16, boolean z17, d1 d1Var) {
        super(1);
        this.f281203d = finderItem;
        this.f281204e = i16;
        this.f281205f = i17;
        this.f281206g = al2Var;
        this.f281207h = z16;
        this.f281208i = z17;
        this.f281209m = d1Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        wp3 wp3Var;
        com.tencent.mm.modelbase.f cgiBack = (com.tencent.mm.modelbase.f) obj;
        kotlin.jvm.internal.o.g(cgiBack, "cgiBack");
        int i16 = cgiBack.f66520a;
        boolean z16 = this.f281208i;
        boolean z17 = this.f281207h;
        FinderItem finderItem = this.f281203d;
        if (i16 == 0 && cgiBack.f66521b == 0) {
            StringBuilder sb6 = new StringBuilder("modLikeStatus success with id ");
            sb6.append((Object) oh5.x.a(finderItem.getId()));
            sb6.append(" likeFlag:");
            sb6.append(finderItem.getLikeFlag());
            sb6.append(" likeCount ");
            sb6.append(finderItem.getLikeCount());
            sb6.append(' ');
            sb6.append(this.f281204e);
            sb6.append(' ');
            int i17 = this.f281205f;
            sb6.append(i17);
            m2.j("Finder.InteractActionMgr", sb6.toString(), null);
            f81 f81Var = (f81) cgiBack.f66523d;
            if (f81Var != null && (wp3Var = (wp3) f81Var.getCustom(2)) != null) {
                FeedUpdateEvent feedUpdateEvent = new FeedUpdateEvent();
                long id6 = finderItem.getId();
                ka kaVar = feedUpdateEvent.f51600g;
                kaVar.f213389a = id6;
                kaVar.f213392d = 0;
                kaVar.f213390b = 3;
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
            Map mapB2 = fk2.x1.f230685a.b(this.f281206g, null);
            if (mapB2 != null) {
                linkedHashMap.putAll(mapB2);
            }
            linkedHashMap.put("is_action_like", Integer.valueOf(z17 ? 1 : 0));
            linkedHashMap.put("is_private", Integer.valueOf(z16 ? 1 : 0));
            linkedHashMap.put("is_long_video", 0);
            linkedHashMap.put("old_like_count", Integer.valueOf(i17));
            linkedHashMap.put("cur_like_count", Integer.valueOf(finderItem.getFriendLikeCount()));
            ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).hc("feed_like_real_click", null, linkedHashMap, 24617);
        } else {
            m2.j("Finder.InteractActionMgr", "modLikeStatus cgi fail " + ((Object) oh5.x.a(finderItem.getId())) + ' ' + cgiBack.f66520a + ' ' + cgiBack.f66521b + ' ' + cgiBack.f66522c, null);
            this.f281209m.e(finderItem, !z17, z16);
        }
        return oh5.f0.f319900a;
    }
}
