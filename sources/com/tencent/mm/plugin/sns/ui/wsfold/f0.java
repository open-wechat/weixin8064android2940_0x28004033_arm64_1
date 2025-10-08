package com.tencent.mm.plugin.sns.ui.wsfold;

import android.view.MenuItem;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.coroutines.LifecycleScope;
import com.tencent.mm.ui.widget.dialog.b4;
import com.tencent.mm.ui.widget.dialog.c4;
import tw4.t4;

/* loaded from: classes4.dex */
public final class f0 implements t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SnsWsFoldDetailUIV3 f161514d;

    public f0(SnsWsFoldDetailUIV3 snsWsFoldDetailUIV3) {
        this.f161514d = snsWsFoldDetailUIV3;
    }

    @Override // tw4.t4
    public final void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        SnsMethodCalculate.markStartTimeMs("onMMMenuItemSelected", "com.tencent.mm.plugin.sns.ui.wsfold.SnsWsFoldDetailUIV3$setupBottomSheet$3");
        kotlin.jvm.internal.o.g(menuItem, "menuItem");
        int itemId = menuItem.getItemId();
        kx3.b bVar = kx3.b.f294493a;
        SnsWsFoldDetailUIV3 snsWsFoldDetailUIV3 = this.f161514d;
        if (itemId == 1) {
            bVar.g("view_clk", 1);
            LifecycleScope.e(SnsWsFoldDetailUIV3.L6(snsWsFoldDetailUIV3), null, new c0(snsWsFoldDetailUIV3, null), 1, null);
            AppCompatActivity context = snsWsFoldDetailUIV3.getContext();
            int i17 = c4.f198366n;
            b4 b4Var = new b4(context);
            b4Var.d(R.string.o_2);
            b4Var.b(R.raw.icons_outlined_done);
            b4Var.c();
        } else if (itemId == 2) {
            bVar.g("view_clk", 2);
            LifecycleScope.e(SnsWsFoldDetailUIV3.L6(snsWsFoldDetailUIV3), null, new d0(snsWsFoldDetailUIV3, null), 1, null);
            AppCompatActivity context2 = snsWsFoldDetailUIV3.getContext();
            int i18 = c4.f198366n;
            b4 b4Var2 = new b4(context2);
            b4Var2.d(R.string.o_2);
            b4Var2.b(R.raw.icons_outlined_done);
            b4Var2.c();
        } else if (itemId == 3) {
            bVar.g("view_clk", 3);
            LifecycleScope.e(SnsWsFoldDetailUIV3.L6(snsWsFoldDetailUIV3), null, new e0(snsWsFoldDetailUIV3, null), 1, null);
            AppCompatActivity context3 = snsWsFoldDetailUIV3.getContext();
            int i19 = c4.f198366n;
            b4 b4Var3 = new b4(context3);
            b4Var3.d(R.string.o_2);
            b4Var3.b(R.raw.icons_outlined_done);
            b4Var3.c();
        }
        SnsMethodCalculate.markEndTimeMs("onMMMenuItemSelected", "com.tencent.mm.plugin.sns.ui.wsfold.SnsWsFoldDetailUIV3$setupBottomSheet$3");
    }
}
