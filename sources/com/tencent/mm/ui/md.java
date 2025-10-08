package com.tencent.mm.ui;

/* loaded from: classes3.dex */
public class md implements vj.b8 {

    /* renamed from: a */
    public final /* synthetic */ MMNewPhotoEditUI f195974a;

    public md(MMNewPhotoEditUI mMNewPhotoEditUI) {
        this.f195974a = mMNewPhotoEditUI;
    }

    @Override // vj.b8
    public void a(vj.k6 k6Var) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MMNewPhotoEditUI", "[onSelectedFeature] features:%s", k6Var.name());
    }

    @Override // vj.b8
    public void b(vj.k6 k6Var, int i16, Object obj) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MMNewPhotoEditUI", "[onSelectedDetailFeature] features:%s index:%s", k6Var.name(), Integer.valueOf(i16));
    }

    @Override // vj.b8
    public void c(boolean z16) {
        MMNewPhotoEditUI mMNewPhotoEditUI = this.f195974a;
        if (z16) {
            mMNewPhotoEditUI.showVKB();
        } else {
            mMNewPhotoEditUI.hideVKB(mMNewPhotoEditUI.getContentView());
        }
    }
}
