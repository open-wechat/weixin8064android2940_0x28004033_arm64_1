package com.tencent.mm.plugin.finder.ui;

import com.tencent.mm.protocal.protobuf.FinderFeedReportObject;

/* loaded from: classes10.dex */
public final class v0 implements com.tencent.mm.ui.widget.dialog.e2 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ FinderAlbumUI f122171a;

    public v0(FinderAlbumUI finderAlbumUI) {
        this.f122171a = finderAlbumUI;
    }

    @Override // com.tencent.mm.ui.widget.dialog.e2
    public final void onDismiss() {
        String clickId;
        String postId;
        FinderAlbumUI finderAlbumUI = this.f122171a;
        if (finderAlbumUI.f120806f2) {
            finderAlbumUI.f120806f2 = false;
            return;
        }
        ((rj2.p) ((w00.e) bv4.n0.c(w00.e.class))).getClass();
        FinderFeedReportObject finderFeedReportObject = fk2.k2.f230403b;
        String str = "";
        if (finderFeedReportObject == null || (clickId = finderFeedReportObject.getClickId()) == null) {
            clickId = "";
        }
        ((rj2.p) ((w00.e) bv4.n0.c(w00.e.class))).getClass();
        FinderFeedReportObject finderFeedReportObject2 = fk2.k2.f230403b;
        if (finderFeedReportObject2 != null && (postId = finderFeedReportObject2.getPostId()) != null) {
            str = postId;
        }
        finderAlbumUI.O7(clickId, str, 2, nt0.kc.c() / 1000, 3);
    }
}
