package com.tencent.mm.plugin.finder.viewmodel.component;

import com.tencent.mm.plugin.finder.view.FinderCommentDrawer;
import com.tencent.mm.plugin.finder.view.FinderCommentFooter;

/* loaded from: classes2.dex */
public final class bo implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ lo f125883d;

    public bo(lo loVar) {
        this.f125883d = loVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        FinderCommentDrawer finderCommentDrawer = this.f125883d.C3().L;
        FinderCommentFooter footer = finderCommentDrawer != null ? finderCommentDrawer.getFooter() : null;
        if (footer == null) {
            return;
        }
        footer.setFrozen(false);
    }
}
