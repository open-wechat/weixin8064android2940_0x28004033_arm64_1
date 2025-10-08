package com.tencent.mm.plugin.finder.live.view;

/* loaded from: classes3.dex */
public final class r9 implements com.tencent.mm.ui.widget.dialog.t1 {

    /* renamed from: a */
    public final /* synthetic */ FinderLiveProductRecordView f110261a;

    public r9(FinderLiveProductRecordView finderLiveProductRecordView) {
        this.f110261a = finderLiveProductRecordView;
    }

    @Override // com.tencent.mm.ui.widget.dialog.t1
    public final void a(boolean z16, String str) {
        FinderLiveProductRecordView finderLiveProductRecordView;
        zd2.y6 y6Var;
        if (!z16 || (y6Var = (finderLiveProductRecordView = this.f110261a).f109705h) == null) {
            return;
        }
        FinderLiveProductRecordView.c(finderLiveProductRecordView, 107, y6Var, new q9(finderLiveProductRecordView, y6Var));
    }
}
