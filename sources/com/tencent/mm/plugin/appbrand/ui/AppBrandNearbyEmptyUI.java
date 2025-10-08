package com.tencent.mm.plugin.appbrand.ui;

import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.oj;

/* loaded from: classes8.dex */
public final class AppBrandNearbyEmptyUI extends MMActivity {
    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.f44151fl;
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        View viewFindViewById;
        super.onCreate(bundle);
        if (getIntent() == null) {
            finish();
            return;
        }
        if (oj.s0()) {
            overridePendingTransition(0, 0);
        }
        getContentView().setBackgroundColor(getContext().getResources().getColor(R.color.a07));
        setActionbarColor(getContext().getResources().getColor(R.color.a07));
        setMMTitle(R.string.f46180nx);
        setBackBtn(new x5(this));
        if (getSupportActionBar() != null && (viewFindViewById = getSupportActionBar().j().findViewById(R.id.actionbar_up_indicator)) != null && viewFindViewById.getLayoutParams() != null && (viewFindViewById.getLayoutParams() instanceof ViewGroup.MarginLayoutParams)) {
            ((ViewGroup.MarginLayoutParams) viewFindViewById.getLayoutParams()).rightMargin = 0;
            viewFindViewById.requestLayout();
        }
        TextView textView = (TextView) findViewById(R.id.f40567ci0);
        TextView textView2 = (TextView) findViewById(R.id.chm);
        int intExtra = getIntent().getIntExtra("extra_enter_reason", 0);
        com.tencent.mm.plugin.appbrand.report.model.i0 i0Var = com.tencent.mm.plugin.appbrand.report.model.i0.TOP_ENTRANCE_IN_DESKTOP;
        if (intExtra == 0) {
            com.tencent.mm.plugin.appbrand.report.model.j0 j0Var = new com.tencent.mm.plugin.appbrand.report.model.j0();
            j0Var.f82908a = i0Var;
            j0Var.f82912e = com.tencent.mm.plugin.appbrand.report.model.h0.EMPTY_PAGE;
            j0Var.a();
        } else {
            if (intExtra != 1) {
                finish();
                return;
            }
            textView.setText(R.string.f46179nw);
            textView2.setText(R.string.f46178nv);
            com.tencent.mm.plugin.appbrand.report.model.j0 j0Var2 = new com.tencent.mm.plugin.appbrand.report.model.j0();
            j0Var2.f82908a = i0Var;
            j0Var2.f82912e = com.tencent.mm.plugin.appbrand.report.model.h0.LBS_NOT_ALLOW;
            j0Var2.a();
        }
        setResult(-1);
    }
}
