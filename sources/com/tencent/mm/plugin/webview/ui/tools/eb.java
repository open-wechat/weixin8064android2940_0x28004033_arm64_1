package com.tencent.mm.plugin.webview.ui.tools;

import android.view.MenuItem;
import com.tencent.mm.ui.ui;
import com.tencent.mm.ui.vd;

/* loaded from: classes6.dex */
public class eb implements tw4.t4 {

    /* renamed from: d */
    public final /* synthetic */ fb f174061d;

    public eb(fb fbVar) {
        this.f174061d = fbVar;
    }

    @Override // tw4.t4
    public void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        if (menuItem.getItemId() == 1) {
            fb fbVar = this.f174061d;
            vd.f(fbVar.f174127d.getTaskId(), null);
            ui.f(fbVar.f174127d, true);
        }
    }
}
