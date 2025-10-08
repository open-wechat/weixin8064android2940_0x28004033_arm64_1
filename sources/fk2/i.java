package fk2;

import com.tencent.mm.ui.MMFragmentActivity;
import wq4.al2;

/* loaded from: classes2.dex */
public final class i extends r4 {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(MMFragmentActivity activity, al2 contextObj) {
        super(activity, contextObj);
        kotlin.jvm.internal.o.g(activity, "activity");
        kotlin.jvm.internal.o.g(contextObj, "contextObj");
        this.f230523p = false;
    }

    @Override // fk2.r4
    public void D0(String invokeSource) {
        kotlin.jvm.internal.o.g(invokeSource, "invokeSource");
        if (kotlin.jvm.internal.o.b(invokeSource, "onRelease")) {
            return;
        }
        super.D0(invokeSource);
    }

    @Override // fk2.r4, fk2.o0, h42.d
    public void o0() {
        super.o0();
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderCampaignTwoFeedFlowReporter", "onRelease", null);
    }

    @Override // fk2.r4, fk2.o0
    public void x0() {
        if (this.f230523p) {
            super.x0();
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderCampaignTwoFeedFlowReporter", "onInvisible", null);
        }
    }
}
