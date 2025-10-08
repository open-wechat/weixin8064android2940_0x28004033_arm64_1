package com.tencent.mm.plugin.finder.ui;

import android.graphics.Bitmap;
import wq4.h24;
import wq4.q04;

/* loaded from: classes13.dex */
public final class zd implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderSelectCoverUI f122318d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ q04 f122319e;

    public zd(FinderSelectCoverUI finderSelectCoverUI, q04 q04Var) {
        this.f122318d = finderSelectCoverUI;
        this.f122319e = q04Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i16 = FinderSelectCoverUI.H1;
        FinderSelectCoverUI finderSelectCoverUI = this.f122318d;
        Bitmap bitmapX6 = finderSelectCoverUI.X6();
        if (bitmapX6 != null) {
            q04 q04Var = this.f122319e;
            FinderSelectCoverUI.U6(finderSelectCoverUI, q04Var.getBoolean(13), (h24) q04Var.getCustom(14), bitmapX6);
        }
    }
}
