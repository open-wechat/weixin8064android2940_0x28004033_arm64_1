package com.tencent.mm.plugin.finder.convert;

import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.protocal.protobuf.FinderObject;
import java.util.Map;

/* loaded from: classes2.dex */
public final class t7 implements tq1.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ sf2.e1 f98887a;

    public t7(sf2.e1 e1Var) {
        this.f98887a = e1Var;
    }

    @Override // tq1.a
    public final Map b(String str) {
        Integer numValueOf;
        FinderObject feedObject;
        cl2.k kVar = cl2.k.f24702a;
        sf2.e1 e1Var = this.f98887a;
        FinderItem finderItemH = kVar.h(e1Var.getItemId());
        if (finderItemH == null || (feedObject = finderItemH.getFeedObject()) == null) {
            numValueOf = null;
        } else {
            jm2.g1 g1Var = jm2.m1.f281150g;
            numValueOf = Integer.valueOf(jm2.m1.f281151h.l(feedObject));
        }
        oh5.l[] lVarArr = new oh5.l[3];
        lVarArr[0] = new oh5.l("like_cnt", Integer.valueOf(numValueOf != null ? numValueOf.intValue() : 0));
        lVarArr[1] = new oh5.l("thx_to_uin", e1Var.f355321d.getString(5));
        lVarArr[2] = new oh5.l("feed_id", e1Var.f355322e);
        return ph5.c1.j(lVarArr);
    }
}
