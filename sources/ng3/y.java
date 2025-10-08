package ng3;

import com.tencent.mm.plugin.finder.profile.FlowLayoutManager;
import com.tencent.mm.plugin.profile.ui.tab.view.BizProfileTopicFlowView;
import pp2.pa;

/* loaded from: classes13.dex */
public final class y implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ BizProfileTopicFlowView f311188d;

    /* renamed from: e */
    public final /* synthetic */ pa f311189e;

    /* renamed from: f */
    public final /* synthetic */ boolean f311190f;

    public y(BizProfileTopicFlowView bizProfileTopicFlowView, pa paVar, boolean z16) {
        this.f311188d = bizProfileTopicFlowView;
        this.f311189e = paVar;
        this.f311190f = z16;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i16 = ((FlowLayoutManager) this.f311189e).f116380m;
        BizProfileTopicFlowView bizProfileTopicFlowView = this.f311188d;
        bizProfileTopicFlowView.setFoldHeight(i16 + is4.a.b(bizProfileTopicFlowView.getContext(), 8));
        if (this.f311190f) {
            bizProfileTopicFlowView.d(0, bizProfileTopicFlowView.foldHeight, 0.0f, 1.0f);
        } else {
            bizProfileTopicFlowView.d(bizProfileTopicFlowView.foldHeight, 0, 1.0f, 0.0f);
        }
    }
}
