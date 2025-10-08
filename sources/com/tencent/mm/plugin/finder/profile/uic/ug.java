package com.tencent.mm.plugin.finder.profile.uic;

import com.tencent.mm.plugin.finder.profile.FinderProfileNativeDramaFragment;
import java.util.ArrayList;
import java.util.LinkedList;
import wq4.tb2;
import wq4.xb2;

/* loaded from: classes2.dex */
public final class ug extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderProfileTabUIC f117389d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ug(FinderProfileTabUIC finderProfileTabUIC) {
        super(1);
        this.f117389d = finderProfileTabUIC;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        xb2 resp = (xb2) obj;
        kotlin.jvm.internal.o.g(resp, "resp");
        FinderProfileNativeDramaFragment finderProfileNativeDramaFragment = new FinderProfileNativeDramaFragment();
        LinkedList<tb2> list = resp.getList(1);
        kotlin.jvm.internal.o.f(list, "getDrama_list(...)");
        ArrayList arrayList = new ArrayList(ph5.d0.q(list, 10));
        for (tb2 tb2Var : list) {
            kotlin.jvm.internal.o.d(tb2Var);
            arrayList.add(new c42.a(tb2Var));
        }
        finderProfileNativeDramaFragment.f116364t = arrayList;
        finderProfileNativeDramaFragment.f116365u = resp.getByteString(3);
        this.f117389d.w4(16, finderProfileNativeDramaFragment);
        return oh5.f0.f319900a;
    }
}
