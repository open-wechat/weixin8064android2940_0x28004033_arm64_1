package cb1;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Rect;
import com.tencent.mm.R;
import com.tencent.mm.plugin.appbrand.AppBrandRuntime;
import com.tencent.mm.plugin.appbrand.page.p5;
import com.tencent.mm.plugin.appbrand.t8;
import com.tencent.mm.plugin.appbrand.ui.xd;
import com.tencent.mm.plugin.appbrand.ui.yc;
import com.tencent.mm.plugin.appbrand.ui.zc;
import com.tencent.mm.plugin.appbrand.utils.u4;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes8.dex */
public final class a1 {

    /* renamed from: a */
    public static final a1 f21499a = new a1();

    public static final Map a(t8 t8Var) throws Resources.NotFoundException {
        if (t8Var == null) {
            return null;
        }
        zc zcVar = (zc) t8Var.B(zc.class);
        if (zcVar == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.CapsuleBarUtils", "getBoundingRectFallback with appId[%s] NULL IMenuButtonLayoutPropertiesService", t8Var.getAppId());
            return null;
        }
        int iH3 = zcVar.h3(t8Var);
        xd xdVar = (xd) zcVar;
        Context context = (Context) xdVar.f85111f.getValue();
        AppBrandRuntime appBrandRuntime = xdVar.f85109d;
        if (context == null) {
            context = appBrandRuntime.f70463d;
        }
        int iB = fi5.d.b(context.getResources().getDisplayMetrics().density * 96);
        Context context2 = (Context) xdVar.f85111f.getValue();
        if (context2 == null) {
            context2 = appBrandRuntime.f70463d;
        }
        int dimensionPixelSize = context2.getResources().getDimensionPixelSize(R.dimen.m8);
        yc ycVarG3 = zcVar.G3();
        int i16 = u4.b(t8Var)[0];
        int i17 = iH3 + (ycVarG3 != null ? ycVarG3.f85127b : 0);
        int i18 = dimensionPixelSize + i17;
        int i19 = i16 - (ycVarG3 != null ? ycVarG3.f85128c : 0);
        Map mapC = f21499a.c(new Rect(i19 - iB, i17, i19, i18));
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CapsuleBarUtils", "getBoundingRectFallback with appId[%s] return %s", t8Var.getAppId(), mapC);
        return mapC;
    }

    public static final Map b(p5 pageView) {
        kotlin.jvm.internal.o.g(pageView, "pageView");
        int[] iArr = new int[2];
        pageView.H.getCapsuleView().getLocationInWindow(iArr);
        int width = pageView.H.getCapsuleView().getWidth();
        int height = pageView.H.getCapsuleView().getHeight();
        int i16 = iArr[1];
        int i17 = iArr[0];
        int i18 = i17 + width;
        int i19 = height + i16;
        if (i17 == 0 || width == 0) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.CapsuleBarUtils", "getBoundingRectLegacy with appId[%s] left==0, return null", pageView.getAppId());
            return null;
        }
        Map mapC = f21499a.c(new Rect(i17, i16, i18, i19));
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CapsuleBarUtils", "getBoundingRectLegacy with appId[%s] return %s", pageView.getAppId(), mapC);
        return mapC;
    }

    public static final z0 d(AppBrandRuntime runtime) {
        kotlin.jvm.internal.o.g(runtime, "runtime");
        v vVar = runtime.f70493y;
        if (vVar == null) {
            return z0.f21722e;
        }
        f fVarB = vVar.b();
        if (!(runtime.f70493y.d().f85780e != null) || fVarB.d() == Integer.MIN_VALUE) {
            return fVarB.k() != Integer.MIN_VALUE ? e(fVarB.k()) : z0.f21722e;
        }
        int iD = fVarB.d();
        return iD == 1 ? z0.f21727m : iD == 0 ? z0.f21728n : z0.f21722e;
    }

    public static final z0 e(int i16) {
        return i16 == 1 ? z0.f21724g : i16 == 2 ? z0.f21725h : i16 == 3 ? z0.f21726i : z0.f21722e;
    }

    public final Map c(Rect rect) {
        rect.left = zc1.z.e(rect.left);
        rect.top = zc1.z.e(rect.top);
        rect.right = zc1.z.e(rect.right);
        rect.bottom = zc1.z.e(rect.bottom);
        HashMap map = new HashMap(6);
        map.put("left", Integer.valueOf(rect.left));
        map.put("top", Integer.valueOf(rect.top));
        map.put("right", Integer.valueOf(rect.right));
        map.put("bottom", Integer.valueOf(rect.bottom));
        map.put("width", Integer.valueOf(rect.width()));
        map.put("height", Integer.valueOf(rect.height()));
        return map;
    }
}
