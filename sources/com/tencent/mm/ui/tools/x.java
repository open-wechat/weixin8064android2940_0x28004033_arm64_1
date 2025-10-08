package com.tencent.mm.ui.tools;

/* loaded from: classes9.dex */
public class x implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ AddFavoriteUI f197502d;

    public x(AddFavoriteUI addFavoriteUI) {
        this.f197502d = addFavoriteUI;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f197502d.f196760n.sendEmptyMessage(0);
    }
}
