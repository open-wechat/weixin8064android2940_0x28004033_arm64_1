package com.tencent.liteav.sdkcommon;

import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.Button;

/* loaded from: classes14.dex */
final /* synthetic */ class j implements View.OnClickListener {

    /* renamed from: a, reason: collision with root package name */
    private final g f28093a;

    /* renamed from: b, reason: collision with root package name */
    private final Button f28094b;

    private j(g gVar, Button button) {
        this.f28093a = gVar;
        this.f28094b = button;
    }

    public static View.OnClickListener a(g gVar, Button button) {
        return new j(gVar, button);
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        g gVar = this.f28093a;
        boolean z16 = gVar.f28082m;
        if (z16) {
            WindowManager.LayoutParams layoutParams = gVar.f28071b;
            int i16 = gVar.f28083n;
            layoutParams.height = i16;
            int i17 = layoutParams.y;
            int i18 = i16 + i17;
            int i19 = gVar.f28070a.heightPixels;
            if (i18 > i19) {
                layoutParams.height = i19 - i17;
            }
        } else {
            gVar.f28071b.height = gVar.f28083n / 2;
        }
        gVar.f28082m = !z16;
        gVar.f28075f.updateViewLayout(gVar.f28076g, gVar.f28071b);
        ViewGroup.LayoutParams layoutParams2 = gVar.f28080k.getLayoutParams();
        layoutParams2.height = gVar.b();
        gVar.f28080k.setLayoutParams(layoutParams2);
        gVar.f28073d.post(l.a(gVar));
    }
}
