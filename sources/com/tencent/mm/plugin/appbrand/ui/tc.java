package com.tencent.mm.plugin.appbrand.ui;

import android.view.View;

/* loaded from: classes8.dex */
public interface tc {
    void cancelPendingInputEvents();

    View getView();

    void m(String str, String str2);

    void n(int i16);

    default void setAppServiceType(int i16) {
    }

    default void setCanShowHideAnimation(boolean z16) {
    }

    void setProgress(int i16);

    void y(di5.a aVar);
}
