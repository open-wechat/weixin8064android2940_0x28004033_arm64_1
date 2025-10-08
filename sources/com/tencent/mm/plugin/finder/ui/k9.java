package com.tencent.mm.plugin.finder.ui;

/* loaded from: classes2.dex */
public final class k9 implements oq3.e {

    /* renamed from: d */
    public final /* synthetic */ FinderMediaPreviewUI f121747d;

    public k9(FinderMediaPreviewUI finderMediaPreviewUI) {
        this.f121747d = finderMediaPreviewUI;
    }

    @Override // oq3.e
    public void a(int i16) {
        int i17 = FinderMediaPreviewUI.A;
        FinderMediaPreviewUI finderMediaPreviewUI = this.f121747d;
        xm2.o9 videoView = finderMediaPreviewUI.T6().getVideoBanner().getMediaView().getVideoView();
        if (videoView != null) {
            videoView.a(i16, true);
        }
        finderMediaPreviewUI.U6().setIsPlay(true);
    }

    @Override // oq3.e
    public void b() {
        int i16 = FinderMediaPreviewUI.A;
        FinderMediaPreviewUI finderMediaPreviewUI = this.f121747d;
        finderMediaPreviewUI.V6(false);
        finderMediaPreviewUI.U6().setIsPlay(false);
    }

    @Override // oq3.e
    public void d(int i16) {
    }
}
