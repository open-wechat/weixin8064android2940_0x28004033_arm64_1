package hl2;

import ah0.v;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.protocal.protobuf.FinderCommentInfo;
import java.util.LinkedList;
import java.util.Map;
import jm2.g1;
import jm2.m1;
import ph5.c1;
import ph5.n0;

/* loaded from: classes2.dex */
public final class d implements tq1.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ BaseFinderFeed f263161a;

    public d(BaseFinderFeed baseFinderFeed) {
        this.f263161a = baseFinderFeed;
    }

    @Override // tq1.a
    public final Map b(String str) {
        BaseFinderFeed baseFinderFeed = this.f263161a;
        LinkedList<FinderCommentInfo> likeList = baseFinderFeed.getFeedObject().getFeedObject().getLikeList();
        String strE0 = likeList != null ? n0.e0(likeList, "#", null, null, 0, null, c.f263160d, 30, null) : null;
        oh5.l[] lVarArr = new oh5.l[4];
        jm2.o oVar = jm2.o.f281160e;
        lVarArr[0] = new oh5.l("finger_like_cnt", Integer.valueOf(jm2.o.f281160e.b(baseFinderFeed.getFeedObject().getFeedObject())));
        g1 g1Var = m1.f281150g;
        lVarArr[1] = new oh5.l("like_cnt", Integer.valueOf(m1.f281151h.l(baseFinderFeed.getFeedObject().getFeedObject())));
        if (strE0 == null) {
            strE0 = "";
        }
        lVarArr[2] = new oh5.l("thx_to_uin", strE0);
        lVarArr[3] = new oh5.l("feed_id", v.t(baseFinderFeed.getItemId()));
        return c1.k(lVarArr);
    }
}
