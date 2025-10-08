package com.tencent.mm.plugin.finder.feed;

import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import java.util.Iterator;
import wq4.lq4;

/* loaded from: classes2.dex */
public final class rw implements op4.e {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ yx f103094d;

    public rw(yx yxVar) {
        this.f103094d = yxVar;
    }

    @Override // op4.e
    public final void A0(String str, int i16, lq4 lq4Var) {
        Object next;
        yx yxVar = this.f103094d;
        com.tencent.mm.sdk.platformtools.m2.j(yxVar.T, "onDeleteContact: ret = " + i16 + ", oplogErrMsg = " + lq4Var + ", bizUsername = " + str, null);
        if (i16 == 0) {
            Iterator it = yxVar.C.getDataListJustForAdapter().iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                sf2.j5 j5Var = (sf2.j5) next;
                boolean z16 = false;
                if (j5Var instanceof BaseFinderFeed) {
                    wq4.mj bizInfo = ((BaseFinderFeed) j5Var).getFeedObject().getBizInfo();
                    if (kotlin.jvm.internal.o.b(bizInfo != null ? bizInfo.getString(0) : null, str)) {
                        z16 = true;
                    }
                }
                if (z16) {
                    break;
                }
            }
            sf2.j5 j5Var2 = (sf2.j5) next;
            BaseFinderFeed baseFinderFeed = j5Var2 instanceof BaseFinderFeed ? (BaseFinderFeed) j5Var2 : null;
            if (baseFinderFeed != null) {
                String str2 = yxVar.T;
                StringBuilder sb6 = new StringBuilder("onDeleteContact: biz nickname = ");
                wq4.mj bizInfo2 = baseFinderFeed.getFeedObject().getBizInfo();
                sb6.append(bizInfo2 != null ? bizInfo2.getString(1) : null);
                com.tencent.mm.sdk.platformtools.m2.j(str2, sb6.toString(), null);
                ((jm2.v) ((jm2.g0) bv4.n0.c(jm2.g0.class))).da(1, baseFinderFeed.getFeedObject().getUserName(), true);
            }
            kotlin.jvm.internal.o.d(str);
            yx.t0(yxVar, str);
        }
    }
}
