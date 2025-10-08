package com.tencent.mm.plugin.finder.extension.reddot;

import android.content.Context;
import android.os.Build;
import android.view.WindowManager;
import com.tencent.mm.R;
import com.tencent.mm.ui.nk;
import com.tencent.mm.ui.widget.RoundCornerLinearLayout;

/* loaded from: classes3.dex */
public final class n5 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ r5 f99942d;

    /* renamed from: e */
    public final /* synthetic */ Context f99943e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n5(r5 r5Var, Context context) {
        super(0);
        this.f99942d = r5Var;
        this.f99943e = context;
    }

    @Override // di5.a
    public Object invoke() {
        Context context = this.f99943e;
        kotlin.jvm.internal.o.f(context, "$context");
        r5 r5Var = this.f99942d;
        r5Var.getClass();
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
        layoutParams.gravity = 85;
        layoutParams.type = Build.VERSION.SDK_INT >= 26 ? 2038 : 2002;
        layoutParams.flags = 56;
        layoutParams.format = 1;
        layoutParams.width = -2;
        layoutParams.height = -2;
        layoutParams.y = nk.c(context) + 40;
        Object systemService = context.getSystemService("window");
        kotlin.jvm.internal.o.e(systemService, "null cannot be cast to non-null type android.view.WindowManager");
        r5Var.f100055f = (WindowManager) systemService;
        RoundCornerLinearLayout roundCornerLinearLayout = new RoundCornerLinearLayout(context);
        float dimensionPixelSize = com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getDimensionPixelSize(R.dimen.bl);
        roundCornerLinearLayout.c(dimensionPixelSize, 0.0f, dimensionPixelSize, 0.0f);
        roundCornerLinearLayout.setOrientation(1);
        r5Var.f100056g = roundCornerLinearLayout;
        WindowManager windowManager = r5Var.f100055f;
        if (windowManager != null) {
            windowManager.addView(roundCornerLinearLayout, layoutParams);
        }
        return oh5.f0.f319900a;
    }
}
