package qb4;

import com.tencent.mm.plugin.vlog.ui.MultiVideoFullScreenPluginLayout;

/* loaded from: classes13.dex */
public final class e0 implements uc4.u {

    /* renamed from: a */
    public final /* synthetic */ MultiVideoFullScreenPluginLayout f335264a;

    public e0(MultiVideoFullScreenPluginLayout multiVideoFullScreenPluginLayout) {
        this.f335264a = multiVideoFullScreenPluginLayout;
    }

    public void a() {
        MultiVideoFullScreenPluginLayout multiVideoFullScreenPluginLayout = this.f335264a;
        com.tencent.mm.plugin.vlog.model.u0 u0Var = multiVideoFullScreenPluginLayout.H;
        com.tencent.mm.plugin.vlog.model.h1 h1Var = new com.tencent.mm.plugin.vlog.model.h1(u0Var.f165672u);
        u0Var.f165671t = h1Var;
        h1Var.u(u0Var.f165664m, u0Var.f165665n);
        multiVideoFullScreenPluginLayout.getMultiPreviewPlugin().I(false);
    }
}
