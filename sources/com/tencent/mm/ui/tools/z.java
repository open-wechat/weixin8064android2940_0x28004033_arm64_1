package com.tencent.mm.ui.tools;

/* loaded from: classes9.dex */
public class z implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ AddFavoriteUI f197538d;

    public z(AddFavoriteUI addFavoriteUI) {
        this.f197538d = addFavoriteUI;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f197538d.f196761o.sendEmptyMessage(0);
    }
}
