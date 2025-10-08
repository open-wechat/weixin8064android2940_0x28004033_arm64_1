package com.tencent.mm.ui;

import com.tencent.mm.R;

/* loaded from: classes13.dex */
public class nd implements tw4.o4 {

    /* renamed from: d */
    public final /* synthetic */ MMNewPhotoEditUI f196253d;

    public nd(MMNewPhotoEditUI mMNewPhotoEditUI) {
        this.f196253d = mMNewPhotoEditUI;
    }

    @Override // tw4.o4
    public void onCreateMMMenu(tw4.g4 g4Var) {
        MMNewPhotoEditUI mMNewPhotoEditUI = this.f196253d;
        g4Var.f(0, mMNewPhotoEditUI.getString(R.string.i29));
        g4Var.f(1, mMNewPhotoEditUI.getString(R.string.hjg));
        g4Var.f(2, mMNewPhotoEditUI.getString(R.string.i89));
    }
}
