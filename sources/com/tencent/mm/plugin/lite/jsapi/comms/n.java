package com.tencent.mm.plugin.lite.jsapi.comms;

import android.os.Looper;
import com.tencent.liteapp.ui.WxaLiteAppFragment;
import com.tencent.mm.plugin.lite.LiteAppCenter;
import com.tencent.mm.plugin.lite.ui.ScrollableFrameLayout;
import com.tencent.mm.plugin.lite.ui.WxaHalfScreenLiteAppView;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes10.dex */
public class n extends com.tencent.mm.plugin.lite.api.p {
    @Override // qc.b
    public void a(String str, JSONObject jSONObject, boolean z16) throws JSONException {
        String strOptString = jSONObject.optString("action", "resume");
        com.tencent.mm.sdk.platformtools.m2.j("ChangeViewStatus", "Invoke changeViewStatus %s", strOptString);
        LiteAppCenter.ILiteAppUICallback uICallback = LiteAppCenter.getUICallback(this.f134946e.f335423a);
        if (uICallback == null) {
            this.f134947f.a("cannot find half screen view");
            return;
        }
        WxaHalfScreenLiteAppView wxaHalfScreenLiteAppView = uICallback instanceof WxaHalfScreenLiteAppView ? (WxaHalfScreenLiteAppView) uICallback : null;
        WxaLiteAppFragment wxaLiteAppFragment = uICallback instanceof WxaLiteAppFragment ? (WxaLiteAppFragment) uICallback : null;
        if (wxaHalfScreenLiteAppView == null && wxaLiteAppFragment == null) {
            this.f134947f.a("cannot find half screen view");
            return;
        }
        if (wxaHalfScreenLiteAppView != null) {
            if (strOptString.equals("fullscreen")) {
                if (wxaHalfScreenLiteAppView.landscape) {
                    wxaHalfScreenLiteAppView.j(com.tencent.mm.plugin.lite.ui.a.f135727e, 300L, new com.tencent.mm.plugin.lite.ui.z(wxaHalfScreenLiteAppView));
                } else if (wxaHalfScreenLiteAppView.enablePullUp) {
                    ScrollableFrameLayout scrollContentView = wxaHalfScreenLiteAppView.getScrollContentView();
                    if (scrollContentView != null) {
                        scrollContentView.i();
                    }
                } else if (wxaHalfScreenLiteAppView.getScrollContentView() != null) {
                    wxaHalfScreenLiteAppView.setEnablePullUp(true);
                    wxaHalfScreenLiteAppView.needResetEnablePullUp = true;
                    new com.tencent.mm.sdk.platformtools.q3(Looper.getMainLooper()).post(new com.tencent.mm.plugin.lite.ui.a0(wxaHalfScreenLiteAppView));
                }
            } else if (strOptString.equals("hide")) {
                wxaHalfScreenLiteAppView.m();
            } else if (wxaHalfScreenLiteAppView.landscape) {
                wxaHalfScreenLiteAppView.j(com.tencent.mm.plugin.lite.ui.a.f135728f, 300L, new com.tencent.mm.plugin.lite.ui.x(wxaHalfScreenLiteAppView));
            } else if (wxaHalfScreenLiteAppView.needResetEnablePullUp) {
                wxaHalfScreenLiteAppView.setEnablePullUp(!wxaHalfScreenLiteAppView.enablePullUp);
                wxaHalfScreenLiteAppView.needResetEnablePullUp = false;
                new com.tencent.mm.sdk.platformtools.q3(Looper.getMainLooper()).post(new com.tencent.mm.plugin.lite.ui.y(wxaHalfScreenLiteAppView));
            } else {
                ScrollableFrameLayout scrollContentView2 = wxaHalfScreenLiteAppView.getScrollContentView();
                if (scrollContentView2 != null) {
                    scrollContentView2.g();
                }
            }
        }
        if (wxaLiteAppFragment != null) {
            if (strOptString.equals("fullscreen")) {
                androidx.activity.j activity = wxaLiteAppFragment.getActivity();
                if (activity instanceof LiteAppCenter.IFragmentCallback) {
                    ((LiteAppCenter.IFragmentCallback) activity).halfScreenScrollToTop();
                }
            } else if (strOptString.equals("hide")) {
                androidx.activity.j activity2 = wxaLiteAppFragment.getActivity();
                if (activity2 instanceof LiteAppCenter.IFragmentCallback) {
                    ((LiteAppCenter.IFragmentCallback) activity2).halfScreenScrollToBottom();
                }
            } else {
                androidx.activity.j activity3 = wxaLiteAppFragment.getActivity();
                if (activity3 instanceof LiteAppCenter.IFragmentCallback) {
                    ((LiteAppCenter.IFragmentCallback) activity3).halfScreenScrollToResume();
                }
            }
        }
        this.f134947f.b();
    }
}
