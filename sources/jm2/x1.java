package jm2;

import com.tencent.mm.autogen.events.FeedUpdateEvent;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.sdk.platformtools.m2;
import dl.ka;
import java.util.LinkedList;
import wq4.le2;
import wq4.se2;
import wq4.zd2;

/* loaded from: classes2.dex */
public final class x1 implements a65.a {

    /* renamed from: a */
    public final /* synthetic */ y1 f281235a;

    /* renamed from: b */
    public final /* synthetic */ n1 f281236b;

    public x1(y1 y1Var, n1 n1Var) {
        this.f281235a = y1Var;
        this.f281236b = n1Var;
    }

    @Override // a65.a
    public Object call(Object obj) {
        LinkedList list;
        LinkedList list2;
        le2 le2Var;
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        if (fVar.f66520a == 0 && fVar.f66521b == 0) {
            y1 y1Var = this.f281235a;
            int likeCount = y1Var.f281095d.getLikeCount();
            FinderItem finderItem = y1Var.f281095d;
            int likeFlag = finderItem.getLikeFlag();
            int friendLikeCount = finderItem.getFriendLikeCount();
            zd2 object_extend = finderItem.getFeedObject().getObject_extend();
            se2 se2Var = (object_extend == null || (le2Var = (le2) object_extend.getCustom(12)) == null) ? null : (se2) le2Var.getCustom(10);
            boolean z16 = y1Var.f281098g;
            int i16 = 0;
            if (z16) {
                int i17 = finderItem.getLikeFlag() != 0 ? 0 : 1;
                finderItem.setLikeCount(finderItem.getLikeCount() + i17);
                if (se2Var != null) {
                    se2Var.set(1, Integer.valueOf(se2Var.getInteger(1) + i17));
                }
            } else {
                int i18 = finderItem.getLikeFlag() != 0 ? -1 : 0;
                finderItem.setLikeCount(finderItem.getLikeCount() + i18);
                if (se2Var != null) {
                    se2Var.set(1, Integer.valueOf(se2Var.getInteger(1) + i18));
                }
            }
            boolean z17 = y1Var.f281099h;
            if (likeFlag == 1 && (!z16 || z17)) {
                finderItem.setFriendLikeCount(finderItem.getFriendLikeCount() - 1);
                if (se2Var != null) {
                    se2Var.set(2, Integer.valueOf(se2Var.getInteger(2) - 1));
                }
            } else if (likeFlag != 1 && z16 && !z17) {
                finderItem.setFriendLikeCount(finderItem.getFriendLikeCount() + 1);
                if (se2Var != null) {
                    se2Var.set(2, Integer.valueOf(se2Var.getInteger(2) + 1));
                }
            }
            if (!z16 || z17) {
                m1 m1Var = m1.f281151h;
                m1Var.o(finderItem.getLikeList());
                if (se2Var != null && (list = se2Var.getList(3)) != null) {
                    m1Var.o(list);
                }
            } else {
                m1 m1Var2 = m1.f281151h;
                m1Var2.a(finderItem.getLikeList());
                if (se2Var != null && (list2 = se2Var.getList(3)) != null) {
                    m1Var2.a(list2);
                }
            }
            finderItem.setLikeFlag((z16 && z17) ? 2 : z16 ? 1 : 0);
            if (se2Var != null) {
                se2Var.set(0, Integer.valueOf((z16 && z17) ? 2 : z16 ? 1 : 0));
            }
            m2.j("Finder.LikeLiveAction", "CgiFinderLiveLike end likeFlag:" + finderItem.getLikeFlag() + " likeCount " + finderItem.getLikeCount() + " friendLikeCount:" + finderItem.getFriendLikeCount() + ",  " + likeFlag + ' ' + likeCount + ", oldFriendLikeCount:" + friendLikeCount, null);
            m1.f281151h.m(y1Var);
            this.f281236b.a(pj0.u.f327774f, false);
            FeedUpdateEvent feedUpdateEvent = new FeedUpdateEvent();
            ka kaVar = feedUpdateEvent.f51600g;
            kaVar.f213389a = y1Var.f281096e;
            if (z16 && z17) {
                i16 = 2;
            } else if (z16) {
                i16 = 1;
            }
            kaVar.f213393e = i16;
            kaVar.f213394f = finderItem.getLikeCount();
            kaVar.f213392d = 1;
            kaVar.f213390b = 4;
            feedUpdateEvent.e();
        }
        return oh5.f0.f319900a;
    }
}
