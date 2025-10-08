package com.tencent.mm.plugin.finder.feed.ui;

import com.tencent.mm.autogen.events.FinderGamePostEvent;

/* loaded from: classes3.dex */
public final class u8 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ FinderLiveCountDownUI f104779d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u8(FinderLiveCountDownUI finderLiveCountDownUI) {
        super(1);
        this.f104779d = finderLiveCountDownUI;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        FinderLiveCountDownUI finderLiveCountDownUI = this.f104779d;
        if (zBooleanValue) {
            qb2.nc.f334681a.m(new t8(finderLiveCountDownUI));
        } else {
            qb2.nc ncVar = qb2.nc.f334681a;
            qb2.dd ddVar = qb2.nc.f334713y;
            if (ddVar != null) {
                qb2.dd.d(ddVar, 0, qb2.za.f335194d, 1, null);
            }
            int i16 = FinderLiveCountDownUI.f103556s;
            finderLiveCountDownUI.getClass();
            ncVar.Y(null);
            tb2.e.f363001m = null;
            com.tencent.mm.sdk.platformtools.m2.j("LivingBuContext", "LivingBuContext set value null ", null);
            ncVar.X(null);
            ncVar.n(false, 1);
            FinderGamePostEvent finderGamePostEvent = new FinderGamePostEvent();
            dl.jb jbVar = finderGamePostEvent.f51625g;
            jbVar.f213266a = true;
            jbVar.f213267b = true;
            finderGamePostEvent.e();
            finderLiveCountDownUI.finish();
        }
        return oh5.f0.f319900a;
    }
}
