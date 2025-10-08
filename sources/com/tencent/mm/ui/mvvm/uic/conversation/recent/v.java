package com.tencent.mm.ui.mvvm.uic.conversation.recent;

import android.view.MenuItem;
import com.tencent.mm.sdk.platformtools.m2;
import tw4.t4;

/* loaded from: classes.dex */
public final class v implements t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a0 f196197d;

    public v(a0 a0Var) {
        this.f196197d = a0Var;
    }

    @Override // tw4.t4
    public final void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        int itemId = menuItem.getItemId();
        a0 a0Var = this.f196197d;
        if (itemId == 1) {
            ft4.f fVarD3 = a0Var.D3();
            if (fVarD3 != null) {
                fVarD3.v(new y25.c(1));
                return;
            }
            return;
        }
        if (itemId != 2) {
            m2.s(d05.o.TAG, "showForwardToWeWorkBottomSheet: menuItem.itemId:" + menuItem.getItemId(), null);
        } else {
            ft4.f fVarD32 = a0Var.D3();
            if (fVarD32 != null) {
                fVarD32.v(new y25.c(2));
            }
        }
    }
}
