package com.tencent.mm.ui.tools;

/* loaded from: classes9.dex */
public class t implements com.tencent.mm.ui.widget.snackbar.h {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ AddFavoriteUI f197410a;

    public t(AddFavoriteUI addFavoriteUI) {
        this.f197410a = addFavoriteUI;
    }

    @Override // com.tencent.mm.ui.widget.snackbar.h
    public void a() {
    }

    @Override // com.tencent.mm.ui.widget.snackbar.h
    public void onHide() {
        this.f197410a.finish();
    }

    @Override // com.tencent.mm.ui.widget.snackbar.h
    public void onShow() {
    }
}
