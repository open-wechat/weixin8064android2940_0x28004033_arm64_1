package oc1;

import android.content.Context;
import android.view.MenuItem;
import android.view.View;
import com.tencent.mm.plugin.appbrand.appusage.LocalUsageInfo;
import com.tencent.mm.plugin.appbrand.ui.AppBrandProfileUI;
import h21.f5;
import tw4.t4;

/* loaded from: classes8.dex */
public final class f0 implements t4 {

    /* renamed from: d */
    public final /* synthetic */ h0 f317791d;

    /* renamed from: e */
    public final /* synthetic */ View f317792e;

    public f0(h0 h0Var, View view, String str) {
        this.f317791d = h0Var;
        this.f317792e = view;
    }

    @Override // tw4.t4
    public final void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        LocalUsageInfo localUsageInfo;
        View view = this.f317792e;
        h0 h0Var = this.f317791d;
        if (i16 == 0) {
            h0Var.k(view, "?wechat_appbrand_test=1");
            return;
        }
        if (i16 == 1 && (localUsageInfo = h0Var.f317805m) != null) {
            kotlin.jvm.internal.o.d(view);
            Context context = view.getContext();
            String str = localUsageInfo.f71954d;
            f5 f5Var = new f5();
            f5Var.f258179a = localUsageInfo.f71955e;
            f5Var.f258188j = 3;
            AppBrandProfileUI.M6(context, str, 3, "", true, f5Var.a(), null, null);
        }
    }
}
