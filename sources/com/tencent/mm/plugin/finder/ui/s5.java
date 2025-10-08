package com.tencent.mm.plugin.finder.ui;

import wq4.ns0;
import wq4.xk2;

/* loaded from: classes.dex */
public final class s5 implements pp2.xa {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderFansListUI f122060d;

    public s5(FinderFansListUI finderFansListUI) {
        this.f122060d = finderFansListUI;
    }

    @Override // pp2.xa
    public void i5(Object obj, ns0 ret) {
        String string;
        xk2 req = (xk2) obj;
        kotlin.jvm.internal.o.g(req, "req");
        kotlin.jvm.internal.o.g(ret, "ret");
        if (ret.getInteger(1) != 0 || (string = req.getString(0)) == null) {
            return;
        }
        int i16 = FinderFansListUI.A;
        FinderFansListUI finderFansListUI = this.f122060d;
        finderFansListUI.getClass();
        ah0.v.V(new u5(finderFansListUI, string));
    }
}
