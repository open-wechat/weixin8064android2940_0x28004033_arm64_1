package com.tencent.mm.plugin.finder.assist;

import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.protocal.protobuf.FinderObject;
import wq4.wz0;

/* loaded from: classes2.dex */
public final class x4 implements a65.a {

    /* renamed from: a */
    public final /* synthetic */ BaseFinderFeed f97177a;

    /* renamed from: b */
    public final /* synthetic */ long f97178b;

    /* renamed from: c */
    public final /* synthetic */ long f97179c;

    public x4(BaseFinderFeed baseFinderFeed, long j16, long j17) {
        this.f97177a = baseFinderFeed;
        this.f97178b = j16;
        this.f97179c = j17;
    }

    @Override // a65.a
    public Object call(Object obj) {
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        if (fVar.f66520a == 0 && fVar.f66521b == 0) {
            FinderObject finderObject = (FinderObject) ((wz0) fVar.f66523d).getCustom(2);
            BaseFinderFeed baseFinderFeed = this.f97177a;
            if (finderObject != null) {
                z4 z4Var = z4.f97245a;
                com.tencent.mm.sdk.platformtools.m2.j("Finder.ObjectStatusRefresher", "lxl CgiGetFinderFeedComment change objectStatus, from:" + baseFinderFeed.getFeedObject().getFeedObject().getObjectStatus() + ", to:" + finderObject.getObjectStatus() + ", waitTime:" + ((wz0) fVar.f66523d).getInteger(7), null);
                baseFinderFeed.getFeedObject().getFeedObject().setObjectStatus(finderObject.getObjectStatus());
            }
            if (baseFinderFeed.getFeedObject().isOnlySelfSee()) {
                z4 z4Var2 = z4.f97245a;
                long integer = ((wz0) fVar.f66523d).getInteger(7);
                StringBuilder sb6 = new StringBuilder("[refreshInterval] feedId=");
                long j16 = this.f97178b;
                sb6.append(j16);
                sb6.append(" lastReqTime=");
                long j17 = this.f97179c;
                sb6.append(j17);
                sb6.append(" waitTime=");
                sb6.append(integer);
                com.tencent.mm.sdk.platformtools.m2.j("Finder.ObjectStatusRefresher", sb6.toString(), null);
                z4.f97246b.put(Long.valueOf(j16), new w4(j17, integer));
            }
        }
        return oh5.f0.f319900a;
    }
}
