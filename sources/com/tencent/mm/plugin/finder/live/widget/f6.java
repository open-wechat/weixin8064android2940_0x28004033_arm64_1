package com.tencent.mm.plugin.finder.live.widget;

import android.view.MenuItem;
import android.view.View;
import com.tencent.mm.ui.widget.MMSwitchBtn;

/* loaded from: classes3.dex */
public final class f6 implements tw4.t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ v6 f111778d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ View f111779e;

    public f6(v6 v6Var, View view) {
        this.f111778d = v6Var;
        this.f111779e = view;
    }

    @Override // tw4.t4
    public final void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        int itemId = menuItem.getItemId();
        v6 v6Var = this.f111778d;
        if (itemId == v6Var.L) {
            MMSwitchBtn mMSwitchBtn = v6Var.P;
            if (mMSwitchBtn != null) {
                mMSwitchBtn.setCheck(false);
            }
            k72.f fVar = v6Var.I;
            fVar.Q3(false);
            fVar.O3(false, new o6(v6Var, false, this.f111779e));
        }
    }
}
