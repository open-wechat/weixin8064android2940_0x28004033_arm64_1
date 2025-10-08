package com.tencent.mm.plugin.finder.profile.uic;

import java.util.ArrayList;
import java.util.LinkedList;
import wq4.ag2;
import wq4.dg2;

/* loaded from: classes2.dex */
public final class yg extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderProfileTabUIC f117526d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yg(FinderProfileTabUIC finderProfileTabUIC) {
        super(2);
        this.f117526d = finderProfileTabUIC;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        ArrayList arrayList;
        String finderUsername = (String) obj;
        dg2 resp = (dg2) obj2;
        kotlin.jvm.internal.o.g(finderUsername, "finderUsername");
        kotlin.jvm.internal.o.g(resp, "resp");
        FinderProfileTabUIC finderProfileTabUIC = this.f117526d;
        if (kotlin.jvm.internal.o.b(finderUsername, finderProfileTabUIC.t4())) {
            LinkedList<ag2> list = resp.getList(1);
            if (list != null) {
                arrayList = new ArrayList(ph5.d0.q(list, 10));
                for (ag2 ag2Var : list) {
                    kotlin.jvm.internal.o.d(ag2Var);
                    arrayList.add(new qi2.m(ag2Var));
                }
            } else {
                arrayList = null;
            }
            StringBuilder sb6 = new StringBuilder("checkPaidCollectionTab feedList size :");
            sb6.append(arrayList != null ? Integer.valueOf(arrayList.size()) : null);
            sb6.append('!');
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderProfileTabUIC", sb6.toString(), null);
            if (arrayList != null && (arrayList.isEmpty() ^ true)) {
                ah0.v.V(new wg(finderProfileTabUIC, arrayList, resp));
            } else {
                ah0.v.V(new xg(finderProfileTabUIC));
            }
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderProfileTabUIC", "checkPaidCollectionTab targetUsername:" + finderProfileTabUIC.t4() + " but cgi's:" + finderUsername + '!', null);
        }
        return oh5.f0.f319900a;
    }
}
