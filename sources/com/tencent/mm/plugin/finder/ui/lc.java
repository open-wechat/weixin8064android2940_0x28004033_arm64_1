package com.tencent.mm.plugin.finder.ui;

import android.view.MenuItem;
import com.google.android.gms.wearable.WearableStatusCodes;
import com.tencent.mm.R;
import com.tencent.mm.ui.MMActivity;

/* loaded from: classes7.dex */
public final class lc implements tw4.t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ pc f121784d;

    public lc(pc pcVar) {
        this.f121784d = pcVar;
    }

    @Override // tw4.t4
    public final void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        int itemId = menuItem.getItemId();
        pc pcVar = this.f121784d;
        switch (itemId) {
            case 4000:
                pc.a(pcVar, false);
                break;
            case 4001:
                if (!xp2.d.f425846a.a("personalInfo")) {
                    pcVar.getClass();
                    boolean zL = rg0.j1.u().l();
                    MMActivity mMActivity = pcVar.f121919a;
                    if (!zL) {
                        tw4.u7.k(mMActivity, null);
                        break;
                    } else {
                        ((i70.e) ((j70.o) bv4.n0.c(j70.o.class))).getClass();
                        com.tencent.mm.pluginsdk.ui.tools.g7.d(mMActivity, 2001, 1, 5, null);
                        break;
                    }
                }
                break;
            case 4002:
                pc.a(pcVar, true);
                break;
            case WearableStatusCodes.DATA_ITEM_TOO_LARGE /* 4003 */:
                com.tencent.mm.ui.widget.dialog.r1 r1Var = new com.tencent.mm.ui.widget.dialog.r1(pcVar.f121919a);
                r1Var.g(pcVar.f121919a.getResources().getString(R.string.cnt));
                r1Var.a(true);
                r1Var.b(new jc(pcVar));
                r1Var.e(kc.f121752d);
                r1Var.o();
                break;
        }
    }
}
