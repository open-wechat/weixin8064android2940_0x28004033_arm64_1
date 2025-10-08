package nb1;

import android.content.Context;
import android.graphics.Rect;
import android.util.DisplayMetrics;
import android.view.ViewGroup;
import com.tencent.mm.plugin.appbrand.AppBrandRuntime;
import com.tencent.mm.plugin.appbrand.jsapi.g0;
import com.tencent.mm.plugin.appbrand.platform.window.WxaWindowLayoutParams;

/* loaded from: classes8.dex */
public interface g extends g0, p, Comparable {
    void G1(WxaWindowLayoutParams wxaWindowLayoutParams, AppBrandRuntime appBrandRuntime);

    boolean H2();

    k createFullscreenHandler(i iVar);

    Context getContext();

    e getNavigationBar();

    n getOrientationHandler();

    Rect getSafeAreaInsets();

    DisplayMetrics getVDisplayMetrics();

    ViewGroup.LayoutParams i3(AppBrandRuntime appBrandRuntime);

    boolean isInMultiWindowMode();

    void q6(int i16, AppBrandRuntime appBrandRuntime);

    void setSoftOrientation(String str);

    void setWindowDescription(d dVar);

    boolean shouldInLargeScreenCompatMode();
}
