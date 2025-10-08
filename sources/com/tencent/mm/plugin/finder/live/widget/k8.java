package com.tencent.mm.plugin.finder.live.widget;

import android.animation.Animator;
import com.tencent.mm.plugin.finder.live.view.FinderLiveCameraOptBeautyPowerfulDetailsViewV2;

/* loaded from: classes9.dex */
public final class k8 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ r8 f112302d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k8(r8 r8Var) {
        super(1);
        this.f112302d = r8Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        r8 r8Var = this.f112302d;
        if (zBooleanValue) {
            FinderLiveCameraOptBeautyPowerfulDetailsViewV2 finderLiveCameraOptBeautyPowerfulDetailsViewV2 = r8Var.f113016d;
            if (finderLiveCameraOptBeautyPowerfulDetailsViewV2 == null) {
                kotlin.jvm.internal.o.o("detailsView");
                throw null;
            }
            finderLiveCameraOptBeautyPowerfulDetailsViewV2.d(true);
        } else {
            FinderLiveCameraOptBeautyPowerfulDetailsViewV2 finderLiveCameraOptBeautyPowerfulDetailsViewV22 = r8Var.f113016d;
            if (finderLiveCameraOptBeautyPowerfulDetailsViewV22 == null) {
                kotlin.jvm.internal.o.o("detailsView");
                throw null;
            }
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveCameraOptBeautyPowerfulDetailsView", "#showSelf", null);
            Animator animator = finderLiveCameraOptBeautyPowerfulDetailsViewV22.f109421e;
            if (animator != null && animator.isRunning()) {
                com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveCameraOptBeautyPowerfulDetailsView", "#showSelf visibilityAnimator isRunning", null);
            } else {
                finderLiveCameraOptBeautyPowerfulDetailsViewV22.c(false);
                if (finderLiveCameraOptBeautyPowerfulDetailsViewV22.selectedEffect == null && (true ^ finderLiveCameraOptBeautyPowerfulDetailsViewV22.getEffectItems().isEmpty())) {
                    com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveCameraOptBeautyPowerfulDetailsView", "#showSelf init first element", null);
                    finderLiveCameraOptBeautyPowerfulDetailsViewV22.setSelectedEffect((vi0.i) ph5.n0.X(finderLiveCameraOptBeautyPowerfulDetailsViewV22.getEffectItems()));
                }
            }
            r8Var.d(2);
        }
        return oh5.f0.f319900a;
    }
}
