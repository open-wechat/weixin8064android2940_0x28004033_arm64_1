package com.tencent.mm.plugin.appbrand.debugger.console;

import android.graphics.Point;
import android.os.Build;
import android.view.WindowManager;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes6.dex */
public final class h extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ o f73249d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(o oVar) {
        super(0);
        this.f73249d = oVar;
    }

    @Override // di5.a
    public Object invoke() {
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
        layoutParams.type = Build.VERSION.SDK_INT >= 26 ? 2038 : 2002;
        layoutParams.format = 1;
        layoutParams.packageName = a3.f181960a.getPackageName();
        layoutParams.flags = 196904;
        layoutParams.width = -2;
        layoutParams.height = -2;
        layoutParams.gravity = 51;
        o oVar = this.f73249d;
        Point point = new Point(oVar.b().getMinimumWidth(), oVar.b().getMinimumHeight());
        layoutParams.x = o.a(oVar).x - point.x;
        layoutParams.y = (o.a(oVar).y - point.y) - ((Number) ((oh5.n) oVar.f73274d).getValue()).intValue();
        m2.j("MicroMsg.AppBrand.ConsolePrintControlFloatWindow", "init#layoutParams, screenSize: " + o.a(oVar) + ", guestedViewSize: " + point + ", x: " + layoutParams.x + ", y: " + layoutParams.y, null);
        return layoutParams;
    }
}
