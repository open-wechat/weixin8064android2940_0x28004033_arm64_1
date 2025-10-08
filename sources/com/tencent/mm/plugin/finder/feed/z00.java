package com.tencent.mm.plugin.finder.feed;

import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.protocal.protobuf.FinderObject;
import wq4.ss0;
import wq4.zd2;

/* loaded from: classes.dex */
public final class z00 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public static final z00 f105351d = new z00();

    public z00() {
        super(1);
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        FinderItem feedObject;
        FinderObject feedObject2;
        zd2 object_extend;
        ss0 ss0Var;
        FinderItem feedObject3;
        FinderObject feedObject4;
        zd2 object_extend2;
        ss0 ss0Var2;
        BaseFinderFeed baseFinderFeed = (BaseFinderFeed) obj;
        StringBuilder sb6 = new StringBuilder();
        Integer numValueOf = null;
        sb6.append((baseFinderFeed == null || (feedObject3 = baseFinderFeed.getFeedObject()) == null || (feedObject4 = feedObject3.getFeedObject()) == null || (object_extend2 = feedObject4.getObject_extend()) == null || (ss0Var2 = (ss0) object_extend2.getCustom(0)) == null) ? null : ss0Var2.getString(1));
        sb6.append('#');
        if (baseFinderFeed != null && (feedObject = baseFinderFeed.getFeedObject()) != null && (feedObject2 = feedObject.getFeedObject()) != null && (object_extend = feedObject2.getObject_extend()) != null && (ss0Var = (ss0) object_extend.getCustom(0)) != null) {
            numValueOf = Integer.valueOf(ss0Var.getInteger(6));
        }
        sb6.append(numValueOf);
        return sb6.toString();
    }
}
