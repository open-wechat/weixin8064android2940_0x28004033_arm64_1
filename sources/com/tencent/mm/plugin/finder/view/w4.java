package com.tencent.mm.plugin.finder.view;

import android.widget.FrameLayout;

/* loaded from: classes2.dex */
public final class w4 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderCommentDrawer f125237d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f125238e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ FrameLayout f125239f;

    public w4(FinderCommentDrawer finderCommentDrawer, int i16, FrameLayout frameLayout) {
        this.f125237d = finderCommentDrawer;
        this.f125238e = i16;
        this.f125239f = frameLayout;
    }

    @Override // java.lang.Runnable
    public final void run() {
        FinderCommentDrawer finderCommentDrawer = this.f125237d;
        FinderCommentFooter footer = finderCommentDrawer.getFooter();
        if (footer != null) {
            int iA = this.f125238e - com.tencent.mm.sdk.platformtools.d2.a(finderCommentDrawer.getContext());
            FrameLayout frameLayout = this.f125239f;
            footer.setEditMaxHeight(iA - frameLayout.getHeight());
            footer.h();
            com.tencent.mm.sdk.platformtools.d2.a(finderCommentDrawer.getContext());
            frameLayout.getHeight();
        }
    }
}
