package com.tencent.mm.ui.chatting;

import android.view.MenuItem;

/* loaded from: classes3.dex */
public class ma implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ ImageDownloadUI f189724d;

    public ma(ImageDownloadUI imageDownloadUI) {
        this.f189724d = imageDownloadUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        com.tencent.mm.modelbase.s1 s1VarE = nt0.n8.e();
        ImageDownloadUI imageDownloadUI = this.f189724d;
        s1VarE.d(imageDownloadUI.f186661n);
        imageDownloadUI.finish();
        return true;
    }
}
