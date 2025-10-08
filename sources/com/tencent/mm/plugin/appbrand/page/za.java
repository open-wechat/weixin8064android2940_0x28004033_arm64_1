package com.tencent.mm.plugin.appbrand.page;

import android.content.Context;
import android.graphics.Bitmap;
import android.view.View;
import java.util.Map;

/* loaded from: classes8.dex */
public interface za extends com.tencent.mm.plugin.appbrand.jsruntime.t, ma5.a {
    boolean A0();

    default boolean C() {
        return false;
    }

    void H(int i16, long j16);

    void U(int i16, int i17);

    void b();

    void c();

    @Override // com.tencent.mm.plugin.appbrand.page.za, com.tencent.mm.plugin.appbrand.jsruntime.t
    void destroy();

    void f(Context context);

    Bitmap g();

    boolean g0();

    int getContentHeight();

    View getContentView();

    nb1.k getFullscreenImpl();

    int getHeight();

    default p5 getPageView() {
        return null;
    }

    String getUserAgentString();

    int getWebScrollX();

    int getWebScrollY();

    int getWidth();

    View getWrapperView();

    void k0(Runnable runnable);

    void m0(String str, String str2);

    void n(String str, xa xaVar);

    void setAppBrandInfo(Map map);

    default void setAppBrandWebViewClient(q9 q9Var) {
    }

    default void setAppBrandWebViewContentsSizeLogEnabled(boolean z16) {
    }

    void setBackgroundColor(int i16);

    default void setDisableContextMenuItems(int i16) {
    }

    void setFullscreenImpl(nb1.k kVar);

    void setOnScrollChangedListener(fa faVar);

    void setOnTrimListener(da daVar);

    void setVerticalScrollBarEnabled(boolean z16);

    void setWebViewLayoutListener(ca caVar);

    void setXWebKeyboardImpl(ha haVar);

    boolean x();

    void z0();
}
