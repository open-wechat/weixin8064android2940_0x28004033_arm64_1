package com.tencent.mm.plugin.appbrand.jsapi.webview;

import android.content.Context;
import android.view.View;
import com.tencent.mm.plugin.appbrand.page.p5;
import com.tencent.mm.ui.widget.MMWebView;
import com.tencent.xweb.x0;
import com.tencent.xweb.y0;
import java.util.ArrayList;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public interface o extends db1.f, c41.l {
    boolean B0();

    void F(x0 x0Var, y0 y0Var);

    boolean I();

    void K();

    void S(String str, x0 x0Var);

    void Y(n nVar);

    void destroy();

    void f(Context context);

    void f0(String str, int i16, String str2);

    Context getAndroidContext();

    View getAndroidView();

    String getAppId();

    int getBinderID();

    ArrayList getBizDomainList();

    l getController();

    int getCoverViewId();

    String getCurrentUrl();

    int getEnterScene();

    String[] getJsApiReportArgs();

    androidx.lifecycle.y getLifecycleOwner();

    p5 getPageView();

    MMWebView getWebView();

    void i0(JSONObject jSONObject);

    boolean k();

    void n0(String str);

    void o0(String str);

    boolean post(Runnable runnable);

    void runOnUiThread(Runnable runnable);

    void setAdjustResizeOnKeyboardStateChanged(boolean z16);

    void setAndroidViewId(int i16);

    void setAudioMuted(boolean z16);

    void setBizDomainList(ArrayList arrayList);

    void setCoverViewId(int i16);

    void t(String str, x0 x0Var);

    boolean u0();

    void y0(String str);

    void z(String str);
}
