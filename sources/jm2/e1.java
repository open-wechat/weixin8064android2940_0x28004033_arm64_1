package jm2;

import com.tencent.mm.autogen.events.FeedUpdateEvent;
import com.tencent.mm.autogen.events.OnFinderFeedInfoUpdatedEvent;
import com.tencent.mm.plugin.finder.convert.od;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.sdk.platformtools.m2;
import dl.ka;
import dl.qm;
import java.util.LinkedHashMap;
import java.util.Map;
import wq4.f81;
import wq4.wp3;

/* loaded from: classes2.dex */
public final class e1 implements a65.a {

    /* renamed from: a */
    public final /* synthetic */ f1 f281090a;

    /* renamed from: b */
    public final /* synthetic */ n1 f281091b;

    public e1(f1 f1Var, n1 n1Var) {
        this.f281090a = f1Var;
        this.f281091b = n1Var;
    }

    @Override // a65.a
    public Object call(Object obj) {
        String string;
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        m2.j("Finder.LikeActionTask", "LikeActionTask callback " + fVar.f66520a + ' ' + fVar.f66521b + ' ' + fVar.f66522c, null);
        int i16 = fVar.f66520a;
        n1 n1Var = this.f281091b;
        f1 f1Var = this.f281090a;
        if (i16 == 0 && fVar.f66521b == 0) {
            int likeCount = f1Var.f281095d.getLikeCount();
            FinderItem finderItem = f1Var.f281095d;
            int likeFlag = finderItem.getLikeFlag();
            int friendLikeCount = finderItem.getFriendLikeCount();
            boolean z16 = f1Var.f281098g;
            if (z16) {
                finderItem.setLikeCount(finderItem.getLikeCount() + (finderItem.getLikeFlag() != 0 ? 0 : 1));
            } else {
                finderItem.setLikeCount(finderItem.getLikeCount() + (finderItem.getLikeFlag() != 0 ? -1 : 0));
            }
            boolean z17 = f1Var.f281099h;
            if (likeFlag == 1 && (!z16 || z17)) {
                finderItem.setFriendLikeCount(finderItem.getFriendLikeCount() - 1);
            } else if (likeFlag != 1 && z16 && !z17) {
                finderItem.setFriendLikeCount(finderItem.getFriendLikeCount() + 1);
            }
            if (!z16 || z17) {
                m1.f281151h.o(finderItem.getLikeList());
            } else {
                m1.f281151h.a(finderItem.getLikeList());
            }
            finderItem.setLikeFlag((z16 && z17) ? 2 : z16 ? 1 : 0);
            m2.j("Finder.LikeAction", "CgiFinderLikeFeed end likeFlag:" + finderItem.getLikeFlag() + " likeCount " + finderItem.getLikeCount() + " friendLikeCount:" + finderItem.getFriendLikeCount() + ",  " + likeFlag + ' ' + likeCount + ", oldFriendLikeCount:" + friendLikeCount, null);
            m1.f281151h.m(f1Var);
            n1Var.a(pj0.u.f327774f, false);
            FeedUpdateEvent feedUpdateEvent = new FeedUpdateEvent();
            ka kaVar = feedUpdateEvent.f51600g;
            long j16 = f1Var.f281096e;
            kaVar.f213389a = j16;
            kaVar.f213393e = (z16 && z17) ? 2 : z16 ? 1 : 0;
            kaVar.f213394f = finderItem.getLikeCount();
            kaVar.f213392d = 1;
            wp3 wp3Var = (wp3) ((f81) fVar.f66523d).getCustom(2);
            kaVar.f213399k = wp3Var != null ? wp3Var.getInteger(0) : 0;
            wp3 wp3Var2 = (wp3) ((f81) fVar.f66523d).getCustom(2);
            if (wp3Var2 == null || (string = wp3Var2.getString(1)) == null) {
                string = "";
            }
            kaVar.f213400l = string;
            kaVar.f213390b = 4;
            feedUpdateEvent.e();
            OnFinderFeedInfoUpdatedEvent onFinderFeedInfoUpdatedEvent = new OnFinderFeedInfoUpdatedEvent();
            String strT = ah0.v.t(j16);
            qm qmVar = onFinderFeedInfoUpdatedEvent.f51917g;
            qmVar.f213927a = strT;
            o oVar = o.f281160e;
            qmVar.f213931e = oVar.b(finderItem.getFeedObject());
            qmVar.f213930d = oVar.c(finderItem.getFeedObject());
            qmVar.f213929c = finderItem.getLikeCount();
            qmVar.f213928b = finderItem.getLikeFlag() != 0;
            onFinderFeedInfoUpdatedEvent.e();
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            Map mapB = od.N.b(finderItem);
            if (mapB != null) {
                linkedHashMap.putAll(mapB);
            }
            Map mapB2 = fk2.x1.f230685a.b(f1Var.f281102k, null);
            if (mapB2 != null) {
                linkedHashMap.putAll(mapB2);
            }
            linkedHashMap.put("is_action_like", Integer.valueOf(z16 ? 1 : 0));
            linkedHashMap.put("is_private", Integer.valueOf(z17 ? 1 : 0));
            linkedHashMap.put("is_long_video", 0);
            linkedHashMap.put("old_like_count", Integer.valueOf(likeCount));
            linkedHashMap.put("cur_like_count", Integer.valueOf(finderItem.getFriendLikeCount()));
            ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).hc("feed_like_real_click", null, linkedHashMap, 24617);
        } else if (i16 == 4) {
            m1.f281151h.m(f1Var);
            FeedUpdateEvent feedUpdateEvent2 = new FeedUpdateEvent();
            ka kaVar2 = feedUpdateEvent2.f51600g;
            kaVar2.f213389a = f1Var.f281096e;
            kaVar2.f213390b = 4;
            feedUpdateEvent2.e();
            n1Var.a(pj0.u.f327775g, false);
        } else {
            n1Var.a(pj0.u.f327775g, true);
        }
        return oh5.f0.f319900a;
    }
}
