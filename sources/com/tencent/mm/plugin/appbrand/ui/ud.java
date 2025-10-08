package com.tencent.mm.plugin.appbrand.ui;

import android.view.ViewGroup;
import android.widget.ImageView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.appbrand.config.AppBrandGlobalSystemConfig;
import com.tencent.mm.ui.oj;

/* loaded from: classes8.dex */
public abstract class ud {
    public static final void a(ImageView iv5) {
        kotlin.jvm.internal.o.g(iv5, "iv");
        AppBrandGlobalSystemConfig.FlagshipSetting flagshipSetting = AppBrandGlobalSystemConfig.b().f72791p0;
        String str = oj.C() ? flagshipSetting.f72815d : flagshipSetting.f72818g;
        int i16 = oj.C() ? flagshipSetting.f72816e : flagshipSetting.f72819h;
        int i17 = oj.C() ? flagshipSetting.f72817f : flagshipSetting.f72820i;
        boolean z16 = false;
        if (!(str == null || str.length() == 0) && i16 > 0 && i17 > 0) {
            z16 = true;
        }
        String strA = null;
        if ((z16 ? str : null) != null) {
            ViewGroup.LayoutParams layoutParams = iv5.getLayoutParams();
            layoutParams.width = fi5.d.b((layoutParams.height * i16) / i17);
            iv5.setLayoutParams(layoutParams);
            strA = wt0.d0.f417016a.a(iv5, str, R.drawable.bvb, null);
        }
        if (strA == null) {
            iv5.setImageResource(R.drawable.bvb);
        }
    }
}
