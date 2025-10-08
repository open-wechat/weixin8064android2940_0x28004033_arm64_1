package com.tencent.mm.plugin.finder.live.widget;

import com.tencent.mm.plugin.finder.reward.view.MagicRewardView;

/* loaded from: classes3.dex */
public final class bj extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ej f111346d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bj(ej ejVar) {
        super(0);
        this.f111346d = ejVar;
    }

    @Override // di5.a
    public Object invoke() {
        ej ejVar = this.f111346d;
        MagicRewardView magicRewardView = ejVar.f111703b;
        if (magicRewardView != null) {
            magicRewardView.setVisibility(0);
        }
        ejVar.f111704c = true;
        return oh5.f0.f319900a;
    }
}
