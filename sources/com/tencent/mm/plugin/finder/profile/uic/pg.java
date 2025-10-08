package com.tencent.mm.plugin.finder.profile.uic;

import java.util.ArrayList;
import java.util.LinkedList;
import wq4.nu0;
import wq4.ru0;

/* loaded from: classes2.dex */
public final class pg extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderProfileTabUIC f117234d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pg(FinderProfileTabUIC finderProfileTabUIC) {
        super(2);
        this.f117234d = finderProfileTabUIC;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        String finderUsername = (String) obj;
        ru0 resp = (ru0) obj2;
        kotlin.jvm.internal.o.g(finderUsername, "finderUsername");
        kotlin.jvm.internal.o.g(resp, "resp");
        FinderProfileTabUIC finderProfileTabUIC = this.f117234d;
        if (kotlin.jvm.internal.o.b(finderUsername, finderProfileTabUIC.t4())) {
            LinkedList<nu0> list = resp.getList(1);
            kotlin.jvm.internal.o.f(list, "getCourse_info(...)");
            ArrayList arrayList = new ArrayList(ph5.d0.q(list, 10));
            for (nu0 nu0Var : list) {
                dl2.d0 d0Var = dl2.d0.f214826a;
                kotlin.jvm.internal.o.d(nu0Var);
                arrayList.add(d0Var.d(nu0Var));
            }
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderProfileTabUIC", "checkCourseTab feedList size :" + arrayList.size() + '!', null);
            ah0.v.V(new og(arrayList, finderProfileTabUIC, resp));
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderProfileTabUIC", "checkCourseTab targetUsername:" + finderProfileTabUIC.t4() + " but cgi's:" + finderUsername + '!', null);
        }
        return oh5.f0.f319900a;
    }
}
