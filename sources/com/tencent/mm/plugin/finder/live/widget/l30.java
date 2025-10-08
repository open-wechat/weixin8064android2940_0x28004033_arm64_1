package com.tencent.mm.plugin.finder.live.widget;

import com.tencent.mm.plugin.finder.live.infrastructure.livedata.LiveMutableData;
import wq4.hh1;

/* loaded from: classes3.dex */
public final class l30 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ v30 f112402d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l30(v30 v30Var) {
        super(0);
        this.f112402d = v30Var;
    }

    @Override // di5.a
    public Object invoke() {
        hh1 hh1Var;
        hh1 hh1Var2;
        zd2.l0 l0Var = (zd2.l0) this.f112402d.f113375q.P0(zd2.l0.class);
        com.tencent.mm.sdk.platformtools.m2.j("LiveCheerAnimationSlice", "notifyCheerAnimationFinish", null);
        LiveMutableData liveMutableData = l0Var.f443897i;
        androidx.lifecycle.g0 g0Var = l0Var.f443898m;
        zd2.j0 j0Var = (zd2.j0) g0Var.getValue();
        if (j0Var == null || (hh1Var = j0Var.f443848a) == null) {
            hh1Var = new hh1();
        }
        liveMutableData.postValue(new zd2.j0(hh1Var, false, 1.0d, 0L));
        LiveMutableData liveMutableData2 = l0Var.f443899n;
        zd2.j0 j0Var2 = (zd2.j0) g0Var.getValue();
        if (j0Var2 == null || (hh1Var2 = j0Var2.f443848a) == null) {
            hh1Var2 = new hh1();
        }
        liveMutableData2.postValue(new zd2.j0(hh1Var2, false, 1.0d, 0L));
        return oh5.f0.f319900a;
    }
}
