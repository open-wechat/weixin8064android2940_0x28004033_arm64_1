package com.tencent.mm.plugin.finder.live.view;

import kotlin.Metadata;

@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n\u00a2\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Loh5/f0;", "invoke", "()V", "<anonymous>"}, k = 3, mv = {1, 9, 0})
/* loaded from: classes3.dex */
public final class FinderLiveVisitorPluginLayout$liveSlowMessageCallback$1 extends kotlin.jvm.internal.q implements di5.a {
    final /* synthetic */ FinderLiveVisitorPluginLayout this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinderLiveVisitorPluginLayout$liveSlowMessageCallback$1(FinderLiveVisitorPluginLayout finderLiveVisitorPluginLayout) {
        super(0);
        this.this$0 = finderLiveVisitorPluginLayout;
    }

    @Override // di5.a
    public /* bridge */ /* synthetic */ Object invoke() {
        m118invoke();
        return oh5.f0.f319900a;
    }

    /* renamed from: invoke, reason: collision with other method in class */
    public final void m118invoke() {
        fe2.l5 livingUIC = this.this$0.getLivingUIC();
        if (livingUIC != null) {
            ah0.v.V(new fe2.m4(livingUIC));
        }
    }
}
