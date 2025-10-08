package com.tencent.mm.plugin.shake.ui;

import android.view.MenuItem;
import com.tencent.mm.storage.n9;
import tw4.t4;

/* loaded from: classes7.dex */
public class k0 implements t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ShakeSayHiListUI f152537d;

    public k0(ShakeSayHiListUI shakeSayHiListUI) {
        this.f152537d = shakeSayHiListUI;
    }

    @Override // tw4.t4
    public void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        n9 n9VarGa = yv0.w.ga();
        ShakeSayHiListUI shakeSayHiListUI = this.f152537d;
        n9VarGa.x0(String.valueOf(shakeSayHiListUI.f152465m));
        shakeSayHiListUI.f152461f.f();
    }
}
