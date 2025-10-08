package com.tencent.mm.plugin.finder.feed.ui;

import com.tencent.mm.autogen.events.FinderGamePostEvent;

/* loaded from: classes3.dex */
public final class t8 extends kotlin.jvm.internal.q implements di5.s {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderLiveCountDownUI f104749d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t8(FinderLiveCountDownUI finderLiveCountDownUI) {
        super(5);
        this.f104749d = finderLiveCountDownUI;
    }

    @Override // di5.s
    public Object v(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        ((Number) obj2).intValue();
        ((Number) obj3).intValue();
        FinderLiveCountDownUI finderLiveCountDownUI = this.f104749d;
        if (zBooleanValue) {
            qb2.nc.f334681a.n(true, 0);
        } else {
            int i16 = FinderLiveCountDownUI.f103556s;
            finderLiveCountDownUI.getClass();
            qb2.nc ncVar = qb2.nc.f334681a;
            ncVar.Y(null);
            tb2.e.f363001m = null;
            com.tencent.mm.sdk.platformtools.m2.j("LivingBuContext", "LivingBuContext set value null ", null);
            ncVar.X(null);
            ncVar.n(false, 2);
        }
        int i17 = FinderLiveCountDownUI.f103556s;
        finderLiveCountDownUI.getClass();
        FinderGamePostEvent finderGamePostEvent = new FinderGamePostEvent();
        dl.jb jbVar = finderGamePostEvent.f51625g;
        jbVar.f213266a = true;
        jbVar.f213267b = true;
        finderGamePostEvent.e();
        finderLiveCountDownUI.finish();
        return oh5.f0.f319900a;
    }
}
