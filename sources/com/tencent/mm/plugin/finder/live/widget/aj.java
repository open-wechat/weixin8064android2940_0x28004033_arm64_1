package com.tencent.mm.plugin.finder.live.widget;

import com.tencent.mm.plugin.finder.reward.view.MagicRewardView;

/* loaded from: classes3.dex */
public final class aj extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ ej f111265d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public aj(ej ejVar) {
        super(0);
        this.f111265d = ejVar;
    }

    @Override // di5.a
    public Object invoke() {
        MagicRewardView magicRewardView;
        ej ejVar = this.f111265d;
        MagicRewardView magicRewardView2 = ejVar.f111703b;
        if (magicRewardView2 != null) {
            magicRewardView2.setVisibility(8);
        }
        MagicRewardView magicRewardView3 = ejVar.f111703b;
        if (magicRewardView3 != null) {
            magicRewardView3.h();
        }
        if (!md2.k4.f304092a.A1() && (magicRewardView = ejVar.f111703b) != null) {
            magicRewardView.setClickable(true);
        }
        return oh5.f0.f319900a;
    }
}
