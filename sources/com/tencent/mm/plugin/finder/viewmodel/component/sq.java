package com.tencent.mm.plugin.finder.viewmodel.component;

import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import com.tencent.liteapp.ui.WxaLiteAppBaseView;
import com.tencent.mm.R;
import com.tencent.mm.ui.component.UIComponent;

/* loaded from: classes3.dex */
public final class sq extends UIComponent {

    /* renamed from: d, reason: collision with root package name */
    public final String f127790d;

    /* renamed from: e, reason: collision with root package name */
    public FrameLayout f127791e;

    /* renamed from: f, reason: collision with root package name */
    public View f127792f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sq(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f127790d = "FinderLivePurchaseMicListUIC";
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public int getLayoutId() {
        return R.layout.dsf;
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) {
        this.f127791e = (FrameLayout) findViewById(R.id.che);
        View viewTa = ((com.tencent.mm.feature.lite.i) ((i40.g0) bv4.n0.c(i40.g0.class))).Ta(getContext(), false, false, null);
        this.f127792f = viewTa;
        ((WxaLiteAppBaseView) viewTa).f27580x = true;
        com.tencent.mm.sdk.platformtools.m2.j(this.f127790d, "createLiteAppView: add lite app view:" + this.f127792f, null);
        FrameLayout frameLayout = this.f127791e;
        if (frameLayout != null) {
            frameLayout.addView(this.f127792f, new ViewGroup.LayoutParams(-1, -1));
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onDestroy() {
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sq(Fragment fragment) {
        super(fragment);
        kotlin.jvm.internal.o.g(fragment, "fragment");
        this.f127790d = "FinderLivePurchaseMicListUIC";
    }
}
