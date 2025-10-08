package com.tencent.mm.plugin.appbrand.debugger.console;

import android.graphics.Point;
import android.view.Display;
import android.view.WindowManager;

/* loaded from: classes6.dex */
public final class i extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ o f73251d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(o oVar) {
        super(0);
        this.f73251d = oVar;
    }

    @Override // di5.a
    public Object invoke() {
        Display defaultDisplay;
        Point point = new Point();
        WindowManager windowManager = (WindowManager) ((oh5.n) this.f73251d.f73272b).getValue();
        if (windowManager != null && (defaultDisplay = windowManager.getDefaultDisplay()) != null) {
            defaultDisplay.getRealSize(point);
        }
        return point;
    }
}
