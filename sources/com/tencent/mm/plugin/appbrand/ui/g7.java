package com.tencent.mm.plugin.appbrand.ui;

import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.tencent.mm.R;

/* loaded from: classes7.dex */
public abstract class g7 {
    public static void a(View view, AppBrandCircleProgressView appBrandCircleProgressView, TextView textView) {
        ViewGroup.LayoutParams layoutParams = appBrandCircleProgressView.getLayoutParams();
        layoutParams.width = is4.a.h(com.tencent.mm.sdk.platformtools.a3.f181960a, R.dimen.f36543dn);
        layoutParams.height = is4.a.h(com.tencent.mm.sdk.platformtools.a3.f181960a, R.dimen.f36543dn);
        appBrandCircleProgressView.setLayoutParams(layoutParams);
        ViewGroup.LayoutParams layoutParams2 = view.getLayoutParams();
        layoutParams2.width = is4.a.h(com.tencent.mm.sdk.platformtools.a3.f181960a, R.dimen.f36535df);
        layoutParams2.height = is4.a.h(com.tencent.mm.sdk.platformtools.a3.f181960a, R.dimen.f36535df);
        view.requestLayout();
        textView.setTextSize(0, is4.a.h(com.tencent.mm.sdk.platformtools.a3.f181960a, R.dimen.f36376b));
    }
}
