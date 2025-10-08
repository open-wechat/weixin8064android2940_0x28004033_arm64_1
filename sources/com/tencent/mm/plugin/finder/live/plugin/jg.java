package com.tencent.mm.plugin.finder.live.plugin;

import com.tencent.mm.plugin.finder.live.view.FinderLiveCommentPostRealNamePanel;

/* loaded from: classes3.dex */
public final class jg extends i {

    /* renamed from: p, reason: collision with root package name */
    public final FinderLiveCommentPostRealNamePanel f107081p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jg(FinderLiveCommentPostRealNamePanel root, aj0.c statusMonitor) {
        super(root, statusMonitor, null);
        kotlin.jvm.internal.o.g(root, "root");
        kotlin.jvm.internal.o.g(statusMonitor, "statusMonitor");
        this.f107081p = root;
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.fl0
    public boolean G() {
        return true;
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.fl0
    public boolean k() {
        return ((zd2.v0) P0(zd2.v0.class)).V1 != 1;
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.fl0
    public boolean o() {
        return false;
    }

    public final void s1(di5.l callback) {
        kotlin.jvm.internal.o.g(callback, "callback");
        FinderLiveCommentPostRealNamePanel finderLiveCommentPostRealNamePanel = this.f107081p;
        finderLiveCommentPostRealNamePanel.setDialogHeight(com.tencent.mm.ui.nk.b(com.tencent.mm.sdk.platformtools.a3.f181960a).y * 0.55d);
        finderLiveCommentPostRealNamePanel.setWebviewForwardCallback(new hg(this));
        ig igVar = new ig(callback);
        finderLiveCommentPostRealNamePanel.getClass();
        finderLiveCommentPostRealNamePanel.f109484e = igVar;
        com.tencent.mm.ui.widget.dialog.o3 o3Var = finderLiveCommentPostRealNamePanel.f109485f;
        if (o3Var == null) {
            kotlin.jvm.internal.o.o("bottomDialog");
            throw null;
        }
        o3Var.A();
        ((yc2.p0) bv4.n0.c(yc2.p0.class)).Re(yc2.s3.f434501e);
    }
}
