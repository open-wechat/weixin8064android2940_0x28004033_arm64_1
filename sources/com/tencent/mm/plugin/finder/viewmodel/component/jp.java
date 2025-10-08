package com.tencent.mm.plugin.finder.viewmodel.component;

import com.tencent.mm.view.TouchableLayout;

/* loaded from: classes2.dex */
public final class jp extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderImmersiveVideoUIC f126792d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jp(FinderImmersiveVideoUIC finderImmersiveVideoUIC) {
        super(0);
        this.f126792d = finderImmersiveVideoUIC;
    }

    @Override // di5.a
    public Object invoke() {
        FinderImmersiveVideoUIC finderImmersiveVideoUIC = this.f126792d;
        TouchableLayout touchableLayout = finderImmersiveVideoUIC.B3().f429289a;
        kotlin.jvm.internal.o.f(touchableLayout, "getRoot(...)");
        up upVar = finderImmersiveVideoUIC.f125584n;
        return new com.tencent.mm.plugin.finder.convert.hk(touchableLayout, upVar.f101378o, upVar, finderImmersiveVideoUIC.getIntent());
    }
}
