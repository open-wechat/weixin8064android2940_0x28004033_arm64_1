package com.tencent.mm.plugin.finder.feed.ui;

/* loaded from: classes2.dex */
public final class ng implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ FinderPostPreviewUI f104567d;

    public ng(FinderPostPreviewUI finderPostPreviewUI) {
        this.f104567d = finderPostPreviewUI;
    }

    @Override // java.lang.Runnable
    public final void run() {
        FinderPostPreviewUI finderPostPreviewUI = this.f104567d;
        com.tencent.mm.plugin.finder.feed.in inVar = finderPostPreviewUI.f103723w;
        if (inVar == null) {
            kotlin.jvm.internal.o.o("viewCallback");
            throw null;
        }
        inVar.l().setEnableLoadMore(false);
        com.tencent.mm.plugin.finder.feed.in inVar2 = finderPostPreviewUI.f103723w;
        if (inVar2 == null) {
            kotlin.jvm.internal.o.o("viewCallback");
            throw null;
        }
        inVar2.l().setEnableRefresh(false);
        com.tencent.mm.plugin.finder.feed.in inVar3 = finderPostPreviewUI.f103723w;
        if (inVar3 != null) {
            inVar3.l().setEnablePullDownHeader(false);
        } else {
            kotlin.jvm.internal.o.o("viewCallback");
            throw null;
        }
    }
}
