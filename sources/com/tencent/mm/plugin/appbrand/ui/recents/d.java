package com.tencent.mm.plugin.appbrand.ui.recents;

import android.content.Intent;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.tencent.mm.R;
import com.tencent.mm.plugin.appbrand.ui.AppBrandLauncherFolderUI;
import com.tencent.mm.plugin.appbrand.ui.b5;
import com.tencent.mm.ui.widget.imageview.WeImageView;

/* loaded from: classes6.dex */
public final class d extends m {
    @Override // com.tencent.mm.plugin.appbrand.ui.recents.c
    public void j(WeImageView imageView) {
        kotlin.jvm.internal.o.g(imageView, "imageView");
        imageView.setVisibility(0);
        imageView.setImageResource(R.raw.icons_filled_myminiprogram);
        imageView.setIconColor(this.f84888e.getResources().getColor(R.color.f35394ao));
    }

    @Override // com.tencent.mm.plugin.appbrand.ui.recents.m
    public String m() {
        String string = this.f84888e.getString(R.string.f46237q0);
        kotlin.jvm.internal.o.f(string, "getString(...)");
        return string;
    }

    @Override // com.tencent.mm.plugin.appbrand.ui.recents.m, android.view.View.OnClickListener
    public void onClick(View view) {
        FragmentActivity fragmentActivity = this.f84888e;
        Intent intent = fragmentActivity.getIntent();
        int i16 = intent != null && intent.getIntExtra("extra_get_usage_reason", 3) == 9 ? 2 : 0;
        b5 b5Var = AppBrandLauncherFolderUI.f84132g;
        kotlin.jvm.internal.o.f(fragmentActivity, "getActivity(...)");
        Intent intent2 = new Intent();
        intent2.putExtra("extra_get_usage_reason", 8);
        intent2.putExtra("extra_get_usage_prescene", i16);
        intent2.putExtra("extra_enter_scene", 1);
        b5Var.a(fragmentActivity, intent2);
        com.tencent.mm.plugin.appbrand.report.k0 k0Var = com.tencent.mm.plugin.appbrand.report.k0.f82815d;
        kotlin.jvm.internal.o.f(fragmentActivity, "getActivity(...)");
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(19468, 5, "", "", "", "", "", Long.valueOf(k0Var.a(fragmentActivity).f82696d));
    }
}
