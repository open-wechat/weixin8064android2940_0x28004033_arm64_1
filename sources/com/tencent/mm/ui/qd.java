package com.tencent.mm.ui;

import android.view.MenuItem;

/* loaded from: classes7.dex */
public class qd implements tw4.t4 {

    /* renamed from: d */
    public final /* synthetic */ MMNewPhotoEditUI f196392d;

    public qd(MMNewPhotoEditUI mMNewPhotoEditUI) {
        this.f196392d = mMNewPhotoEditUI;
    }

    @Override // tw4.t4
    public void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        n70.b0 b0Var = (n70.b0) bv4.n0.c(n70.b0.class);
        ((m70.g) b0Var).ma(this.f196392d, new od(this, i16), new pd(this));
    }
}
