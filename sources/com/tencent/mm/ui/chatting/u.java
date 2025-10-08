package com.tencent.mm.ui.chatting;

import android.view.MenuItem;
import com.tencent.mm.R;

/* loaded from: classes6.dex */
public class u implements tw4.t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AppAttachNewDownloadUI f190219d;

    public u(AppAttachNewDownloadUI appAttachNewDownloadUI) {
        this.f190219d = appAttachNewDownloadUI;
    }

    @Override // tw4.t4
    public void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        AppAttachNewDownloadUI appAttachNewDownloadUI = this.f190219d;
        com.tencent.mm.sdk.platformtools.b0.d(com.tencent.mm.sdk.platformtools.a3.f181960a, null, appAttachNewDownloadUI.D.equals("") ? appAttachNewDownloadUI.getString(R.string.f48489hf5) : appAttachNewDownloadUI.D, null);
        tw4.e1.S(appAttachNewDownloadUI, appAttachNewDownloadUI.getString(R.string.f46332st));
    }
}
