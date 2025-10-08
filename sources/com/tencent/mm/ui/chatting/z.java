package com.tencent.mm.ui.chatting;

import android.view.MenuItem;

/* loaded from: classes13.dex */
public class z implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AppAttachNewDownloadUI f193329d;

    public z(AppAttachNewDownloadUI appAttachNewDownloadUI) {
        this.f193329d = appAttachNewDownloadUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        AppAttachNewDownloadUI appAttachNewDownloadUI = this.f193329d;
        b93.v vVar = appAttachNewDownloadUI.f186483r1;
        if (vVar != null && vVar.U(1, false)) {
            return true;
        }
        appAttachNewDownloadUI.finish();
        return true;
    }
}
