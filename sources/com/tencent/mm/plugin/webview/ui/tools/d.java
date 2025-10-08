package com.tencent.mm.plugin.webview.ui.tools;

import android.view.MenuItem;
import com.tencent.mm.R;

/* loaded from: classes.dex */
public class d implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ CreateAvatarUI f174016d;

    public d(CreateAvatarUI createAvatarUI) {
        this.f174016d = createAvatarUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        CreateAvatarUI createAvatarUI = this.f174016d;
        String string = createAvatarUI.f173534f.getText().toString();
        String strF = ho.c.f();
        if (!com.tencent.mm.sdk.platformtools.x8.K0(strF)) {
            if (string.matches(".*[" + strF + "].*")) {
                tw4.e1.r(createAvatarUI.getContext(), createAvatarUI.getString(R.string.g1m, strF), createAvatarUI.getString(R.string.yv));
                return true;
            }
        }
        a45.f fVarB = a45.f.b(createAvatarUI.f173534f);
        fVarB.f1004f = 1;
        fVarB.f1003e = 32;
        fVarB.d(createAvatarUI);
        return true;
    }
}
