package com.tencent.mm.plugin.finder.live.widget;

import com.tencent.mm.plugin.finder.live.view.FinderLiveCameraOptBeautyPowerfulDetailsViewV2;

/* loaded from: classes9.dex */
public final class h8 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ r8 f111965d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h8(r8 r8Var) {
        super(0);
        this.f111965d = r8Var;
    }

    @Override // di5.a
    public Object invoke() {
        r8 r8Var = this.f111965d;
        FinderLiveCameraOptBeautyPowerfulDetailsViewV2 finderLiveCameraOptBeautyPowerfulDetailsViewV2 = r8Var.f113016d;
        if (finderLiveCameraOptBeautyPowerfulDetailsViewV2 == null) {
            kotlin.jvm.internal.o.o("detailsView");
            throw null;
        }
        finderLiveCameraOptBeautyPowerfulDetailsViewV2.d(true);
        r8Var.f113015c.b(true);
        return oh5.f0.f319900a;
    }
}
