package com.tencent.mm.plugin.finder.ui;

/* loaded from: classes2.dex */
public final class h9 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ g42.f f121636d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ FinderMediaPreviewUI f121637e;

    public h9(g42.f fVar, FinderMediaPreviewUI finderMediaPreviewUI) {
        this.f121636d = fVar;
        this.f121637e = finderMediaPreviewUI;
    }

    @Override // java.lang.Runnable
    public final void run() {
        g42.f fVar = this.f121636d;
        int i16 = fVar.f236016d;
        FinderMediaPreviewUI finderMediaPreviewUI = this.f121637e;
        if (i16 == 2) {
            int i17 = FinderMediaPreviewUI.A;
            finderMediaPreviewUI.U6().a(0);
        } else {
            if (i16 != 3) {
                return;
            }
            int i18 = FinderMediaPreviewUI.A;
            finderMediaPreviewUI.U6().setVideoTotalTime(fVar.f236021i);
            finderMediaPreviewUI.U6().a(fVar.f236020h);
        }
    }
}
