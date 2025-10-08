package com.tencent.mm.plugin.finder.ui;

import android.graphics.Bitmap;
import wq4.h24;
import wq4.q04;

/* loaded from: classes13.dex */
public final class me implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderSelectCoverUI f121826d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ q04 f121827e;

    public me(FinderSelectCoverUI finderSelectCoverUI, q04 q04Var) {
        this.f121826d = finderSelectCoverUI;
        this.f121827e = q04Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i16 = FinderSelectCoverUI.H1;
        FinderSelectCoverUI finderSelectCoverUI = this.f121826d;
        Bitmap bitmapX6 = finderSelectCoverUI.X6();
        if (bitmapX6 != null) {
            q04 q04Var = this.f121827e;
            FinderSelectCoverUI.U6(finderSelectCoverUI, q04Var.getBoolean(13), (h24) q04Var.getCustom(14), bitmapX6);
        }
    }
}
