package com.tencent.mm.plugin.lite.ui;

import android.app.Activity;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.kinda.framework.widget.tools.ConstantsKinda;
import com.tencent.liteapp.storage.WxaLiteAppInfo;
import com.tencent.mm.R;
import com.tencent.mm.ui.oj;
import java.util.Map;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u00012\u00020\u0002B\u0007\u00a2\u0006\u0004\b\u0003\u0010\u0004\u00a8\u0006\u0005"}, d2 = {"Lcom/tencent/mm/plugin/lite/ui/WxaLiteAppDragHalfScreenUI;", "Landroidx/appcompat/app/AppCompatActivity;", "Lcom/tencent/liteapp/ui/a;", "<init>", "()V", "luggage-lite-app_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes10.dex */
public final class WxaLiteAppDragHalfScreenUI extends AppCompatActivity implements com.tencent.liteapp.ui.a {
    @Override // com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void finish() {
        super.finish();
        overridePendingTransition(R.anim.f34568k, R.anim.f34677co);
        ((com.tencent.mm.feature.lite.i) ((i40.g0) bv4.n0.c(i40.g0.class))).Qd(Boolean.FALSE);
    }

    @Override // com.tencent.liteapp.ui.a
    public Activity getWxaLiteAppActivity() {
        return this;
    }

    @Override // com.tencent.liteapp.ui.a
    public void h1(Map map) {
    }

    @Override // com.tencent.liteapp.ui.a
    public void hideKeyboard() {
    }

    @Override // com.tencent.liteapp.ui.a
    public void i() {
    }

    @Override // com.tencent.liteapp.ui.a
    public void l3(boolean z16) {
    }

    @Override // com.tencent.liteapp.ui.a, com.tencent.mm.plugin.lite.LiteAppCenter.ILiteAppUICallback
    public void navigateBack(boolean z16) {
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        super.onBackPressed();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        ((com.tencent.mm.feature.lite.i) ((i40.g0) bv4.n0.c(i40.g0.class))).Qd(Boolean.TRUE);
        super.onCreate(bundle);
        setContentView(R.layout.bpx);
        overridePendingTransition(R.anim.f34568k, R.anim.f34569l);
        View viewFindViewById = findViewById(R.id.f41972i40);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        ScrollableFrameLayout scrollableFrameLayout = (ScrollableFrameLayout) viewFindViewById;
        ViewGroup.LayoutParams layoutParams = scrollableFrameLayout.getLayoutParams();
        kotlin.jvm.internal.o.e(layoutParams, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
        Bundle bundleExtra = getIntent().getBundleExtra("bundle");
        if (bundleExtra != null) {
            int i16 = oj.h(this).y;
            layoutParams2.height = i16 - oj.p(this);
            double d16 = 0.75d;
            if (bundleExtra.containsKey("heightPercent")) {
                double d17 = bundleExtra.getDouble("heightPercent");
                if (d17 > 0.0d && d17 < 1.0d) {
                    d16 = d17;
                }
            }
            int i17 = (int) (i16 * (1 - d16));
            scrollableFrameLayout.setSpaceHolderHeight(i17);
            layoutParams2.topMargin = i17;
        }
        scrollableFrameLayout.setOutlineProvider(new u0());
        scrollableFrameLayout.setClipToOutline(true);
        scrollableFrameLayout.setUiEventListener(new v0(this));
        WxaLiteAppView wxaLiteAppView = (WxaLiteAppView) ((com.tencent.mm.feature.lite.i) ((i40.g0) bv4.n0.c(i40.g0.class))).Ta(this, false, false, null);
        wxaLiteAppView.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        scrollableFrameLayout.addView(wxaLiteAppView);
        scrollableFrameLayout.setChildScrolledReferee(new w0(wxaLiteAppView));
        String stringExtra = getIntent().getStringExtra(WxaLiteAppInfo.KEY_LITE_APP_ID);
        String stringExtra2 = getIntent().getStringExtra(WxaLiteAppInfo.KEY_PAGE);
        String stringExtra3 = getIntent().getStringExtra("query");
        Bundle bundle2 = new Bundle();
        bundle2.putString("appId", stringExtra);
        bundle2.putString(ConstantsKinda.INTENT_LITEAPP_PATH, stringExtra2);
        bundle2.putString("query", stringExtra3);
        ((com.tencent.mm.feature.lite.i) ((i40.g0) bv4.n0.c(i40.g0.class))).ke(wxaLiteAppView, bundle2, false, false, null, null);
        View viewFindViewById2 = findViewById(R.id.i3z);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        ((FrameLayout) viewFindViewById2).setOnClickListener(new x0(this));
    }

    @Override // com.tencent.liteapp.ui.a
    public void r6() {
    }

    @Override // com.tencent.liteapp.ui.a
    public void setIsPopGestureEnabled(boolean z16) {
    }

    @Override // com.tencent.liteapp.ui.a
    public void v() {
    }
}
