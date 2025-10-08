package qe1;

import android.webkit.URLUtil;
import com.tencent.kinda.framework.widget.tools.ResourcesUtils;
import com.tencent.mm.plugin.appbrand.t8;
import java.util.HashMap;
import wk5.i0;

/* loaded from: classes8.dex */
public final class b0 {

    /* renamed from: a, reason: collision with root package name */
    public final HashMap f336011a = new HashMap();

    public final y a(String iconPath, w errorHandler, t8 service, int i16) {
        y f0Var;
        kotlin.jvm.internal.o.g(iconPath, "iconPath");
        kotlin.jvm.internal.o.g(errorHandler, "errorHandler");
        kotlin.jvm.internal.o.g(service, "service");
        if (true == (URLUtil.isHttpsUrl(iconPath) || URLUtil.isHttpUrl(iconPath))) {
            f0Var = new d0(iconPath, errorHandler, service);
        } else if (true == i0.w(iconPath, "wxfile://", false)) {
            f0Var = new h0(iconPath, errorHandler, service);
        } else {
            f0Var = true == (i0.l(iconPath, ".png", false) || i0.l(iconPath, ResourcesUtils.JPG, false) || i0.l(iconPath, ".bmp", false) || i0.l(iconPath, ".gif", false)) ? new f0(iconPath, errorHandler, service) : new v(iconPath, errorHandler);
        }
        f0Var.f336069e = i16;
        f0Var.f336068d = new a0(this);
        y yVar = (y) this.f336011a.get(Integer.valueOf(i16));
        if (yVar != null) {
            yVar.f336070f = null;
        }
        this.f336011a.put(Integer.valueOf(i16), f0Var);
        return f0Var;
    }
}
